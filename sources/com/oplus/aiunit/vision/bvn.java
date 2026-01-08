package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kx2;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class bvn implements kx2.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation<Pair<? extends con, String>> f2548a;

    public bvn(CancellableContinuationImpl cancellableContinuationImpl) {
        this.f2548a = cancellableContinuationImpl;
    }

    @Override // com.oplus.aiunit.vision.kx2.a
    public final void a(ix2 ix2, String str) {
        CancellableContinuation<Pair<? extends con, String>> cancellableContinuation = this.f2548a;
        if (cancellableContinuation.isActive()) {
            con g = gq1.g(ix2);
            Result.Companion companion = Result.Companion;
            cancellableContinuation.resumeWith(Result.m99constructorimpl(TuplesKt.to(g, str)));
        }
        rx2.a();
    }
}
