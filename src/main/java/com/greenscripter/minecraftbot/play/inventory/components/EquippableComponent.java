package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;
import com.greenscripter.minecraftbot.utils.play.OptionallyDirectRegistry;

public class EquippableComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:equippable");

	// Composite EquippableComponent -> {
	//   Referenced ? (net/minecraft/world/entity/EquipmentSlot.STREAM_CODEC) [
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
	//   Optional ? [Basic ? UTF8]
	//   Optional ? [Basic ? UTF8]
	//   Optional ? [Basic ? HOLDERSET]
	//   Basic ? BOOL
	//   Basic ? BOOL
	//   Basic ? BOOL
	//   Basic ? BOOL
	//   Basic ? BOOL
	//   Referenced ? (net/minecraft/sounds/SoundEvent.STREAM_CODEC) [
	//     OptionallyDirect ? [Referenced ? (net/minecraft/sounds/SoundEvent.DIRECT_STREAM_CODEC) [
	//       Composite ? -> {
	//         Basic ? UTF8
	//         Optional ? [Basic ? FLOAT]
	//       }
	//     ]]
	//   ]
	// }

	public int slot;
	public int equipSoundSoundEvent;
	public String equipSoundLocation;
	public boolean equipSoundFixedRangePresent;
	public float equipSoundFixedRangeFloatValue;

	public boolean assetIdPresent;
	public String assetIdUtf8Value;

	public boolean cameraOverlayPresent;
	public String cameraOverlayUtf8Value;

	public boolean allowedEntitiesRegistriesPresent;
	public OptionallyDirectRegistry allowedEntitiesHoldersetValue;

	public boolean dispensable;
	public boolean swappable;
	public boolean damageOnHurt;
	public boolean equipOnInteract;
	public boolean canBeSheared;
	public int shearingSoundSoundEvent;
	public String shearingSoundLocation;
	public boolean shearingSoundFixedRangePresent;
	public float shearingSoundFixedRangeFloatValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(slot);
		out.writeVarInt(equipSoundSoundEvent + 1);
		if (equipSoundSoundEvent == -1) {
			out.writeString(equipSoundLocation);
			out.writeBoolean(equipSoundFixedRangePresent);
			if (equipSoundFixedRangePresent) {
				out.writeFloat(equipSoundFixedRangeFloatValue);
			}
		}
		out.writeBoolean(assetIdPresent);
		if (assetIdPresent) {
			out.writeString(assetIdUtf8Value);
		}
		out.writeBoolean(cameraOverlayPresent);
		if (cameraOverlayPresent) {
			out.writeString(cameraOverlayUtf8Value);
		}
		out.writeBoolean(allowedEntitiesRegistriesPresent);
		if (allowedEntitiesRegistriesPresent) {
			out.writeOptionallyDirectRegistry(allowedEntitiesHoldersetValue);
		}
		out.writeBoolean(dispensable);
		out.writeBoolean(swappable);
		out.writeBoolean(damageOnHurt);
		out.writeBoolean(equipOnInteract);
		out.writeBoolean(canBeSheared);
		out.writeVarInt(shearingSoundSoundEvent + 1);
		if (shearingSoundSoundEvent == -1) {
			out.writeString(shearingSoundLocation);
			out.writeBoolean(shearingSoundFixedRangePresent);
			if (shearingSoundFixedRangePresent) {
				out.writeFloat(shearingSoundFixedRangeFloatValue);
			}
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		slot = in.readVarInt();
		equipSoundSoundEvent = in.readVarInt() - 1;
		if (equipSoundSoundEvent == -1) {
			equipSoundLocation = in.readString();
			equipSoundFixedRangePresent = in.readBoolean();
			if (equipSoundFixedRangePresent) {
				equipSoundFixedRangeFloatValue = in.readFloat();
			}
		}
		assetIdPresent = in.readBoolean();
		if (assetIdPresent) {
			assetIdUtf8Value = in.readString();
		}
		cameraOverlayPresent = in.readBoolean();
		if (cameraOverlayPresent) {
			cameraOverlayUtf8Value = in.readString();
		}
		allowedEntitiesRegistriesPresent = in.readBoolean();
		if (allowedEntitiesRegistriesPresent) {
			allowedEntitiesHoldersetValue = in.readOptionallyDirectRegistry();
		}
		dispensable = in.readBoolean();
		swappable = in.readBoolean();
		damageOnHurt = in.readBoolean();
		equipOnInteract = in.readBoolean();
		canBeSheared = in.readBoolean();
		shearingSoundSoundEvent = in.readVarInt() - 1;
		if (shearingSoundSoundEvent == -1) {
			shearingSoundLocation = in.readString();
			shearingSoundFixedRangePresent = in.readBoolean();
			if (shearingSoundFixedRangePresent) {
				shearingSoundFixedRangeFloatValue = in.readFloat();
			}
		}
	}

}
