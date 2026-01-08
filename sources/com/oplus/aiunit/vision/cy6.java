package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.EffectConfig;
import java.io.File;
import java.nio.Buffer;

/* compiled from: EffectRenderer.java */
/* loaded from: classes11.dex */
public final class cy6 extends np1 {
    public String m;
    public String n;
    public int o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public final String u;
    public EffectConfig v;
    public Bitmap w = null;
    public int x = 0;
    public int y = 0;
    public int z = 0;
    public int A = 0;
    public String B = null;
    public boolean C = true;

    public cy6(String str) {
        this.u = str;
        StringBuilder a2 = wdo.a(str);
        String str2 = File.separator;
        a2.append(str2);
        a2.append("fs.glsl");
        this.m = gq1.u(a2.toString());
        this.n = gq1.u(str + str2 + "vs.glsl");
        this.v = (EffectConfig) zdb.f12952a.fromJson(gq1.u(str + str2 + "config.json"), (Class<Object>) EffectConfig.class);
    }

    @Override // com.oplus.aiunit.vision.np1
    public final void b() {
        super.b();
        if (this.y > 0) {
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, this.y);
            GLES20.glUniform1i(this.x, 1);
        }
    }

    @Override // com.oplus.aiunit.vision.np1
    public final void c() {
        GLES20.glVertexAttribPointer(this.e, 2, 5126, false, 8, (Buffer) this.b);
        GLES20.glVertexAttribPointer(this.f, 2, 5126, false, 8, (Buffer) this.c);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.np1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
        // Method dump skipped, instructions count: 318
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cy6.e():void");
    }

    public final void f() {
        this.f7691a = gq1.c(this.n, this.m);
        kg8.d("EffectRenderer", "createProgram shader,  mVs:" + this.n);
        kg8.d("EffectRenderer", " createProgram shader, mFs:" + this.m);
        this.d = GLES20.glGetUniformLocation(this.f7691a, "videoTexture");
        this.o = GLES20.glGetUniformLocation(this.f7691a, "progress");
        this.p = GLES20.glGetUniformLocation(this.f7691a, "duration");
        this.q = GLES20.glGetUniformLocation(this.f7691a, "inputSize");
        this.r = GLES20.glGetUniformLocation(this.f7691a, "contentPos");
        this.x = GLES20.glGetUniformLocation(this.f7691a, "inputTexture");
        this.e = GLES20.glGetAttribLocation(this.f7691a, "posAttr");
        this.f = GLES20.glGetAttribLocation(this.f7691a, "texCoordAttr");
        this.b = wy7.f11906a;
        this.c = wy7.b;
    }
}
