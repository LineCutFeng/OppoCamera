package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GLFramebuffer.kt */
/* loaded from: classes9.dex */
public final class cf8 {

    /* renamed from: a  reason: collision with root package name */
    public int f2771a;

    /* compiled from: GLFramebuffer.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $status;
        final /* synthetic */ String $tag;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, String str) {
            super(0);
            this.$status = i;
            this.$tag = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[bufferTexture2D], gpuFrame isValid = " + this.$status + " and from " + this.$tag;
        }
    }

    public cf8() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        this.f2771a = iArr[0];
        GlUtil.a();
    }

    public static void b(int i, String str) {
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (glCheckFramebufferStatus != 36053) {
            kg8.s("Editor#Framebuffer", 3, null, new a(glCheckFramebufferStatus, str), 4);
        }
        GlUtil.a();
    }

    public static void d() {
        GLES20.glBindFramebuffer(36160, 0);
        GlUtil.a();
    }

    public final void a() {
        GLES20.glBindFramebuffer(36160, this.f2771a);
        GlUtil.a();
    }

    public final void c() {
        GLES20.glDeleteFramebuffers(1, new int[]{this.f2771a}, 0);
        GlUtil.a();
    }
}
