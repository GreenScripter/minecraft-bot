package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class BreakSoundComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:break_sound");

	// OptionallyDirect BreakSoundComponent [Referenced ? (net/minecraft/sounds/SoundEvent.DIRECT_STREAM_CODEC) [
	//   Composite ? -> {
	//     Basic ? UTF8
	//     Optional ? [Basic ? FLOAT]
	//   }
	// ]]

	public int soundEvent;
	public String location;
	public boolean fixedRangePresent;
	public float fixedRangeFloatValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(soundEvent + 1);
		if (soundEvent == -1) {
			out.writeString(location);
			out.writeBoolean(fixedRangePresent);
			if (fixedRangePresent) {
				out.writeFloat(fixedRangeFloatValue);
			}
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		soundEvent = in.readVarInt() - 1;
		if (soundEvent == -1) {
			location = in.readString();
			fixedRangePresent = in.readBoolean();
			if (fixedRangePresent) {
				fixedRangeFloatValue = in.readFloat();
			}
		}
	}

}
