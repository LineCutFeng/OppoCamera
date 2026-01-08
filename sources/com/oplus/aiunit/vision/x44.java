package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Entity.kt */
/* loaded from: classes8.dex */
public final class x44 implements ra7 {

    /* renamed from: a  reason: collision with root package name */
    public final vy9 f11964a;
    public final y44 b;

    public x44(vy9 vy9, y44 y44) {
        Intrinsics.checkNotNullParameter(vy9, "hierarchy");
        Intrinsics.checkNotNullParameter(y44, "config");
        this.f11964a = vy9;
        this.b = y44;
    }

    @Override // com.oplus.aiunit.vision.ra7
    public final Set<String> getChildren() {
        return this.b.c;
    }

    @Override // com.oplus.aiunit.vision.ra7
    public final String getName() {
        return this.b.f12396a;
    }

    @Override // com.oplus.aiunit.vision.ra7
    public final String getParent() {
        return this.b.b;
    }

    public final String toString() {
        return this.b.f12396a;
    }
}
