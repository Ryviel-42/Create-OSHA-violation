package com.livia.oshaviolations.infrastructure.data;

import com.livia.oshaviolations.AllItems;
import com.livia.oshaviolations.AllTags;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.AllBlocks;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class OSHAAdvancementProvider extends AdvancementProvider {
    public OSHAAdvancementProvider (PackOutput output,
                                    CompletableFuture<HolderLookup.Provider> lookupProvider,
                                    ExistingFileHelper existingFileHelper){
        super(output,lookupProvider,existingFileHelper, List.of(new OSHAAdvancementGenerator()));
    }

    private static final class OSHAAdvancementGenerator implements AdvancementProvider.AdvancementGenerator{
        @Override
        public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> saver, ExistingFileHelper existingFileHelper){
            AdvancementHolder root = Advancement.Builder.advancement()
                    .display(
                            AllItems.HARD_HAT.get(),
                            Component.translatable("advancements.oshaviolation.root.title"),
                            Component.translatable("advancements.oshaviolation.root.description"),
                            ResourceLocation.fromNamespaceAndPath("minecraft","textures/gui/advancements/backgrounds/stone.png"),
                            AdvancementType.TASK,
                            false, //show toast
                            false, //announce to chat
                            false //hidden
                    )
                    .addCriterion("cog_get", InventoryChangeTrigger.TriggerInstance.hasItems(AllBlocks.COGWHEEL))
                    .save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"root"),existingFileHelper);

            AdvancementHolder pressDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.MECHANICAL_PRESS.get(),
                            Component.translatable("advancements.oshaviolation.press_damage.title"),
                            Component.translatable("advancements.oshaviolation.press_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "press_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.PRESS_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"press_damage"),existingFileHelper);

            AdvancementHolder kindledBurn = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.BLAZE_BURNER.get(),
                            Component.translatable("advancements.oshaviolation.kindled_burn.title"),
                            Component.translatable("advancements.oshaviolation.kindled_burn.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "kindled_burn", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.KINDLED_BLAZE_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"kindled_burn"),existingFileHelper);

            AdvancementHolder seethingBurn = Advancement.Builder.advancement()
                    .parent(kindledBurn)
                    .display(
                            com.simibubi.create.AllItems.BLAZE_CAKE.get(),
                            Component.translatable("advancements.oshaviolation.seething_burn.title"),
                            Component.translatable("advancements.oshaviolation.seething_burn.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "seething_burn", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.SEETHING_BLAZE_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"seething_burn"),existingFileHelper);

            AdvancementHolder chuteDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.CHUTE.get(),
                            Component.translatable("advancements.oshaviolation.chute_damage.title"),
                            Component.translatable("advancements.oshaviolation.chute_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "chute_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.CHUTE_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"chute_damage"),existingFileHelper);

            AdvancementHolder cogDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.COGWHEEL.get(),
                            Component.translatable("advancements.oshaviolation.cog_damage.title"),
                            Component.translatable("advancements.oshaviolation.cog_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "cog_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.COG_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"cog_damage"),existingFileHelper);

            AdvancementHolder shaftDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.SHAFT.get(),
                            Component.translatable("advancements.oshaviolation.shaft_damage.title"),
                            Component.translatable("advancements.oshaviolation.shaft_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "shaft_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.SHAFT_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"shaft_damage"),existingFileHelper);

            AdvancementHolder fanDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.ENCASED_FAN.get(),
                            Component.translatable("advancements.oshaviolation.fan_damage.title"),
                            Component.translatable("advancements.oshaviolation.fan_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "fan_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.FAN_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"fan_damage"),existingFileHelper);

            AdvancementHolder hotPipeDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            Items.LAVA_BUCKET.asItem(),
                            Component.translatable("advancements.oshaviolation.hot_pipe.title"),
                            Component.translatable("advancements.oshaviolation.hot_pipe.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "hot_pipe", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.HOT_PIPE_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"hot_pipe"),existingFileHelper);

            AdvancementHolder harvesterDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.MECHANICAL_HARVESTER.get(),
                            Component.translatable("advancements.oshaviolation.harvester_damage.title"),
                            Component.translatable("advancements.oshaviolation.harvester_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "harvester_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.HARVESTER_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"harvester_damage"),existingFileHelper);

            AdvancementHolder waterwheelDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.WATER_WHEEL.get(),
                            Component.translatable("advancements.oshaviolation.waterwheel_damage.title"),
                            Component.translatable("advancements.oshaviolation.waterwheel_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "waterwheel_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.WATERWHEEL_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"waterwheel_damage"),existingFileHelper);

            AdvancementHolder armDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.MECHANICAL_ARM.get(),
                            Component.translatable("advancements.oshaviolation.arm_damage.title"),
                            Component.translatable("advancements.oshaviolation.arm_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "arm_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.ARM_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"arm_damage"),existingFileHelper);

            AdvancementHolder millstoneDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.MILLSTONE.get(),
                            Component.translatable("advancements.oshaviolation.millstone_damage.title"),
                            Component.translatable("advancements.oshaviolation.millstone_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "millstone_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.MILLSTONE_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"millstone_damage"),existingFileHelper);

            AdvancementHolder mixerDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.MECHANICAL_MIXER.get(),
                            Component.translatable("advancements.oshaviolation.mixer_damage.title"),
                            Component.translatable("advancements.oshaviolation.mixer_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "mixer_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.MIXER_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"mixer_damage"),existingFileHelper);

            AdvancementHolder pipeDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.FLUID_PIPE.get(),
                            Component.translatable("advancements.oshaviolation.pipe_damage.title"),
                            Component.translatable("advancements.oshaviolation.pipe_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "pipe_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.PIPE_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"pipe_damage"),existingFileHelper);

            AdvancementHolder tankDamage = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            AllBlocks.FLUID_TANK.get(),
                            Component.translatable("advancements.oshaviolation.tank_damage.title"),
                            Component.translatable("advancements.oshaviolation.tank_damage.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "tank_damage", EntityHurtPlayerTrigger.TriggerInstance.entityHurtPlayer(
                                    DamagePredicate.Builder.damageInstance()
                                            .type(DamageSourcePredicate.Builder.damageType()
                                                    .tag(TagPredicate.is(AllTags.TANK_DAMAGE))))
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"tank_damage"),existingFileHelper);

            AdvancementHolder alarmBellGet = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            com.livia.oshaviolations.AllBlocks.ALARM_BELL.get(),
                            Component.translatable("advancements.oshaviolation.alarm_bell.title"),
                            Component.translatable("advancements.oshaviolation.alarm_bell.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "alarm_bell",InventoryChangeTrigger.TriggerInstance.hasItems(com.livia.oshaviolations.AllBlocks.ALARM_BELL.get())
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"alarm_bell"),existingFileHelper);

            AdvancementHolder sprinklerGet = Advancement.Builder.advancement()
                    .parent(alarmBellGet)
                    .display(
                            com.livia.oshaviolations.AllBlocks.SPRINKLER.get(),
                            Component.translatable("advancements.oshaviolation.sprinkler.title"),
                            Component.translatable("advancements.oshaviolation.sprinkler.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    ).addCriterion(
                            "sprinkler",InventoryChangeTrigger.TriggerInstance.hasItems(com.livia.oshaviolations.AllBlocks.SPRINKLER.get())
                    ).save(saver,ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"sprinkler"),existingFileHelper);
        }
    }
}
