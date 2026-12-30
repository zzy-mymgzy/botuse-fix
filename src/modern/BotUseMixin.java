package dev.botuse.mixin;

import carpet.patches.EntityPlayerMPFake;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Carpet 26.1+v260402: the first anonymous action implements USE.
@Mixin(targets = "carpet.helpers.EntityPlayerActionPack$ActionType$1", remap = false)
abstract class BotUseMixin {
    @ModifyExpressionValue(method = "execute", require = 1, allow = 1, at = @At(
        value = "INVOKE",
        target = "Lcarpet/helpers/EntityPlayerActionPack;getTarget(Lnet/minecraft/server/level/ServerPlayer;)Lnet/minecraft/world/phys/HitResult;"))
    private HitResult botuse$skipBot(HitResult hit, ServerPlayer actor) {
        if (actor instanceof EntityPlayerMPFake && hit instanceof EntityHitResult entityHit
                && entityHit.getEntity() instanceof EntityPlayerMPFake) {
            // MISS keeps Carpet's normal hand order, cooldowns and item use.
            return BlockHitResult.miss(hit.getLocation(), Direction.UP, BlockPos.containing(hit.getLocation()));
        }
        return hit;
    }
}
