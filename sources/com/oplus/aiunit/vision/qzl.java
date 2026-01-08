package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.GLUtils;
import androidx.graphics.opengl.egl.EGLSpec;
import androidx.opengl.EGLExt;
import androidx.opengl.EGLImageKHR;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextureUpdater.kt */
/* loaded from: classes8.dex */
public final class qzl {

    /* compiled from: TextureUpdater.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9221a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9221a = iArr;
        }
    }

    /* compiled from: TextureUpdater.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $source;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap) {
            super(0);
            this.$source = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bitmap bitmap = this.$source;
            return "[update] failed to upload 10bit Bitmap(" + bitmap + "), Check Coding";
        }
    }

    /* compiled from: TextureUpdater.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $source;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Bitmap bitmap) {
            super(0);
            this.$source = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bitmap bitmap = this.$source;
            return "[update] failed to upload normal Bitmap(" + bitmap + "), Check Coding";
        }
    }

    /* compiled from: TextureUpdater.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ HardwareBuffer $source;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(HardwareBuffer hardwareBuffer) {
            super(0);
            this.$source = hardwareBuffer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            HardwareBuffer hardwareBuffer = this.$source;
            int eglGetError = EGL14.eglGetError();
            String gluErrorString = GLU.gluErrorString(eglGetError);
            if (gluErrorString == null) {
                gluErrorString = EGLSpec.Companion.getStatusString(eglGetError);
            }
            return "[update] failed to create eglImg from " + hardwareBuffer + ", error=" + gluErrorString + ", Check Coding";
        }
    }

    /* compiled from: TextureUpdater.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $error;
        final /* synthetic */ HardwareBuffer $source;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(HardwareBuffer hardwareBuffer, int i) {
            super(0);
            this.$source = hardwareBuffer;
            this.$error = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            HardwareBuffer hardwareBuffer = this.$source;
            int i = this.$error;
            String gluErrorString = GLU.gluErrorString(i);
            if (gluErrorString == null) {
                gluErrorString = EGLSpec.Companion.getStatusString(i);
            }
            return "[update] failed to upload " + hardwareBuffer + ", error=" + gluErrorString + ", Check Coding";
        }
    }

    public static boolean a(vyl vyl, Bitmap bitmap, int i) {
        boolean z;
        boolean z2;
        Boolean bool;
        int glGetError;
        Boolean bool2;
        int glGetError2;
        Intrinsics.checkNotNullParameter(vyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(bitmap, "source");
        GLES20.glGetError();
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            HardwareBuffer hardwareBuffer = bitmap.getHardwareBuffer();
            Intrinsics.checkNotNullExpressionValue(hardwareBuffer, "getHardwareBuffer(...)");
            return c(vyl, hardwareBuffer, i);
        }
        if (bitmap.getConfig() == Bitmap.Config.RGBA_1010102) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            try {
                Result.Companion companion = Result.Companion;
                GLES20.glPixelStorei(3317, 4);
                GLUtils.texSubImage2D(vyl.getType().f11485a, 0, 0, 0, bitmap, 6408, 33640);
                glGetError = GLES20.glGetError();
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                bool = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (glGetError == 0) {
                bool = Result.m99constructorimpl(Boolean.TRUE);
                Throwable r2 = Result.m102exceptionOrNullimpl(bool);
                if (r2 != null) {
                    cj.c("TextureUpdater", r2, new b(bitmap));
                }
                if (Result.m106isSuccessimpl(bool)) {
                    ((Boolean) bool).booleanValue();
                    vyl.v(i);
                }
                Boolean bool3 = Boolean.FALSE;
                if (Result.m105isFailureimpl(bool)) {
                    bool = bool3;
                }
                return ((Boolean) bool).booleanValue();
            }
            throw new UnsupportedOperationException("Unknown texSubImage2D for " + bitmap + ".config error: " + GLU.gluErrorString(glGetError));
        } else {
            try {
                Result.Companion companion3 = Result.Companion;
                int i2 = a.f9221a[bitmap.getConfig().ordinal()];
                if (i2 == 1) {
                    GLES20.glPixelStorei(3317, 1);
                    GLES20.glTexParameteri(3553, 36418, 6403);
                    GLES20.glTexParameteri(3553, 36419, 6403);
                    GLES20.glTexParameteri(3553, 36420, 6403);
                    GLES20.glTexParameteri(3553, 36421, 6403);
                    GLUtils.texSubImage2D(vyl.getType().f11485a, 0, 0, 0, bitmap, 6403, 5121);
                } else if (i2 != 2) {
                    GLES20.glPixelStorei(3317, 4);
                    GLES20.glTexParameteri(3553, 36418, 6403);
                    GLES20.glTexParameteri(3553, 36419, 6404);
                    GLES20.glTexParameteri(3553, 36420, 6405);
                    GLES20.glTexParameteri(3553, 36421, 6406);
                    GLUtils.texSubImage2D(vyl.getType().f11485a, 0, 0, 0, bitmap);
                } else {
                    GLES20.glPixelStorei(3317, 2);
                    GLES20.glTexParameteri(3553, 36418, 6403);
                    GLES20.glTexParameteri(3553, 36419, 6404);
                    GLES20.glTexParameteri(3553, 36420, 6405);
                    GLES20.glTexParameteri(3553, 36421, 1);
                    GLUtils.texSubImage2D(vyl.getType().f11485a, 0, 0, 0, bitmap);
                }
                glGetError2 = GLES20.glGetError();
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                bool2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            if (glGetError2 == 0) {
                bool2 = Result.m99constructorimpl(Boolean.TRUE);
                Throwable r22 = Result.m102exceptionOrNullimpl(bool2);
                if (r22 != null) {
                    cj.c("TextureUpdater", r22, new c(bitmap));
                }
                if (Result.m106isSuccessimpl(bool2)) {
                    ((Boolean) bool2).booleanValue();
                    vyl.v(i);
                }
                Boolean bool4 = Boolean.FALSE;
                if (Result.m105isFailureimpl(bool2)) {
                    bool2 = bool4;
                }
                return ((Boolean) bool2).booleanValue();
            }
            throw new UnsupportedOperationException("Unknown texSubImage2D for " + bitmap + ".config error: " + GLU.gluErrorString(glGetError2));
        }
    }

    public static /* synthetic */ boolean b(qzl qzl, vyl vyl, Bitmap bitmap) {
        int a2 = il4.a(bitmap);
        qzl.getClass();
        return a(vyl, bitmap, a2);
    }

    public static boolean c(vyl vyl, HardwareBuffer hardwareBuffer, int i) {
        Intrinsics.checkNotNullParameter(vyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(hardwareBuffer, "source");
        EGL14.eglGetError();
        GLES20.glGetError();
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        EGLExt.Companion companion = EGLExt.Companion;
        Intrinsics.checkNotNull(eglGetDisplay);
        EGLImageKHR eglCreateImageFromHardwareBuffer = companion.eglCreateImageFromHardwareBuffer(eglGetDisplay, hardwareBuffer);
        if (eglCreateImageFromHardwareBuffer == null) {
            cj.d("TextureUpdater", null, new d(hardwareBuffer), 2);
            return false;
        }
        GLES20.glBindTexture(vyl.getType().f11485a, vyl.u());
        companion.glEGLImageTargetTexture2DOES(vyl.getType().f11485a, eglCreateImageFromHardwareBuffer);
        GLES20.glBindTexture(vyl.getType().f11485a, 0);
        GLES20.glFlush();
        companion.eglDestroyImageKHR(eglGetDisplay, eglCreateImageFromHardwareBuffer);
        int eglGetError = EGL14.eglGetError();
        if (eglGetError != 12288) {
            cj.d("TextureUpdater", null, new e(hardwareBuffer, eglGetError), 2);
            return false;
        }
        vyl.v(i);
        return true;
    }
}
