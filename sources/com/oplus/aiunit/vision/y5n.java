package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.oplus.aiunit.vision.re8;

/* compiled from: UpdateBitmapForMosaicJob.java */
/* loaded from: classes10.dex */
public final class y5n implements re8.a {

    /* renamed from: a  reason: collision with root package name */
    public final gri f12419a;
    public final yyl b;
    public final Bitmap c;

    public y5n(yyl yyl, gri gri, Bitmap bitmap) {
        this.b = yyl;
        this.f12419a = gri;
        this.c = bitmap;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        Bitmap bitmap;
        gri gri = this.f12419a;
        if (gri == null || !gri.c || this.b == null || (bitmap = this.c) == null || bitmap.isRecycled()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.re8.a
    public final Object b(re8.c cVar) {
        if (cVar.b) {
            kg8.e("MosaicReUndoJob", "onRun, cancelled!", null);
            return null;
        }
        pe8 pe8 = cVar.d;
        if (pe8 == null) {
            kg8.K("MosaicReUndoJob", "onRun, canvas is null!", null);
            return null;
        }
        if (!this.b.g()) {
            this.b.n(pe8);
        }
        int c = this.b.c();
        if (c == 0) {
            kg8.K("MosaicReUndoJob", "onRun, Texture Id is invalid!", null);
            return null;
        }
        this.f12419a.getClass();
        if (c != 0) {
            this.f12419a.getClass();
            gri gri = this.f12419a;
            int f = this.b.f();
            int d = this.b.d();
            gri.getClass();
            try {
                gri.f4720a = f;
                gri.b = d;
            } catch (Exception e) {
                kg8.M("RenderEngine", e);
            }
            this.f12419a.getClass();
        }
        this.f12419a.getClass();
        int a2 = gri.a(this.c);
        if (a2 == 0) {
            kg8.K("MosaicReUndoJob", "onRun, Invalid paintTexture.", null);
            return null;
        }
        gri gri2 = this.f12419a;
        int i = gri2.d;
        if (i == 0) {
            i = pe8.M(gri2.f4720a, gri2.b);
            if (i == 0) {
                kg8.K("MosaicReUndoJob", "onRun, Invalid outputId.", null);
                return null;
            }
            this.f12419a.d = i;
        }
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        int[] iArr = new int[4];
        if (glIsEnabled) {
            try {
                GLES20.glDisable(3089);
                pe8.q();
            } catch (Throwable th) {
                GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
                pe8.q();
                if (glIsEnabled) {
                    GLES20.glEnable(3089);
                    pe8.q();
                }
                GLES20.glBlendFunc(1, 771);
                pe8.q();
                throw th;
            }
        }
        GLES20.glGetIntegerv(2978, iArr, 0);
        this.f12419a.getClass();
        this.f12419a.getClass();
        this.b.m(i);
        GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        pe8.q();
        if (glIsEnabled) {
            GLES20.glEnable(3089);
            pe8.q();
        }
        GLES20.glBlendFunc(1, 771);
        pe8.q();
        kg8.e("MosaicReUndoJob", "onRun, set brush paint texture: " + a2, null);
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return false;
    }
}
