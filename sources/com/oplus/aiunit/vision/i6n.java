package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.oplus.aiunit.vision.re8;

/* compiled from: UpdateTextureTask.java */
/* loaded from: classes10.dex */
public final class i6n implements re8.a<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final yyl f5374a;
    public final Bitmap b;

    public i6n(yyl yyl, Bitmap bitmap) {
        this.f5374a = yyl;
        this.b = bitmap;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        yyl yyl;
        if (this.b == null || (yyl = this.f5374a) == null || !yyl.g()) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public final yyl b(re8.b bVar) {
        re8.c cVar = (re8.c) bVar;
        if (cVar.b) {
            kg8.e("UpdateTextureTask", "onRun, cancelled!", null);
            return null;
        }
        pe8 pe8 = cVar.d;
        if (pe8 == null) {
            kg8.K("UpdateTextureTask", "onRun, canvas is null!", null);
            return null;
        }
        int e = this.f5374a.e();
        if (e == 0) {
            kg8.K("UpdateTextureTask", "onRun, id is invalid!", null);
            return null;
        } else if (this.f5374a.h() || (e = pe8.M(this.f5374a.f(), this.f5374a.d())) != 0) {
            sum.a("onRun, updateTexture: ", e, "UpdateTextureTask", null);
            if (!(this.b.getWidth() == this.f5374a.f() && this.b.getHeight() == this.f5374a.d())) {
                this.f5374a.l(this.b);
                pe8.c0(e, this.b.getWidth(), this.b.getHeight());
            }
            Bitmap bitmap = this.b;
            GLES20.glBindTexture(3553, e);
            pe8.q();
            GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap);
            GLES20.glBindTexture(3553, 0);
            pe8.q();
            boolean m = this.f5374a.m(e);
            this.f5374a.f12773a.j = this.b.getColorSpace();
            if (!m && !this.f5374a.h()) {
                pe8.f(e);
                kg8.K("UpdateTextureTask", "onRun, update id failed!", null);
            }
            return this.f5374a;
        } else {
            kg8.K("UpdateTextureTask", "onRun, genTexture id is invalid!", null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return false;
    }
}
