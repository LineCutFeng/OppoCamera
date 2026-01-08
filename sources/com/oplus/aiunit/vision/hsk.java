package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.re8;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleReadyJobStrategy.kt */
/* loaded from: classes10.dex */
public final class hsk implements fja<re8.a<?>> {

    /* renamed from: a  reason: collision with root package name */
    public re8.a<?> f5213a;

    @Override // com.oplus.aiunit.vision.fja
    public final boolean a() {
        if (this.f5213a != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fja
    public final void b() {
        this.f5213a = null;
    }

    @Override // com.oplus.aiunit.vision.fja
    public final boolean c(re8.a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "job");
        if (!a() || !Intrinsics.areEqual(this.f5213a, aVar)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.fja
    public final void d(re8.a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "job");
        this.f5213a = aVar;
    }

    @Override // com.oplus.aiunit.vision.fja
    public final re8.a<?> e() {
        return this.f5213a;
    }

    @Override // com.oplus.aiunit.vision.fja
    public final void f() {
        this.f5213a = null;
    }
}
