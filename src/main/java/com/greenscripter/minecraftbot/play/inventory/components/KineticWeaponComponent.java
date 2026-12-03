package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class KineticWeaponComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:kinetic_weapon");

	// Composite KineticWeaponComponent -> {
	//   Basic ? VARINT
	//   Basic ? VARINT
	//   Optional ? [Referenced ? (net/minecraft/world/item/component/KineticWeapon$Condition.STREAM_CODEC) [
	//     Composite ? -> {
	//       Basic ? VARINT
	//       Basic ? FLOAT
	//       Basic ? FLOAT
	//     }
	//   ]]
	//   Optional ? [Referenced ? (net/minecraft/world/item/component/KineticWeapon$Condition.STREAM_CODEC) [
	//     Composite ? -> {
	//       Basic ? VARINT
	//       Basic ? FLOAT
	//       Basic ? FLOAT
	//     }
	//   ]]
	//   Optional ? [Referenced ? (net/minecraft/world/item/component/KineticWeapon$Condition.STREAM_CODEC) [
	//     Composite ? -> {
	//       Basic ? VARINT
	//       Basic ? FLOAT
	//       Basic ? FLOAT
	//     }
	//   ]]
	//   Basic ? FLOAT
	//   Basic ? FLOAT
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

	public int contactCooldownTicks;
	public int delayTicks;
	public boolean dismountConditionsPresent;
	public int dismountConditionsMaxDurationTicks;
	public float dismountConditionsMinSpeed;
	public float dismountConditionsMinRelativeSpeed;

	public boolean knockbackConditionsPresent;
	public int knockbackConditionsMaxDurationTicks;
	public float knockbackConditionsMinSpeed;
	public float knockbackConditionsMinRelativeSpeed;

	public boolean damageConditionsPresent;
	public int damageConditionsMaxDurationTicks;
	public float damageConditionsMinSpeed;
	public float damageConditionsMinRelativeSpeed;

	public float forwardMovement;
	public float damageMultiplier;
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
		out.writeVarInt(contactCooldownTicks);
		out.writeVarInt(delayTicks);
		out.writeBoolean(dismountConditionsPresent);
		if (dismountConditionsPresent) {
			out.writeVarInt(dismountConditionsMaxDurationTicks);
			out.writeFloat(dismountConditionsMinSpeed);
			out.writeFloat(dismountConditionsMinRelativeSpeed);
		}
		out.writeBoolean(knockbackConditionsPresent);
		if (knockbackConditionsPresent) {
			out.writeVarInt(knockbackConditionsMaxDurationTicks);
			out.writeFloat(knockbackConditionsMinSpeed);
			out.writeFloat(knockbackConditionsMinRelativeSpeed);
		}
		out.writeBoolean(damageConditionsPresent);
		if (damageConditionsPresent) {
			out.writeVarInt(damageConditionsMaxDurationTicks);
			out.writeFloat(damageConditionsMinSpeed);
			out.writeFloat(damageConditionsMinRelativeSpeed);
		}
		out.writeFloat(forwardMovement);
		out.writeFloat(damageMultiplier);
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
		contactCooldownTicks = in.readVarInt();
		delayTicks = in.readVarInt();
		dismountConditionsPresent = in.readBoolean();
		if (dismountConditionsPresent) {
			dismountConditionsMaxDurationTicks = in.readVarInt();
			dismountConditionsMinSpeed = in.readFloat();
			dismountConditionsMinRelativeSpeed = in.readFloat();
		}
		knockbackConditionsPresent = in.readBoolean();
		if (knockbackConditionsPresent) {
			knockbackConditionsMaxDurationTicks = in.readVarInt();
			knockbackConditionsMinSpeed = in.readFloat();
			knockbackConditionsMinRelativeSpeed = in.readFloat();
		}
		damageConditionsPresent = in.readBoolean();
		if (damageConditionsPresent) {
			damageConditionsMaxDurationTicks = in.readVarInt();
			damageConditionsMinSpeed = in.readFloat();
			damageConditionsMinRelativeSpeed = in.readFloat();
		}
		forwardMovement = in.readFloat();
		damageMultiplier = in.readFloat();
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
