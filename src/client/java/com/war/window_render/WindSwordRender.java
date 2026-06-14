package com.war.window_render;

import com.war.War;
import com.war.event.AllTimer;
import com.war.item.WindSword;
import com.war.registry.ModItems;
import com.war.event.useU;
import com.war.skill.WindSwordSkill;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;


public class WindSwordRender {
    public static int color = 0xFFE4B500;

    public static void render(GuiGraphics graphics) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player != null && player.getMainHandItem().is(ModItems.WIND_SWORD)) {

            WindSword ITEM = (WindSword)player.getMainHandItem().getItem();

            int x = 20;
            int y = 20;
            int width = 20 + (int) ITEM.POWER.getPower();
            int height = 22;

            if(AllTimer.WIND_SWORD_USEU_TIMER <6)color = 0xFF8B0000;
            else color = 0xFFE4B500;

            // 绘制填充矩形
            graphics.fill(x, y, width, height, color);

            ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(War.MOD_ID, "textures/gui/wind_sword_power.png");
            graphics.blit(RenderPipelines.GUI_TEXTURED, texture, x-4, y-10, 0, 0, 220, 18, 220, 18);

        }
    }
}
