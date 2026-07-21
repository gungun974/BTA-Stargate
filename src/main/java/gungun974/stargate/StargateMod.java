package gungun974.stargate;

import gungun974.stargate.cc.CCPlugin;
import gungun974.stargate.network.server.PlayerEnterStargateMessage;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import turniplabs.halplibe.HalpLibe;
import turniplabs.halplibe.event.defs.CommonEvents;
import turniplabs.halplibe.helper.EnvironmentHelper;
import turniplabs.halplibe.helper.network.NetworkHandler;
import turniplabs.halplibe.util.dependency.Key;


public class StargateMod implements ModInitializer {
	public static final String MOD_ID = HalpLibe.registerMod("stargate");
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static int startBlockID = 2800;
	public static int startItemID = 19700;


	@Override
	public void onInitialize() {
		LOGGER.info("Stargate initialized.");

		LOGGER.info("Binding to events...");
		CommonEvents.BEFORE_GAME_START.listen(Key.of(MOD_ID), this::beforeGameStart);
		CommonEvents.AFTER_GAME_START.listen(Key.of(MOD_ID), this::afterGameStart);
		CommonEvents.RECIPES_NAMESPACE_INIT.listen(Key.of(MOD_ID), () -> new StargateRecipe().initNamespaces());
		CommonEvents.RECIPES_READY.listen(Key.of(MOD_ID), () -> new StargateRecipe().onRecipesReady());

		StargateBlocks.RegisterBlocks();
		StargateItems.RegisterItems();

		NetworkHandler.registerNetworkMessage(PlayerEnterStargateMessage::new);

		try {
			Class.forName("dan200.computercraft.api.ComputerCraftAPI");
			registerCCPlugin();
		} catch (ClassNotFoundException ignored) {
		}
	}

	public void beforeGameStart() {
		if (!EnvironmentHelper.isServerEnvironment()) {
			beforeGameStartClient();
		}
	}

	public void beforeGameStartClient() {
	}

	public void afterGameStart() {

	}

	private void registerCCPlugin() {
		CCPlugin.register();
	}

}
