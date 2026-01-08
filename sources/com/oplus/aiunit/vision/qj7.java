package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IExport.kt */
/* loaded from: classes10.dex */
public final class qj7 implements x9a {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<Integer, Unit> f9021a;
    public final Function1<Boolean, Unit> b;

    public qj7(int i) {
        oj7 oj7 = oj7.INSTANCE;
        pj7 pj7 = pj7.INSTANCE;
        Intrinsics.checkNotNullParameter(oj7, "onProgress");
        Intrinsics.checkNotNullParameter(pj7, "onComplete");
        this.f9021a = oj7;
        this.b = pj7;
    }

    @Override // com.oplus.aiunit.vision.x9a
    public final void a(boolean z) {
        this.b.invoke(Boolean.valueOf(z));
    }

    @Override // com.oplus.aiunit.vision.x9a
    public final void onProgress(int i) {
        this.f9021a.invoke(Integer.valueOf(i));
    }
}
