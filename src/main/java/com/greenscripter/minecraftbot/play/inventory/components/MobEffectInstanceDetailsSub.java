package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class MobEffectInstanceDetailsSub {

	// Composite MobEffectInstanceDetailsSub -> {
	//   Basic ? VARINT
	//   Basic ? VARINT
	//   Basic ? BOOL
	//   Basic ? BOOL
	//   Basic ? BOOL
	//   Optional ? [Referenced ? (Recursive.n1) [
	//     RECURSIVE
	//   ]]
	// }

	public int amplifier;
	public int duration;
	public boolean ambient;
	public boolean showParticles;
	public boolean showIcon;
	public boolean hiddenEffectPresent;
	public MobEffectInstanceDetailsSub hiddenEffectMobEffectInstanceDetailsSub;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(amplifier);
		out.writeVarInt(duration);
		out.writeBoolean(ambient);
		out.writeBoolean(showParticles);
		out.writeBoolean(showIcon);
		out.writeBoolean(hiddenEffectPresent);
		if (hiddenEffectPresent) {
			hiddenEffectMobEffectInstanceDetailsSub.toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		amplifier = in.readVarInt();
		duration = in.readVarInt();
		ambient = in.readBoolean();
		showParticles = in.readBoolean();
		showIcon = in.readBoolean();
		hiddenEffectPresent = in.readBoolean();
		if (hiddenEffectPresent) {
			hiddenEffectMobEffectInstanceDetailsSub = new MobEffectInstanceDetailsSub();
			hiddenEffectMobEffectInstanceDetailsSub.fromBytes(in);
		}
	}

}
