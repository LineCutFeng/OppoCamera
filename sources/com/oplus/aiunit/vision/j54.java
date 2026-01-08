package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EntitySceneScope.kt */
/* loaded from: classes8.dex */
public final class j54 implements qb7 {

    /* renamed from: a  reason: collision with root package name */
    public final vy9 f5754a;
    public final String b = "";

    public j54(vy9 vy9) {
        Intrinsics.checkNotNullParameter(vy9, "hierarchy");
        this.f5754a = vy9;
    }

    @Override // com.oplus.aiunit.vision.qb7
    public final ra7 d(y06 y06, String str, Function2<? super va7, ? super ra7, Unit> function2) {
        Intrinsics.checkNotNullParameter(y06, "<this>");
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(function2, "configScope");
        return this.f5754a.b(str, this.b, function2);
    }
}
