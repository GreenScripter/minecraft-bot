package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class DeathProtectionComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:death_protection");

	// Composite DeathProtectionComponent -> {
	//   PrefixedArray ? [Referenced ? (net/minecraft/world/item/consume_effects/ConsumeEffect.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]]
	// }

	public int[] deathEffectsVarintValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(deathEffectsVarintValue.length);
		for (int i = 0; i < deathEffectsVarintValue.length; i++) {
			out.writeVarInt(deathEffectsVarintValue[i]);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		deathEffectsVarintValue = new int[in.readVarInt()];
		for (int i = 0; i < deathEffectsVarintValue.length; i++) {
			deathEffectsVarintValue[i] = in.readVarInt();
		}
	}

}
