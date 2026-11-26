package com.donutluckywheel.client;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class DonutLuckyWheelClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("spin").executes(context -> {
                Minecraft.getInstance().setScreen(new LuckyWheelScreen());
                return Command.SINGLE_SUCCESS;
            }));

            dispatcher.register(ClientCommandManager.literal("luckywheel").executes(context -> {
                Minecraft.getInstance().setScreen(new LuckyWheelScreen());
                return Command.SINGLE_SUCCESS;
            }));
        });
    }
}
