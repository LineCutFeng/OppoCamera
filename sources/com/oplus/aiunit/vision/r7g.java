package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class r7g implements tv5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Continuation<Drawable> f9310a;

    public r7g(SafeContinuation safeContinuation) {
        this.f9310a = safeContinuation;
    }

    @Override // com.oplus.aiunit.vision.tv5
    public final void a(Drawable drawable) {
        this.f9310a.resumeWith(Result.m99constructorimpl(drawable));
    }
}
