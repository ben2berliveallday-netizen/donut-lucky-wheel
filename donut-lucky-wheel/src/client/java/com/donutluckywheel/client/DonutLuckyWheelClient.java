package com.donutluckywheel.client;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public final class DonutLuckyWheelClient implements ClientModInitializer {
    private static boolean openWheelNextTick;

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("spin").executes(context -> {
                // Chat closes immediately after a client command runs. Defer opening
                // the screen until the next client tick so ChatScreen cannot replace it.
                openWheelNextTick = true;
                return Command.SINGLE_SUCCESS;
            }));

            dispatcher.register(ClientCommandManager.literal("luckywheel").executes(context -> {
                openWheelNextTick = true;
                return Command.SINGLE_SUCCESS;
            }));
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openWheelNextTick) {
                openWheelNextTick = false;
                if (client.player != null) {
                    client.setScreen(new LuckyWheelScreen());
                }
            }
        });
    }
}
