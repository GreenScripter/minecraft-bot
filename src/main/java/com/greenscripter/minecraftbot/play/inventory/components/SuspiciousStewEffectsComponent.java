package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class SuspiciousStewEffectsComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:suspicious_stew_effects");

	// PrefixedArray SuspiciousStewEffectsComponent [Referenced ? (net/minecraft/world/item/component/SuspiciousStewEffects$Entry.STREAM_CODEC) [
	//   Composite SuspiciousStewEffectsEntrySub -> {
	//     Referenced ? (net/minecraft/world/effect/MobEffect.STREAM_CODEC) [
	//       Basic ? VARINT
	//     ]
	//     Basic ? VARINT
	//   }
	// ]]

	public SuspiciousStewEffectsEntrySub[] suspiciousStewEffectsEntrySub;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(suspiciousStewEffectsEntrySub.length);
		for (int i = 0; i < suspiciousStewEffectsEntrySub.length; i++) {
			suspiciousStewEffectsEntrySub[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		suspiciousStewEffectsEntrySub = new SuspiciousStewEffectsEntrySub[in.readVarInt()];
		for (int i = 0; i < suspiciousStewEffectsEntrySub.length; i++) {
			suspiciousStewEffectsEntrySub[i] = new SuspiciousStewEffectsEntrySub();
			suspiciousStewEffectsEntrySub[i].fromBytes(in);
		}
	}

}
