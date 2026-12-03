package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class InstrumentComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:instrument");

	// Referenced InstrumentComponent (net/minecraft/world/item/Instrument.STREAM_CODEC) [
	//   OptionallyDirect ? [Referenced ? (net/minecraft/world/item/Instrument.DIRECT_STREAM_CODEC) [
	//     Composite ? -> {
	//       Referenced ? (net/minecraft/sounds/SoundEvent.STREAM_CODEC) [
	//         OptionallyDirect ? [Referenced ? (net/minecraft/sounds/SoundEvent.DIRECT_STREAM_CODEC) [
	//           Composite ? -> {
	//             Basic ? UTF8
	//             Optional ? [Basic ? FLOAT]
	//           }
	//         ]]
	//       ]
	//       Basic ? FLOAT
	//       Basic ? FLOAT
	//       Basic ? VARINT
	//       Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//         Basic ? NBT
	//       ]
	//     }
	//   ]]
	// ]

	public int instrument;
	public int soundEventSoundEvent;
	public String soundEventLocation;
	public boolean soundEventFixedRangePresent;
	public float soundEventFixedRangeFloatValue;

	public float useDuration;
	public float range;
	public int durabilityDamage;
	public NBTComponent description;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(instrument + 1);
		if (instrument == -1) {
			out.writeVarInt(soundEventSoundEvent + 1);
			if (soundEventSoundEvent == -1) {
				out.writeString(soundEventLocation);
				out.writeBoolean(soundEventFixedRangePresent);
				if (soundEventFixedRangePresent) {
					out.writeFloat(soundEventFixedRangeFloatValue);
				}
			}
			out.writeFloat(useDuration);
			out.writeFloat(range);
			out.writeVarInt(durabilityDamage);
			out.writeNBT(description);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		instrument = in.readVarInt() - 1;
		if (instrument == -1) {
			soundEventSoundEvent = in.readVarInt() - 1;
			if (soundEventSoundEvent == -1) {
				soundEventLocation = in.readString();
				soundEventFixedRangePresent = in.readBoolean();
				if (soundEventFixedRangePresent) {
					soundEventFixedRangeFloatValue = in.readFloat();
				}
			}
			useDuration = in.readFloat();
			range = in.readFloat();
			durabilityDamage = in.readVarInt();
			description = in.readNBT();
		}
	}

}
