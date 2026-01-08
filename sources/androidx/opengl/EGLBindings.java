package androidx.opengl;

import android.hardware.HardwareBuffer;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.graphics.utils.JniVisible;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: EGLExt.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/opengl/EGLBindings;", "", "()V", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JniVisible
/* loaded from: classes.dex */
public final class EGLBindings {
    public static final Companion Companion = new Companion(null);

    /* compiled from: EGLExt.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H J\u0019\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH J#\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H J\u0019\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H J\u0019\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H J\u0011\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0006H J1\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0004H J\u0019\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006H J\t\u0010\u001f\u001a\u00020\u0012H J\t\u0010 \u001a\u00020\u0012H J\t\u0010!\u001a\u00020\u0012H J\t\u0010\"\u001a\u00020\u0012H J\t\u0010#\u001a\u00020\u0012H J\t\u0010$\u001a\u00020\u0012H J\t\u0010%\u001a\u00020\u0012H J\t\u0010&\u001a\u00020\u0012H J\t\u0010'\u001a\u00020\u0012H ¨\u0006("}, d2 = {"Landroidx/opengl/EGLBindings$Companion;", "", "()V", "nClientWaitSyncKHR", "", "eglDisplayPtr", "", "syncPtr", Downloads.Impl.COLUMN_FLAGS, RequestParamConstant.PARAM_KEY_TIME_OUT, "nCreateImageFromHardwareBuffer", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "nCreateSyncKHR", "type", "attrs", "", "nDestroyImageKHR", "", "eglImagePtr", "nDestroySyncKHR", "nDupNativeFenceFDANDROID", "nEqualToNativeForeverTimeout", "timeoutNanos", "nGetSyncAttribKHR", "attrib", "result", "offset", "nImageTargetTexture2DOES", "", TypedValues.AttributesType.S_TARGET, "nSupportsDupNativeFenceFDANDROID", "nSupportsEglClientWaitSyncKHR", "nSupportsEglCreateImageKHR", "nSupportsEglCreateSyncKHR", "nSupportsEglDestroyImageKHR", "nSupportsEglDestroySyncKHR", "nSupportsEglGetNativeClientBufferAndroid", "nSupportsEglGetSyncAttribKHR", "nSupportsGlImageTargetTexture2DOES", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JniVisible
        public final int nClientWaitSyncKHR(long j, long j2, int i, long j3) {
            return EGLBindings.nClientWaitSyncKHR(j, j2, i, j3);
        }

        @JvmStatic
        @JniVisible
        public final long nCreateImageFromHardwareBuffer(long j, HardwareBuffer hardwareBuffer) {
            return EGLBindings.nCreateImageFromHardwareBuffer(j, hardwareBuffer);
        }

        @JvmStatic
        @JniVisible
        public final long nCreateSyncKHR(long j, int i, int[] iArr) {
            return EGLBindings.nCreateSyncKHR(j, i, iArr);
        }

        @JvmStatic
        @JniVisible
        public final boolean nDestroyImageKHR(long j, long j2) {
            return EGLBindings.nDestroyImageKHR(j, j2);
        }

        @JvmStatic
        @JniVisible
        public final boolean nDestroySyncKHR(long j, long j2) {
            return EGLBindings.nDestroySyncKHR(j, j2);
        }

        @JvmStatic
        @JniVisible
        public final int nDupNativeFenceFDANDROID(long j, long j2) {
            return EGLBindings.nDupNativeFenceFDANDROID(j, j2);
        }

        @JvmStatic
        @JniVisible
        public final boolean nEqualToNativeForeverTimeout(long j) {
            return EGLBindings.nEqualToNativeForeverTimeout(j);
        }

        @JvmStatic
        @JniVisible
        public final boolean nGetSyncAttribKHR(long j, long j2, int i, int[] iArr, int i2) {
            return EGLBindings.nGetSyncAttribKHR(j, j2, i, iArr, i2);
        }

        @JvmStatic
        @JniVisible
        public final void nImageTargetTexture2DOES(int i, long j) {
            EGLBindings.nImageTargetTexture2DOES(i, j);
        }

        @JvmStatic
        @JniVisible
        public final boolean nSupportsDupNativeFenceFDANDROID() {
            return EGLBindings.nSupportsDupNativeFenceFDANDROID();
        }

        @JvmStatic
        @JniVisible
        public final boolean nSupportsEglClientWaitSyncKHR() {
            return EGLBindings.nSupportsEglClientWaitSyncKHR();
        }

        @JvmStatic
        @JniVisible
        public final boolean nSupportsEglCreateImageKHR() {
            return EGLBindings.nSupportsEglCreateImageKHR();
        }

        @JvmStatic
        @JniVisible
        public final boolean nSupportsEglCreateSyncKHR() {
            return EGLBindings.nSupportsEglCreateSyncKHR();
        }

        @JvmStatic
        @JniVisible
        public final boolean nSupportsEglDestroyImageKHR() {
            return EGLBindings.nSupportsEglDestroyImageKHR();
        }

        @JvmStatic
        @JniVisible
        public final boolean nSupportsEglDestroySyncKHR() {
            return EGLBindings.nSupportsEglDestroySyncKHR();
        }

        @JvmStatic
        @JniVisible
        public final boolean nSupportsEglGetNativeClientBufferAndroid() {
            return EGLBindings.nSupportsEglGetNativeClientBufferAndroid();
        }

        @JvmStatic
        @JniVisible
        public final boolean nSupportsEglGetSyncAttribKHR() {
            return EGLBindings.nSupportsEglGetSyncAttribKHR();
        }

        @JvmStatic
        @JniVisible
        public final boolean nSupportsGlImageTargetTexture2DOES() {
            return EGLBindings.nSupportsGlImageTargetTexture2DOES();
        }

        private Companion() {
        }
    }

    static {
        System.loadLibrary("graphics-core");
    }

    @JvmStatic
    @JniVisible
    public static final native int nClientWaitSyncKHR(long j, long j2, int i, long j3);

    @JvmStatic
    @JniVisible
    public static final native long nCreateImageFromHardwareBuffer(long j, HardwareBuffer hardwareBuffer);

    @JvmStatic
    @JniVisible
    public static final native long nCreateSyncKHR(long j, int i, int[] iArr);

    @JvmStatic
    @JniVisible
    public static final native boolean nDestroyImageKHR(long j, long j2);

    @JvmStatic
    @JniVisible
    public static final native boolean nDestroySyncKHR(long j, long j2);

    @JvmStatic
    @JniVisible
    public static final native int nDupNativeFenceFDANDROID(long j, long j2);

    @JvmStatic
    @JniVisible
    public static final native boolean nEqualToNativeForeverTimeout(long j);

    @JvmStatic
    @JniVisible
    public static final native boolean nGetSyncAttribKHR(long j, long j2, int i, int[] iArr, int i2);

    @JvmStatic
    @JniVisible
    public static final native void nImageTargetTexture2DOES(int i, long j);

    @JvmStatic
    @JniVisible
    public static final native boolean nSupportsDupNativeFenceFDANDROID();

    @JvmStatic
    @JniVisible
    public static final native boolean nSupportsEglClientWaitSyncKHR();

    @JvmStatic
    @JniVisible
    public static final native boolean nSupportsEglCreateImageKHR();

    @JvmStatic
    @JniVisible
    public static final native boolean nSupportsEglCreateSyncKHR();

    @JvmStatic
    @JniVisible
    public static final native boolean nSupportsEglDestroyImageKHR();

    @JvmStatic
    @JniVisible
    public static final native boolean nSupportsEglDestroySyncKHR();

    @JvmStatic
    @JniVisible
    public static final native boolean nSupportsEglGetNativeClientBufferAndroid();

    @JvmStatic
    @JniVisible
    public static final native boolean nSupportsEglGetSyncAttribKHR();

    @JvmStatic
    @JniVisible
    public static final native boolean nSupportsGlImageTargetTexture2DOES();
}
