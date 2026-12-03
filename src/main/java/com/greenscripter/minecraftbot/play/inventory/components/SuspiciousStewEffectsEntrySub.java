package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class SuspiciousStewEffectsEntrySub {

	// Composite SuspiciousStewEffectsEntrySub -> {
	//   Referenced ? (net/minecraft/world/effect/MobEffect.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]
	//   Basic ? VARINT
	// }

	public int effect;
	public int duration;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(effect);
		out.writeVarInt(duration);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		effect = in.readVarInt();
		duration = in.readVarInt();
	}

}
