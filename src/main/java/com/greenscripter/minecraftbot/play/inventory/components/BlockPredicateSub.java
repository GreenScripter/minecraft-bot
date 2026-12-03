package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;
import com.greenscripter.minecraftbot.utils.play.OptionallyDirectRegistry;

public class BlockPredicateSub {

	// Composite BlockPredicateSub -> {
	//   Optional ? [Basic ? HOLDERSET]
	//   Optional ? [Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate.STREAM_CODEC) [
	//     PrefixedArray ? [Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate$PropertyMatcher.STREAM_CODEC) [
	//       Composite StatePropertiesPredicatePropertyMatcherSub -> {
	//         Basic ? UTF8
	//         Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate$ValueMatcher.STREAM_CODEC) [
	//           Either ? -> {
	//             Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate$ExactMatcher.STREAM_CODEC) [
	//               Basic ? UTF8
	//             ]
	//             Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate$RangedMatcher.STREAM_CODEC) [
	//               Composite ? -> {
	//                 Optional ? [Basic ? UTF8]
	//                 Optional ? [Basic ? UTF8]
	//               }
	//             ]
	//           }
	//         ]
	//       }
	//     ]]
	//   ]]
	//   Optional ? [Referenced ? (net/minecraft/advancements/predicates/NbtPredicate.STREAM_CODEC) [
	//     Basic ? NBT
	//   ]]
	//   Referenced ? (net/minecraft/advancements/predicates/DataComponentMatchers.STREAM_CODEC) [
	//     Composite ? -> {
	//       Referenced ? (net/minecraft/core/component/DataComponentExactPredicate.STREAM_CODEC) [
	//         PrefixedArray ? [Basic ? COMPONENT]
	//       ]
	//       Referenced ? (net/minecraft/core/component/predicates/DataComponentPredicate.STREAM_CODEC) [
	//         PrefixedArray ? [Referenced ? (net/minecraft/core/component/predicates/DataComponentPredicate.SINGLE_STREAM_CODEC) [
	//           Referenced ? (net/minecraft/core/component/predicates/DataComponentPredicate$Type.STREAM_CODEC) [
	//             Either DataComponentPredicateTypeSub -> {
	//               Basic ? VARINT
	//               Basic ? VARINT
	//             }
	//           ]
	//         ]]
	//       ]
	//     }
	//   ]
	// }

	public boolean blocksRegistriesPresent;
	public OptionallyDirectRegistry blocksHoldersetValue;

	public boolean propertiesPresent;
	public StatePropertiesPredicatePropertyMatcherSub[] propertiesStatePropertiesPredicatePropertyMatcherSub;

	public boolean nbtPresent;
	public NBTComponent nbtNbtValue;

	public Component[] componentsExactComponentValue;

	public DataComponentPredicateTypeSub[] componentsPartialDataComponentPredicateTypeSub;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(blocksRegistriesPresent);
		if (blocksRegistriesPresent) {
			out.writeOptionallyDirectRegistry(blocksHoldersetValue);
		}
		out.writeBoolean(propertiesPresent);
		if (propertiesPresent) {
			out.writeVarInt(propertiesStatePropertiesPredicatePropertyMatcherSub.length);
			for (int i = 0; i < propertiesStatePropertiesPredicatePropertyMatcherSub.length; i++) {
				propertiesStatePropertiesPredicatePropertyMatcherSub[i].toBytes(out);
			}
		}
		out.writeBoolean(nbtPresent);
		if (nbtPresent) {
			out.writeNBT(nbtNbtValue);
		}
		out.writeVarInt(componentsExactComponentValue.length);
		for (int i = 0; i < componentsExactComponentValue.length; i++) {
			out.writeComponent(componentsExactComponentValue[i]);
		}
		out.writeVarInt(componentsPartialDataComponentPredicateTypeSub.length);
		for (int i = 0; i < componentsPartialDataComponentPredicateTypeSub.length; i++) {
			componentsPartialDataComponentPredicateTypeSub[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		blocksRegistriesPresent = in.readBoolean();
		if (blocksRegistriesPresent) {
			blocksHoldersetValue = in.readOptionallyDirectRegistry();
		}
		propertiesPresent = in.readBoolean();
		if (propertiesPresent) {
			propertiesStatePropertiesPredicatePropertyMatcherSub = new StatePropertiesPredicatePropertyMatcherSub[in.readVarInt()];
			for (int i = 0; i < propertiesStatePropertiesPredicatePropertyMatcherSub.length; i++) {
				propertiesStatePropertiesPredicatePropertyMatcherSub[i] = new StatePropertiesPredicatePropertyMatcherSub();
				propertiesStatePropertiesPredicatePropertyMatcherSub[i].fromBytes(in);
			}
		}
		nbtPresent = in.readBoolean();
		if (nbtPresent) {
			nbtNbtValue = in.readNBT();
		}
		componentsExactComponentValue = new Component[in.readVarInt()];
		for (int i = 0; i < componentsExactComponentValue.length; i++) {
			componentsExactComponentValue[i] = in.readComponent();
		}
		componentsPartialDataComponentPredicateTypeSub = new DataComponentPredicateTypeSub[in.readVarInt()];
		for (int i = 0; i < componentsPartialDataComponentPredicateTypeSub.length; i++) {
			componentsPartialDataComponentPredicateTypeSub[i] = new DataComponentPredicateTypeSub();
			componentsPartialDataComponentPredicateTypeSub[i].fromBytes(in);
		}
	}

}
