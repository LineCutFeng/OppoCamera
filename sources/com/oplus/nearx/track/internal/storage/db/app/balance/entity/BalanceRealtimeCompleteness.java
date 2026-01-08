package com.oplus.nearx.track.internal.storage.db.app.balance.entity;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.d75;
import com.oplus.aiunit.vision.e75;
import com.oplus.aiunit.vision.h4a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BalanceCompleteness.kt */
@d75(addedVersion = 2, tableName = "balance_realtime_completeness")
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\t\u0010\t\u001a\u00020\u0002HÆ\u0003J;\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001aR\"\u0010\u000e\u001a\u00020\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceRealtimeCompleteness;", "Lcom/oplus/aiunit/vision/h4a;", "", "toString", "", "component1", "component2", "component3", "component4", "component5", "_id", "eventTime", "createNum", "uploadNum", "sequenceId", "copy", "", "hashCode", "", "other", "", "equals", "J", "get_id", "()J", "set_id", "(J)V", "getEventTime", "getCreateNum", "setCreateNum", "getUploadNum", "setUploadNum", "Ljava/lang/String;", "getSequenceId", "()Ljava/lang/String;", "setSequenceId", "(Ljava/lang/String;)V", "<init>", "(JJJJLjava/lang/String;)V", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class BalanceRealtimeCompleteness implements h4a {
    private long _id;
    @e75
    private long createNum;
    @e75
    private final long eventTime;
    @e75
    private String sequenceId;
    @e75
    private long uploadNum;

    public BalanceRealtimeCompleteness() {
        this(0, 0, 0, 0, null, 31, null);
    }

    public static /* synthetic */ BalanceRealtimeCompleteness copy$default(BalanceRealtimeCompleteness balanceRealtimeCompleteness, long j, long j2, long j3, long j4, String str, int i, Object obj) {
        long j5;
        long j6;
        long j7;
        long j8;
        String str2;
        if ((i & 1) != 0) {
            j5 = balanceRealtimeCompleteness.get_id();
        } else {
            j5 = j;
        }
        if ((i & 2) != 0) {
            j6 = balanceRealtimeCompleteness.getEventTime();
        } else {
            j6 = j2;
        }
        if ((i & 4) != 0) {
            j7 = balanceRealtimeCompleteness.getCreateNum();
        } else {
            j7 = j3;
        }
        if ((i & 8) != 0) {
            j8 = balanceRealtimeCompleteness.getUploadNum();
        } else {
            j8 = j4;
        }
        if ((i & 16) != 0) {
            str2 = balanceRealtimeCompleteness.getSequenceId();
        } else {
            str2 = str;
        }
        return balanceRealtimeCompleteness.copy(j5, j6, j7, j8, str2);
    }

    public final long component1() {
        return get_id();
    }

    public final long component2() {
        return getEventTime();
    }

    public final long component3() {
        return getCreateNum();
    }

    public final long component4() {
        return getUploadNum();
    }

    public final String component5() {
        return getSequenceId();
    }

    public final BalanceRealtimeCompleteness copy(long j, long j2, long j3, long j4, String str) {
        Intrinsics.checkParameterIsNotNull(str, "sequenceId");
        return new BalanceRealtimeCompleteness(j, j2, j3, j4, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BalanceRealtimeCompleteness)) {
            return false;
        }
        BalanceRealtimeCompleteness balanceRealtimeCompleteness = (BalanceRealtimeCompleteness) obj;
        if (get_id() == balanceRealtimeCompleteness.get_id() && getEventTime() == balanceRealtimeCompleteness.getEventTime() && getCreateNum() == balanceRealtimeCompleteness.getCreateNum() && getUploadNum() == balanceRealtimeCompleteness.getUploadNum() && Intrinsics.areEqual(getSequenceId(), balanceRealtimeCompleteness.getSequenceId())) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.h4a
    public long getCreateNum() {
        return this.createNum;
    }

    @Override // com.oplus.aiunit.vision.h4a
    public long getEventTime() {
        return this.eventTime;
    }

    @Override // com.oplus.aiunit.vision.h4a
    public String getSequenceId() {
        return this.sequenceId;
    }

    @Override // com.oplus.aiunit.vision.h4a
    public long getUploadNum() {
        return this.uploadNum;
    }

    @Override // com.oplus.aiunit.vision.h4a
    public long get_id() {
        return this._id;
    }

    public int hashCode() {
        int i;
        int hashCode = Long.hashCode(getEventTime());
        int hashCode2 = Long.hashCode(getCreateNum());
        int hashCode3 = (Long.hashCode(getUploadNum()) + ((hashCode2 + ((hashCode + (Long.hashCode(get_id()) * 31)) * 31)) * 31)) * 31;
        String sequenceId = getSequenceId();
        if (sequenceId != null) {
            i = sequenceId.hashCode();
        } else {
            i = 0;
        }
        return hashCode3 + i;
    }

    public void setCreateNum(long j) {
        this.createNum = j;
    }

    public void setSequenceId(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.sequenceId = str;
    }

    public void setUploadNum(long j) {
        this.uploadNum = j;
    }

    public void set_id(long j) {
        this._id = j;
    }

    public String toString() {
        return "\"" + getEventTime() + "\":{\"createNum\":" + getCreateNum() + ", \"uploadNum\":" + getUploadNum() + ", \"sequence_id\":\"" + getSequenceId() + "\"}";
    }

    public BalanceRealtimeCompleteness(long j, long j2, long j3, long j4, String str) {
        Intrinsics.checkParameterIsNotNull(str, "sequenceId");
        this._id = j;
        this.eventTime = j2;
        this.createNum = j3;
        this.uploadNum = j4;
        this.sequenceId = str;
    }

    public /* synthetic */ BalanceRealtimeCompleteness(long j, long j2, long j3, long j4, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : j, (i & 2) != 0 ? 0 : j2, (i & 4) != 0 ? 0 : j3, (i & 8) != 0 ? 0 : j4, (i & 16) != 0 ? "0" : str);
    }
}
