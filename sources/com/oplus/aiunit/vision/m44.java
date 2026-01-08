package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.rw3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SolutionManager.kt */
/* loaded from: classes8.dex */
public final class m44 implements a0l {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super d0l, Unit> f7030a;
    public Function1<? super szk, Unit> b;
    public Function1<? super szk, Unit> c;
    public Function1<? super szk, Unit> d;

    public m44(int i) {
        i44 i44 = i44.INSTANCE;
        j44 j44 = j44.INSTANCE;
        k44 k44 = k44.INSTANCE;
        l44 l44 = l44.INSTANCE;
        Intrinsics.checkNotNullParameter(i44, "onSolutionsLoaded");
        Intrinsics.checkNotNullParameter(j44, "onSolutionLoading");
        Intrinsics.checkNotNullParameter(k44, "onSolutionLoaded");
        Intrinsics.checkNotNullParameter(l44, "onSolutionExposed");
        this.f7030a = i44;
        this.b = j44;
        this.c = k44;
        this.d = l44;
    }

    @Override // com.oplus.aiunit.vision.a0l
    public final void a(rw3.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.d = dVar;
    }

    @Override // com.oplus.aiunit.vision.a0l
    public final void b(rw3.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f7030a = aVar;
    }

    @Override // com.oplus.aiunit.vision.a0l
    public final void c(rw3.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.b = bVar;
    }

    @Override // com.oplus.aiunit.vision.a0l
    public final void d(rw3.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.c = cVar;
    }
}
