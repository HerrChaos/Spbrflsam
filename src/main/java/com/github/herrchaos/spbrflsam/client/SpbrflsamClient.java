package com.github.herrchaos.spbrflsam.client;

import com.github.herrchaos.spbrflsam.ModKeyBinds;
import com.github.herrchaos.spbrflsam.render.FlashlightRenderer;
import foundry.veil.api.event.VeilRenderLevelStageEvent;
import foundry.veil.platform.VeilEventPlatform;
import net.fabricmc.api.ClientModInitializer;

public class SpbrflsamClient implements ClientModInitializer {
    private final FlashlightRenderer flashlightRenderer = new FlashlightRenderer();

    @Override
    public void onInitializeClient() {
        ModKeyBinds.initializeKeyBinds();
        VeilEventPlatform.INSTANCE.onVeilRenderTypeStageRender((stage, levelRenderer, bufferSource, poseStack, projectionMatrix, renderTick, partialTicks, camera, frustum) ->
        {
            if (stage == VeilRenderLevelStageEvent.Stage.AFTER_LEVEL) {
                //*Flashlight
                flashlightRenderer.renderFlashlightForEveryPlayer(partialTicks);
            }
        });
    }


}
