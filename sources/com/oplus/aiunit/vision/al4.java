package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.opengl.GLU;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.hzl;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorSpaceFilter.kt */
/* loaded from: classes9.dex */
public abstract class al4 implements oaa {

    /* renamed from: a  reason: collision with root package name */
    public b f1971a;
    public c b;
    public final int[] c = new int[1];

    /* compiled from: ColorSpaceFilter.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @JvmStatic
        public static void a(String str) {
            Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
            int glGetError = GLES20.glGetError();
            if (glGetError != 0) {
                Throwable th = new Throwable();
                StringBuilder b = zm7.b(str, "  GL error: ");
                b.append(GLU.gluErrorString(glGetError));
                kg8.l("ColorSpaceFilter", 3, b.toString(), th);
            }
        }
    }

    /* compiled from: ColorSpaceFilter.kt */
    /* loaded from: classes9.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public int f1972a;
        public int b;
        public int c;
        public int d;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        public void a() {
            this.f1972a = GLES20.glGetUniformLocation(this.d, "vTexture");
            this.b = GLES20.glGetAttribLocation(this.d, "inputTextureCoordinate");
            this.c = GLES20.glGetAttribLocation(this.d, "vPosition");
        }

        public void b(j4a j4a) {
            Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j4a.getId());
            GLES20.glUniform1i(this.f1972a, 0);
        }

        public void c() {
            a6i a2 = a6i.c.a();
            al4 al4 = al4.this;
            String name = al4.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            this.d = a2.b(name, al4.b());
        }

        public final void d() {
            int i = this.c;
            FloatBuffer floatBuffer = r4k.f9274a;
            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) r4k.f9274a);
            GLES20.glVertexAttribPointer(this.b, 2, 5126, false, 8, (Buffer) r4k.b);
        }
    }

    /* compiled from: ColorSpaceFilter.kt */
    /* loaded from: classes9.dex */
    public final class c extends b {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
            super();
        }

        @Override // com.oplus.aiunit.vision.al4.b
        public final void a() {
            this.f1972a = GLES20.glGetUniformLocation(this.d, "vOesTexture");
            this.b = GLES20.glGetAttribLocation(this.d, "inputTextureCoordinate");
            this.c = GLES20.glGetAttribLocation(this.d, "vPosition");
        }

        @Override // com.oplus.aiunit.vision.al4.b
        public final void b(j4a j4a) {
            Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, j4a.getId());
            GLES20.glUniform1i(this.f1972a, 0);
        }

        @Override // com.oplus.aiunit.vision.al4.b
        public final void c() {
            a6i a2 = a6i.c.a();
            al4 al4 = al4.this;
            this.d = a2.b(al4.getClass().getName().concat(c.class.getName()), al4.c());
        }
    }

    @Override // com.oplus.aiunit.vision.oaa
    public final int a(GLCanvas gLCanvas, j4a j4a) {
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        ThreadLocal<hzl> threadLocal = hzl.c;
        hzl a2 = hzl.a.a();
        int j = j4a.j();
        int f = j4a.f();
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Integer remove = a2.f5301a.remove(j + " + " + f);
        if (remove == null) {
            int[] iArr = gLCanvas.n().f8946a;
            GLES20.glGenTextures(1, iArr, 0);
            pe8.q();
            remove = Integer.valueOf(iArr[0]);
            GLES20.glBindTexture(3553, remove.intValue());
            GLES20.glTexImage2D(3553, 0, 6408, j, f, 0, 6408, 5121, null);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
        }
        int intValue = remove.intValue();
        FloatBuffer floatBuffer = r4k.f9274a;
        int[] iArr2 = this.c;
        Intrinsics.checkNotNullParameter(iArr2, TypedValues.AttributesType.S_FRAME);
        a.a("bindFbo1..................");
        boolean z = true;
        GLES20.glGenFramebuffers(1, iArr2, 0);
        a.a("bindFbo2..................");
        GLES20.glBindFramebuffer(36160, iArr2[0]);
        a.a("bindFbo3..................");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, intValue, 0);
        a.a("bindFbo4.................." + intValue);
        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (glCheckFramebufferStatus != 36053) {
            StringBuilder a3 = be8.a("bindFBO: Buffer binding failed! status: ", glCheckFramebufferStatus, ", hex: ");
            a3.append(Integer.toHexString(glCheckFramebufferStatus));
            a3.append("glError: ");
            a3.append(GLU.gluErrorString(GLES20.glGetError()));
            kg8.e("ShaderHelper", a3.toString(), null);
            z = false;
        } else {
            kg8.e("ShaderHelper", "bindFBO: Buffer binding successful!", null);
        }
        if (z) {
            int[] iArr3 = new int[4];
            GLES20.glGetIntegerv(2978, iArr3, 0);
            boolean glIsEnabled = GLES20.glIsEnabled(3089);
            boolean glIsEnabled2 = GLES20.glIsEnabled(3042);
            GLES20.glViewport(0, 0, j4a.j(), j4a.f());
            GLES20.glDisable(3042);
            GLES20.glDisable(3089);
            if (j4a.getTarget() == 3553) {
                b bVar = this.f1971a;
                if (bVar == null) {
                    bVar = new b();
                    Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
                    Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
                    if (bVar.d == 0) {
                        bVar.c();
                    }
                    bVar.a();
                    GLES20.glUseProgram(bVar.d);
                    bVar.d();
                    bVar.b(j4a);
                    GLES20.glEnableVertexAttribArray(bVar.c);
                    GLES20.glEnableVertexAttribArray(bVar.b);
                    GLES20.glDrawArrays(5, 0, 4);
                    GLES20.glDisableVertexAttribArray(bVar.c);
                    GLES20.glDisableVertexAttribArray(bVar.b);
                }
                this.f1971a = bVar;
            } else {
                c cVar = this.b;
                if (cVar == null) {
                    cVar = new c();
                    Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
                    Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
                    if (cVar.d == 0) {
                        cVar.c();
                    }
                    cVar.a();
                    GLES20.glUseProgram(cVar.d);
                    cVar.d();
                    cVar.b(j4a);
                    GLES20.glEnableVertexAttribArray(cVar.c);
                    GLES20.glEnableVertexAttribArray(cVar.b);
                    GLES20.glDrawArrays(5, 0, 4);
                    GLES20.glDisableVertexAttribArray(cVar.c);
                    GLES20.glDisableVertexAttribArray(cVar.b);
                }
                this.b = cVar;
            }
            if (glIsEnabled) {
                GLES20.glEnable(3089);
            }
            if (glIsEnabled2) {
                GLES20.glEnable(3042);
            }
            GLES20.glViewport(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
            Intrinsics.checkNotNullParameter(iArr2, TypedValues.AttributesType.S_FRAME);
            GLES20.glDeleteFramebuffers(iArr2.length, iArr2, 0);
            GLES20.glBindFramebuffer(36160, 0);
            return intValue;
        }
        kg8.l("ColorSpaceFilter", 3, "bind fbo failed !", null);
        return -1;
    }

    public abstract String b();

    public abstract String c();
}
