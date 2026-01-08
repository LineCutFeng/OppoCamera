package com.oplus.aiunit.vision;

import java.util.Calendar;
import java.util.Date;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheTimeOperator.kt */
/* loaded from: classes9.dex */
public final class qv2 {

    /* renamed from: a  reason: collision with root package name */
    public long f9181a;
    public int b;

    public final Pair<Date, Integer> a() {
        Date time = Calendar.getInstance().getTime();
        long time2 = time.getTime();
        int i = this.b;
        long j = this.f9181a;
        if (j <= 0 || time2 != j) {
            this.b = 0;
        } else {
            this.b = i + 1;
        }
        this.f9181a = time2;
        Intrinsics.checkNotNull(time);
        return new Pair<>(time, Integer.valueOf(i));
    }
}
