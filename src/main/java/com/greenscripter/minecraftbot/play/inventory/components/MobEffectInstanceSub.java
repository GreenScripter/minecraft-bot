package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class MobEffectInstanceSub {

	// Composite MobEffectInstanceSub -> {
	//   Referenced ? (net/minecraft/world/effect/MobEffect.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]
	//   Referenced ? (net/minecraft/world/effect/MobEffectInstance$Details.STREAM_CODEC) [
	//     Composite MobEffectInstanceDetailsSub -> {
	//       Basic ? VARINT
	//       Basic ? VARINT
	//       Basic ? BOOL
	//       Basic ? BOOL
	//       Basic ? BOOL
	//       Optional ? [Referenced ? (Recursive.n1) [
	//         RECURSIVE
	//       ]]
	//     }
	//   ]
	// }

	public int getEffect;
	public MobEffectInstanceDetailsSub asDetails;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(getEffect);
		asDetails.toBytes(out);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		getEffect = in.readVarInt();
		asDetails = new MobEffectInstanceDetailsSub();
		asDetails.fromBytes(in);
	}

}
