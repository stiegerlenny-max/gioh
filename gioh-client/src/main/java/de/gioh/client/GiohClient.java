package de.gioh.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.lwjgl.glfw.GLFW;

public final class GiohClient implements ClientModInitializer {
    public static final String MOD_ID = "gioh";
    public static ClientSettings SETTINGS;
    private static KeyMapping openGui;
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));
    @Override public void onInitializeClient() {
        SETTINGS = ClientSettings.load();
        openGui = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.gioh.clickgui", InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT_BRACKET, CATEGORY));
        ClientTickEvents.END_CLIENT_TICK.register(client -> { while (openGui.consumeClick()) if (client.screen == null) client.setScreen(new GiohScreen()); });
        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Identifier.fromNamespaceAndPath(MOD_ID, "client_hud"),
                (graphics, tickCounter) -> renderHud(graphics));
    }
    private static void renderHud(GuiGraphics graphics) {
        Minecraft mc = Minecraft.getInstance(); Player p = mc.player;
        if (p == null || mc.options.hideGui || !GiohModules.HUD.enabled) return;
        graphics.pose().pushMatrix(); graphics.pose().translate(SETTINGS.hudX, SETTINGS.hudY);
        graphics.pose().scale(SETTINGS.hudScale, SETTINGS.hudScale);
        int row=0, accent=SETTINGS.accentColor;
        if (SETTINGS.showFps && GiohModules.FPS.enabled) row=drawLine(graphics,"FPS",Integer.toString(mc.getFps()),row,accent);
        if (SETTINGS.showCoords && GiohModules.COORDS.enabled) row=drawLine(graphics,"XYZ",String.format("%.1f  %.1f  %.1f",p.getX(),p.getY(),p.getZ()),row,accent);
        if (SETTINGS.showPing && GiohModules.PING.enabled) {
            var info=mc.getConnection()==null?null:mc.getConnection().getPlayerInfo(p.getUUID());
            row=drawLine(graphics,"PING",(info==null?"--":info.getLatency()+" ms"),row,accent);
        }
        if (SETTINGS.showKeystrokes && GiohModules.KEYSTROKES.enabled) {
            String keys=(mc.options.keyUp.isDown()?"W":"w")+"  "+(mc.options.keyLeft.isDown()?"A":"a")+"  "+(mc.options.keyDown.isDown()?"S":"s")+"  "+(mc.options.keyRight.isDown()?"D":"d");
            row=drawLine(graphics,"KEYS",keys,row,accent);
        }
        if (SETTINGS.showArmor && GiohModules.ARMOR.enabled) row=drawLine(graphics,"ARMOR",p.getArmorValue()+"/20",row,accent);
        if (SETTINGS.showSprint && GiohModules.SPRINT.enabled) drawLine(graphics,"SPRINT",p.isSprinting()?"ON":"OFF",row,accent);
        graphics.pose().popMatrix();
    }
    private static int drawLine(GuiGraphics g,String label,String value,int row,int accent) {
        Minecraft mc=Minecraft.getInstance(); int y=row*15, w=mc.font.width(label)+mc.font.width(value)+22;
        g.fill(0,y,w,y+13,0xC90B0A12); g.fill(0,y,2,y+13,accent);
        g.drawString(mc.font,Component.literal(label),7,y+3,0xFFAAA3B8,false);
        g.drawString(mc.font,Component.literal(value),14+mc.font.width(label),y+3,0xFFF4F0FA,false); return row+1;
    }
}
