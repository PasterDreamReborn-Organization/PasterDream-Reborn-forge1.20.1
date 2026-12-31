package com.pasterdream.pasterdreammod.world.item.functionitem;

import com.pasterdream.pasterdreammod.init.ModItems;
import net.minecraft.core.BlockSource;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.stats.Stats;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.function.Supplier;

public class DyedreamBoatItem extends Item {
    private final Supplier<? extends EntityType<? extends Boat>> type;

    public DyedreamBoatItem(Supplier<? extends EntityType<? extends Boat>> type) {
        super(new Properties().stacksTo(1));
        this.type = type;
    }

    private boolean place(Level level, Vec3 pos, float yaw, Player player) {
        Boat boat = type.get().create(level);
        if (boat == null) return false;
        boat.moveTo(pos.x, pos.y, pos.z, yaw, 0);
        if (!level.noCollision(boat)) return false;
        if (!level.isClientSide) {
            if (!level.addFreshEntity(boat)) return false;
            level.gameEvent(player, GameEvent.ENTITY_PLACE, pos);
        }
        return true;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        HitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.ANY);
        if (hit.getType() != HitResult.Type.BLOCK) return InteractionResultHolder.pass(stack);

        var bounds = player.getBoundingBox().expandTowards(player.getViewVector(1).scale(5)).inflate(1);
        for (var entity : level.getEntities(player, bounds, EntitySelector.NO_SPECTATORS.and(e -> e.isPickable()))) {
            if (entity.getBoundingBox().inflate(entity.getPickRadius()).contains(player.getEyePosition())) {
                return InteractionResultHolder.pass(stack);
            }
        }
        if (!place(level, hit.getLocation(), player.getYRot(), player)) return InteractionResultHolder.fail(stack);
        if (!level.isClientSide && !player.getAbilities().instabuild) stack.shrink(1);
        player.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    public static void registerDispenserBehaviors() {
        var behavior = new DefaultDispenseItemBehavior() {
            @Override
            protected ItemStack execute(BlockSource source, ItemStack stack) {
                Direction facing = source.getBlockState().getValue(DispenserBlock.FACING);
                var level = source.getLevel();
                var target = source.getPos().relative(facing);
                boolean water = level.getFluidState(target).is(FluidTags.WATER);
                if (!water && !(level.isEmptyBlock(target) && level.getFluidState(target.below()).is(FluidTags.WATER))) {
                    return super.execute(source, stack);
                }
                double offset = 0.5625 + EntityType.BOAT.getWidth() / 2;
                Vec3 pos = new Vec3(source.x() + facing.getStepX() * offset,
                        source.y() + facing.getStepY() * 1.125 + (water ? 1 : 0),
                        source.z() + facing.getStepZ() * offset);
                if (((DyedreamBoatItem) stack.getItem()).place(level, pos, facing.toYRot(), null)) stack.shrink(1);
                return stack;
            }
        };
        DispenserBlock.registerBehavior(ModItems.DYEDREAM_BOAT.get(), behavior);
        DispenserBlock.registerBehavior(ModItems.DYEDREAM_CHEST_BOAT.get(), behavior);
    }
}
