/*
 * Copyright 2026 INFORMATION89
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.github.information89.motion

import androidx.compose.ui.unit.Dp
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class FiniteInputValidationTest {
    @Test
    fun `motion springs reject non-finite and overflowing inputs`() {
        assertThrows(IllegalArgumentException::class.java) { MotionSpring(Float.POSITIVE_INFINITY, 1f) }
        assertThrows(IllegalArgumentException::class.java) { MotionSpring(0.4f, Float.NaN) }
        assertThrows(IllegalArgumentException::class.java) { MotionSpring.stiffnessFor(Float.NaN) }
        assertThrows(IllegalArgumentException::class.java) { MotionSpring.stiffnessFor(Float.MIN_VALUE) }
        assertThrows(IllegalArgumentException::class.java) { MotionSpring.stiffnessFor(Float.MAX_VALUE) }
        assertThrows(IllegalArgumentException::class.java) { MotionSpring(Float.MAX_VALUE, 1f) }
        assertThrows(IllegalArgumentException::class.java) { MotionSpring.responseFor(Float.POSITIVE_INFINITY) }
    }

    @Test
    fun `dial scales reject non-finite values and overflowing ranges`() {
        assertThrows(IllegalArgumentException::class.java) {
            DialScale(min = Float.NaN, max = 1f, step = 0.1f)
        }
        assertThrows(IllegalArgumentException::class.java) {
            DialScale(min = 0f, max = Float.POSITIVE_INFINITY, step = 0.1f)
        }
        assertThrows(IllegalArgumentException::class.java) {
            DialScale(min = 0f, max = 1f, step = Float.NaN)
        }
        assertThrows(IllegalArgumentException::class.java) {
            DialScale(min = 0f, max = 1f, step = 0.1f, visibleSpan = Float.POSITIVE_INFINITY)
        }
        assertThrows(IllegalArgumentException::class.java) {
            DialScale(min = -Float.MAX_VALUE, max = Float.MAX_VALUE, step = 1f)
        }
    }

    @Test
    fun `edge bands reject non-finite dimensions and fade values`() {
        assertThrows(IllegalArgumentException::class.java) { EdgeBand(size = Dp(Float.NaN)) }
        assertThrows(IllegalArgumentException::class.java) {
            EdgeBand(size = Dp(10f), hold = Dp(Float.POSITIVE_INFINITY))
        }
        assertThrows(IllegalArgumentException::class.java) {
            EdgeBand(size = Dp(10f), blur = Dp(Float.NEGATIVE_INFINITY))
        }
        assertThrows(IllegalArgumentException::class.java) {
            EdgeBand(size = Dp(10f), fadeAlpha = Float.NaN)
        }
        assertThrows(IllegalArgumentException::class.java) {
            EdgeBand(size = Dp(10f), fadeLength = Float.POSITIVE_INFINITY)
        }
    }

    @Test
    fun `morph styles reject non-finite dimensions and material amount`() {
        assertThrows(IllegalArgumentException::class.java) { MorphStyle(borderWidth = Dp(Float.NaN)) }
        assertThrows(IllegalArgumentException::class.java) { MorphStyle(shadow = Dp(Float.POSITIVE_INFINITY)) }
        assertThrows(IllegalArgumentException::class.java) { MorphStyle(material = Float.NaN) }
    }

    @Test
    fun `finite values remain accepted by the public constructors`() {
        MotionSpring(0.4f, 1f).response shouldBe 0.4f
        DialScale(min = 0f, max = 10f, step = 1f).stops.size shouldBe 11
        EdgeBand(size = Dp(12f), hold = Dp(2f), blur = Dp(4f), fadeAlpha = 0.8f, fadeLength = 0.5f)
        MorphStyle(borderWidth = Dp(1f), shadow = Dp(2f), material = 0.5f).material shouldBe 0.5f
    }
}
