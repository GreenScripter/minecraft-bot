package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class BannerPatternLayersLayerSub {

	// Composite BannerPatternLayersLayerSub -> {
	//   Referenced ? (net/minecraft/world/level/block/entity/BannerPattern.STREAM_CODEC) [
	//     OptionallyDirect ? [Referenced ? (net/minecraft/world/level/block/entity/BannerPattern.DIRECT_STREAM_CODEC) [
	//       Composite ? -> {
	//         Basic ? UTF8
	//         Basic ? UTF8
	//       }
	//     ]]
	//   ]
	//   Referenced ? (net/minecraft/world/item/DyeColor.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]
	// }

	public int patternBannerPattern;
	public String patternAssetId;
	public String patternTranslationKey;

	public int color;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(patternBannerPattern + 1);
		if (patternBannerPattern == -1) {
			out.writeString(patternAssetId);
			out.writeString(patternTranslationKey);
		}
		out.writeVarInt(color);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		patternBannerPattern = in.readVarInt() - 1;
		if (patternBannerPattern == -1) {
			patternAssetId = in.readString();
			patternTranslationKey = in.readString();
		}
		color = in.readVarInt();
	}

}
