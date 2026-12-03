package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class PiercingWeaponComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:piercing_weapon");

	// Composite PiercingWeaponComponent -> {
	//   Basic ? BOOL
	//   Basic ? BOOL
	//   Optional ? [Referenced ? (net/minecraft/sounds/SoundEvent.STREAM_CODEC) [
	//     OptionallyDirect ? [Referenced ? (net/minecraft/sounds/SoundEvent.DIRECT_STREAM_CODEC) [
	//       Composite ? -> {
	//         Basic ? UTF8
	//         Optional ? [Basic ? FLOAT]
	//       }
	//     ]]
	//   ]]
	//   Optional ? [Referenced ? (net/minecraft/sounds/SoundEvent.STREAM_CODEC) [
	//     OptionallyDirect ? [Referenced ? (net/minecraft/sounds/SoundEvent.DIRECT_STREAM_CODEC) [
	//       Composite ? -> {
	//         Basic ? UTF8
	//         Optional ? [Basic ? FLOAT]
	//       }
	//     ]]
	//   ]]
	// }

	public boolean dealsKnockback;
	public boolean dismounts;
	public boolean soundPresent;
	public int soundSoundEvent;
	public String soundLocation;
	public boolean soundFixedRangePresent;
	public float soundFixedRangeFloatValue;

	public boolean hitSoundPresent;
	public int hitSoundSoundEvent;
	public String hitSoundLocation;
	public boolean hitSoundFixedRangePresent;
	public float hitSoundFixedRangeFloatValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(dealsKnockback);
		out.writeBoolean(dismounts);
		out.writeBoolean(soundPresent);
		if (soundPresent) {
			out.writeVarInt(soundSoundEvent + 1);
			if (soundSoundEvent == -1) {
				out.writeString(soundLocation);
				out.writeBoolean(soundFixedRangePresent);
				if (soundFixedRangePresent) {
					out.writeFloat(soundFixedRangeFloatValue);
				}
			}
		}
		out.writeBoolean(hitSoundPresent);
		if (hitSoundPresent) {
			out.writeVarInt(hitSoundSoundEvent + 1);
			if (hitSoundSoundEvent == -1) {
				out.writeString(hitSoundLocation);
				out.writeBoolean(hitSoundFixedRangePresent);
				if (hitSoundFixedRangePresent) {
					out.writeFloat(hitSoundFixedRangeFloatValue);
				}
			}
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		dealsKnockback = in.readBoolean();
		dismounts = in.readBoolean();
		soundPresent = in.readBoolean();
		if (soundPresent) {
			soundSoundEvent = in.readVarInt() - 1;
			if (soundSoundEvent == -1) {
				soundLocation = in.readString();
				soundFixedRangePresent = in.readBoolean();
				if (soundFixedRangePresent) {
					soundFixedRangeFloatValue = in.readFloat();
				}
			}
		}
		hitSoundPresent = in.readBoolean();
		if (hitSoundPresent) {
			hitSoundSoundEvent = in.readVarInt() - 1;
			if (hitSoundSoundEvent == -1) {
				hitSoundLocation = in.readString();
				hitSoundFixedRangePresent = in.readBoolean();
				if (hitSoundFixedRangePresent) {
					hitSoundFixedRangeFloatValue = in.readFloat();
				}
			}
		}
	}

}
