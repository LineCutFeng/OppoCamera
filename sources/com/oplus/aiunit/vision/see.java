package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class see extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ Continuation<Boolean> $continuation;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.coroutines.Continuation<? super java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public see(Continuation<? super Boolean> continuation) {
        super(1);
        this.$continuation = continuation;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke(bundle);
        return Unit.INSTANCE;
    }

    public final void invoke(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "it");
        Continuation<Boolean> continuation = this.$continuation;
        Result.Companion companion = Result.Companion;
        continuation.resumeWith(Result.m99constructorimpl(Boolean.FALSE));
    }
}
