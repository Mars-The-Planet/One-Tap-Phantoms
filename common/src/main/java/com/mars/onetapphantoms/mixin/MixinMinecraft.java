package com.mars.onetapphantoms.mixin;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.entity.monster.Monster;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static com.mars.onetapphantoms.OneTapPhantomsConfig.phantom_hp;

@Mixin(DefaultAttributes.class)
public abstract class MixinMinecraft  {
    @Inject(method = "getSupplier", at = @At("HEAD"), cancellable = true)
    private static void onGetSupplier(EntityType<? extends LivingEntity> livingEntity, CallbackInfoReturnable<AttributeSupplier> cir) {
        if (livingEntity == EntityType.PHANTOM) {
            AttributeSupplier.Builder b = Monster.createMonsterAttributes();
            b.add(Attributes.MAX_HEALTH, phantom_hp);
            cir.setReturnValue(b.build());
        }
    }
}
