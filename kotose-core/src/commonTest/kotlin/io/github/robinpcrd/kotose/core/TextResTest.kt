/*
* Copyright 2025-present Robin PICARD and contributors. Use of this source code is governed by the Apache 2.0 license.
*/

package io.github.robinpcrd.kotose.core

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class TextResTest {

    private val greeting = StringKey("greeting")
    private val episodes = PluralKey("episodes")

    private class Thing {
        override fun toString() = "thing"
    }

    @Test
    fun keysCompareByName() {
        assertEquals(StringKey("a"), StringKey("a"))
        assertEquals(StringKey("a").hashCode(), StringKey("a").hashCode())
        assertNotEquals(StringKey("a"), StringKey("b"))
        assertEquals(PluralKey("a"), PluralKey("a"))
        assertEquals(PluralKey("a").hashCode(), PluralKey("a").hashCode())
        assertNotEquals(PluralKey("a"), PluralKey("b"))
    }

    @Test
    fun keyTextComparesByKeyAndArgs() {
        assertEquals(greeting.toTextRes("Ann", 3), greeting.toTextRes("Ann", 3))
        assertEquals(greeting.toTextRes("Ann").hashCode(), greeting.toTextRes("Ann").hashCode())
        assertNotEquals(greeting.toTextRes("Ann"), greeting.toTextRes("Bob"))
        assertNotEquals(greeting.toTextRes(), StringKey("farewell").toTextRes())
    }

    @Test
    fun pluralTextComparesByKeyQuantityAndArgs() {
        assertEquals(episodes.toTextRes(2, 2), episodes.toTextRes(2, 2))
        assertEquals(episodes.toTextRes(2, 2).hashCode(), episodes.toTextRes(2, 2).hashCode())
        assertNotEquals(episodes.toTextRes(1, 2), episodes.toTextRes(2, 2))
        assertNotEquals(episodes.toTextRes(2, 1), episodes.toTextRes(2, 2))
        assertNotEquals(episodes.toTextRes(2), PluralKey("seasons").toTextRes(2))
    }

    @Test
    fun rawTextComparesByText() {
        assertEquals("Hi".toTextRes(), "Hi".toTextRes())
        assertEquals("Hi".toTextRes().hashCode(), "Hi".toTextRes().hashCode())
        assertNotEquals("Hi".toTextRes(), "Bye".toTextRes())
    }

    @Test
    fun kindsDifferEvenWithTheSameName() {
        assertNotEquals("greeting".toTextRes(), greeting.toTextRes())
        assertNotEquals<TextArg>(TextArg.Str("1"), TextArg.Num(1L))
        assertNotEquals<TextArg>(TextArg.Str("Hi"), TextArg.Nested("Hi".toTextRes()))
    }

    @Test
    fun argsCompareByValue() {
        assertEquals(TextArg.Str("a"), TextArg.Str("a"))
        assertNotEquals(TextArg.Str("a"), TextArg.Str("b"))
        assertEquals(TextArg.Num(1L), TextArg.Num(1L))
        assertNotEquals(TextArg.Num(1L), TextArg.Num(2L))
        assertEquals(TextArg.Nested("a".toTextRes()), TextArg.Nested("a".toTextRes()))
        assertNotEquals(TextArg.Nested("a".toTextRes()), TextArg.Nested("b".toTextRes()))
    }

    @Test
    fun argsConvertByType() {
        val nested = StringKey("name").toTextRes()
        val text = greeting.toTextRes("Ann", 3, 4_000_000_000L, nested, Thing())

        assertEquals(
            TextRes.Key(
                greeting,
                listOf(
                    TextArg.Str("Ann"),
                    TextArg.Num(3L),
                    TextArg.Num(4_000_000_000L),
                    TextArg.Nested(nested),
                    TextArg.Str("thing"),
                ),
            ),
            text,
        )
    }

    @Test
    fun readyMadeArgIsKept() {
        assertEquals(TextRes.Key(greeting, listOf(TextArg.Str("Ann"))), greeting.toTextRes(TextArg.Str("Ann")))
    }

    @Test
    fun pluralKeepsQuantityAndArgs() {
        assertEquals(
            TextRes.Plural(episodes, 5, listOf(TextArg.Num(5L), TextArg.Str("Lost"))),
            episodes.toTextRes(5, 5, "Lost"),
        )
    }

    @Test
    fun rawTextKeepsText() {
        assertEquals(TextRes.Raw("Hi"), "Hi".toTextRes())
        assertEquals("Raw(text=Hi)", "Hi".toTextRes().toString())
    }
}
