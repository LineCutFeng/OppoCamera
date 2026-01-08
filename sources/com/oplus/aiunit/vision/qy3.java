package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uw3;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfigEventPort.kt */
/* loaded from: classes8.dex */
public final class qy3 implements zx6 {

    /* renamed from: a  reason: collision with root package name */
    public Function2<? super i06, ? super i06, Unit> f9208a;
    public Function2<? super Boolean, ? super Boolean, Unit> b;

    @Override // com.oplus.aiunit.vision.zx6
    public final void a(uw3.f.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.b = aVar;
    }

    @Override // com.oplus.aiunit.vision.zx6
    public final void b(uw3.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.f9208a = bVar;
    }

    public final void c(uw3.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "scope");
        fVar.invoke((uw3.f) this);
    }
}
