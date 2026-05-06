package tcd.test.flash;

import foundry.veil.api.client.render.VeilRenderSystem;
import foundry.veil.api.client.render.light.data.AreaLightData;
import foundry.veil.api.client.render.light.renderer.LightRenderHandle;
import foundry.veil.api.client.render.light.renderer.LightRenderer;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class FlashEffect {
    private static final float DURATION = 1.5f;
    private static final float DECAY_RATE = 0.5f;
    private static final float INITIAL_BRIGHTNESS = 12.0f;

    private final LightRenderHandle handle;
    private final AreaLightData lightData;
    private final long startTime;

    public FlashEffect(Vec3 pos, Vec3 look) {
        LightRenderer lightRenderer = VeilRenderSystem.renderer().getLightRenderer();

        lightData = new AreaLightData();
        lightData.getPosition().set(pos.x, pos.y, pos.z);
        lightData.getOrientation().identity().lookAlong(
                new Vector3f((float) -look.x, (float) -look.y, (float) -look.z),
                new Vector3f(0, 1, 0));
        lightData.setDistance(32.0f);
        lightData.setAngle(1.5f);
        lightData.setSize(8.0, 8.0);
        lightData.setBrightness(INITIAL_BRIGHTNESS);

        handle = lightRenderer.addLight(lightData);
        startTime = System.nanoTime();
    }

    public boolean tick() {
        float elapsed = (System.nanoTime() - startTime) / 1_000_000_000f;
        float brightness = INITIAL_BRIGHTNESS * (float) Math.exp(-elapsed / DECAY_RATE);

        if (brightness < 0.05f || elapsed > DURATION) {
            remove();
            return false;
        }

        lightData.setBrightness(brightness);
        return true;
    }

    public void remove() {
        handle.free();
    }
}