package org.merl;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class Watcher {
    public static boolean isEffectActive = false;

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            boolean hasEffect = client.player.hasEffect(MerlEffect.MERL);

            if (hasEffect != isEffectActive) {
                isEffectActive = hasEffect;

                client.getLanguageManager().onResourceManagerReload(client.getResourceManager());

                if (client.gui.screen() != null) {
                    client.gui.screen().init(client.getWindow().getGuiScaledWidth(), client.getWindow().getGuiScaledHeight());
                }
            }
        });
    }
}