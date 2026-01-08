package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: AiCompositionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class yx implements dz {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation<cz> f12754a;
    public final /* synthetic */ long b;

    /* compiled from: AiCompositionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("AiCompositionTimeline. Received AiCompositionResult cost=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    public yx(CancellableContinuationImpl cancellableContinuationImpl, long j) {
        this.f12754a = cancellableContinuationImpl;
        this.b = j;
    }

    @Override // com.oplus.aiunit.vision.dz
    public final void a(cz czVar) {
        kg8.c("AiCompositionProxy", 3, new a(this.b));
        CancellableContinuation<cz> cancellableContinuation = this.f12754a;
        if (cancellableContinuation.isActive()) {
            cancellableContinuation.resumeWith(Result.m99constructorimpl(czVar));
        }
    }
}
