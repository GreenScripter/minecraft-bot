package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class CanPlaceOnComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:can_place_on");

	// Composite CanPlaceOnComponent -> {
	//   PrefixedArray ? [Referenced ? (net/minecraft/advancements/predicates/BlockPredicate.STREAM_CODEC) [
	//     Composite BlockPredicateSub -> {
	//       Optional ? [Basic ? HOLDERSET]
	//       Optional ? [Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate.STREAM_CODEC) [
	//         PrefixedArray ? [Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate$PropertyMatcher.STREAM_CODEC) [
	//           Composite StatePropertiesPredicatePropertyMatcherSub -> {
	//             Basic ? UTF8
	//             Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate$ValueMatcher.STREAM_CODEC) [
	//               Either ? -> {
	//                 Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate$ExactMatcher.STREAM_CODEC) [
	//                   Basic ? UTF8
	//                 ]
	//                 Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate$RangedMatcher.STREAM_CODEC) [
	//                   Composite ? -> {
	//                     Optional ? [Basic ? UTF8]
	//                     Optional ? [Basic ? UTF8]
	//                   }
	//                 ]
	//               }
	//             ]
	//           }
	//         ]]
	//       ]]
	//       Optional ? [Referenced ? (net/minecraft/advancements/predicates/NbtPredicate.STREAM_CODEC) [
	//         Basic ? NBT
	//       ]]
	//       Referenced ? (net/minecraft/advancements/predicates/DataComponentMatchers.STREAM_CODEC) [
	//         Composite ? -> {
	//           Referenced ? (net/minecraft/core/component/DataComponentExactPredicate.STREAM_CODEC) [
	//             PrefixedArray ? [Basic ? COMPONENT]
	//           ]
	//           Referenced ? (net/minecraft/core/component/predicates/DataComponentPredicate.STREAM_CODEC) [
	//             PrefixedArray ? [Referenced ? (net/minecraft/core/component/predicates/DataComponentPredicate.SINGLE_STREAM_CODEC) [
	//               Referenced ? (net/minecraft/core/component/predicates/DataComponentPredicate$Type.STREAM_CODEC) [
	//                 Either DataComponentPredicateTypeSub -> {
	//                   Basic ? VARINT
	//                   Basic ? VARINT
	//                 }
	//               ]
	//             ]]
	//           ]
	//         }
	//       ]
	//     }
	//   ]]
	// }

	public BlockPredicateSub[] lambdastatic1BlockPredicateSub;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(lambdastatic1BlockPredicateSub.length);
		for (int i = 0; i < lambdastatic1BlockPredicateSub.length; i++) {
			lambdastatic1BlockPredicateSub[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		lambdastatic1BlockPredicateSub = new BlockPredicateSub[in.readVarInt()];
		for (int i = 0; i < lambdastatic1BlockPredicateSub.length; i++) {
			lambdastatic1BlockPredicateSub[i] = new BlockPredicateSub();
			lambdastatic1BlockPredicateSub[i].fromBytes(in);
		}
	}

}
