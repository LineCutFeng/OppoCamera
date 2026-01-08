package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class fs3 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4260a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fs3(Object obj, int i) {
        this.f4260a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f4260a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return lda.b("waitForClearSyncInfoLocked start where=", (String) obj);
            default:
                hta hta = (hta) obj;
                Object obj2 = fp7.u;
                return "loopScanUpdateInvisibleFace, feature.mThumbWidth = " + hta.d + ", feature.mThumbHeight = " + hta.e + ", feature.faceRect = " + hta.c.b;
        }
    }
}
