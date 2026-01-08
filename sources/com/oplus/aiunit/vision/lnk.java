package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.na1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TaskManagerExt.kt */
/* loaded from: classes10.dex */
public final class lnk implements na1.b<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Unit> f6846a;

    public lnk(tx8 tx8) {
        Intrinsics.checkNotNullParameter(tx8, "block");
        this.f6846a = tx8;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean a() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final Object b(na1.d dVar) {
        this.f6846a.invoke();
        return null;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean onRelease() {
        return true;
    }
}
