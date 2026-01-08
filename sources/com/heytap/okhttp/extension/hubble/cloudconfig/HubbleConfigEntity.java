package com.heytap.okhttp.extension.hubble.cloudconfig;

import com.heytap.nearx.cloudconfig.anotation.FieldIndex;
import com.oplus.aiunit.vision.eeb;
import com.oplus.aiunit.vision.vdo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HubbleConfigEntity.kt */
@eeb
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/heytap/okhttp/extension/hubble/cloudconfig/HubbleConfigEntity;", "", "", "dbCacheMinSize", "Ljava/lang/String;", "getDbCacheMinSize", "()Ljava/lang/String;", "reportInterval", "getReportInterval", "dnsDelay", "getDnsDelay", "connectDelay", "getConnectDelay", "headerDelay", "getHeaderDelay", "bandWidth", "getBandWidth", "timeSlice", "getTimeSlice", "isOpen", "okhttp4_extension_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class HubbleConfigEntity {
    @FieldIndex(index = 1)
    private final String dbCacheMinSize = "";
    @FieldIndex(index = 2)
    private final String reportInterval = "";
    @FieldIndex(index = 3)
    private final String dnsDelay = "";
    @FieldIndex(index = 4)
    private final String connectDelay = "";
    @FieldIndex(index = 5)
    private final String headerDelay = "";
    @FieldIndex(index = 6)
    private final String bandWidth = "";
    @FieldIndex(index = 7)
    private final String timeSlice = "";
    @FieldIndex(index = 8)
    private final String isOpen = "";

    public HubbleConfigEntity() {
        Intrinsics.checkNotNullParameter("", "dbCacheMinSize");
        Intrinsics.checkNotNullParameter("", "reportInterval");
        Intrinsics.checkNotNullParameter("", "dnsDelay");
        Intrinsics.checkNotNullParameter("", "connectDelay");
        Intrinsics.checkNotNullParameter("", "headerDelay");
        Intrinsics.checkNotNullParameter("", "bandWidth");
        Intrinsics.checkNotNullParameter("", "timeSlice");
        Intrinsics.checkNotNullParameter("", "isOpen");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HubbleConfigEntity)) {
            return false;
        }
        HubbleConfigEntity hubbleConfigEntity = (HubbleConfigEntity) obj;
        if (!Intrinsics.areEqual(this.dbCacheMinSize, hubbleConfigEntity.dbCacheMinSize) || !Intrinsics.areEqual(this.reportInterval, hubbleConfigEntity.reportInterval) || !Intrinsics.areEqual(this.dnsDelay, hubbleConfigEntity.dnsDelay) || !Intrinsics.areEqual(this.connectDelay, hubbleConfigEntity.connectDelay) || !Intrinsics.areEqual(this.headerDelay, hubbleConfigEntity.headerDelay) || !Intrinsics.areEqual(this.bandWidth, hubbleConfigEntity.bandWidth) || !Intrinsics.areEqual(this.timeSlice, hubbleConfigEntity.timeSlice) || !Intrinsics.areEqual(this.isOpen, hubbleConfigEntity.isOpen)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str = this.dbCacheMinSize;
        int i8 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i9 = i * 31;
        String str2 = this.reportInterval;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i10 = (i9 + i2) * 31;
        String str3 = this.dnsDelay;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i11 = (i10 + i3) * 31;
        String str4 = this.connectDelay;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int i12 = (i11 + i4) * 31;
        String str5 = this.headerDelay;
        if (str5 != null) {
            i5 = str5.hashCode();
        } else {
            i5 = 0;
        }
        int i13 = (i12 + i5) * 31;
        String str6 = this.bandWidth;
        if (str6 != null) {
            i6 = str6.hashCode();
        } else {
            i6 = 0;
        }
        int i14 = (i13 + i6) * 31;
        String str7 = this.timeSlice;
        if (str7 != null) {
            i7 = str7.hashCode();
        } else {
            i7 = 0;
        }
        int i15 = (i14 + i7) * 31;
        String str8 = this.isOpen;
        if (str8 != null) {
            i8 = str8.hashCode();
        }
        return i15 + i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HubbleConfigEntity(dbCacheMinSize=");
        sb.append(this.dbCacheMinSize);
        sb.append(", reportInterval=");
        sb.append(this.reportInterval);
        sb.append(", dnsDelay=");
        sb.append(this.dnsDelay);
        sb.append(", connectDelay=");
        sb.append(this.connectDelay);
        sb.append(", headerDelay=");
        sb.append(this.headerDelay);
        sb.append(", bandWidth=");
        sb.append(this.bandWidth);
        sb.append(", timeSlice=");
        sb.append(this.timeSlice);
        sb.append(", isOpen=");
        return vdo.a(sb, this.isOpen, ")");
    }
}
