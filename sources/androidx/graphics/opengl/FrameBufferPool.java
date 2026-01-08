package androidx.graphics.opengl;

import android.hardware.HardwareBuffer;
import androidx.annotation.RequiresApi;
import androidx.graphics.opengl.egl.EGLSpec;
import androidx.hardware.BufferPool;
import androidx.hardware.SyncFenceCompat;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FrameBufferPool.kt */
@RequiresApi(26)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001dB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u001a\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00162\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Landroidx/graphics/opengl/FrameBufferPool;", "", "width", "", "height", "format", "usage", "", "maxPoolSize", "(IIIJI)V", "allocationCount", "getAllocationCount", "()I", "isClosed", "", "()Z", "mPool", "Landroidx/hardware/BufferPool;", "Landroidx/graphics/opengl/FrameBufferPool$FrameBufferProvider;", "close", "", "obtain", "Landroidx/graphics/opengl/FrameBuffer;", "eglSpec", "Landroidx/graphics/opengl/egl/EGLSpec;", "release", "frameBuffer", "fence", "Landroidx/hardware/SyncFenceCompat;", "FrameBufferProvider", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFrameBufferPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameBufferPool.kt\nandroidx/graphics/opengl/FrameBufferPool\n+ 2 BufferPool.kt\nandroidx/hardware/BufferPool\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n46#2,2:108\n1#3:110\n*S KotlinDebug\n*F\n+ 1 FrameBufferPool.kt\nandroidx/graphics/opengl/FrameBufferPool\n*L\n79#1:108,2\n79#1:110\n*E\n"})
/* loaded from: classes.dex */
public final class FrameBufferPool {
    private final int format;
    private final int height;
    private final BufferPool<FrameBufferProvider> mPool;
    private final int maxPoolSize;
    private final long usage;
    private final int width;

    /* compiled from: FrameBufferPool.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Landroidx/graphics/opengl/FrameBufferPool$FrameBufferProvider;", "Landroidx/hardware/BufferPool$BufferProvider;", "frameBuffer", "Landroidx/graphics/opengl/FrameBuffer;", "(Landroidx/graphics/opengl/FrameBuffer;)V", "getFrameBuffer", "()Landroidx/graphics/opengl/FrameBuffer;", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "getHardwareBuffer", "()Landroid/hardware/HardwareBuffer;", "release", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class FrameBufferProvider implements BufferPool.BufferProvider {
        private final FrameBuffer frameBuffer;

        public FrameBufferProvider(FrameBuffer frameBuffer) {
            Intrinsics.checkNotNullParameter(frameBuffer, "frameBuffer");
            this.frameBuffer = frameBuffer;
        }

        public final FrameBuffer getFrameBuffer() {
            return this.frameBuffer;
        }

        @Override // androidx.hardware.BufferPool.BufferProvider
        public HardwareBuffer getHardwareBuffer() {
            return this.frameBuffer.getHardwareBuffer();
        }

        @Override // androidx.hardware.BufferPool.BufferProvider
        public void release() {
            this.frameBuffer.close();
        }
    }

    public FrameBufferPool(int i, int i2, int i3, long j, int i4) {
        this.width = i;
        this.height = i2;
        this.format = i3;
        this.usage = j;
        this.maxPoolSize = i4;
        this.mPool = new BufferPool<>(i4);
    }

    public static /* synthetic */ void release$default(FrameBufferPool frameBufferPool, FrameBuffer frameBuffer, SyncFenceCompat syncFenceCompat, int i, Object obj) {
        if ((i & 2) != 0) {
            syncFenceCompat = null;
        }
        frameBufferPool.release(frameBuffer, syncFenceCompat);
    }

    public final void close() {
        this.mPool.close();
    }

    public final int getAllocationCount() {
        return this.mPool.getAllocationCount();
    }

    public final boolean isClosed() {
        return this.mPool.isClosed();
    }

    /* JADX INFO: finally extract failed */
    public final FrameBuffer obtain(EGLSpec eGLSpec) {
        Intrinsics.checkNotNullParameter(eGLSpec, "eglSpec");
        BufferPool<FrameBufferProvider> bufferPool = this.mPool;
        ReentrantLock reentrantLock = ((BufferPool) bufferPool).mLock;
        reentrantLock.lock();
        try {
            BufferPool.BufferProvider obtainFromPool = bufferPool.obtainFromPool();
            if (obtainFromPool == null) {
                HardwareBuffer create = HardwareBuffer.create(this.width, this.height, this.format, 1, this.usage);
                Intrinsics.checkNotNullExpressionValue(create, "create(width, height, format, 1, usage)");
                obtainFromPool = new FrameBufferProvider(new FrameBuffer(eGLSpec, create));
                bufferPool.insert(obtainFromPool);
            }
            reentrantLock.unlock();
            return ((FrameBufferProvider) obtainFromPool).getFrameBuffer();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void release(FrameBuffer frameBuffer, SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(frameBuffer, "frameBuffer");
        this.mPool.release(frameBuffer.getHardwareBuffer(), syncFenceCompat);
    }
}
