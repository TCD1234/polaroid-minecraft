package tcd.test.handler;

import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import tcd.test.Test;
import tcd.test.flash.FlashManager;
import tcd.test.item.PolaroidItem;

public class PolaroidHandler {

    @SubscribeEvent
    public void onLeftClickEmpty(PlayerInteractEvent.LeftClickEmpty event) {
        Player player = event.getEntity();
        if (player.getMainHandItem().getItem() instanceof PolaroidItem) {
            tryFlash(player);
        }
    }

    @SubscribeEvent
    public void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        Player player = event.getEntity();
        if (player.getMainHandItem().getItem() instanceof PolaroidItem) {
            event.setCanceled(true);
            tryFlash(player);
        }
    }

    @SubscribeEvent
    public void onOffhandRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() == InteractionHand.OFF_HAND
                && event.getEntity().getMainHandItem().getItem() instanceof PolaroidItem) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onOffhandRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (event.getHand() == InteractionHand.OFF_HAND
                && event.getEntity().getMainHandItem().getItem() instanceof PolaroidItem) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onOffhandEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getHand() == InteractionHand.OFF_HAND
                && event.getEntity().getMainHandItem().getItem() instanceof PolaroidItem) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onOffhandEntityInteractSpecific(PlayerInteractEvent.EntityInteractSpecific event) {
        if (event.getHand() == InteractionHand.OFF_HAND
                && event.getEntity().getMainHandItem().getItem() instanceof PolaroidItem) {
            event.setCanceled(true);
        }
    }

    private void tryFlash(Player player) {
        if (FlashManager.getInstance().triggerFlash(
                player.getUUID(),
                player.getEyePosition(),
                player.getLookAngle())) {
            player.level().playSound(
                    player,
                    player.getX(), player.getY(), player.getZ(),
                    Test.FLASH_SOUND.get(),
                    SoundSource.PLAYERS,
                    1.0f, 1.0f);
        }
    }
}