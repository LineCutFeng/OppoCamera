package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;

/* compiled from: DownloadProcessor.kt */
/* loaded from: classes9.dex */
public final class ot5<T> implements u3j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Continuation<pyi<tt7>> f8213a;

    public ot5(SafeContinuation safeContinuation) {
        this.f8213a = safeContinuation;
    }

    @Override // com.oplus.aiunit.vision.u3j
    public final void a(pyi<tt7> pyi) {
        this.f8213a.resumeWith(Result.m99constructorimpl(pyi));
    }
}
