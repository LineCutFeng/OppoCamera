package com.oplus.gallery.questionnaire.data.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.aiunit.vision.mu7;
import kotlin.Metadata;

/* compiled from: IgnoredRecord.kt */
@Entity(tableName = "ignoredRecord")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/IgnoredRecord;", "", "serviceId", "", AddressInfo.COLUMN_TIMESTAMP, "", "(IJ)V", "getServiceId", "()I", "setServiceId", "(I)V", "getTimestamp", "()J", "setTimestamp", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class IgnoredRecord {
    @PrimaryKey
    @ColumnInfo(name = "serviceId")
    private int serviceId;
    @ColumnInfo(name = AddressInfo.COLUMN_TIMESTAMP)
    private long timestamp;

    public IgnoredRecord(int i, long j) {
        this.serviceId = i;
        this.timestamp = j;
    }

    public static /* synthetic */ IgnoredRecord copy$default(IgnoredRecord ignoredRecord, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ignoredRecord.serviceId;
        }
        if ((i2 & 2) != 0) {
            j = ignoredRecord.timestamp;
        }
        return ignoredRecord.copy(i, j);
    }

    public final int component1() {
        return this.serviceId;
    }

    public final long component2() {
        return this.timestamp;
    }

    public final IgnoredRecord copy(int i, long j) {
        return new IgnoredRecord(i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IgnoredRecord)) {
            return false;
        }
        IgnoredRecord ignoredRecord = (IgnoredRecord) obj;
        if (this.serviceId == ignoredRecord.serviceId && this.timestamp == ignoredRecord.timestamp) {
            return true;
        }
        return false;
    }

    public final int getServiceId() {
        return this.serviceId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Long.hashCode(this.timestamp) + (Integer.hashCode(this.serviceId) * 31);
    }

    public final void setServiceId(int i) {
        this.serviceId = i;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IgnoredRecord(serviceId=");
        sb.append(this.serviceId);
        sb.append(", timestamp=");
        return mu7.a(sb, this.timestamp, ')');
    }
}
