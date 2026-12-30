package dev.botuse.mixin;

import carpet.patches.EntityPlayerMPFake;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3222;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_239;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Carpet 1.21.x (Fabric intermediary names): the first anonymous action implements USE.
@Mixin(targets = "carpet.helpers.EntityPlayerActionPack$ActionType$1", remap = false)
abstract class BotUseMixin {
    @ModifyExpressionValue(method = "execute", require = 1, allow = 1, at = @At(
        value = "INVOKE",
        target = "Lcarpet/helpers/EntityPlayerActionPack;getTarget(Lnet/minecraft/class_3222;)Lnet/minecraft/class_239;"))
    private class_239 botuse$skipBot(class_239 hit, class_3222 actor) {
        if (actor instanceof EntityPlayerMPFake && hit instanceof class_3966 entityHit
                && entityHit.method_17782() instanceof EntityPlayerMPFake) {
            // MISS keeps Carpet's normal hand order, cooldowns and item use.
            return class_3965.method_17778(hit.method_17784(), class_2350.field_11036, class_2338.method_49638(hit.method_17784()));
        }
        return hit;
    }
}

