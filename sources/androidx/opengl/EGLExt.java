package androidx.opengl;

import android.hardware.HardwareBuffer;
import android.opengl.EGLDisplay;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.graphics.opengl.egl.EGLConfigAttributes;
import androidx.hardware.SyncFenceCompat;
import androidx.hardware.SyncFenceV19;
import androidx.opengl.EGLBindings;
import com.android.providers.downloads.Downloads;
import com.heytap.cloudkit.libsync.push.CloudPushMessage;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: EGLExt.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/opengl/EGLExt;", "", "()V", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class EGLExt {
    public static final Companion Companion = new Companion(null);
    public static final String EGL_ANDROID_CLIENT_BUFFER = "EGL_ANDROID_get_native_client_buffer";
    public static final String EGL_ANDROID_IMAGE_NATIVE_BUFFER = "EGL_ANDROID_image_native_buffer";
    public static final String EGL_ANDROID_NATIVE_FENCE_SYNC = "EGL_ANDROID_native_fence_sync";
    public static final int EGL_CONDITION_SATISFIED_KHR = 12534;
    public static final String EGL_EXT_BUFFER_AGE = "EGL_EXT_buffer_age";
    public static final String EGL_EXT_GL_COLORSPACE_BT2020_PQ = "EGL_EXT_gl_colorspace_bt2020_pq";
    public static final String EGL_EXT_GL_COLORSPACE_DISPLAY_P3_PASSTHROUGH = "EGL_EXT_gl_colorspace_display_p3_passthrough";
    public static final String EGL_EXT_GL_COLORSPACE_SCRGB = "EGL_EXT_gl_colorspace_scrgb";
    public static final String EGL_EXT_PIXEL_FORMAT_FLOAT = "EGL_EXT_pixel_format_float";
    public static final int EGL_FALSE = 0;
    public static final long EGL_FOREVER_KHR = -1;
    public static final String EGL_IMG_CONTEXT_PRIORITY = "EGL_IMG_context_priority";
    public static final String EGL_KHR_FENCE_SYNC = "EGL_KHR_fence_sync";
    public static final String EGL_KHR_GL_COLORSPACE = "EGL_KHR_gl_colorspace";
    public static final String EGL_KHR_IMAGE = "EGL_KHR_image";
    public static final String EGL_KHR_IMAGE_BASE = "EGL_KHR_image_base";
    public static final String EGL_KHR_NO_CONFIG_CONTEXT = "EGL_KHR_no_config_context";
    public static final String EGL_KHR_PARTIAL_UPDATE = "EGL_KHR_partial_update";
    public static final String EGL_KHR_SURFACELESS_CONTEXT = "EGL_KHR_surfaceless_context";
    public static final String EGL_KHR_SWAP_BUFFERS_WITH_DAMAGE = "EGL_KHR_swap_buffers_with_damage";
    public static final String EGL_KHR_WAIT_SYNC = "EGL_KHR_wait_sync";
    public static final int EGL_SIGNALED_KHR = 12530;
    public static final int EGL_SYNC_CONDITION_KHR = 12536;
    public static final int EGL_SYNC_FENCE_KHR = 12537;
    public static final int EGL_SYNC_FLUSH_COMMANDS_BIT_KHR = 1;
    public static final int EGL_SYNC_NATIVE_FENCE_ANDROID = 12612;
    public static final int EGL_SYNC_PRIOR_COMMANDS_COMPLETE_KHR = 12528;
    public static final int EGL_SYNC_STATUS_KHR = 12529;
    public static final int EGL_SYNC_TYPE_KHR = 12535;
    public static final int EGL_TIMEOUT_EXPIRED_KHR = 12533;
    public static final int EGL_TRUE = 1;
    public static final int EGL_UNSIGNALED_KHR = 12531;

    /* compiled from: EGLExt.kt */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001:\u0003JKLB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010&\u001a\u00070\b¢\u0006\u0002\b'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u0010H\u0007J\u001a\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010(\u001a\u00020)2\u0006\u00100\u001a\u000201H\u0007J&\u00102\u001a\u0004\u0018\u00010+2\u0006\u0010(\u001a\u00020)2\b\b\u0001\u00103\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u0018\u00106\u001a\u0002072\u0006\u0010(\u001a\u00020)2\u0006\u00108\u001a\u00020/H\u0007J\u0018\u00109\u001a\u0002072\u0006\u0010(\u001a\u00020)2\u0006\u0010:\u001a\u00020+H\u0007J\u001d\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b>J2\u0010?\u001a\u0002072\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\b\b\u0001\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\bH\u0007J\u0018\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\b2\u0006\u00108\u001a\u00020/H\u0007J\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00040H2\u0006\u0010I\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Landroidx/opengl/EGLExt$Companion;", "", "()V", "EGL_ANDROID_CLIENT_BUFFER", "", "EGL_ANDROID_IMAGE_NATIVE_BUFFER", "EGL_ANDROID_NATIVE_FENCE_SYNC", "EGL_CONDITION_SATISFIED_KHR", "", "EGL_EXT_BUFFER_AGE", "EGL_EXT_GL_COLORSPACE_BT2020_PQ", "EGL_EXT_GL_COLORSPACE_DISPLAY_P3_PASSTHROUGH", "EGL_EXT_GL_COLORSPACE_SCRGB", "EGL_EXT_PIXEL_FORMAT_FLOAT", "EGL_FALSE", "EGL_FOREVER_KHR", "", "EGL_IMG_CONTEXT_PRIORITY", "EGL_KHR_FENCE_SYNC", "EGL_KHR_GL_COLORSPACE", "EGL_KHR_IMAGE", "EGL_KHR_IMAGE_BASE", "EGL_KHR_NO_CONFIG_CONTEXT", "EGL_KHR_PARTIAL_UPDATE", "EGL_KHR_SURFACELESS_CONTEXT", "EGL_KHR_SWAP_BUFFERS_WITH_DAMAGE", "EGL_KHR_WAIT_SYNC", "EGL_SIGNALED_KHR", "EGL_SYNC_CONDITION_KHR", "EGL_SYNC_FENCE_KHR", "EGL_SYNC_FLUSH_COMMANDS_BIT_KHR", "EGL_SYNC_NATIVE_FENCE_ANDROID", "EGL_SYNC_PRIOR_COMMANDS_COMPLETE_KHR", "EGL_SYNC_STATUS_KHR", "EGL_SYNC_TYPE_KHR", "EGL_TIMEOUT_EXPIRED_KHR", "EGL_TRUE", "EGL_UNSIGNALED_KHR", "eglClientWaitSyncKHR", "Landroidx/opengl/EGLExt$Companion$EGLClientWaitResult;", "eglDisplay", "Landroid/opengl/EGLDisplay;", CloudPushMessage.OP_SYNC, "Landroidx/opengl/EGLSyncKHR;", Downloads.Impl.COLUMN_FLAGS, "timeoutNanos", "eglCreateImageFromHardwareBuffer", "Landroidx/opengl/EGLImageKHR;", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "eglCreateSyncKHR", "type", "attributes", "Landroidx/graphics/opengl/egl/EGLConfigAttributes;", "eglDestroyImageKHR", "", "image", "eglDestroySyncKHR", "eglSync", "eglDupNativeFenceFDANDROID", "Landroidx/hardware/SyncFenceCompat;", IndexProtocol.CONFIG_DISPLAY, "eglDupNativeFenceFDANDROID$graphics_core_release", "eglGetSyncAttribKHR", "attribute", "value", "", "offset", "glEGLImageTargetTexture2DOES", "", TypedValues.AttributesType.S_TARGET, "parseExtensions", "", "queryString", "EGLClientWaitResult", "EGLFenceType", "EGLSyncAttribute", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEGLExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EGLExt.kt\nandroidx/opengl/EGLExt$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,646:1\n1#2:647\n*E\n"})
    /* loaded from: classes.dex */
    public static final class Companion {

        /* compiled from: EGLExt.kt */
        @Target({ElementType.TYPE_USE})
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/opengl/EGLExt$Companion$EGLClientWaitResult;", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.TYPE})
        @Retention(RetentionPolicy.RUNTIME)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        /* loaded from: classes.dex */
        public @interface EGLClientWaitResult {
        }

        /* compiled from: EGLExt.kt */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/opengl/EGLExt$Companion$EGLFenceType;", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @Retention(RetentionPolicy.RUNTIME)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        /* loaded from: classes.dex */
        public @interface EGLFenceType {
        }

        /* compiled from: EGLExt.kt */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/opengl/EGLExt$Companion$EGLSyncAttribute;", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @Retention(RetentionPolicy.RUNTIME)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        /* loaded from: classes.dex */
        public @interface EGLSyncAttribute {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final int eglClientWaitSyncKHR(EGLDisplay eGLDisplay, EGLSyncKHR eGLSyncKHR, int i, long j) {
            Intrinsics.checkNotNullParameter(eGLDisplay, "eglDisplay");
            Intrinsics.checkNotNullParameter(eGLSyncKHR, CloudPushMessage.OP_SYNC);
            return EGLBindings.Companion.nClientWaitSyncKHR(eGLDisplay.getNativeHandle(), eGLSyncKHR.getNativeHandle(), i, j);
        }

        @JvmStatic
        @RequiresApi(26)
        public final EGLImageKHR eglCreateImageFromHardwareBuffer(EGLDisplay eGLDisplay, HardwareBuffer hardwareBuffer) {
            Intrinsics.checkNotNullParameter(eGLDisplay, "eglDisplay");
            Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
            long nCreateImageFromHardwareBuffer = EGLBindings.Companion.nCreateImageFromHardwareBuffer(eGLDisplay.getNativeHandle(), hardwareBuffer);
            if (nCreateImageFromHardwareBuffer == 0) {
                return null;
            }
            return new EGLImageKHR(nCreateImageFromHardwareBuffer);
        }

        @JvmStatic
        public final EGLSyncKHR eglCreateSyncKHR(EGLDisplay eGLDisplay, @EGLFenceType int i, EGLConfigAttributes eGLConfigAttributes) {
            int[] iArr;
            Intrinsics.checkNotNullParameter(eGLDisplay, "eglDisplay");
            EGLBindings.Companion companion = EGLBindings.Companion;
            long nativeHandle = eGLDisplay.getNativeHandle();
            if (eGLConfigAttributes != null) {
                iArr = eGLConfigAttributes.getAttrs();
            } else {
                iArr = null;
            }
            long nCreateSyncKHR = companion.nCreateSyncKHR(nativeHandle, i, iArr);
            if (nCreateSyncKHR == 0) {
                return null;
            }
            return new EGLSyncKHR(nCreateSyncKHR);
        }

        @JvmStatic
        public final boolean eglDestroyImageKHR(EGLDisplay eGLDisplay, EGLImageKHR eGLImageKHR) {
            Intrinsics.checkNotNullParameter(eGLDisplay, "eglDisplay");
            Intrinsics.checkNotNullParameter(eGLImageKHR, "image");
            return EGLBindings.Companion.nDestroyImageKHR(eGLDisplay.getNativeHandle(), eGLImageKHR.getNativeHandle());
        }

        @JvmStatic
        public final boolean eglDestroySyncKHR(EGLDisplay eGLDisplay, EGLSyncKHR eGLSyncKHR) {
            Intrinsics.checkNotNullParameter(eGLDisplay, "eglDisplay");
            Intrinsics.checkNotNullParameter(eGLSyncKHR, "eglSync");
            return EGLBindings.Companion.nDestroySyncKHR(eGLDisplay.getNativeHandle(), eGLSyncKHR.getNativeHandle());
        }

        @JvmStatic
        public final SyncFenceCompat eglDupNativeFenceFDANDROID$graphics_core_release(EGLDisplay eGLDisplay, EGLSyncKHR eGLSyncKHR) {
            Intrinsics.checkNotNullParameter(eGLDisplay, IndexProtocol.CONFIG_DISPLAY);
            Intrinsics.checkNotNullParameter(eGLSyncKHR, CloudPushMessage.OP_SYNC);
            int nDupNativeFenceFDANDROID = EGLBindings.Companion.nDupNativeFenceFDANDROID(eGLDisplay.getNativeHandle(), eGLSyncKHR.getNativeHandle());
            if (nDupNativeFenceFDANDROID >= 0) {
                return new SyncFenceCompat(new SyncFenceV19(nDupNativeFenceFDANDROID));
            }
            return new SyncFenceCompat(new SyncFenceV19(-1));
        }

        @JvmStatic
        public final boolean eglGetSyncAttribKHR(EGLDisplay eGLDisplay, EGLSyncKHR eGLSyncKHR, @EGLSyncAttribute int i, int[] iArr, int i2) {
            Intrinsics.checkNotNullParameter(eGLDisplay, "eglDisplay");
            Intrinsics.checkNotNullParameter(eGLSyncKHR, CloudPushMessage.OP_SYNC);
            Intrinsics.checkNotNullParameter(iArr, "value");
            return EGLBindings.Companion.nGetSyncAttribKHR(eGLDisplay.getNativeHandle(), eGLSyncKHR.getNativeHandle(), i, iArr, i2);
        }

        @JvmStatic
        public final void glEGLImageTargetTexture2DOES(int i, EGLImageKHR eGLImageKHR) {
            Intrinsics.checkNotNullParameter(eGLImageKHR, "image");
            EGLBindings.Companion.nImageTargetTexture2DOES(i, eGLImageKHR.getNativeHandle());
        }

        @JvmStatic
        public final Set<String> parseExtensions(String str) {
            Intrinsics.checkNotNullParameter(str, "queryString");
            HashSet hashSet = new HashSet();
            hashSet.addAll(StringsKt__StringsKt.split$default(str, new char[]{' '}, false, 0, 6, (Object) null));
            return hashSet;
        }

        private Companion() {
        }
    }

    private EGLExt() {
    }

    @JvmStatic
    public static final int eglClientWaitSyncKHR(EGLDisplay eGLDisplay, EGLSyncKHR eGLSyncKHR, int i, long j) {
        return Companion.eglClientWaitSyncKHR(eGLDisplay, eGLSyncKHR, i, j);
    }

    @JvmStatic
    @RequiresApi(26)
    public static final EGLImageKHR eglCreateImageFromHardwareBuffer(EGLDisplay eGLDisplay, HardwareBuffer hardwareBuffer) {
        return Companion.eglCreateImageFromHardwareBuffer(eGLDisplay, hardwareBuffer);
    }

    @JvmStatic
    public static final EGLSyncKHR eglCreateSyncKHR(EGLDisplay eGLDisplay, @Companion.EGLFenceType int i, EGLConfigAttributes eGLConfigAttributes) {
        return Companion.eglCreateSyncKHR(eGLDisplay, i, eGLConfigAttributes);
    }

    @JvmStatic
    public static final boolean eglDestroyImageKHR(EGLDisplay eGLDisplay, EGLImageKHR eGLImageKHR) {
        return Companion.eglDestroyImageKHR(eGLDisplay, eGLImageKHR);
    }

    @JvmStatic
    public static final boolean eglDestroySyncKHR(EGLDisplay eGLDisplay, EGLSyncKHR eGLSyncKHR) {
        return Companion.eglDestroySyncKHR(eGLDisplay, eGLSyncKHR);
    }

    @JvmStatic
    public static final SyncFenceCompat eglDupNativeFenceFDANDROID$graphics_core_release(EGLDisplay eGLDisplay, EGLSyncKHR eGLSyncKHR) {
        return Companion.eglDupNativeFenceFDANDROID$graphics_core_release(eGLDisplay, eGLSyncKHR);
    }

    @JvmStatic
    public static final boolean eglGetSyncAttribKHR(EGLDisplay eGLDisplay, EGLSyncKHR eGLSyncKHR, @Companion.EGLSyncAttribute int i, int[] iArr, int i2) {
        return Companion.eglGetSyncAttribKHR(eGLDisplay, eGLSyncKHR, i, iArr, i2);
    }

    @JvmStatic
    public static final void glEGLImageTargetTexture2DOES(int i, EGLImageKHR eGLImageKHR) {
        Companion.glEGLImageTargetTexture2DOES(i, eGLImageKHR);
    }

    @JvmStatic
    public static final Set<String> parseExtensions(String str) {
        return Companion.parseExtensions(str);
    }
}
