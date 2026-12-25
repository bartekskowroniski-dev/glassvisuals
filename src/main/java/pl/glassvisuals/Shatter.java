package pl.glassvisuals;

import net.minecraft.client.gui.DrawContext;
import java.util.Random;

/** Short screen-space fragment animation after closing the menu. */
public final class Shatter {
    private static long start;
    private static final int N=36;
    private static final float[] xs=new float[N], ys=new float[N], vx=new float[N], vy=new float[N];
    public static void start() {
        Random r=new Random();
        for(int i=0;i<N;i++) { xs[i]=r.nextFloat(); ys[i]=r.nextFloat(); vx[i]=(r.nextFloat()-.5f)*0.35f; vy[i]=(r.nextFloat()-.5f)*0.25f; }
        start=System.currentTimeMillis();
    }
    public static void render(DrawContext c,int w,int h) {
        if(start==0) return;
        float t=(System.currentTimeMillis()-start)/420f;
        if(t>=1) { start=0; return; }
        int alpha=(int)(125*(1-t));
        int col=(Config.accent()&0xFFFFFF)|(alpha<<24);
        for(int i=0;i<N;i++) {
            int x=(int)((xs[i]+vx[i]*t)*w), y=(int)((ys[i]+vy[i]*t+0.12f*t*t)*h);
            int size=2+i%5;
            c.fill(x,y,x+size,y+1,col); c.fill(x,y+1,x+1,y+size,col);
        }
    }
}
