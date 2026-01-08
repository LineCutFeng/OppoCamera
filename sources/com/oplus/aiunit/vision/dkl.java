package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SupportMediaInputEntry.kt */
/* loaded from: classes9.dex */
public final class dkl implements kda {

    /* renamed from: a  reason: collision with root package name */
    public int f3316a;

    public dkl() {
    }

    @Override // com.oplus.aiunit.vision.kda
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "order");
    }

    @Override // com.oplus.aiunit.vision.kda
    public final int d() {
        return this.f3316a;
    }

    @Override // com.oplus.aiunit.vision.kda
    public final String e() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.kda
    public final kda f(kda kda) {
        Intrinsics.checkNotNullParameter(null, "targetEntry");
        dkl dkl = new dkl();
        dkl.f3316a = this.f3316a;
        return dkl;
    }

    @Override // com.oplus.aiunit.vision.kda
    public final String getOrder() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.kda
    public final String[] getProjection() {
        return new String[0];
    }

    public dkl(int i) {
        this.f3316a = i;
    }
}
