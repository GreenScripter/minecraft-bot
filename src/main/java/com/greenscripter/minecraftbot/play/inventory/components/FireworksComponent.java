package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class FireworksComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:fireworks");

	// Composite FireworksComponent -> {
	//   Basic ? VARINT
	//   PrefixedArray ? [Referenced ? (net/minecraft/world/item/component/FireworkExplosion.STREAM_CODEC) [
	//     Composite FireworkExplosionSub -> {
	//       Referenced ? (net/minecraft/world/item/component/FireworkExplosion$Shape.STREAM_CODEC) [
	//         Basic ? VARINT
	//       ]
	//       Referenced ? (net/minecraft/world/item/component/FireworkExplosion.COLOR_LIST_STREAM_CODEC) [
	//         PrefixedArray ? [Basic ? INT]
	//       ]
	//       Referenced ? (net/minecraft/world/item/component/FireworkExplosion.COLOR_LIST_STREAM_CODEC) [
	//         PrefixedArray ? [Basic ? INT]
	//       ]
	//       Basic ? BOOL
	//       Basic ? BOOL
	//     }
	//   ]]
	// }

	public int flightDuration;
	public FireworkExplosionSub[] explosionsFireworkExplosionSub;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(flightDuration);
		out.writeVarInt(explosionsFireworkExplosionSub.length);
		for (int i = 0; i < explosionsFireworkExplosionSub.length; i++) {
			explosionsFireworkExplosionSub[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		flightDuration = in.readVarInt();
		explosionsFireworkExplosionSub = new FireworkExplosionSub[in.readVarInt()];
		for (int i = 0; i < explosionsFireworkExplosionSub.length; i++) {
			explosionsFireworkExplosionSub[i] = new FireworkExplosionSub();
			explosionsFireworkExplosionSub[i].fromBytes(in);
		}
	}

}
