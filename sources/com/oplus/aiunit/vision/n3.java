package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tpi;
import java.util.HashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class n3 implements tpi.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y1d f7420a;
    public final /* synthetic */ w2 b;
    public final /* synthetic */ Continuation<Boolean> c;

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$code = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFailure: code = " + this.$code;
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ HashMap<String, qpi> $modelInfoMap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(HashMap<String, qpi> hashMap) {
            super(0);
            this.$modelInfoMap = hashMap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSuccess: modelInfoMap = " + this.$modelInfoMap;
        }
    }

    public n3(io7 io7, w2 w2Var, SafeContinuation safeContinuation) {
        this.f7420a = io7;
        this.b = w2Var;
        this.c = safeContinuation;
    }

    @Override // com.oplus.aiunit.vision.tpi.b
    public final void a(HashMap<String, qpi> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "modelInfoMap");
        kg8.c("AIBestTakeProcessor", 3, new b(hashMap));
        y1d y1d = this.f7420a;
        w2 w2Var = this.b;
        w2Var.d = w2Var.e(y1d, hashMap.get(y1d.f12360a));
        int i = tpi.f10462a;
        tpi.f(w2Var.g);
        Result.Companion companion = Result.Companion;
        this.c.resumeWith(Result.m99constructorimpl(Boolean.valueOf(w2Var.d)));
    }

    @Override // com.oplus.aiunit.vision.tpi.b
    public final void onFailure(int i) {
        kg8.c("AIBestTakeProcessor", 3, new a(i));
        y1d y1d = this.f7420a;
        w2 w2Var = this.b;
        w2Var.d = w2Var.e(y1d, null);
        int i2 = tpi.f10462a;
        tpi.f(w2Var.g);
        Result.Companion companion = Result.Companion;
        this.c.resumeWith(Result.m99constructorimpl(Boolean.valueOf(w2Var.d)));
    }
}
