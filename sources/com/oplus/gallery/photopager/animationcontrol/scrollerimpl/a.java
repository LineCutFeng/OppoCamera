package com.oplus.gallery.photopager.animationcontrol.scrollerimpl;

import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.qc2;
import com.oplus.aiunit.vision.ygc;
import com.oplus.gallery.photopager.animationcontrol.scrollerimpl.BoundingBox;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ProjectionBoundBox.kt */
@SourceDebugExtension({"SMAP\nProjectionBoundBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProjectionBoundBox.kt\ncom/oplus/gallery/photopager/animationcontrol/scrollerimpl/AlignedAxisBoundingBox\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,551:1\n1#2:552\n*E\n"})
/* loaded from: classes10.dex */
public final class a extends BoundingBox {
    public final C0973a h = new C0973a();

    /* compiled from: ProjectionBoundBox.kt */
    /* renamed from: com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0973a extends b {
        public final Pair<Float, Float> n(BoundingBox.Axis axis) {
            Intrinsics.checkNotNullParameter(axis, "axis");
            Intrinsics.checkNotNullParameter(axis, "axis");
            int indicator = BoundingBox.Boundary.LEFT.getIndicator();
            int indicator2 = BoundingBox.Boundary.RIGHT.getIndicator();
            float f = Float.POSITIVE_INFINITY;
            float f2 = Float.NEGATIVE_INFINITY;
            if (indicator <= indicator2) {
                while (true) {
                    int indicator3 = BoundingBox.Boundary.TOP.getIndicator();
                    int indicator4 = BoundingBox.Boundary.BOTTOM.getIndicator();
                    if (indicator3 <= indicator4) {
                        while (true) {
                            int indicator5 = BoundingBox.Boundary.FRONT.getIndicator();
                            int indicator6 = BoundingBox.Boundary.BACK.getIndicator();
                            if (indicator5 <= indicator6) {
                                while (true) {
                                    float f3 = this.b[BoundingBox.b(BoundingBox.d(indicator), BoundingBox.e(indicator3), BoundingBox.c(indicator5), axis)];
                                    f = Math.min(f3, f);
                                    f2 = Math.max(f3, f2);
                                    if (indicator5 == indicator6) {
                                        break;
                                    }
                                    indicator5++;
                                }
                            }
                            if (indicator3 == indicator4) {
                                break;
                            }
                            indicator3++;
                        }
                    }
                    if (indicator == indicator2) {
                        break;
                    }
                    indicator++;
                }
            }
            return TuplesKt.to(Float.valueOf(f), Float.valueOf(f2));
        }
    }

    @Override // com.oplus.gallery.photopager.animationcontrol.scrollerimpl.BoundingBox
    public final void k(float f, float f2) {
        this.h.k(f, f2);
        super.k(f, f2);
    }

    @Override // com.oplus.gallery.photopager.animationcontrol.scrollerimpl.BoundingBox
    public final void l(ygc ygc) {
        Intrinsics.checkNotNullParameter(ygc, "matrix");
        C0973a aVar = this.h;
        aVar.l(ygc);
        Pair<Float, Float> n = aVar.n(BoundingBox.Axis.X);
        float floatValue = n.component1().floatValue();
        float floatValue2 = n.component2().floatValue();
        Pair<Float, Float> n2 = aVar.n(BoundingBox.Axis.Y);
        float floatValue3 = n2.component1().floatValue();
        float floatValue4 = n2.component2().floatValue();
        Pair<Float, Float> n3 = aVar.n(BoundingBox.Axis.Z);
        Pair[] pairArr = {TuplesKt.to(BoundingBox.Boundary.LEFT, Float.valueOf(floatValue)), TuplesKt.to(BoundingBox.Boundary.RIGHT, Float.valueOf(floatValue2)), TuplesKt.to(BoundingBox.Boundary.TOP, Float.valueOf(floatValue3)), TuplesKt.to(BoundingBox.Boundary.BOTTOM, Float.valueOf(floatValue4)), TuplesKt.to(BoundingBox.Boundary.FRONT, Float.valueOf(n3.component1().floatValue())), TuplesKt.to(BoundingBox.Boundary.BACK, Float.valueOf(n3.component2().floatValue()))};
        Intrinsics.checkNotNullParameter(pairArr, "boundaryValues");
        for (int i = 0; i < 6; i++) {
            Pair pair = pairArr[i];
            BoundingBox.f((BoundingBox.Boundary) pair.component1(), new qc2(this, ((Number) pair.component2()).floatValue()));
        }
        this.f15188a = true;
    }

    public final String toString() {
        float h = h();
        float i = i();
        float j = j();
        float g = g();
        StringBuilder a2 = d0f.a("AABB[box: (", h, ", ", j, " - ");
        a2.append(i);
        a2.append(", ");
        a2.append(g);
        a2.append("), size: (");
        a2.append(i - h);
        a2.append(", ");
        a2.append(g - j);
        a2.append(")]");
        return a2.toString();
    }
}
