package tcd.test.flash;

import net.minecraft.world.phys.Vec3;

import java.util.*;

public class FlashManager {
    private static final FlashManager INSTANCE = new FlashManager();
    private static final long COOLDOWN_MS = 8000;

    private final List<FlashEffect> activeFlashes = new ArrayList<>();
    private final Map<UUID, Long> cooldownMap = new HashMap<>();

    public static FlashManager getInstance() {
        return INSTANCE;
    }

    public void onRenderTick() {
        Iterator<FlashEffect> it = activeFlashes.iterator();
        while (it.hasNext()) {
            if (!it.next().tick()) {
                it.remove();
            }
        }
    }

    public boolean triggerFlash(UUID playerId, Vec3 pos, Vec3 look) {
        long now = System.currentTimeMillis();
        Long lastFlash = cooldownMap.get(playerId);
        if (lastFlash != null && now - lastFlash < COOLDOWN_MS) {
            return false;
        }
        cooldownMap.put(playerId, now);
        activeFlashes.add(new FlashEffect(pos, look));
        return true;
    }

    public long getRemainingCooldown(UUID playerId) {
        Long lastFlash = cooldownMap.get(playerId);
        if (lastFlash == null) return 0;
        return Math.max(0, COOLDOWN_MS - (System.currentTimeMillis() - lastFlash));
    }
}