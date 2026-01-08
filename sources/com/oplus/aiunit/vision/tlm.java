package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.remoteconfig.a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackBalanceManager.kt */
/* loaded from: classes11.dex */
public final class tlm {

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f10409a;
    public long b;
    public final long c;
    public final dk1 d;
    public final rja e;

    public tlm(long j, dk1 dk1, a aVar) {
        Intrinsics.checkParameterIsNotNull(dk1, "balanceEventDao");
        Intrinsics.checkParameterIsNotNull(aVar, "remoteConfigManager");
        this.c = j;
        this.d = dk1;
        this.e = aVar;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new plm(this));
        Intrinsics.checkExpressionValueIsNotNull(newSingleThreadExecutor, "Executors.newSingleThrea…k_balance_task_$appId\") }");
        this.f10409a = newSingleThreadExecutor;
    }
}
