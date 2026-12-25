package pl.glassvisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class GlassVisualsClient implements ClientModInitializer {
    private static KeyBinding menu;
    @Override public void onInitializeClient() {
        Config.load();
        menu = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.glassvisuals.menu", GLFW.GLFW_KEY_RIGHT_SHIFT, KeyBinding.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menu.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new GlassVisualsScreen());
            }
        });
        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Identifier.of("glassvisuals", "hud"), GlassVisualsClient::hud);
    }
    private static void hud(DrawContext ctx, RenderTickCounter ticks) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        Shatter.render(ctx, mc.getWindow().getScaledWidth(), mc.getWindow().getScaledHeight());
        int x = Config.num("hud.x", 8, 0, 4000), y = Config.num("hud.y", 8, 0, 4000);
        int line = 0;
        if (Config.bool("hud.watermark", true)) {
            String s = "GLASS VISUALS";
            int w = mc.textRenderer.getWidth(s) + 14;
            ctx.fill(x, y, x+w, y+17, 0xCC15101F);
            ctx.fill(x, y, x+2, y+17, Config.accent());
            ctx.drawTextWithShadow(mc.textRenderer, s, x+7, y+5, Config.accent());
            line += 21;
        }
        if (Config.bool("hud.fps", true)) {
            String s = mc.getCurrentFps() + " FPS";
            ctx.drawTextWithShadow(mc.textRenderer, s, x+3, y+line+3, 0xFFFFFFFF);
            line += 13;
        }
        if (Config.bool("hud.coords", false)) {
            var p = mc.player.getBlockPos();
            ctx.drawTextWithShadow(mc.textRenderer, "XYZ " + p.getX() + " / " + p.getY() + " / " + p.getZ(), x+3, y+line+3, 0xFFFFFFFF);
        }
    }
}
