package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class JukeboxPlayableComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:jukebox_playable");

	// Composite JukeboxPlayableComponent -> {
	//   Referenced ? (net/minecraft/world/item/JukeboxSong.STREAM_CODEC) [
	//     OptionallyDirect ? [Referenced ? (net/minecraft/world/item/JukeboxSong.DIRECT_STREAM_CODEC) [
	//       Composite ? -> {
	//         Referenced ? (net/minecraft/sounds/SoundEvent.STREAM_CODEC) [
	//           OptionallyDirect ? [Referenced ? (net/minecraft/sounds/SoundEvent.DIRECT_STREAM_CODEC) [
	//             Composite ? -> {
	//               Basic ? UTF8
	//               Optional ? [Basic ? FLOAT]
	//             }
	//           ]]
	//         ]
	//         Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//           Basic ? NBT
	//         ]
	//         Basic ? FLOAT
	//         Basic ? VARINT
	//       }
	//     ]]
	//   ]
	// }

	public int songJukeboxSong;
	public int songSoundEventSoundEvent;
	public String songSoundEventLocation;
	public boolean songSoundEventFixedRangePresent;
	public float songSoundEventFixedRangeFloatValue;

	public NBTComponent songDescription;
	public float songLengthInSeconds;
	public int songComparatorOutput;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(songJukeboxSong + 1);
		if (songJukeboxSong == -1) {
			out.writeVarInt(songSoundEventSoundEvent + 1);
			if (songSoundEventSoundEvent == -1) {
				out.writeString(songSoundEventLocation);
				out.writeBoolean(songSoundEventFixedRangePresent);
				if (songSoundEventFixedRangePresent) {
					out.writeFloat(songSoundEventFixedRangeFloatValue);
				}
			}
			out.writeNBT(songDescription);
			out.writeFloat(songLengthInSeconds);
			out.writeVarInt(songComparatorOutput);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		songJukeboxSong = in.readVarInt() - 1;
		if (songJukeboxSong == -1) {
			songSoundEventSoundEvent = in.readVarInt() - 1;
			if (songSoundEventSoundEvent == -1) {
				songSoundEventLocation = in.readString();
				songSoundEventFixedRangePresent = in.readBoolean();
				if (songSoundEventFixedRangePresent) {
					songSoundEventFixedRangeFloatValue = in.readFloat();
				}
			}
			songDescription = in.readNBT();
			songLengthInSeconds = in.readFloat();
			songComparatorOutput = in.readVarInt();
		}
	}

}
