package net.minedragon.truewildernesssurvival.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minedragon.truewildernesssurvival.TrueWildernessSurvival;
import net.minedragon.truewildernesssurvival.block.ModBlocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TrueWildernessSurvival.MOD_ID);

        public static final Supplier<CreativeModeTab> TRUE_WILDERNESS_ITEMS_TAB = CREATIVE_MODE_TAB.register("true_wilderness_items_tab",
                () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.KINDLING.get()))
                        .title(Component.translatable("creativetab.truewildernesssurvival.true_wilderness_items"))
                        .displayItems((itemDisplayParameters, output) -> {
                            output.accept(ModItems.KINDLING);
                            output.accept(ModItems.SPRUCE_BARK);
                            output.accept(ModItems.OAK_BARK);
                            output.accept(ModItems.BIRCH_BARK);
                            output.accept(ModItems.JUNGLE_BARK);
                            output.accept(ModItems.ACACIA_BARK);
                            output.accept(ModItems.DARK_OAK_BARK);
                            output.accept(ModItems. CHERRY_BARK);

                        }).build());

        public static final Supplier<CreativeModeTab> TRUE_WILDERNESS_BLOCKS_TAB = CREATIVE_MODE_TAB.register("true_wilderness_blocks_tab",
                () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.CHARRED_PLANKS))
                        .withTabsBefore(ResourceLocation.fromNamespaceAndPath(TrueWildernessSurvival.MOD_ID, "true_wilderness_items_tab"))
                        .title(Component.translatable("creativetab.truewildernesssurvival.true_wilderness_blocks"))
                        .displayItems((itemDisplayParameters, output) -> {
                            output.accept(ModBlocks.ASH_PILE);
                            output.accept(ModBlocks.CHARRED_LOG);
                            output.accept(ModBlocks.CHARRED_PLANKS);

                        }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }


}
