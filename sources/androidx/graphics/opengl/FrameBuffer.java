package androidx.graphics.opengl;

import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import androidx.annotation.RequiresApi;
import androidx.graphics.opengl.egl.EGLSpec;
import androidx.opengl.EGLExt;
import androidx.opengl.EGLImageKHR;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FrameBuffer.kt */
@RequiresApi(26)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Landroidx/graphics/opengl/FrameBuffer;", "Ljava/lang/AutoCloseable;", "egl", "Landroidx/graphics/opengl/egl/EGLSpec;", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "(Landroidx/graphics/opengl/egl/EGLSpec;Landroid/hardware/HardwareBuffer;)V", "eglImage", "Landroidx/opengl/EGLImageKHR;", "<set-?>", "", "frameBuffer", "getFrameBuffer$graphics_core_release", "()I", "getHardwareBuffer", "()Landroid/hardware/HardwareBuffer;", "", "isClosed", "()Z", Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, "tmpBuffer", "", "close", "", "makeCurrent", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFrameBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameBuffer.kt\nandroidx/graphics/opengl/FrameBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
/* loaded from: classes.dex */
public final class FrameBuffer implements AutoCloseable {
    private final EGLSpec egl;
    private EGLImageKHR eglImage;
    private int frameBuffer;
    private final HardwareBuffer hardwareBuffer;
    private boolean isClosed;
    private int texture;
    private final int[] tmpBuffer;

    public FrameBuffer(EGLSpec eGLSpec, HardwareBuffer hardwareBuffer) {
        Intrinsics.checkNotNullParameter(eGLSpec, "egl");
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        this.egl = eGLSpec;
        this.hardwareBuffer = hardwareBuffer;
        this.texture = -1;
        this.frameBuffer = -1;
        int[] iArr = new int[1];
        this.tmpBuffer = iArr;
        EGLImageKHR eglCreateImageFromHardwareBuffer = eGLSpec.eglCreateImageFromHardwareBuffer(hardwareBuffer);
        if (eglCreateImageFromHardwareBuffer != null) {
            this.eglImage = eglCreateImageFromHardwareBuffer;
            GLES20.glGenTextures(1, iArr, 0);
            int i = iArr[0];
            this.texture = i;
            GLES20.glBindTexture(3553, i);
            EGLExt.Companion.glEGLImageTargetTexture2DOES(3553, eglCreateImageFromHardwareBuffer);
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.frameBuffer = iArr[0];
            return;
        }
        throw new IllegalArgumentException("Unable to create EGLImage from HardwareBuffer");
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (!this.isClosed) {
            int[] iArr = this.tmpBuffer;
            iArr[0] = this.frameBuffer;
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.frameBuffer = -1;
            int[] iArr2 = this.tmpBuffer;
            iArr2[0] = this.texture;
            GLES20.glDeleteTextures(1, iArr2, 0);
            this.texture = -1;
            EGLImageKHR eGLImageKHR = this.eglImage;
            if (eGLImageKHR != null) {
                this.egl.eglDestroyImageKHR(eGLImageKHR);
            }
            this.eglImage = null;
            this.hardwareBuffer.close();
            this.isClosed = true;
        }
    }

    public final int getFrameBuffer$graphics_core_release() {
        return this.frameBuffer;
    }

    public final HardwareBuffer getHardwareBuffer() {
        return this.hardwareBuffer;
    }

    public final boolean isClosed() {
        return this.isClosed;
    }

    public final void makeCurrent() {
        if (!this.isClosed) {
            GLES20.glBindFramebuffer(36160, this.frameBuffer);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.texture, 0);
        }
    }
}
