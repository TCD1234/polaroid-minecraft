package tcd.test;

import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;
import tcd.test.item.PolaroidItem;

@Mod(Test.MODID)
public class Test {
    public static final String MODID = "test";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, MODID);
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(Registries.SOUND_EVENT, MODID);

    public static final DeferredHolder<Item, Item> POLAROID = ITEMS.register("polaroid",
            () -> new PolaroidItem(new Item.Properties().stacksTo(1)));

    public static final DeferredHolder<SoundEvent, SoundEvent> FLASH_SOUND = SOUNDS.register("polaroid_flash",
            () -> SoundEvent.createVariableRangeEvent(
                    ResourceLocation.fromNamespaceAndPath(MODID, "polaroid_flash")));

    public Test(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        SOUNDS.register(modEventBus);
    }
}