package com.oplus.aiunit.vision;

import com.heytap.common.iinterface.SpeedListener;
import java.util.concurrent.ScheduledFuture;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeedDetector.kt */
/* loaded from: classes6.dex */
public final class r3l {

    /* renamed from: a  reason: collision with root package name */
    public volatile long f9267a;
    public volatile long b;
    public volatile long c;
    public volatile long d;
    public volatile ScheduledFuture<?> h;
    public final w3l l;
    public volatile SpeedListener j = null;
    public volatile long k = 1;
    public final Lazy e = LazyKt.lazy(o3l.INSTANCE);
    public final Lazy f = LazyKt.lazy(q3l.INSTANCE);
    public final Lazy g = LazyKt.lazy(n3l.INSTANCE);
    public final Lazy i = LazyKt.lazy(new p3l(this));

    public r3l(w3l w3l) {
        Intrinsics.checkNotNullParameter(w3l, "manager");
        this.l = w3l;
    }
}
