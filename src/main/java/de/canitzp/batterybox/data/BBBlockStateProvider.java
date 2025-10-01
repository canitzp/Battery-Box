package de.canitzp.batterybox.data;

import de.canitzp.batterybox.BatteryBox;
import de.canitzp.batterybox.BatteryBoxBlock;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.concurrent.CompletableFuture;

public class BBBlockStateProvider extends ModelProvider {

    public BBBlockStateProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, BatteryBox.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        ResourceLocation model0 = ModelTemplates.CUBE_ALL.create(ResourceLocation.fromNamespaceAndPath(BatteryBox.MODID, "block/battery_box_0"), TextureMapping.cube(ResourceLocation.fromNamespaceAndPath(BatteryBox.MODID, "block/battery_box_0")), blockModels.modelOutput);
        MultiVariant variant0 = BlockModelGenerators.plainVariant(model0);
        MultiVariant variant1 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUBE_ALL.create(ResourceLocation.fromNamespaceAndPath(BatteryBox.MODID, "block/battery_box_1"), TextureMapping.cube(ResourceLocation.fromNamespaceAndPath(BatteryBox.MODID, "block/battery_box_1")), blockModels.modelOutput)
        );
        MultiVariant variant2 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUBE_ALL.create(ResourceLocation.fromNamespaceAndPath(BatteryBox.MODID, "block/battery_box_2"), TextureMapping.cube(ResourceLocation.fromNamespaceAndPath(BatteryBox.MODID, "block/battery_box_2")), blockModels.modelOutput)
        );
        MultiVariant variant3 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUBE_ALL.create(ResourceLocation.fromNamespaceAndPath(BatteryBox.MODID, "block/battery_box_3"), TextureMapping.cube(ResourceLocation.fromNamespaceAndPath(BatteryBox.MODID, "block/battery_box_3")), blockModels.modelOutput)
        );
        MultiVariant variant4 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUBE_ALL.create(ResourceLocation.fromNamespaceAndPath(BatteryBox.MODID, "block/battery_box_4"), TextureMapping.cube(ResourceLocation.fromNamespaceAndPath(BatteryBox.MODID, "block/battery_box_4")), blockModels.modelOutput)
        );
        blockModels.blockStateOutput.accept(
                MultiPartGenerator.multiPart(
                        BatteryBox.BATTERY_BOX.get()
                ).with(BlockModelGenerators.condition().term(BatteryBoxBlock.CHARGE, BatteryBoxBlock.CHARGE_EMPTY), variant0)
                        .with(BlockModelGenerators.condition().term(BatteryBoxBlock.CHARGE, BatteryBoxBlock.CHARGE_PRESENT_EMPTY), variant1)
                        .with(BlockModelGenerators.condition().term(BatteryBoxBlock.CHARGE, BatteryBoxBlock.CHARGE_PRESENT_LOW), variant2)
                        .with(BlockModelGenerators.condition().term(BatteryBoxBlock.CHARGE, BatteryBoxBlock.CHARGE_PRESENT_HIGH), variant3)
                        .with(BlockModelGenerators.condition().term(BatteryBoxBlock.CHARGE, BatteryBoxBlock.CHARGE_PRESENT_FULL), variant4)
        );

        itemModels.itemModelOutput.accept(BatteryBox.BATTERY_BOX_ITEM.get(), ItemModelUtils.plainModel(model0));
    }
}
