package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import com.oplus.aiunit.vision.mx0;
import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ClipRectAnimator.kt */
@SourceDebugExtension({"SMAP\nClipRectAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipRectAnimator.kt\ncom/oplus/gallery/foundation/ui/animationcontrol/animator/ClipRectAnimator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
/* loaded from: classes9.dex */
public final class oc3 extends hpm<RectF> {
    public final vpm x;
    public final AABBBox y = new AABBBox();
    public final RectF z = new RectF();
    public final String A = "ClipRectAnimator";
    public final RectF B = new RectF();
    public final RectF C = new RectF();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oc3(mx0.h hVar) {
        super(hVar);
        Intrinsics.checkNotNullParameter(hVar, "constraint");
        this.x = hVar;
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final String g() {
        return this.A;
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final void k() {
        RectF rectF = this.z;
        CompoundMatrixProxy compoundMatrixProxy = new CompoundMatrixProxy();
        this.e.affine(compoundMatrixProxy);
        Unit unit = Unit.INSTANCE;
        rectF.set(b(compoundMatrixProxy));
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final void l() {
        this.B.set(b(this.c));
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final void m() {
        this.C.set(b(this.d));
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final void t() {
        RectF a2 = a();
        vpm vpm = this.x;
        Size contentSize = vpm.getContentSize();
        boolean isEmpty = a2.isEmpty();
        String str = this.A;
        if (isEmpty || contentSize.getWidth() <= 0 || contentSize.getHeight() <= 0) {
            kg8.b(str, 3, "[updateDefaultPose] can't update default pose because constraint is invalid");
            return;
        }
        RectF a3 = vpm.a();
        if (a3 == null) {
            a3 = new RectF(0.0f, 0.0f, (float) contentSize.getWidth(), (float) contentSize.getHeight());
        }
        float f = a2.left - a3.left;
        float f2 = a2.top - a3.top;
        float height = a2.height() / a3.height();
        CompoundMatrixProxy compoundMatrixProxy = this.b;
        compoundMatrixProxy.reset();
        compoundMatrixProxy.translate(f, f2);
        compoundMatrixProxy.scale(a2.width() / a3.width(), height, 1.0f);
        Pose pose = this.e;
        pose.apply(compoundMatrixProxy);
        kg8.b(str, 5, "[updateDefaultPose] defaultPose:" + pose);
    }

    /* renamed from: u */
    public final RectF b(CompoundMatrixProxy compoundMatrixProxy) {
        Intrinsics.checkNotNullParameter(compoundMatrixProxy, "transformMatrix");
        RectF rectF = this.n;
        AABBBox aABBBox = this.y;
        aABBBox.set(rectF);
        aABBBox.mapByMatrix(compoundMatrixProxy);
        RectF outBound = aABBBox.getOutBound();
        Intrinsics.checkNotNullExpressionValue(outBound, "getOutBound(...)");
        return outBound;
    }

    public final void v(float f, float f2, float f3) {
        boolean z;
        boolean z2 = true;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            CompoundMatrixProxy compoundMatrixProxy = this.b;
            compoundMatrixProxy.reset();
            compoundMatrixProxy.rotate(f, f2, f3);
            this.d.postConcat(compoundMatrixProxy);
            j();
        }
        if (this.g.getDegree() != 0.0f) {
            z2 = false;
        }
        if (!z2) {
            RectF rectF = this.z;
            if (!rectF.isEmpty()) {
                RectF rectF2 = this.C;
                float centerX = rectF2.centerX() - rectF.centerX();
                float centerY = rectF2.centerY() - rectF.centerY();
                float centerX2 = rectF2.centerX();
                float centerY2 = rectF2.centerY();
                n();
                s(centerX, centerY, 0.0f);
                q(rectF2.width() / rectF.width(), rectF2.height() / rectF.height(), 1.0f, centerX2, centerY2);
            }
        }
    }
}
