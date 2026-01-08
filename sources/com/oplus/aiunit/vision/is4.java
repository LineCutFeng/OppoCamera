package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.mx0;
import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentAnimator.kt */
/* loaded from: classes9.dex */
public final class is4 extends hpm<CompoundMatrixProxy> {
    public final vpm x;
    public final AABBBox y = new AABBBox();
    public final RectF z = new RectF();
    public final String A = "ContentAnimator";
    public final RectF B = new RectF();
    public final RectF C = new RectF();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public is4(mx0.h hVar) {
        super(hVar);
        Intrinsics.checkNotNullParameter(hVar, "constraint");
        this.x = hVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.hpm
    public final CompoundMatrixProxy b(CompoundMatrixProxy compoundMatrixProxy) {
        Intrinsics.checkNotNullParameter(compoundMatrixProxy, "transformMatrix");
        return compoundMatrixProxy;
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final String g() {
        return this.A;
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final void k() {
        RectF rectF = this.z;
        vpm vpm = this.x;
        rectF.set(0.0f, 0.0f, (float) vpm.getContentSize().getWidth(), (float) vpm.getContentSize().getHeight());
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final void l() {
        RectF rectF = this.z;
        AABBBox aABBBox = this.y;
        aABBBox.set(rectF);
        aABBBox.mapByMatrix(this.c.getFinalMatrix());
        this.B.set(aABBBox.getOutBound());
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final void m() {
        RectF rectF = this.z;
        AABBBox aABBBox = this.y;
        aABBBox.set(rectF);
        aABBBox.mapByMatrix(this.d.getFinalMatrix());
        this.C.set(aABBBox.getOutBound());
    }
}
