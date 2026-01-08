package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: KotlinExtensions.kt */
/* loaded from: classes3.dex */
public final class fgb implements ax2<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation f4121a;

    public fgb(CancellableContinuationImpl cancellableContinuationImpl) {
        this.f4121a = cancellableContinuationImpl;
    }

    @Override // com.oplus.aiunit.vision.ax2
    public final void onFailure(xv2<Object> xv2, Throwable th) {
        Intrinsics.checkParameterIsNotNull(xv2, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkParameterIsNotNull(th, "t");
        Result.Companion companion = Result.Companion;
        this.f4121a.resumeWith(Result.m99constructorimpl(ResultKt.createFailure(th)));
    }

    @Override // com.oplus.aiunit.vision.ax2
    public final void onResponse(xv2<Object> xv2, nyi<Object> nyi) {
        Intrinsics.checkParameterIsNotNull(xv2, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkParameterIsNotNull(nyi, "response");
        this.f4121a.resumeWith(Result.m99constructorimpl(nyi));
    }
}
