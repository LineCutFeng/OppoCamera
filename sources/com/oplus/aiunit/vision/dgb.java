package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import retrofit2.HttpException;

/* compiled from: KotlinExtensions.kt */
/* loaded from: classes3.dex */
public final class dgb implements ax2<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation f3260a;

    public dgb(CancellableContinuationImpl cancellableContinuationImpl) {
        this.f3260a = cancellableContinuationImpl;
    }

    @Override // com.oplus.aiunit.vision.ax2
    public final void onFailure(xv2<Object> xv2, Throwable th) {
        Intrinsics.checkParameterIsNotNull(xv2, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkParameterIsNotNull(th, "t");
        Result.Companion companion = Result.Companion;
        this.f3260a.resumeWith(Result.m99constructorimpl(ResultKt.createFailure(th)));
    }

    @Override // com.oplus.aiunit.vision.ax2
    public final void onResponse(xv2<Object> xv2, nyi<Object> nyi) {
        Intrinsics.checkParameterIsNotNull(xv2, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkParameterIsNotNull(nyi, "response");
        boolean b = nyi.b();
        CancellableContinuation cancellableContinuation = this.f3260a;
        if (b) {
            cancellableContinuation.resumeWith(Result.m99constructorimpl(nyi.b));
            return;
        }
        HttpException httpException = new HttpException(nyi);
        Result.Companion companion = Result.Companion;
        cancellableContinuation.resumeWith(Result.m99constructorimpl(ResultKt.createFailure(httpException)));
    }
}
