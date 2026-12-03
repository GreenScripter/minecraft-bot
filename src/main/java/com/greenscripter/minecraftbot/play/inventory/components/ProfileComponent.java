package com.greenscripter.minecraftbot.play.inventory.components;

import java.util.UUID;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class ProfileComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:profile");

	// Composite ProfileComponent -> {
	//   Either ? -> {
	//     Composite ? -> {
	//       Basic ? UUID
	//       Basic ? UTF8
	//       PrefixedArray ? [Composite ProfileComponentEntry -> {
	//         Basic ? UTF8
	//         Basic ? UTF8
	//         Optional ? [Basic ? UTF8]
	//       }]
	//     }
	//     Referenced ? (net/minecraft/world/item/component/ResolvableProfile$Partial.STREAM_CODEC) [
	//       Composite ? -> {
	//         Optional ? [Basic ? UTF8]
	//         Optional ? [Basic ? UUID]
	//         PrefixedArray ? [Composite ProfileComponentEntry -> {
	//           Basic ? UTF8
	//           Basic ? UTF8
	//           Optional ? [Basic ? UTF8]
	//         }]
	//       }
	//     ]
	//   }
	//   Referenced ? (net/minecraft/world/entity/player/PlayerSkin$Patch.STREAM_CODEC) [
	//     Composite ? -> {
	//       Optional ? [Referenced ? (net/minecraft/core/ClientAsset$ResourceTexture.STREAM_CODEC) [
	//         Basic ? UTF8
	//       ]]
	//       Optional ? [Referenced ? (net/minecraft/core/ClientAsset$ResourceTexture.STREAM_CODEC) [
	//         Basic ? UTF8
	//       ]]
	//       Optional ? [Referenced ? (net/minecraft/core/ClientAsset$ResourceTexture.STREAM_CODEC) [
	//         Basic ? UTF8
	//       ]]
	//       Optional ? [Referenced ? (net/minecraft/world/entity/player/PlayerModelType.STREAM_CODEC) [
	//         Basic ? BOOL
	//       ]]
	//     }
	//   ]
	// }

	public boolean unpackAAndNotB2;
	public UUID unpackUuidValue;
	public String unpackUtf8Value;
	public ProfileComponentEntry[] unpackProfileComponentEntry;

	public boolean unpackNamePresent;
	public String unpackNameUtf8Value;

	public boolean unpackIdPresent;
	public UUID unpackIdUuidValue;

	public ProfileComponentEntry[] unpackPropertiesProfileComponentEntry;

	public boolean skinPatchBodyPresent;
	public String skinPatchBodyUtf8Value;

	public boolean skinPatchCapePresent;
	public String skinPatchCapeUtf8Value;

	public boolean skinPatchElytraPresent;
	public String skinPatchElytraUtf8Value;

	public boolean skinPatchModelPresent;
	public boolean skinPatchModelBoolValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(unpackAAndNotB2);
		if (unpackAAndNotB2) {
			out.writeUUID(unpackUuidValue);
			out.writeString(unpackUtf8Value);
			out.writeVarInt(unpackProfileComponentEntry.length);
			for (int i = 0; i < unpackProfileComponentEntry.length; i++) {
				unpackProfileComponentEntry[i].toBytes(out);
			}
		}
		if (!unpackAAndNotB2) {
			out.writeBoolean(unpackNamePresent);
			if (unpackNamePresent) {
				out.writeString(unpackNameUtf8Value);
			}
			out.writeBoolean(unpackIdPresent);
			if (unpackIdPresent) {
				out.writeUUID(unpackIdUuidValue);
			}
			out.writeVarInt(unpackPropertiesProfileComponentEntry.length);
			for (int i = 0; i < unpackPropertiesProfileComponentEntry.length; i++) {
				unpackPropertiesProfileComponentEntry[i].toBytes(out);
			}
		}
		out.writeBoolean(skinPatchBodyPresent);
		if (skinPatchBodyPresent) {
			out.writeString(skinPatchBodyUtf8Value);
		}
		out.writeBoolean(skinPatchCapePresent);
		if (skinPatchCapePresent) {
			out.writeString(skinPatchCapeUtf8Value);
		}
		out.writeBoolean(skinPatchElytraPresent);
		if (skinPatchElytraPresent) {
			out.writeString(skinPatchElytraUtf8Value);
		}
		out.writeBoolean(skinPatchModelPresent);
		if (skinPatchModelPresent) {
			out.writeBoolean(skinPatchModelBoolValue);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		unpackAAndNotB2 = in.readBoolean();
		if (unpackAAndNotB2) {
			unpackUuidValue = in.readUUID();
			unpackUtf8Value = in.readString();
			unpackProfileComponentEntry = new ProfileComponentEntry[in.readVarInt()];
			for (int i = 0; i < unpackProfileComponentEntry.length; i++) {
				unpackProfileComponentEntry[i] = new ProfileComponentEntry();
				unpackProfileComponentEntry[i].fromBytes(in);
			}
		}
		if (!unpackAAndNotB2) {
			unpackNamePresent = in.readBoolean();
			if (unpackNamePresent) {
				unpackNameUtf8Value = in.readString();
			}
			unpackIdPresent = in.readBoolean();
			if (unpackIdPresent) {
				unpackIdUuidValue = in.readUUID();
			}
			unpackPropertiesProfileComponentEntry = new ProfileComponentEntry[in.readVarInt()];
			for (int i = 0; i < unpackPropertiesProfileComponentEntry.length; i++) {
				unpackPropertiesProfileComponentEntry[i] = new ProfileComponentEntry();
				unpackPropertiesProfileComponentEntry[i].fromBytes(in);
			}
		}
		skinPatchBodyPresent = in.readBoolean();
		if (skinPatchBodyPresent) {
			skinPatchBodyUtf8Value = in.readString();
		}
		skinPatchCapePresent = in.readBoolean();
		if (skinPatchCapePresent) {
			skinPatchCapeUtf8Value = in.readString();
		}
		skinPatchElytraPresent = in.readBoolean();
		if (skinPatchElytraPresent) {
			skinPatchElytraUtf8Value = in.readString();
		}
		skinPatchModelPresent = in.readBoolean();
		if (skinPatchModelPresent) {
			skinPatchModelBoolValue = in.readBoolean();
		}
	}

}
