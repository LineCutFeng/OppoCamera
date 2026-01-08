package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;

/* compiled from: PhotoMenuGifActionRule.kt */
/* loaded from: classes8.dex */
public final class fag implements tv5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Continuation<Drawable> f4054a;

    public fag(SafeContinuation safeContinuation) {
        this.f4054a = safeContinuation;
    }

    @Override // com.oplus.aiunit.vision.tv5
    public final void a(Drawable drawable) {
        this.f4054a.resumeWith(Result.m99constructorimpl(drawable));
    }
}
