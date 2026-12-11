package com.kotori316.debug.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.GameType;

public class CommandToggleMode {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        var command =
            Commands.literal("toggle")
                .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS))
                .executes(c -> {
                    var player = c.getSource().getPlayerOrException();
                    if (player.isCreative()) {
                        player.setGameMode(GameType.SURVIVAL);
                        player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 100, 5));
                        player.sendSystemMessage(Component.literal("Changed to Survival"), false);
                    } else {
                        player.setGameMode(GameType.CREATIVE);
                        player.sendSystemMessage(Component.literal("Changed to Creative"), false);
                    }
                    return Command.SINGLE_SUCCESS;
                });
        dispatcher.register(command);
    }
}
