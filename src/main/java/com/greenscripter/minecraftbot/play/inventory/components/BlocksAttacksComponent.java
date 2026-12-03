package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;
import com.greenscripter.minecraftbot.utils.play.OptionallyDirectRegistry;

public class BlocksAttacksComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:blocks_attacks");

	// Composite BlocksAttacksComponent -> {
	//   Basic ? FLOAT
	//   Basic ? FLOAT
	//   PrefixedArray ? [Referenced ? (net/minecraft/world/item/component/BlocksAttacks$DamageReduction.STREAM_CODEC) [
	//     Composite BlocksAttacksDamageReductionSub -> {
	//       Basic ? FLOAT
	//       Optional ? [Basic ? HOLDERSET]
	//       Basic ? FLOAT
	//       Basic ? FLOAT
	//     }
	//   ]]
	//   Referenced ? (net/minecraft/world/item/component/BlocksAttacks$ItemDamageFunction.STREAM_CODEC) [
	//     Composite ? -> {
	//       Basic ? FLOAT
	//       Basic ? FLOAT
	//       Basic ? FLOAT
	//     }
	//   ]
	//   Optional ? [Basic ? HOLDERSET]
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

	public float blockDelaySeconds;
	public float disableCooldownScale;
	public BlocksAttacksDamageReductionSub[] damageReductionsBlocksAttacksDamageReductionSub;

	public float itemDamageThreshold;
	public float itemDamageBase;
	public float itemDamageFactor;
	public boolean bypassedByRegistriesPresent;
	public OptionallyDirectRegistry bypassedByHoldersetValue;

	public boolean blockSoundPresent;
	public int blockSoundSoundEvent;
	public String blockSoundLocation;
	public boolean blockSoundFixedRangePresent;
	public float blockSoundFixedRangeFloatValue;

	public boolean disableSoundPresent;
	public int disableSoundSoundEvent;
	public String disableSoundLocation;
	public boolean disableSoundFixedRangePresent;
	public float disableSoundFixedRangeFloatValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeFloat(blockDelaySeconds);
		out.writeFloat(disableCooldownScale);
		out.writeVarInt(damageReductionsBlocksAttacksDamageReductionSub.length);
		for (int i = 0; i < damageReductionsBlocksAttacksDamageReductionSub.length; i++) {
			damageReductionsBlocksAttacksDamageReductionSub[i].toBytes(out);
		}
		out.writeFloat(itemDamageThreshold);
		out.writeFloat(itemDamageBase);
		out.writeFloat(itemDamageFactor);
		out.writeBoolean(bypassedByRegistriesPresent);
		if (bypassedByRegistriesPresent) {
			out.writeOptionallyDirectRegistry(bypassedByHoldersetValue);
		}
		out.writeBoolean(blockSoundPresent);
		if (blockSoundPresent) {
			out.writeVarInt(blockSoundSoundEvent + 1);
			if (blockSoundSoundEvent == -1) {
				out.writeString(blockSoundLocation);
				out.writeBoolean(blockSoundFixedRangePresent);
				if (blockSoundFixedRangePresent) {
					out.writeFloat(blockSoundFixedRangeFloatValue);
				}
			}
		}
		out.writeBoolean(disableSoundPresent);
		if (disableSoundPresent) {
			out.writeVarInt(disableSoundSoundEvent + 1);
			if (disableSoundSoundEvent == -1) {
				out.writeString(disableSoundLocation);
				out.writeBoolean(disableSoundFixedRangePresent);
				if (disableSoundFixedRangePresent) {
					out.writeFloat(disableSoundFixedRangeFloatValue);
				}
			}
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		blockDelaySeconds = in.readFloat();
		disableCooldownScale = in.readFloat();
		damageReductionsBlocksAttacksDamageReductionSub = new BlocksAttacksDamageReductionSub[in.readVarInt()];
		for (int i = 0; i < damageReductionsBlocksAttacksDamageReductionSub.length; i++) {
			damageReductionsBlocksAttacksDamageReductionSub[i] = new BlocksAttacksDamageReductionSub();
			damageReductionsBlocksAttacksDamageReductionSub[i].fromBytes(in);
		}
		itemDamageThreshold = in.readFloat();
		itemDamageBase = in.readFloat();
		itemDamageFactor = in.readFloat();
		bypassedByRegistriesPresent = in.readBoolean();
		if (bypassedByRegistriesPresent) {
			bypassedByHoldersetValue = in.readOptionallyDirectRegistry();
		}
		blockSoundPresent = in.readBoolean();
		if (blockSoundPresent) {
			blockSoundSoundEvent = in.readVarInt() - 1;
			if (blockSoundSoundEvent == -1) {
				blockSoundLocation = in.readString();
				blockSoundFixedRangePresent = in.readBoolean();
				if (blockSoundFixedRangePresent) {
					blockSoundFixedRangeFloatValue = in.readFloat();
				}
			}
		}
		disableSoundPresent = in.readBoolean();
		if (disableSoundPresent) {
			disableSoundSoundEvent = in.readVarInt() - 1;
			if (disableSoundSoundEvent == -1) {
				disableSoundLocation = in.readString();
				disableSoundFixedRangePresent = in.readBoolean();
				if (disableSoundFixedRangePresent) {
					disableSoundFixedRangeFloatValue = in.readFloat();
				}
			}
		}
	}

}
