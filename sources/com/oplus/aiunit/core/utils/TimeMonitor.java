package com.oplus.aiunit.core.utils;

import com.oplus.channel.client.data.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.DebugKt;

/* compiled from: TimeMonitor.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\u0006J\u0006\u0010\u0010\u001a\u00020\u0006R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@DX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/core/utils/TimeMonitor;", "", DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "", "(Z)V", "<set-?>", "", "duration", "getDuration", "()J", "setDuration", "(J)V", "startTime", "getStartTime", "start", Action.LIFE_CIRCLE_VALUE_STOP, "time", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public class TimeMonitor {
    private volatile long duration;
    private volatile long startTime;

    public TimeMonitor() {
        this(false, 1, null);
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final synchronized long start() {
        this.duration = 0;
        this.startTime = System.currentTimeMillis();
        return this.startTime;
    }

    public final synchronized long stop() {
        long currentTimeMillis;
        currentTimeMillis = System.currentTimeMillis();
        this.duration = currentTimeMillis - this.startTime;
        return currentTimeMillis;
    }

    public final long time() {
        stop();
        return this.duration;
    }

    public TimeMonitor(boolean z) {
        if (z) {
            start();
        }
    }

    public /* synthetic */ TimeMonitor(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }
}
