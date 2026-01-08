package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuation;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class te4 extends Lambda implements Function1<uih, Unit> {
    final /* synthetic */ CancellableContinuation<uih> $continuation;
    final /* synthetic */ AtomicBoolean $isResumed;

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ CancellableContinuation<uih> $continuation;
        final /* synthetic */ uih $popoutOutput;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super com.oplus.aiunit.vision.uih> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uih uih, CancellableContinuation<? super uih> cancellableContinuation) {
            super(0);
            this.$popoutOutput = uih;
            this.$continuation = cancellableContinuation;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fetchLivePhotoPopoutUri] popoutOutput = " + this.$popoutOutput + " , isActive = " + this.$continuation.isActive();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super com.oplus.aiunit.vision.uih> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public te4(CancellableContinuation<? super uih> cancellableContinuation, AtomicBoolean atomicBoolean) {
        super(1);
        this.$continuation = cancellableContinuation;
        this.$isResumed = atomicBoolean;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(uih uih) {
        invoke(uih);
        return Unit.INSTANCE;
    }

    public final void invoke(uih uih) {
        kg8.c("CollagePopoutViewModel", 3, new a(uih, this.$continuation));
        if (this.$continuation.isActive() && !this.$isResumed.get()) {
            this.$isResumed.set(true);
            this.$continuation.resumeWith(Result.m99constructorimpl(uih));
        }
    }
}
