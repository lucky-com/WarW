package com.war;

import com.nimbusds.oauth2.sdk.id.Identifier;
import com.war.event.AllTimer;
import com.war.model.geom.ModModelLayers;
import com.war.window_render.WindSwordRender;
import net.fabricmc.api.ClientModInitializer;
import com.war.event.useU;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.impl.client.rendering.hud.HudElementRegistryImpl;
import net.fabricmc.fabric.impl.client.rendering.hud.HudLayer;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.resources.ResourceLocation;

public class WarClient implements ClientModInitializer {


	@Override
	public void onInitializeClient() {
        useU.use_u();
        AllTimer.all_timer();
        ModModelLayers.initialize();
        HudElementRegistry.addLast(ResourceLocation.fromNamespaceAndPath(War.MOD_ID, "last_element"), this::onHudRender);
    }

	private void onHudRender(GuiGraphics guiGraphics, DeltaTracker deltaTracker) {
		WindSwordRender.render(guiGraphics);
	}

}