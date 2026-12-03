package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class ConsumableComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:consumable");

	// Composite ConsumableComponent -> {
	//   Basic ? FLOAT
	//   Referenced ? (net/minecraft/world/item/ItemUseAnimation.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]
	//   Referenced ? (net/minecraft/sounds/SoundEvent.STREAM_CODEC) [
	//     OptionallyDirect ? [Referenced ? (net/minecraft/sounds/SoundEvent.DIRECT_STREAM_CODEC) [
	//       Composite ? -> {
	//         Basic ? UTF8
	//         Optional ? [Basic ? FLOAT]
	//       }
	//     ]]
	//   ]
	//   Basic ? BOOL
	//   PrefixedArray ? [Referenced ? (net/minecraft/world/item/consume_effects/ConsumeEffect.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]]
	// }

	public float consumeSeconds;
	public int animation;
	public int soundSoundEvent;
	public String soundLocation;
	public boolean soundFixedRangePresent;
	public float soundFixedRangeFloatValue;

	public boolean hasConsumeParticles;
	public int[] onConsumeEffectsVarintValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeFloat(consumeSeconds);
		out.writeVarInt(animation);
		out.writeVarInt(soundSoundEvent + 1);
		if (soundSoundEvent == -1) {
			out.writeString(soundLocation);
			out.writeBoolean(soundFixedRangePresent);
			if (soundFixedRangePresent) {
				out.writeFloat(soundFixedRangeFloatValue);
			}
		}
		out.writeBoolean(hasConsumeParticles);
		out.writeVarInt(onConsumeEffectsVarintValue.length);
		for (int i = 0; i < onConsumeEffectsVarintValue.length; i++) {
			out.writeVarInt(onConsumeEffectsVarintValue[i]);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		consumeSeconds = in.readFloat();
		animation = in.readVarInt();
		soundSoundEvent = in.readVarInt() - 1;
		if (soundSoundEvent == -1) {
			soundLocation = in.readString();
			soundFixedRangePresent = in.readBoolean();
			if (soundFixedRangePresent) {
				soundFixedRangeFloatValue = in.readFloat();
			}
		}
		hasConsumeParticles = in.readBoolean();
		onConsumeEffectsVarintValue = new int[in.readVarInt()];
		for (int i = 0; i < onConsumeEffectsVarintValue.length; i++) {
			onConsumeEffectsVarintValue[i] = in.readVarInt();
		}
	}

}
