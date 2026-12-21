package com.harackit.bajojajo.item;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;

public class AbstractGreeniumHorn extends Item
{
    private SoundEvent soundWhenUsed;
    private int soundDuration;

    public AbstractGreeniumHorn(Properties properties, SoundEvent sound, int soundDuration) {
        super(properties);
        this.soundWhenUsed = sound;
        this.soundDuration = soundDuration;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        player.startUsingItem(usedHand);
        player.playSound(this.soundWhenUsed, 1, 1);
        player.getCooldowns().addCooldown(this, this.soundDuration);
        return ItemUtils.startUsingInstantly(level, player, usedHand);
    }

}
