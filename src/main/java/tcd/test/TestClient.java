package tcd.test;

import foundry.veil.api.event.VeilRenderLevelStageEvent;
import foundry.veil.platform.VeilEventPlatform;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import tcd.test.flash.FlashManager;
import tcd.test.handler.PolaroidHandler;

@Mod(value = Test.MODID, dist = Dist.CLIENT)
public class TestClient {

    public TestClient() {
        VeilEventPlatform.INSTANCE.onVeilRenderLevelStage(
                (stage, levelRenderer, bufferSource, matrixStack, projMatrix, modelViewMatrix,
                 packedLight, deltaTracker, camera, frustum) -> {
                    if (stage == VeilRenderLevelStageEvent.Stage.AFTER_WEATHER) {
                        FlashManager.getInstance().onRenderTick();
                    }
                });

        NeoForge.EVENT_BUS.register(new PolaroidHandler());
    }
}