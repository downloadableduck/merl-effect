package org.merl;

import net.fabricmc.api.ClientModInitializer;

public class MerlEffectClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Watcher.register();
    }
}