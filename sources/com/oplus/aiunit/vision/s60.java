package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.a70;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: AiLightingPipelineImpl.kt */
/* loaded from: classes10.dex */
public final class s60 implements a70.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o60 f9771a;
    public final /* synthetic */ long b;
    public final /* synthetic */ CancellableContinuation<h70> c;

    /* compiled from: AiLightingPipelineImpl.kt */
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
            StringBuilder sb = new StringBuilder("[getAiLightingResult]. Received Mode cost=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: AiLightingPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getAiLightingResult]. Received AiLightingResult cost=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    public s60(o60 o60, long j, CancellableContinuationImpl cancellableContinuationImpl) {
        this.f9771a = o60;
        this.b = j;
        this.c = cancellableContinuationImpl;
    }

    @Override // com.oplus.aiunit.vision.a70.a
    public final void a(h70 h70) {
        kg8.c("AiLightingPipelineImpl", 3, new b(this.b));
        CancellableContinuation<h70> cancellableContinuation = this.c;
        if (cancellableContinuation.isActive()) {
            cancellableContinuation.resumeWith(Result.m99constructorimpl(h70));
        }
    }

    @Override // com.oplus.aiunit.vision.a70.a
    public final void b(int i) {
        kg8.c("AiLightingPipelineImpl", 3, new a(this.b));
        o60 o60 = this.f9771a;
        Function1<? super Integer, Unit> function1 = o60.l;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
        o60.l = null;
    }
}
