package com.oplus.nearx.track.internal.storage.db.app.track.entity;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.d75;
import com.oplus.aiunit.vision.e75;
import com.oplus.aiunit.vision.l0b;
import com.oplus.aiunit.vision.qoa;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.ActivityRecognizeEvent;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.nearx.track.internal.common.UploadType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackEvent.kt */
@d75(addedVersion = 4, indices = {@l0b({"event_time"})}, tableName = "event_hash_all_net")
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u001a\b\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b3\u00104J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\u0007HÆ\u0003J\t\u0010\f\u001a\u00020\u0007HÆ\u0003J\t\u0010\r\u001a\u00020\u0007HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0007HÆ\u0003Jc\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0007HÆ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003R\"\u0010\u000f\u001a\u00020\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0010\u001a\u00020\u00048\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0011\u001a\u00020\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b(\u0010 \"\u0004\b)\u0010\"R\u001a\u0010\u0012\u001a\u00020\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0013\u001a\u00020\t8\u0016X\u0004¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b\u0013\u0010.R\u001a\u0010\u0014\u001a\u00020\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\u0014\u0010*\u001a\u0004\b/\u0010,R\u001a\u0010\u0015\u001a\u00020\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\u0015\u0010*\u001a\u0004\b0\u0010,R\u001a\u0010\u0016\u001a\u00020\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\u0016\u0010*\u001a\u0004\b1\u0010,R\u001a\u0010\u0017\u001a\u00020\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\u0017\u0010*\u001a\u0004\b2\u0010,¨\u00065"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/app/track/entity/TrackEventHashAllNet;", "Lcom/oplus/aiunit/vision/qoa;", "", "component1", "", "component2", "component3", "", "component4", "", "component5", "component6", "component7", "component8", "component9", "_id", "data", "eventTime", "netType", "isRealTime", "uploadType", "encryptType", "dataType", "eventCacheStatus", "copy", "toString", "hashCode", "", "other", "equals", "J", "get_id", "()J", "set_id", "(J)V", "Ljava/lang/String;", "getData", "()Ljava/lang/String;", "setData", "(Ljava/lang/String;)V", "getEventTime", "setEventTime", "I", "getNetType", "()I", "Z", "()Z", "getUploadType", "getEncryptType", "getDataType", "getEventCacheStatus", "<init>", "(JLjava/lang/String;JIZIIII)V", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class TrackEventHashAllNet implements qoa {
    private long _id;
    @e75
    private String data;
    @e75(dbColumnName = "data_type", defaultValue = "0")
    private final int dataType;
    @e75
    private final int encryptType;
    @e75(addedVersion = 5, dbColumnName = "event_cache_status", defaultValue = "1")
    private final int eventCacheStatus;
    @e75(dbColumnName = ActivityRecognizeEvent.BUNDLE_KEY_EVENT_TIME)
    private long eventTime;
    private final boolean isRealTime;
    private final int netType;
    private final int uploadType;

    public TrackEventHashAllNet() {
        this(0, null, 0, 0, false, 0, 0, 0, 0, 511, null);
    }

    public static /* synthetic */ TrackEventHashAllNet copy$default(TrackEventHashAllNet trackEventHashAllNet, long j, String str, long j2, int i, boolean z, int i2, int i3, int i4, int i5, int i6, Object obj) {
        long j3;
        String str2;
        long j4;
        int i7;
        boolean z2;
        int i8;
        int i9;
        int i10;
        int i11;
        if ((i6 & 1) != 0) {
            j3 = trackEventHashAllNet.get_id();
        } else {
            j3 = j;
        }
        if ((i6 & 2) != 0) {
            str2 = trackEventHashAllNet.getData();
        } else {
            str2 = str;
        }
        if ((i6 & 4) != 0) {
            j4 = trackEventHashAllNet.getEventTime();
        } else {
            j4 = j2;
        }
        if ((i6 & 8) != 0) {
            i7 = trackEventHashAllNet.getNetType();
        } else {
            i7 = i;
        }
        if ((i6 & 16) != 0) {
            z2 = trackEventHashAllNet.isRealTime();
        } else {
            z2 = z;
        }
        if ((i6 & 32) != 0) {
            i8 = trackEventHashAllNet.getUploadType();
        } else {
            i8 = i2;
        }
        if ((i6 & 64) != 0) {
            i9 = trackEventHashAllNet.getEncryptType();
        } else {
            i9 = i3;
        }
        if ((i6 & 128) != 0) {
            i10 = trackEventHashAllNet.getDataType();
        } else {
            i10 = i4;
        }
        if ((i6 & 256) != 0) {
            i11 = trackEventHashAllNet.getEventCacheStatus();
        } else {
            i11 = i5;
        }
        return trackEventHashAllNet.copy(j3, str2, j4, i7, z2, i8, i9, i10, i11);
    }

    public final long component1() {
        return get_id();
    }

    public final String component2() {
        return getData();
    }

    public final long component3() {
        return getEventTime();
    }

    public final int component4() {
        return getNetType();
    }

    public final boolean component5() {
        return isRealTime();
    }

    public final int component6() {
        return getUploadType();
    }

    public final int component7() {
        return getEncryptType();
    }

    public final int component8() {
        return getDataType();
    }

    public final int component9() {
        return getEventCacheStatus();
    }

    public final TrackEventHashAllNet copy(long j, String str, long j2, int i, boolean z, int i2, int i3, int i4, int i5) {
        Intrinsics.checkParameterIsNotNull(str, "data");
        return new TrackEventHashAllNet(j, str, j2, i, z, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackEventHashAllNet)) {
            return false;
        }
        TrackEventHashAllNet trackEventHashAllNet = (TrackEventHashAllNet) obj;
        if (get_id() == trackEventHashAllNet.get_id() && Intrinsics.areEqual(getData(), trackEventHashAllNet.getData()) && getEventTime() == trackEventHashAllNet.getEventTime() && getNetType() == trackEventHashAllNet.getNetType() && isRealTime() == trackEventHashAllNet.isRealTime() && getUploadType() == trackEventHashAllNet.getUploadType() && getEncryptType() == trackEventHashAllNet.getEncryptType() && getDataType() == trackEventHashAllNet.getDataType() && getEventCacheStatus() == trackEventHashAllNet.getEventCacheStatus()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qoa
    public String getData() {
        return this.data;
    }

    @Override // com.oplus.aiunit.vision.qoa
    public int getDataType() {
        return this.dataType;
    }

    @Override // com.oplus.aiunit.vision.qoa
    public int getEncryptType() {
        return this.encryptType;
    }

    @Override // com.oplus.aiunit.vision.qoa
    public int getEventCacheStatus() {
        return this.eventCacheStatus;
    }

    @Override // com.oplus.aiunit.vision.qoa
    public long getEventTime() {
        return this.eventTime;
    }

    @Override // com.oplus.aiunit.vision.qoa
    public int getNetType() {
        return this.netType;
    }

    @Override // com.oplus.aiunit.vision.qoa
    public int getUploadType() {
        return this.uploadType;
    }

    @Override // com.oplus.aiunit.vision.qoa
    public long get_id() {
        return this._id;
    }

    public int hashCode() {
        int i;
        int hashCode = Long.hashCode(get_id()) * 31;
        String data = getData();
        if (data != null) {
            i = data.hashCode();
        } else {
            i = 0;
        }
        int hashCode2 = Long.hashCode(getEventTime());
        int hashCode3 = (Integer.hashCode(getNetType()) + ((hashCode2 + ((hashCode + i) * 31)) * 31)) * 31;
        boolean isRealTime = isRealTime();
        if (isRealTime) {
            isRealTime = true;
        }
        int i2 = isRealTime ? 1 : 0;
        int i3 = isRealTime ? 1 : 0;
        int i4 = isRealTime ? 1 : 0;
        int hashCode4 = Integer.hashCode(getUploadType());
        int hashCode5 = Integer.hashCode(getEncryptType());
        int hashCode6 = Integer.hashCode(getDataType());
        return Integer.hashCode(getEventCacheStatus()) + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + i2) * 31)) * 31)) * 31)) * 31);
    }

    @Override // com.oplus.aiunit.vision.qoa
    public boolean isRealTime() {
        return this.isRealTime;
    }

    public void setData(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data = str;
    }

    public void setEventTime(long j) {
        this.eventTime = j;
    }

    public void set_id(long j) {
        this._id = j;
    }

    public String toString() {
        return "TrackEventHashAllNet(_id=" + get_id() + ", data=" + getData() + ", eventTime=" + getEventTime() + ", netType=" + getNetType() + ", isRealTime=" + isRealTime() + ", uploadType=" + getUploadType() + ", encryptType=" + getEncryptType() + ", dataType=" + getDataType() + ", eventCacheStatus=" + getEventCacheStatus() + ")";
    }

    public TrackEventHashAllNet(long j, String str, long j2, int i, boolean z, int i2, int i3, int i4, int i5) {
        Intrinsics.checkParameterIsNotNull(str, "data");
        this._id = j;
        this.data = str;
        this.eventTime = j2;
        this.netType = i;
        this.isRealTime = z;
        this.uploadType = i2;
        this.encryptType = i3;
        this.dataType = i4;
        this.eventCacheStatus = i5;
    }

    public /* synthetic */ TrackEventHashAllNet(long j, String str, long j2, int i, boolean z, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : j, (i6 & 2) != 0 ? "" : str, (i6 & 4) != 0 ? 0 : j2, (i6 & 8) != 0 ? EventNetType.NET_TYPE_ALL_NET.value() : i, (i6 & 16) != 0 ? false : z, (i6 & 32) != 0 ? UploadType.HASH.value() : i2, (i6 & 64) != 0 ? 0 : i3, (i6 & 128) != 0 ? DataType.BIZ.value() : i4, (i6 & 256) != 0 ? 0 : i5);
    }
}
