package megadudecc.magicmirror;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;

import java.util.function.Consumer;

public class RecallPotionItem extends Item{
    public RecallPotionItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 4;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack itemStack) {
        return ItemUseAnimation.DRINK;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        if(livingEntity instanceof Player player) {
            if(!level.isClientSide()) {
                // Get player
                ServerPlayer serverPlayer = (ServerPlayer) player;
                //Spawn particles before teleporting (terraria parity)
                serverPlayer.level().sendParticles(serverPlayer, MagicMirror.MAGIC_MIRROR_PARTICLE,
                        true, true, player.position().x, player.position().y, player.position().z, 100, 1, 1, 1, 0.1);
                // Get player spawn point
                TeleportTransition destination = serverPlayer.findRespawnPositionAndUseSpawnBlock(true, TeleportTransition.DO_NOTHING);
                // Teleport player to spawn point
                serverPlayer.teleport(destination);
                // Player ender pearl sound
                level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.MAGIC_MIRROR_SOUND, SoundSource.PLAYERS);
                // Add cooldown to item
                player.getCooldowns().addCooldown(player.getActiveItem(), 10);
                // Add item statistic
                player.awardStat(Stats.ITEM_USED.get(this));
                // Add Particles - from Kaupenjoe tutorial
                serverPlayer.level().sendParticles(serverPlayer, MagicMirror.MAGIC_MIRROR_PARTICLE, true, true,
                        destination.position().x, destination.position().y, destination.position().z, 100, 1, 1, 1, 0.1);
                serverPlayer.getMainHandItem().shrink(1);

            }
        }
        return stack;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);
        ItemStack itemstack = player.getItemInHand(hand);
        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay displayComponent, Consumer<Component> textConsumer, TooltipFlag type) {
        textConsumer.accept(Component.translatable("itemTooltip.magic-mirror.magic_mirror"));
    }
}
