/*
* Copyright 2025-present Robin PICARD and contributors. Use of this source code is governed by the Apache 2.0 license.
*/

package io.github.robinpcrd.kotose.core

/** Name of a string resource, resolved by each platform. */
data class StringKey(val name: String)

/** Name of a plural string resource, resolved by each platform. */
data class PluralKey(val name: String)

/** Text as a resource key plus arguments, or as raw text, resolved by each platform. */
sealed class TextRes {
    data class Key(val key: StringKey, val args: List<TextArg> = emptyList()) : TextRes()
    data class Plural(val key: PluralKey, val quantity: Int, val args: List<TextArg> = emptyList()) : TextRes()
    data class Raw(val text: String) : TextRes()
}

/** Format argument of a [TextRes]. */
sealed class TextArg {
    data class Str(val value: String) : TextArg()
    data class Num(val value: Long) : TextArg()
    data class Nested(val text: TextRes) : TextArg()
}

/** [Int], [Long] become [TextArg.Num], [TextRes] [TextArg.Nested]; a [TextArg] is kept; the rest is `toString()`. */
fun StringKey.toTextRes(vararg args: Any): TextRes = TextRes.Key(this, args.map { it.toTextArg() })

/** Arguments convert as in [StringKey.toTextRes]. */
fun PluralKey.toTextRes(quantity: Int, vararg args: Any): TextRes =
    TextRes.Plural(this, quantity, args.map { it.toTextArg() })

fun String.toTextRes(): TextRes = TextRes.Raw(this)

private fun Any.toTextArg(): TextArg = when (this) {
    is Int -> TextArg.Num(toLong())
    is Long -> TextArg.Num(this)
    is TextRes -> TextArg.Nested(this)
    is TextArg -> this
    else -> TextArg.Str(toString())
}
