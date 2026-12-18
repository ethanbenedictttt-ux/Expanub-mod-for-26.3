package com.yourname.expantacoords;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class ExpantaCommands {
    public static final Map<UUID, ExpantaNum[]> PLAYER_COORDS = new HashMap<>();

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("tpexp")
            .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
            .then(Commands.argument("x", StringArgumentType.string())
                .then(Commands.argument("z", StringArgumentType.string())
                    .executes(ctx -> {
                        ServerPlayer player = ctx.getSource().getPlayerOrException();
                        ExpantaNum x = ExpantaNum.parse(StringArgumentType.getString(ctx, "x"));
                        ExpantaNum z = ExpantaNum.parse(StringArgumentType.getString(ctx, "z"));

                        PLAYER_COORDS.put(player.getUUID(), new ExpantaNum[]{x, z});

                        double realX = x.toPhysicalDouble();
                        double realZ = z.toPhysicalDouble();

                        player.teleportTo(player.level(), realX, player.getY(), realZ, Set.of(), player.getYRot(), player.getXRot(), false);
                        player.setPosRaw(realX, player.getY(), realZ);

                        ctx.getSource().sendSuccess(() -> Component.literal(
                            "§a[ExpantaCoords] Teleported to X: §b" + x + " §a(F3: §f" + realX + "§a) | Z: §b" + z
                        ), false);
                        return 1;
                    }))));

        dispatcher.register(Commands.literal("whereexp")
            .executes(ctx -> {
                ServerPlayer player = ctx.getSource().getPlayerOrException();
                ExpantaNum[] pos = PLAYER_COORDS.getOrDefault(player.getUUID(),
                    new ExpantaNum[]{new ExpantaNum(player.getX()), new ExpantaNum(player.getZ())});

                ctx.getSource().sendSuccess(() -> Component.literal(
                    "§e[ExpantaCoords] X: §f" + pos[0] + " §e| Y: §f" + (long) player.getY() + " §e| Z: §f" + pos[1]
                ), false);
                return 1;
            }));
    }
}
