package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class StatePropertiesPredicatePropertyMatcherSub {

	// Composite StatePropertiesPredicatePropertyMatcherSub -> {
	//   Basic ? UTF8
	//   Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate$ValueMatcher.STREAM_CODEC) [
	//     Either ? -> {
	//       Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate$ExactMatcher.STREAM_CODEC) [
	//         Basic ? UTF8
	//       ]
	//       Referenced ? (net/minecraft/advancements/predicates/StatePropertiesPredicate$RangedMatcher.STREAM_CODEC) [
	//         Composite ? -> {
	//           Optional ? [Basic ? UTF8]
	//           Optional ? [Basic ? UTF8]
	//         }
	//       ]
	//     }
	//   ]
	// }

	public String name;
	public boolean valueMatcherAAndNotB2;
	public String valueMatcherUtf8Value;

	public boolean valueMatcherMinValuePresent;
	public String valueMatcherMinValueUtf8Value;

	public boolean valueMatcherMaxValuePresent;
	public String valueMatcherMaxValueUtf8Value;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeString(name);
		out.writeBoolean(valueMatcherAAndNotB2);
		if (valueMatcherAAndNotB2) {
			out.writeString(valueMatcherUtf8Value);
		}
		if (!valueMatcherAAndNotB2) {
			out.writeBoolean(valueMatcherMinValuePresent);
			if (valueMatcherMinValuePresent) {
				out.writeString(valueMatcherMinValueUtf8Value);
			}
			out.writeBoolean(valueMatcherMaxValuePresent);
			if (valueMatcherMaxValuePresent) {
				out.writeString(valueMatcherMaxValueUtf8Value);
			}
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		name = in.readString();
		valueMatcherAAndNotB2 = in.readBoolean();
		if (valueMatcherAAndNotB2) {
			valueMatcherUtf8Value = in.readString();
		}
		if (!valueMatcherAAndNotB2) {
			valueMatcherMinValuePresent = in.readBoolean();
			if (valueMatcherMinValuePresent) {
				valueMatcherMinValueUtf8Value = in.readString();
			}
			valueMatcherMaxValuePresent = in.readBoolean();
			if (valueMatcherMaxValuePresent) {
				valueMatcherMaxValueUtf8Value = in.readString();
			}
		}
	}

}
