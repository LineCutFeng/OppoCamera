package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import com.oplus.aiunit.vision.dxi;
import com.oplus.aiunit.vision.sxi;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: GifSynthesisViewModel.kt */
/* loaded from: classes10.dex */
public final class k implements dxi {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation<sxi> f15296a;

    public k(CancellableContinuationImpl cancellableContinuationImpl) {
        this.f15296a = cancellableContinuationImpl;
    }

    @Override // com.oplus.aiunit.vision.dxi
    public final void a(sxi sxi) {
        this.f15296a.resumeWith(Result.m99constructorimpl(sxi));
    }
}
