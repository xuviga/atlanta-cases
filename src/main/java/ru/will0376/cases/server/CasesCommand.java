package ru.will0376.cases.server;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.ChatFormatting;
import ru.will0376.cases.Cases;
import ru.will0376.cases.network.CasesListPacket;
import ru.will0376.cases.network.CasesMainPacket;
import ru.will0376.cases.network.CasesViewPacket;

import java.util.stream.Collectors;

public class CasesCommand {
    
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("jcases")
            .requires(source -> source.hasPermission(1))
            .then(Commands.literal("list")
                .executes(CasesCommand::listCases))
            .then(Commands.literal("view")
                .then(Commands.argument("case", StringArgumentType.word())
                    .suggests((context, builder) -> {
                        JCases.caseMap.keySet().forEach(builder::suggest);
                        return builder.buildFuture();
                    })
                    .executes(CasesCommand::viewCase)))
            .then(Commands.literal("roll")
                .then(Commands.argument("case", StringArgumentType.word())
                    .suggests((context, builder) -> {
                        JCases.caseMap.keySet().forEach(builder::suggest);
                        return builder.buildFuture();
                    })
                    .executes(CasesCommand::rollCase)))
            .then(Commands.literal("add")
                .requires(source -> source.hasPermission(4))
                .then(Commands.argument("player", EntityArgument.player())
                    .then(Commands.argument("case", StringArgumentType.word())
                        .suggests((context, builder) -> {
                            JCases.caseMap.keySet().forEach(builder::suggest);
                            return builder.buildFuture();
                        })
                        .executes(ctx -> addCases(ctx, 1))
                        .then(Commands.argument("amount", IntegerArgumentType.integer(1))
                            .executes(ctx -> addCases(ctx, IntegerArgumentType.getInteger(ctx, "amount")))))))
            .then(Commands.literal("remove")
                .requires(source -> source.hasPermission(4))
                .then(Commands.argument("player", EntityArgument.player())
                    .then(Commands.argument("case", StringArgumentType.word())
                        .suggests((context, builder) -> {
                            JCases.caseMap.keySet().forEach(builder::suggest);
                            return builder.buildFuture();
                        })
                        .executes(ctx -> removeCases(ctx, 1))
                        .then(Commands.argument("amount", IntegerArgumentType.integer(1))
                            .executes(ctx -> removeCases(ctx, IntegerArgumentType.getInteger(ctx, "amount")))))))
            .then(Commands.literal("check")
                .requires(source -> source.hasPermission(4))
                .then(Commands.argument("player", EntityArgument.player())
                    .then(Commands.argument("case", StringArgumentType.word())
                        .suggests((context, builder) -> {
                            JCases.caseMap.keySet().forEach(builder::suggest);
                            return builder.buildFuture();
                        })
                        .executes(CasesCommand::checkCases))))
            .then(Commands.literal("reload")
                .requires(source -> source.hasPermission(4))
                .executes(CasesCommand::reloadConfig)));
        
        // Add aliases
        dispatcher.register(Commands.literal("jca").redirect(dispatcher.getRoot().getChild("jcases")));
        dispatcher.register(Commands.literal("jc").redirect(dispatcher.getRoot().getChild("jcases")));
    }
    
    private static int listCases(CommandContext<CommandSourceStack> ctx) {
        if (!(ctx.getSource().getEntity() instanceof ServerPlayer player)) {
            ctx.getSource().sendFailure(Component.literal("Only players can use this command"));
            return 0;
        }
        
        Cases.NETWORK.send(new CasesMainPacket("Clear"), 
            net.minecraftforge.network.PacketDistributor.PLAYER.with(player));
            
        String out = JCases.caseMap.values().stream()
            .map(caseEntry -> caseEntry.format(JCases.getAvailableCases(player, caseEntry.getName())))
            .collect(Collectors.joining(","));
            
        Cases.NETWORK.send(new CasesListPacket(out),
            net.minecraftforge.network.PacketDistributor.PLAYER.with(player));
        Cases.NETWORK.send(new CasesMainPacket("Open"),
            net.minecraftforge.network.PacketDistributor.PLAYER.with(player));
        
        return 1;
    }
    
    private static int viewCase(CommandContext<CommandSourceStack> ctx) {
        if (!(ctx.getSource().getEntity() instanceof ServerPlayer player)) {
            ctx.getSource().sendFailure(Component.literal("Only players can use this command"));
            return 0;
        }
        
        String caseName = StringArgumentType.getString(ctx, "case");
        
        if (!JCases.caseMap.containsKey(caseName)) {
            Cases.NETWORK.send(new CasesMainPacket("CloseGui"),
                net.minecraftforge.network.PacketDistributor.PLAYER.with(player));
            player.sendSystemMessage(Component.literal("Неизвестный кейс").withStyle(ChatFormatting.RED));
            return 0;
        }
        
        Cases.NETWORK.send(new CasesViewPacket(JCases.caseMap.get(caseName).formatItems()), 
            net.minecraftforge.network.PacketDistributor.PLAYER.with(player));
        Cases.NETWORK.send(new CasesMainPacket("View," + caseName),
            net.minecraftforge.network.PacketDistributor.PLAYER.with(player));
        
        return 1;
    }
    
    private static int rollCase(CommandContext<CommandSourceStack> ctx) {
        if (!(ctx.getSource().getEntity() instanceof ServerPlayer player)) {
            ctx.getSource().sendFailure(Component.literal("Only players can use this command"));
            return 0;
        }
        
        String caseName = StringArgumentType.getString(ctx, "case");
        
        if (!JCases.caseMap.containsKey(caseName)) {
            Cases.NETWORK.send(new CasesMainPacket("CloseGui"),
                net.minecraftforge.network.PacketDistributor.PLAYER.with(player));
            player.sendSystemMessage(Component.literal("Неизвестный кейс").withStyle(ChatFormatting.RED));
            return 0;
        }
        
        int available = JCases.getAvailableCases(player, caseName);
        if (available <= 0) {
            Cases.NETWORK.send(new CasesMainPacket("CloseGui"),
                net.minecraftforge.network.PacketDistributor.PLAYER.with(player));
            player.sendSystemMessage(Component.literal("У вас нет доступных для открытия кейсов")
                .withStyle(ChatFormatting.RED));
            return 0;
        }
        
        JCases.decrementCases(player.getName().getString(), caseName, 1);
        JCases.savePlayers();
        JCaseItem winItem = JCases.caseMap.get(caseName).getRandomItem();
        
        new Thread(() -> {
            if (!player.getInventory().add(winItem.getItemStack())) {
                ItemEntity item = new ItemEntity(player.level(), 
                    player.getX(), player.getY(), player.getZ(), 
                    winItem.getItemStack());
                player.level().addFreshEntity(item);
            }
            
            ChatFormatting color = getColorForRarity(winItem.getRarity());
            player.sendSystemMessage(Component.literal(String.format(
                "Вы получили дроп %s✦ %s ✦%s из кейса",
                color, winItem.getName(), color)));
            
            if (winItem.getRarity() > 2) {
                broadcastLuckyDrop(player, winItem, color);
            }
        }).start();
        
        Cases.NETWORK.send(new CasesMainPacket("SetWon," + winItem.winFormat()), 
            net.minecraftforge.network.PacketDistributor.PLAYER.with(player));
        Cases.NETWORK.send(new CasesMainPacket("RollCase"),
            net.minecraftforge.network.PacketDistributor.PLAYER.with(player));
        
        return 1;
    }
    
    private static int addCases(CommandContext<CommandSourceStack> ctx, int amount) {
        try {
            ServerPlayer targetPlayer = EntityArgument.getPlayer(ctx, "player");
            String caseName = StringArgumentType.getString(ctx, "case");
            
            if (!JCases.caseMap.containsKey(caseName)) {
                ctx.getSource().sendFailure(Component.literal("Неизвестный кейс"));
                return 0;
            }
            
            JCases.incrementCases(targetPlayer.getName().getString(), caseName, amount);
            JCases.savePlayers();
            ctx.getSource().sendSuccess(() -> Component.literal("Успешно выполнено")
                .withStyle(ChatFormatting.GREEN), true);
            
            return 1;
        } catch (Exception e) {
            ctx.getSource().sendFailure(Component.literal("Ошибка: " + e.getMessage()));
            return 0;
        }
    }
    
    private static int removeCases(CommandContext<CommandSourceStack> ctx, int amount) {
        try {
            ServerPlayer targetPlayer = EntityArgument.getPlayer(ctx, "player");
            String caseName = StringArgumentType.getString(ctx, "case");
            
            if (!JCases.caseMap.containsKey(caseName)) {
                ctx.getSource().sendFailure(Component.literal("Неизвестный кейс"));
                return 0;
            }
            
            JCases.decrementCases(targetPlayer.getName().getString(), caseName, amount);
            JCases.savePlayers();
            ctx.getSource().sendSuccess(() -> Component.literal("Успешно выполнено")
                .withStyle(ChatFormatting.GREEN), true);
            
            return 1;
        } catch (Exception e) {
            ctx.getSource().sendFailure(Component.literal("Ошибка: " + e.getMessage()));
            return 0;
        }
    }
    
    private static int checkCases(CommandContext<CommandSourceStack> ctx) {
        try {
            ServerPlayer targetPlayer = EntityArgument.getPlayer(ctx, "player");
            String caseName = StringArgumentType.getString(ctx, "case");
            
            if (!JCases.caseMap.containsKey(caseName)) {
                ctx.getSource().sendFailure(Component.literal("Неизвестный кейс"));
                return 0;
            }
            
            String playerName = targetPlayer.getName().getString();
            if (!JCases.playersCases.containsKey(playerName) || 
                !JCases.playersCases.get(playerName).containsKey(caseName)) {
                ctx.getSource().sendFailure(Component.literal("У игрока нет доступных кейсов"));
                return 0;
            }
            
            int count = JCases.playersCases.get(playerName).get(caseName);
            ctx.getSource().sendSuccess(() -> Component.literal("Количество доступных кейсов: " + count)
                .withStyle(ChatFormatting.GREEN), false);
            
            return 1;
        } catch (Exception e) {
            ctx.getSource().sendFailure(Component.literal("Ошибка: " + e.getMessage()));
            return 0;
        }
    }
    
    private static int reloadConfig(CommandContext<CommandSourceStack> ctx) {
        JCases.initCases();
        JCases.initPlayers();
        ctx.getSource().sendSuccess(() -> Component.literal("Успешно выполнено")
            .withStyle(ChatFormatting.GREEN), true);
        return 1;
    }
    
    private static ChatFormatting getColorForRarity(int rarity) {
        return switch (rarity) {
            case 2 -> ChatFormatting.DARK_PURPLE;
            case 3 -> ChatFormatting.LIGHT_PURPLE;
            case 4 -> ChatFormatting.RED;
            case 5 -> ChatFormatting.GOLD;
            default -> ChatFormatting.BLUE;
        };
    }
    
    private static void broadcastLuckyDrop(ServerPlayer player, JCaseItem item, ChatFormatting color) {
        Component message = Component.literal(String.format(
            "Игрок %s получил из кейса дроп %s✦ %s ✦",
            player.getName().getString(), color, item.getName()))
            .withStyle(ChatFormatting.AQUA);
            
        player.getServer().getPlayerList().getPlayers().forEach(p -> {
            if (!p.equals(player)) {
                p.sendSystemMessage(message);
            }
        });
    }
}
