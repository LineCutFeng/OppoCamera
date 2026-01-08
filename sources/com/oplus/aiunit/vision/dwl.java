package com.oplus.aiunit.vision;

import com.oplus.anim.model.DocumentData;

/* compiled from: TextKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class dwl extends gfb<DocumentData> {
    @Override // com.oplus.aiunit.vision.pq1
    public final Object g(efb efb, float f) {
        T t;
        float f2;
        DocumentData documentData;
        a07<A> a07 = this.e;
        T t2 = efb.b;
        if (a07 != 0) {
            float f3 = efb.g;
            Float f4 = efb.h;
            if (f4 == null) {
                f2 = Float.MAX_VALUE;
            } else {
                f2 = f4.floatValue();
            }
            DocumentData documentData2 = (DocumentData) t2;
            T t3 = efb.c;
            if (t3 == 0) {
                documentData = documentData2;
            } else {
                documentData = (DocumentData) t3;
            }
            return (DocumentData) a07.b(f3, f2, documentData2, documentData, f, d(), this.d);
        } else if (f != 1.0f || (t = efb.c) == 0) {
            return (DocumentData) t2;
        } else {
            return (DocumentData) t;
        }
    }
}
