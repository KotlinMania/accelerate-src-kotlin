@file:OptIn(kotlinx.cinterop.ExperimentalForeignApi::class)

package consumer

import kotlinx.cinterop.FloatVar
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.value
import linkageprobe.srotg_
import kotlin.test.Test
import kotlin.test.assertEquals

class AccelerateLinkageTest {
    @Test
    fun upstreamZeroRotation() {
        memScoped {
            val a = alloc<FloatVar> { value = 0.0f }
            val b = alloc<FloatVar> { value = 0.0f }
            val c = alloc<FloatVar> { value = 42.0f }
            val s = alloc<FloatVar> { value = 42.0f }
            srotg_(a.ptr, b.ptr, c.ptr, s.ptr)
            assertEquals(1.0f, c.value)
            assertEquals(0.0f, s.value)
        }
    }

    @Test
    fun nonzeroRotation() {
        memScoped {
            val a = alloc<FloatVar> { value = 3.0f }
            val b = alloc<FloatVar> { value = 4.0f }
            val c = alloc<FloatVar> { value = 0.0f }
            val s = alloc<FloatVar> { value = 0.0f }
            srotg_(a.ptr, b.ptr, c.ptr, s.ptr)
            assertEquals(5.0f, a.value, 0.000001f)
            assertEquals(0.6f, c.value, 0.000001f)
            assertEquals(0.8f, s.value, 0.000001f)
        }
    }
}
