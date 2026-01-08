package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.pictureeditorpage.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClipSheet.java */
/* loaded from: classes10.dex */
public final class tc3 extends ljk {
    public boolean r = false;

    public tc3() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        this.r = a0();
        return super.L(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.oplus.aiunit.vision.ip9] */
    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        Matrix matrix;
        RectF rectF;
        yyl yyl = this.c.b.e;
        Pose pose = null;
        if (yyl == null) {
            kg8.K("ClipSheet", "saveInternal, texture is null!", null);
            q(bVar, false);
            return 2;
        }
        rc3 rc3 = new rc3(this);
        orf orf = this.m;
        if (orf == null) {
            kg8.K("ClipSheet", "[createClipAndRotateProxy] scenes is null", null);
        } else {
            fq9 fq9 = (fq9) orf.b(Scene.HDR_IMAGE);
            if (fq9 == null || !fq9.isActive()) {
                kg8.e("ClipSheet", "[createClipAndRotateProxy] localHdrEditScene is null, localhdr edit maybe not support localhdr edit", null);
            } else {
                kr9 kr9 = (kr9) fq9.w.getValue();
                kr9.getClass();
                Intrinsics.checkNotNullParameter(rc3, "subject");
                rc3 = new ip9(kr9.f6441a, kr9.b, rc3);
            }
        }
        cy8 cy8 = this.d.A;
        if (cy8 != null) {
            synchronized (cy8) {
                cy8.h.makeFinalMatrix(cy8.r(), cy8.s());
                matrix = cy8.h.getFinalMatrix();
            }
        } else {
            matrix = null;
        }
        cy8 cy82 = this.d.A;
        if (cy82 != null) {
            synchronized (cy82) {
                rectF = cy82.p;
            }
        } else {
            rectF = null;
        }
        cy8 cy83 = this.d.A;
        if (cy83 != null) {
            synchronized (cy83) {
                pose = cy83.j;
            }
        }
        if (rc3.a(yyl, matrix, rectF, pose, new th1(1, this, bVar))) {
            return 0;
        }
        q(bVar, false);
        return 6;
    }

    public final boolean a0() {
        boolean z;
        boolean z2;
        cy8 cy8 = this.d.A;
        if (cy8 == null || !cy8.C()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        cy8 cy82 = this.d.A;
        if (cy82 == null || !cy82.z()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void q(zd6.b bVar, boolean z) {
        this.d.U(false);
        super.q(bVar, z);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "ClipSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        if (this.r || a0()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
