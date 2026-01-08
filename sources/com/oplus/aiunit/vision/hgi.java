package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.opengl.GLES20;
import android.util.ArraySet;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.tbluniformeditor.common.opengl2.GlUtil;
import com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RealTexture.kt */
@SourceDebugExtension({"SMAP\nRealTexture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealTexture.kt\ncom/oplus/tbluniformeditor/common/opengl2/texture/RealTexture\n+ 2 GlProgram.kt\ncom/oplus/tbluniformeditor/common/opengl2/program/GlProgramKt\n*L\n1#1,237:1\n518#2:238\n*S KotlinDebug\n*F\n+ 1 RealTexture.kt\ncom/oplus/tbluniformeditor/common/opengl2/texture/RealTexture\n*L\n69#1:238\n*E\n"})
/* loaded from: classes12.dex */
public final class hgi implements joa {
    public static final a i = new a();
    public static final b j = new b();

    /* renamed from: a  reason: collision with root package name */
    public final nvl f5059a;
    public final String b = Thread.currentThread().getName();
    public boolean c = true;
    public int d;
    public final int e;
    public final int f;
    public final TexConfig g;
    public final int h;

    /* compiled from: RealTexture.kt */
    /* loaded from: classes12.dex */
    public static final class a extends ThreadLocal<meb<nvl, hgi>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final meb<nvl, hgi> initialValue() {
            cj0.c("RealTexture", "initialValue: cachePool");
            return new meb<>(10, cgi.INSTANCE);
        }
    }

    /* compiled from: RealTexture.kt */
    /* loaded from: classes12.dex */
    public static final class b extends ThreadLocal<ArraySet<hgi>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final ArraySet<hgi> initialValue() {
            cj0.c("RealTexture", "initialValue: texRefs");
            return new ArraySet<>();
        }
    }

    public hgi(nvl nvl) {
        Intrinsics.checkNotNullParameter(nvl, "texKey");
        this.f5059a = nvl;
        this.d = nvl.e;
        this.e = nvl.f7795a;
        this.f = nvl.b;
        TexConfig texConfig = nvl.c;
        this.g = texConfig;
        this.h = nvl.d;
        texConfig.getByteSize();
    }

    @Override // com.oplus.aiunit.vision.lka
    public final void a() {
        if (!this.c) {
            cj0.c("RealTexture", "recycle: this texture has been recycled.");
            return;
        }
        meb<nvl, hgi> meb = i.get();
        Intrinsics.checkNotNull(meb);
        meb.b(this.f5059a, this);
        Intrinsics.checkNotNullParameter(this, "realTex");
        ArraySet<hgi> arraySet = j.get();
        Intrinsics.checkNotNull(arraySet);
        arraySet.remove(this);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005e A[FALL_THROUGH, PHI: r3 
      PHI: (r3v1 int) = (r3v0 int), (r3v2 int) binds: [B:24:0x0057, B:26:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0065  */
    @Override // com.oplus.aiunit.vision.joa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(boolean r15) {
        /*
            r14 = this;
            int r15 = r14.d
            if (r15 == 0) goto L_0x0009
            r14.d()
            goto L_0x008b
        L_0x0009:
            r15 = 1
            int[] r0 = new int[r15]
            r1 = 0
            android.opengl.GLES20.glGenTextures(r15, r0, r1)
            r15 = r0[r1]
            r14.d = r15
            r14.d()
            com.oplus.tbluniformeditor.common.opengl2.GlUtil.a()
            r15 = 3553(0xde1, float:4.979E-42)
            int r0 = r14.h
            if (r0 != r15) goto L_0x008b
            com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig r15 = r14.g
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig r1 = com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig.ALPHA_8
            r2 = -1
            r3 = 6408(0x1908, float:8.98E-42)
            if (r15 != r1) goto L_0x0032
            r4 = 33321(0x8229, float:4.6693E-41)
            goto L_0x004c
        L_0x0032:
            com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig r4 = com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig.RGB_565
            if (r15 != r4) goto L_0x0037
            goto L_0x003b
        L_0x0037:
            com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig r4 = com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig.ARGB_8888
            if (r15 != r4) goto L_0x003d
        L_0x003b:
            r7 = r3
            goto L_0x004f
        L_0x003d:
            com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig r4 = com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig.RGBA_F16
            if (r15 != r4) goto L_0x0045
            r4 = 34842(0x881a, float:4.8824E-41)
            goto L_0x004c
        L_0x0045:
            com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig r4 = com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig.RGBA_1010102
            if (r15 != r4) goto L_0x004e
            r4 = 32857(0x8059, float:4.6042E-41)
        L_0x004c:
            r7 = r4
            goto L_0x004f
        L_0x004e:
            r7 = r2
        L_0x004f:
            int r5 = r14.h
            r6 = 0
            int r8 = r14.e
            int r9 = r14.f
            r10 = 0
            switch(r7) {
                case 32857: goto L_0x005e;
                case 33321: goto L_0x005c;
                case 34842: goto L_0x005e;
                case 35907: goto L_0x005e;
                default: goto L_0x005a;
            }
        L_0x005a:
            r11 = r7
            goto L_0x005f
        L_0x005c:
            r3 = 6403(0x1903, float:8.973E-42)
        L_0x005e:
            r11 = r3
        L_0x005f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            if (r15 != r1) goto L_0x0065
            goto L_0x0072
        L_0x0065:
            com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig r14 = com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig.RGB_565
            if (r15 != r14) goto L_0x006e
            r2 = 33635(0x8363, float:4.7133E-41)
        L_0x006c:
            r12 = r2
            goto L_0x0084
        L_0x006e:
            com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig r14 = com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig.ARGB_8888
            if (r15 != r14) goto L_0x0075
        L_0x0072:
            r2 = 5121(0x1401, float:7.176E-42)
            goto L_0x006c
        L_0x0075:
            com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig r14 = com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig.RGBA_F16
            if (r15 != r14) goto L_0x007c
            r2 = 5131(0x140b, float:7.19E-42)
            goto L_0x006c
        L_0x007c:
            com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig r14 = com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig.RGBA_1010102
            if (r15 != r14) goto L_0x006c
            r2 = 33640(0x8368, float:4.714E-41)
            goto L_0x006c
        L_0x0084:
            r13 = 0
            android.opengl.GLES20.glTexImage2D(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            com.oplus.tbluniformeditor.common.opengl2.GlUtil.a()
        L_0x008b:
            android.opengl.GLES20.glFlush()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hgi.b(boolean):void");
    }

    @Override // com.oplus.aiunit.vision.joa
    public final void c() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.h, this.d);
        GlUtil.a();
    }

    public final void d() {
        int i2 = this.d;
        int i3 = this.h;
        GLES20.glBindTexture(i3, i2);
        GlUtil.a();
        GLES20.glTexParameteri(i3, 10241, 9729);
        GLES20.glTexParameteri(i3, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glTexParameteri(i3, 10242, 33071);
        GLES20.glTexParameteri(i3, 10243, 33071);
    }

    @Override // com.oplus.aiunit.vision.joa
    public final ColorSpace g() {
        throw new IllegalArgumentException("RealTexture cannot call is field!");
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int getHeight() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final TexConfig getTexConfig() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int getTextureId() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int getWidth() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final float h() {
        throw new IllegalArgumentException("RealTexture cannot call is field!");
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int l() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.nja
    public final void recycle() {
        if (!this.c) {
            cj0.c("RealTexture", "recycle: this texture has been recycled.");
            return;
        }
        GLES20.glDeleteTextures(1, new int[]{this.d}, 0);
        cj0.c("RealTexture", "recycle: texture:" + this);
        this.c = false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RealTexture(texKey=");
        sb.append(this.f5059a);
        sb.append(", threadName=");
        sb.append(this.b);
        sb.append(", canUse=");
        sb.append(this.c);
        sb.append(", textureId=");
        return kj1.a(sb, this.d, ')');
    }
}
