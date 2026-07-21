package gungun974.stargate;

import net.fabricmc.api.ClientModInitializer;
import turniplabs.halplibe.event.defs.ClientEvents;
import turniplabs.halplibe.util.dependency.Key;

import static gungun974.stargate.StargateMod.MOD_ID;

public class StargateClientMod implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		StargateMod.LOGGER.info("Binding to client events...");

		ClientEvents.BLOCK_MODEL_RELOAD.listen(Key.of(MOD_ID), (t) -> new StargateModels().initBlockModels(t));
		ClientEvents.ITEM_MODEL_RELOAD.listen(Key.of(MOD_ID), (t) -> new StargateModels().initItemModels(t));
		ClientEvents.TILE_ENTITY_RENDERER_RELOAD.listen(Key.of(MOD_ID), (t) -> new StargateModels().initTileEntityModels(t));
		ClientEvents.ENTITY_RENDERER_RELOAD.listen(Key.of(MOD_ID), (t) -> new StargateModels().initEntityModels(t));
	}
}
