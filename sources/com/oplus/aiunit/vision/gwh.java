package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PriorityMaskContent.kt */
/* loaded from: classes8.dex */
public final class gwh implements y9c {

    /* renamed from: a  reason: collision with root package name */
    public final y9c f4820a;
    public final y9c b;

    public gwh(rj9 rj9, y9c y9c) {
        Intrinsics.checkNotNullParameter(rj9, "highPriorityMaskContent");
        Intrinsics.checkNotNullParameter(y9c, "lowPriorityMaskContent");
        this.f4820a = rj9;
        this.b = y9c;
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final int B4() {
        return this.f4820a.B4();
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final int Q1(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return this.f4820a.Q1(str);
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final String a3(float f, float f2) {
        String a3 = this.f4820a.a3(f, f2);
        if (a3 == null) {
            return this.b.a3(f, f2);
        }
        return a3;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f4820a.close();
        this.b.close();
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final asi n1() {
        return this.f4820a.n1();
    }
}
