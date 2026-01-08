package com.oplus.aiunit.vision;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Deferred;

/* compiled from: CoBoxAssetManager.kt */
/* loaded from: classes8.dex */
public final class kx3 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Deferred<Object> $job;
    final /* synthetic */ Function3<Deferred<Object>, Object, Boolean, Unit> $onResult;

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $error;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$error = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hbd.a("[launchJob] failed to execute job, error=", this.$error);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function3<? super kotlinx.coroutines.Deferred<java.lang.Object>, java.lang.Object, ? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kx3(Deferred<Object> deferred, Function3<? super Deferred<Object>, Object, ? super Boolean, Unit> function3) {
        super(1);
        this.$job = deferred;
        this.$onResult = function3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        boolean z = th instanceof CancellationException;
        boolean z2 = !z && th != null;
        if (z2) {
            cj.g("CoBoxAssetManager", th, new a(th));
        }
        this.$onResult.invoke(this.$job, (z || z2) ? null : this.$job.getCompleted(), Boolean.valueOf(z));
    }
}
