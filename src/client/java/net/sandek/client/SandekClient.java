package net.sandek.client;

import net.fabricmc.api.ClientModInitializer;
import net.sandek.client.model.armor.SandekArmorRenderers;
import net.sandek.client.model.SandekModelPredicates;
import net.sandek.client.network.SandekNetworkHandler;
import net.sandek.client.screen.SandekHandledScreens;

public class SandekClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
        SandekArmorRenderers.init();

		SandekModelPredicates.init();
		SandekHandledScreens.init();
		SandekNetworkHandler.init();
	}
}