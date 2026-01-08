package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsParameter.kt */
/* loaded from: classes4.dex */
public abstract class go<T> implements zha<T> {

    /* renamed from: a  reason: collision with root package name */
    public final vre<T> f4671a;
    public final zoa b;
    public T c;

    public go(vre<T> vre, zoa zoa) {
        Intrinsics.checkNotNullParameter(vre, "param");
        Intrinsics.checkNotNullParameter(zoa, IndexProtocol.METHOD_UPDATE);
        this.f4671a = vre;
        this.b = zoa;
        this.c = vre.b;
    }

    public final void b(T t) {
        if (!Intrinsics.areEqual(this.c, t)) {
            this.c = t;
            String str = this.f4671a.f11385a;
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.Any");
            this.b.a(t, str);
        }
    }

    @Override // com.oplus.aiunit.vision.zha
    public final T getValue() {
        return this.c;
    }
}
