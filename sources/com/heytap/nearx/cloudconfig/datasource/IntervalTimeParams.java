package com.heytap.nearx.cloudconfig.datasource;

import com.oplus.aiunit.vision.tmc;
import com.oplus.aiunit.vision.u8b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: DiscreteTimeManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\""}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/IntervalTimeParams;", "", "decentralizedSwitch", "", "intervalRandom", "maxInterval", "discreteTime1", "discreteTime2", "(JJJJJ)V", "getDecentralizedSwitch", "()J", "setDecentralizedSwitch", "(J)V", "getDiscreteTime1", "setDiscreteTime1", "getDiscreteTime2", "setDiscreteTime2", "getIntervalRandom", "setIntervalRandom", "getMaxInterval", "setMaxInterval", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class IntervalTimeParams {
    private long decentralizedSwitch;
    private long discreteTime1;
    private long discreteTime2;
    private long intervalRandom;
    private long maxInterval;

    public IntervalTimeParams() {
        this(0, 0, 0, 0, 0, 31, null);
    }

    public static /* synthetic */ IntervalTimeParams copy$default(IntervalTimeParams intervalTimeParams, long j, long j2, long j3, long j4, long j5, int i, Object obj) {
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        if ((i & 1) != 0) {
            j6 = intervalTimeParams.decentralizedSwitch;
        } else {
            j6 = j;
        }
        if ((i & 2) != 0) {
            j7 = intervalTimeParams.intervalRandom;
        } else {
            j7 = j2;
        }
        if ((i & 4) != 0) {
            j8 = intervalTimeParams.maxInterval;
        } else {
            j8 = j3;
        }
        if ((i & 8) != 0) {
            j9 = intervalTimeParams.discreteTime1;
        } else {
            j9 = j4;
        }
        if ((i & 16) != 0) {
            j10 = intervalTimeParams.discreteTime2;
        } else {
            j10 = j5;
        }
        return intervalTimeParams.copy(j6, j7, j8, j9, j10);
    }

    public final long component1() {
        return this.decentralizedSwitch;
    }

    public final long component2() {
        return this.intervalRandom;
    }

    public final long component3() {
        return this.maxInterval;
    }

    public final long component4() {
        return this.discreteTime1;
    }

    public final long component5() {
        return this.discreteTime2;
    }

    public final IntervalTimeParams copy(long j, long j2, long j3, long j4, long j5) {
        return new IntervalTimeParams(j, j2, j3, j4, j5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntervalTimeParams)) {
            return false;
        }
        IntervalTimeParams intervalTimeParams = (IntervalTimeParams) obj;
        if (this.decentralizedSwitch == intervalTimeParams.decentralizedSwitch && this.intervalRandom == intervalTimeParams.intervalRandom && this.maxInterval == intervalTimeParams.maxInterval && this.discreteTime1 == intervalTimeParams.discreteTime1 && this.discreteTime2 == intervalTimeParams.discreteTime2) {
            return true;
        }
        return false;
    }

    public final long getDecentralizedSwitch() {
        return this.decentralizedSwitch;
    }

    public final long getDiscreteTime1() {
        return this.discreteTime1;
    }

    public final long getDiscreteTime2() {
        return this.discreteTime2;
    }

    public final long getIntervalRandom() {
        return this.intervalRandom;
    }

    public final long getMaxInterval() {
        return this.maxInterval;
    }

    public int hashCode() {
        return Long.hashCode(this.discreteTime2) + u8b.a(this.discreteTime1, u8b.a(this.maxInterval, u8b.a(this.intervalRandom, Long.hashCode(this.decentralizedSwitch) * 31, 31), 31), 31);
    }

    public final void setDecentralizedSwitch(long j) {
        this.decentralizedSwitch = j;
    }

    public final void setDiscreteTime1(long j) {
        this.discreteTime1 = j;
    }

    public final void setDiscreteTime2(long j) {
        this.discreteTime2 = j;
    }

    public final void setIntervalRandom(long j) {
        this.intervalRandom = j;
    }

    public final void setMaxInterval(long j) {
        this.maxInterval = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IntervalTimeParams(decentralizedSwitch=");
        sb.append(this.decentralizedSwitch);
        sb.append(", intervalRandom=");
        sb.append(this.intervalRandom);
        sb.append(", maxInterval=");
        sb.append(this.maxInterval);
        sb.append(", discreteTime1=");
        sb.append(this.discreteTime1);
        sb.append(", discreteTime2=");
        return tmc.a(sb, this.discreteTime2, ")");
    }

    public IntervalTimeParams(long j, long j2, long j3, long j4, long j5) {
        this.decentralizedSwitch = j;
        this.intervalRandom = j2;
        this.maxInterval = j3;
        this.discreteTime1 = j4;
        this.discreteTime2 = j5;
    }

    public /* synthetic */ IntervalTimeParams(long j, long j2, long j3, long j4, long j5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : j, (i & 2) != 0 ? 0 : j2, (i & 4) != 0 ? 0 : j3, (i & 8) != 0 ? 0 : j4, (i & 16) != 0 ? 0 : j5);
    }
}
