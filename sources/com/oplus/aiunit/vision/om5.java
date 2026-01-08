package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tdj;

/* compiled from: DisputingDecisionInterceptor.java */
/* loaded from: classes11.dex */
public final class om5 implements w7b<ix2, String> {

    /* renamed from: a  reason: collision with root package name */
    public final gho f8114a;

    public om5(gho gho) {
        this.f8114a = gho;
    }

    @Override // com.oplus.aiunit.vision.w7b
    public final String a(tdj.b bVar) {
        boolean z;
        zm5 zm5;
        gho gho = this.f8114a;
        if (gho == null || !gho.f4592a) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            zm5 = new zm5(gho);
        } else {
            zm5 = new yvd(gho);
        }
        return zm5.a(bVar);
    }
}
