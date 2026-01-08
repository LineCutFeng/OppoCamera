package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaTypeInputEntry.kt */
/* loaded from: classes8.dex */
public final class dpc implements kda {

    /* renamed from: a  reason: collision with root package name */
    public int f3372a;
    public boolean b;
    public boolean c;
    public boolean d;

    public dpc() {
    }

    @Override // com.oplus.aiunit.vision.kda
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "order");
    }

    @Override // com.oplus.aiunit.vision.kda
    public final int d() {
        return this.f3372a;
    }

    @Override // com.oplus.aiunit.vision.kda
    public final String e() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.kda
    public final kda f(kda kda) {
        Intrinsics.checkNotNullParameter(null, "targetEntry");
        dpc dpc = new dpc();
        dpc.f3372a = this.f3372a;
        dpc.b = this.b;
        dpc.c = this.c;
        dpc.d = this.d;
        return dpc;
    }

    @Override // com.oplus.aiunit.vision.kda
    public final String getOrder() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.kda
    public final String[] getProjection() {
        return new String[0];
    }

    public dpc(int i) {
        this.f3372a = i;
    }
}
