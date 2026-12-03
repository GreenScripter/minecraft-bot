package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class BannerPatternsComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:banner_patterns");

	// PrefixedArray BannerPatternsComponent [Referenced ? (net/minecraft/world/level/block/entity/BannerPatternLayers$Layer.STREAM_CODEC) [
	//   Composite BannerPatternLayersLayerSub -> {
	//     Referenced ? (net/minecraft/world/level/block/entity/BannerPattern.STREAM_CODEC) [
	//       OptionallyDirect ? [Referenced ? (net/minecraft/world/level/block/entity/BannerPattern.DIRECT_STREAM_CODEC) [
	//         Composite ? -> {
	//           Basic ? UTF8
	//           Basic ? UTF8
	//         }
	//       ]]
	//     ]
	//     Referenced ? (net/minecraft/world/item/DyeColor.STREAM_CODEC) [
	//       Basic ? VARINT
	//     ]
	//   }
	// ]]

	public BannerPatternLayersLayerSub[] bannerPatternLayersLayerSub;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(bannerPatternLayersLayerSub.length);
		for (int i = 0; i < bannerPatternLayersLayerSub.length; i++) {
			bannerPatternLayersLayerSub[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		bannerPatternLayersLayerSub = new BannerPatternLayersLayerSub[in.readVarInt()];
		for (int i = 0; i < bannerPatternLayersLayerSub.length; i++) {
			bannerPatternLayersLayerSub[i] = new BannerPatternLayersLayerSub();
			bannerPatternLayersLayerSub[i].fromBytes(in);
		}
	}

}
