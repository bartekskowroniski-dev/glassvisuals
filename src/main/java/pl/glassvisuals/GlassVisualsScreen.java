package pl.glassvisuals;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/** Client-only menu. Each setting has its own persistent key. */
public final class GlassVisualsScreen extends Screen {
    private static final String[] TABS = {"Interface", "HUD", "Settings"};
    private static final String[] THEMES = {"Violet", "Sakura", "Ocean", "Aurora", "Black Glass"};
    private int tab, left, top, panelW, panelH, side, content;
    private boolean dragging;
    private double hudX, hudY;
    public GlassVisualsScreen() { super(Text.literal("Glass Visuals ClickGUI")); }
    @Override public boolean shouldPause() { return false; }
    private void layout() {
        panelW = Math.min(540, width - 16); panelH = Math.min(310, height - 16);
        left = (width-panelW)/2; top = (height-panelH)/2;
        side = Math.min(112, panelW/3); content = left+side+14;
    }
    private void text(DrawContext c, String s, int x, int y, int color) {
        c.drawTextWithShadow(textRenderer, s, x, y, color);
    }
    private void row(DrawContext c, int y, String name, boolean on) {
        c.fill(content, y, left+panelW-12, y+28, 0xD82C2539);
        text(c, name, content+8, y+10, 0xFFF0EAF8);
        int x = left+panelW-42;
        c.fill(x, y+7, x+23, y+21, on ? Config.accent() : 0xFF554B61);
        c.fill(on ? x+13 : x+3, y+10, on ? x+20 : x+10, y+18, 0xFFFFFFFF);
    }
    @Override public void render(DrawContext c, int mx, int my, float delta) {
        layout();
        c.fill(0,0,width,height,0x990A0811);
        int a=Config.accent();
        c.fillGradient(left,top,left+panelW,top+panelH,Config.bg(),0xFF14111C);
        c.fill(left,top,left+panelW,top+2,a);
        c.fill(left,top+32,left+side,top+panelH,0xE8171420);
        text(c,"GLASS VISUALS",left+12,top+12,a);
        text(c,"x",left+panelW-17,top+12,0xFFFFFFFF);
        for (int i=0;i<TABS.length;i++) {
            int y=top+43+i*25;
            if (i==tab) { c.fill(left+4,y,left+side-4,y+21,0xFF392A4C); c.fill(left+4,y,left+6,y+21,a); }
            text(c,TABS[i],left+12,y+7,i==tab?a:0xFFBDB6C9);
        }
        int y=top+45;
        text(c,TABS[tab],content,y,a);
        y+=20;
        if (tab==0) {
            int theme=Config.num("theme",0,0,4);
            text(c,"Background / theme",content,y,0xFFFFFFFF); y+=16;
            for(int i=0;i<THEMES.length;i++) {
                int yy=y+i*21;
                c.fill(content,yy,left+panelW-12,yy+18,i==theme?0xFF49375D:0xAA282232);
                text(c,(i==theme?"> ":"  ")+THEMES[i],content+5,yy+5,i==theme?a:0xFFDED8E9);
            }
            int yy=y+5*21+4;
            row(c,yy,"Glass Shatter",Config.bool("gui.shatter",true));
        } else if(tab==1) {
            row(c,y,"Watermark",Config.bool("hud.watermark",true));
            row(c,y+32,"FPS Counter",Config.bool("hud.fps",true));
            row(c,y+64,"Coordinates",Config.bool("hud.coords",false));
            text(c,"HUD position (X / Y)",content,y+106,0xFFDED8E9);
            text(c,Config.num("hud.x",8,0,4000)+" / "+Config.num("hud.y",8,0,4000),content,y+120,a);
            text(c,"Drag the bar below to move HUD",content,y+138,0xFFBDB6C9);
            c.fill(content,y+152,left+panelW-12,y+172,0xFF392A4C);
            text(c,"Drag HUD position",content+7,y+158,0xFFFFFFFF);
        } else {
            text(c,"Glass Visuals 0.1.0  /  Fabric 1.21.11",content,y,0xFFDED8E9);
            c.fill(content,y+22,left+panelW-12,y+46,0xFF392A4C);
            text(c,"Reset settings",content+8,y+30,a);
            text(c,"Right Shift - open menu",content,y+62,0xFFBDB6C9);
        }
        super.render(c,mx,my,delta);
    }
    private boolean inside(double x,double y,int x1,int y1,int x2,int y2) {
        return x>=x1 && x<x2 && y>=y1 && y<y2;
    }
    @Override public boolean mouseClicked(Click click, boolean doubled) {
        if(click.button()!=0) return super.mouseClicked(click,doubled);
        double x=click.x(), y=click.y(); layout();
        if(inside(x,y,left+panelW-28,top,left+panelW,top+32)) { close(); return true; }
        for(int i=0;i<TABS.length;i++) if(inside(x,y,left+4,top+43+i*25,left+side-4,top+64+i*25)) { tab=i; return true; }
        int start=top+65;
        if(tab==0) {
            int list=start+16;
            for(int i=0;i<THEMES.length;i++) if(inside(x,y,content,list+i*21,left+panelW-12,list+i*21+18)) { Config.set("theme",i); return true; }
            int yy=list+5*21+4;
            if(inside(x,y,content,yy,left+panelW-12,yy+28)) { Config.set("gui.shatter",!Config.bool("gui.shatter",true)); return true; }
        } else if(tab==1) {
            String[] keys={"hud.watermark","hud.fps","hud.coords"};
            for(int i=0;i<3;i++) if(inside(x,y,content,start+i*32,left+panelW-12,start+i*32+28)) {
                Config.set(keys[i],!Config.bool(keys[i],i<2)); return true;
            }
            if(inside(x,y,content,start+152,left+panelW-12,start+172)) { dragging=true; hudX=Config.num("hud.x",8,0,4000); hudY=Config.num("hud.y",8,0,4000); return true; }
        } else if(inside(x,y,content,start+22,left+panelW-12,start+46)) { Config.reset(); return true; }
        return super.mouseClicked(click,doubled);
    }
    @Override public boolean mouseDragged(Click click, double dx, double dy) {
        if(dragging) {
            // Move HUD relative to the menu's drag bar; screen coordinates are GUI-scaled.
            hudX=Math.max(0,Math.min(width-80,hudX+dx));
            hudY=Math.max(0,Math.min(height-60,hudY+dy));
            Config.put("hud.x",(int)hudX);
            Config.put("hud.y",(int)hudY);
            return true;
        }
        return super.mouseDragged(click,dx,dy);
    }
    @Override public boolean mouseReleased(Click click) {
        if(dragging) { dragging=false; Config.save(); }
        return super.mouseReleased(click);
    }
    @Override public void removed() {
        if(dragging) { dragging=false; Config.save(); }
        super.removed();
    }
    @Override public void close() {
        if(Config.bool("gui.shatter",true)) Shatter.start();
        super.close();
    }
}
