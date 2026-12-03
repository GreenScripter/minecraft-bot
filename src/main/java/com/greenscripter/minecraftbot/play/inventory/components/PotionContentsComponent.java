package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class PotionContentsComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:potion_contents");

	// Composite PotionContentsComponent -> {
	//   Optional ? [Referenced ? (net/minecraft/world/item/alchemy/Potion.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]]
	//   Optional ? [Basic ? INT]
	//   PrefixedArray ? [Referenced ? (net/minecraft/world/effect/MobEffectInstance.STREAM_CODEC) [
	//     Composite MobEffectInstanceSub -> {
	//       Referenced ? (net/minecraft/world/effect/MobEffect.STREAM_CODEC) [
	//         Basic ? VARINT
	//       ]
	//       Referenced ? (net/minecraft/world/effect/MobEffectInstance$Details.STREAM_CODEC) [
	//         Composite MobEffectInstanceDetailsSub -> {
	//           Basic ? VARINT
	//           Basic ? VARINT
	//           Basic ? BOOL
	//           Basic ? BOOL
	//           Basic ? BOOL
	//           Optional ? [Referenced ? (Recursive.n1) [
	//             RECURSIVE
	//           ]]
	//         }
	//       ]
	//     }
	//   ]]
	//   Optional ? [Basic ? UTF8]
	// }

	public boolean potionPresent;
	public int potionVarintValue;

	public boolean customColorPresent;
	public int customColorIntValue;

	public MobEffectInstanceSub[] customEffectsMobEffectInstanceSub;

	public boolean customNamePresent;
	public String customNameUtf8Value;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(potionPresent);
		if (potionPresent) {
			out.writeVarInt(potionVarintValue);
		}
		out.writeBoolean(customColorPresent);
		if (customColorPresent) {
			out.writeInt(customColorIntValue);
		}
		out.writeVarInt(customEffectsMobEffectInstanceSub.length);
		for (int i = 0; i < customEffectsMobEffectInstanceSub.length; i++) {
			customEffectsMobEffectInstanceSub[i].toBytes(out);
		}
		out.writeBoolean(customNamePresent);
		if (customNamePresent) {
			out.writeString(customNameUtf8Value);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		potionPresent = in.readBoolean();
		if (potionPresent) {
			potionVarintValue = in.readVarInt();
		}
		customColorPresent = in.readBoolean();
		if (customColorPresent) {
			customColorIntValue = in.readInt();
		}
		customEffectsMobEffectInstanceSub = new MobEffectInstanceSub[in.readVarInt()];
		for (int i = 0; i < customEffectsMobEffectInstanceSub.length; i++) {
			customEffectsMobEffectInstanceSub[i] = new MobEffectInstanceSub();
			customEffectsMobEffectInstanceSub[i].fromBytes(in);
		}
		customNamePresent = in.readBoolean();
		if (customNamePresent) {
			customNameUtf8Value = in.readString();
		}
	}

}
