package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: EditorIntroActivity.kt */
/* loaded from: classes11.dex */
public final class xk6 implements jla {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation f12154a;

    public xk6(CancellableContinuationImpl cancellableContinuationImpl) {
        this.f12154a = cancellableContinuationImpl;
    }

    @Override // com.oplus.aiunit.vision.jla
    public final void a(long j) {
        CancellableContinuation cancellableContinuation = this.f12154a;
        if (cancellableContinuation.isActive()) {
            cancellableContinuation.resumeWith(Result.m99constructorimpl(null));
        }
    }
}
