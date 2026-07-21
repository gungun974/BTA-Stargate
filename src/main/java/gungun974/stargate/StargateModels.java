package gungun974.stargate;

import gungun974.stargate.dhd.renders.ItemModelDHD;
import gungun974.stargate.dhd.renders.TileEntityRendererDHDMilkyWay;
import gungun974.stargate.dhd.renders.TileEntityRendererDHDPegasus;
import gungun974.stargate.dhd.tiles.TileEntityDHDMilkyWay;
import gungun974.stargate.dhd.tiles.TileEntityDHDPegasus;
import gungun974.stargate.gate.renders.*;
import gungun974.stargate.gate.tiles.TileEntityStargateMilkyWay;
import gungun974.stargate.gate.tiles.TileEntityStargatePegasus;
import gungun974.stargate.gate.tiles.TileEntityStargateUniverse;
import net.minecraft.client.render.EntityRendererDispatcher;
import net.minecraft.client.render.TileEntityRenderDispatcher;
import net.minecraft.client.render.block.model.BlockModelDispatcher;
import net.minecraft.client.render.block.model.BlockModelEmpty;
import net.minecraft.client.render.item.model.ItemModelDispatcher;
import net.minecraft.client.render.item.model.ItemModelStandard;
import net.minecraft.client.render.texture.stitcher.IconCoordinate;
import net.minecraft.client.render.texture.stitcher.TextureRegistry;
import net.minecraft.core.util.collection.NamespaceID;

import static gungun974.stargate.StargateMod.MOD_ID;

public class StargateModels {
	public void initBlockModels(BlockModelDispatcher dispatcher) {
		final IconCoordinate a = TextureRegistry.getTexture("stargate:block/gate/milkyway_ring");

		try {
			TextureRegistry.initializeAllFiles("stargate", a.parentAtlas, true);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

		dispatcher.addDispatch(StargateBlocks.STARGATE_MILKYWAY, new BlockModelStargate<>(StargateBlocks.STARGATE_MILKYWAY, "stargate:block/gate/milkyway_ring"));

		dispatcher.addDispatch(StargateBlocks.STARGATE_BUILD_PART_MILKYWAY, new BlockModelStargateBuildPart<>(StargateBlocks.STARGATE_BUILD_PART_MILKYWAY, "stargate:block/gate/milkyway")
		);

		dispatcher.addDispatch(StargateBlocks.STARGATE_PEGASUS, new BlockModelStargate<>(StargateBlocks.STARGATE_PEGASUS, "stargate:block/gate/pegasus_ring"));

		dispatcher.addDispatch(StargateBlocks.STARGATE_BUILD_PART_PEGASUS, new BlockModelStargateBuildPart<>(StargateBlocks.STARGATE_BUILD_PART_PEGASUS, "stargate:block/gate/pegasus")
		);

		dispatcher.addDispatch(StargateBlocks.STARGATE_UNIVERSE, new BlockModelStargate<>(StargateBlocks.STARGATE_UNIVERSE, "stargate:block/gate/universe_ring"));

		dispatcher.addDispatch(StargateBlocks.STARGATE_BUILD_PART_UNIVERSE, new BlockModelStargateBuildPart<>(StargateBlocks.STARGATE_BUILD_PART_UNIVERSE, "stargate:block/gate/universe")
		);

		dispatcher.addDispatch(StargateBlocks.DHD_MILKYWAY, new BlockModelEmpty<>(StargateBlocks.DHD_MILKYWAY));

		StargateMod.LOGGER.info("Block Models initialized.");
	}

	public void initItemModels(ItemModelDispatcher dispatcher) {
		ItemModelStandard stargateWand =
			new ItemModelStandard(StargateItems.STARGATE_WAND, false);
		stargateWand.icon = TextureRegistry.getTexture(
			new NamespaceID("minecraft", "item/stick")
		);
		dispatcher.addDispatch(StargateItems.STARGATE_WAND, stargateWand);

		ItemModelStandard addressCard =
			new ItemModelAddressCard(StargateItems.ADDRESS_CARD, false);
		addressCard.icon = TextureRegistry.getTexture(
			new NamespaceID(MOD_ID, "item/address_card")
		);
		dispatcher.addDispatch(StargateItems.ADDRESS_CARD, addressCard);

		ItemModelStandard naquadah =
			new ItemModelStandard(StargateItems.NAQUADAH, false);
		naquadah.icon = TextureRegistry.getTexture(
			new NamespaceID(MOD_ID, "item/naquadah")
		);
		dispatcher.addDispatch(StargateItems.NAQUADAH, naquadah);

		ItemModelStandard naquadahDust =
			new ItemModelStandard(StargateItems.NAQUADAH_DUST, false);
		naquadahDust.icon = TextureRegistry.getTexture(
			new NamespaceID(MOD_ID, "item/naquadah_dust")
		);
		dispatcher.addDispatch(StargateItems.NAQUADAH_DUST, naquadahDust);

		ItemModelStandard naquadahCrudeAlloy =
			new ItemModelStandard(StargateItems.NAQUADAH_CRUDE_ALLOY, false);
		naquadahCrudeAlloy.icon = TextureRegistry.getTexture(
			new NamespaceID(MOD_ID, "item/naquadah_crude_alloy")
		);
		dispatcher.addDispatch(
			StargateItems.NAQUADAH_CRUDE_ALLOY,
			naquadahCrudeAlloy
		);

		ItemModelStandard naquadahAlloy =
			new ItemModelStandard(StargateItems.NAQUADAH_ALLOY, false);
		naquadahAlloy.icon = TextureRegistry.getTexture(
			new NamespaceID(MOD_ID, "item/naquadah_alloy")
		);
		dispatcher.addDispatch(StargateItems.NAQUADAH_ALLOY, naquadahAlloy);

		ItemModelStandard controlCrystal =
			new ItemModelStandard(StargateItems.CONTROL_CRYSTAL, false);
		controlCrystal.icon = TextureRegistry.getTexture(
			new NamespaceID(MOD_ID, "item/control_crystal")
		);
		dispatcher.addDispatch(StargateItems.CONTROL_CRYSTAL, controlCrystal);

		ItemModelStandard milkyWayDhd =
			new ItemModelDHD(StargateBlocks.DHD_MILKYWAY.asItem(), false);
		milkyWayDhd.icon = TextureRegistry.getTexture(
			new NamespaceID(MOD_ID, "item/milkyway_dhd")
		);
		dispatcher.addDispatch(
			StargateBlocks.DHD_MILKYWAY.asItem(),
			milkyWayDhd
		);

		ItemModelStandard pegasusDhd =
			new ItemModelDHD(StargateBlocks.DHD_PEGASUS.asItem(), false);
		pegasusDhd.icon = TextureRegistry.getTexture(
			new NamespaceID(MOD_ID, "item/pegasus_dhd")
		);
		dispatcher.addDispatch(
			StargateBlocks.DHD_PEGASUS.asItem(),
			pegasusDhd
		);
	}

	public void initEntityModels(EntityRendererDispatcher entityRendererDispatcher) {

	}

	public void initTileEntityModels(TileEntityRenderDispatcher dispatcher) {
		dispatcher.assignRenderer(TileEntityStargateMilkyWay.class, new TileEntityRenderStargateMilkyWay());
		dispatcher.assignRenderer(TileEntityStargatePegasus.class, new TileEntityRenderStargatePegasus());
		dispatcher.assignRenderer(TileEntityStargateUniverse.class, new TileEntityRenderStargateUniverse());

		dispatcher.assignRenderer(TileEntityDHDMilkyWay.class, new TileEntityRendererDHDMilkyWay());
		dispatcher.assignRenderer(TileEntityDHDPegasus.class, new TileEntityRendererDHDPegasus());

		StargateMod.LOGGER.info("Tile Entity Models initialized.");
	}
}

