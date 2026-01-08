package com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity;

import androidx.annotation.Keep;
import com.heytap.nearx.cloudconfig.anotation.FieldIndex;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.tmc;
import com.oplus.aiunit.vision.u8b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EventRuleEntity.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b-\b\b\u0018\u0000 52\u00020\u0001:\u00016Bu\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\n\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b3\u00104J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\t\u001a\u00020\u0002HÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0010\u001a\u00020\nHÆ\u0003Jw\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\nHÆ\u0001J\t\u0010\u001d\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\u0013\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b$\u0010#R\u001a\u0010\u0013\u001a\u00020\u00058\u0006X\u0004¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0014\u001a\u00020\u00078\u0006X\u0004¢\u0006\f\n\u0004\b\u0014\u0010(\u001a\u0004\b\u0014\u0010)R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b*\u0010#R\u001a\u0010\u0016\u001a\u00020\n8\u0006X\u0004¢\u0006\f\n\u0004\b\u0016\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\u0017\u001a\u00020\u00058\u0006X\u0004¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b.\u0010'R\u001a\u0010\u0018\u001a\u00020\u00058\u0006X\u0004¢\u0006\f\n\u0004\b\u0018\u0010%\u001a\u0004\b/\u0010'R\u001a\u0010\u0019\u001a\u00020\u00058\u0006X\u0004¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b0\u0010'R\u001a\u0010\u001a\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b1\u0010#R\u001a\u0010\u001b\u001a\u00020\n8\u0006X\u0004¢\u0006\f\n\u0004\b\u001b\u0010+\u001a\u0004\b2\u0010-¨\u00067"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventRuleEntity;", "", "", "component1", "component2", "", "component3", "", "component4", "component5", "", "component6", "component7", "component8", "component9", "component10", "component11", "eventType", "eventId", "eventLevel", "isRealTime", "acceptNetType", "headSwitch", "trackType", "uploadType", "dataType", "samplingIntervals", "bitMapConfig", "copy", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "getEventType", "()Ljava/lang/String;", "getEventId", "I", "getEventLevel", "()I", "Z", "()Z", "getAcceptNetType", "J", "getHeadSwitch", "()J", "getTrackType", "getUploadType", "getDataType", "getSamplingIntervals", "getBitMapConfig", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;JIIILjava/lang/String;J)V", "Companion", com.baidu.mapauto.auth.net.a.b, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class EventRuleEntity {
    public static final String ACCEPT_NET_4G = "4G";
    public static final String ACCEPT_NET_5G = "5G";
    public static final String ACCEPT_NET_ALL = "ALL";
    public static final String ACCEPT_NET_WIFI = "WIFI";
    public static final a Companion = new a();
    public static final String DEFAULT_SAMPLING_INTERVAL = "[0-100000]";
    @FieldIndex(index = 5)
    private final String acceptNetType;
    @FieldIndex(index = 13)
    private final long bitMapConfig;
    @FieldIndex(index = 10)
    private final int dataType;
    @FieldIndex(index = 2)
    private final String eventId;
    @FieldIndex(index = 3)
    private final int eventLevel;
    @FieldIndex(index = 1)
    private final String eventType;
    @FieldIndex(index = 6)
    private final long headSwitch;
    @FieldIndex(index = 4)
    private final boolean isRealTime;
    @FieldIndex(index = 12)
    private final String samplingIntervals;
    @FieldIndex(index = 7)
    private final int trackType;
    @FieldIndex(index = 9)
    private final int uploadType;

    /* compiled from: EventRuleEntity.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    public EventRuleEntity() {
        this(null, null, 0, false, null, 0, 0, 0, 0, null, 0, 2047, null);
    }

    public static /* synthetic */ EventRuleEntity copy$default(EventRuleEntity eventRuleEntity, String str, String str2, int i, boolean z, String str3, long j, int i2, int i3, int i4, String str4, long j2, int i5, Object obj) {
        String str5;
        String str6;
        int i6;
        boolean z2;
        String str7;
        long j3;
        int i7;
        int i8;
        int i9;
        String str8;
        long j4;
        if ((i5 & 1) != 0) {
            str5 = eventRuleEntity.eventType;
        } else {
            str5 = str;
        }
        if ((i5 & 2) != 0) {
            str6 = eventRuleEntity.eventId;
        } else {
            str6 = str2;
        }
        if ((i5 & 4) != 0) {
            i6 = eventRuleEntity.eventLevel;
        } else {
            i6 = i;
        }
        if ((i5 & 8) != 0) {
            z2 = eventRuleEntity.isRealTime;
        } else {
            z2 = z;
        }
        if ((i5 & 16) != 0) {
            str7 = eventRuleEntity.acceptNetType;
        } else {
            str7 = str3;
        }
        if ((i5 & 32) != 0) {
            j3 = eventRuleEntity.headSwitch;
        } else {
            j3 = j;
        }
        if ((i5 & 64) != 0) {
            i7 = eventRuleEntity.trackType;
        } else {
            i7 = i2;
        }
        if ((i5 & 128) != 0) {
            i8 = eventRuleEntity.uploadType;
        } else {
            i8 = i3;
        }
        if ((i5 & 256) != 0) {
            i9 = eventRuleEntity.dataType;
        } else {
            i9 = i4;
        }
        if ((i5 & 512) != 0) {
            str8 = eventRuleEntity.samplingIntervals;
        } else {
            str8 = str4;
        }
        if ((i5 & 1024) != 0) {
            j4 = eventRuleEntity.bitMapConfig;
        } else {
            j4 = j2;
        }
        return eventRuleEntity.copy(str5, str6, i6, z2, str7, j3, i7, i8, i9, str8, j4);
    }

    public final String component1() {
        return this.eventType;
    }

    public final String component10() {
        return this.samplingIntervals;
    }

    public final long component11() {
        return this.bitMapConfig;
    }

    public final String component2() {
        return this.eventId;
    }

    public final int component3() {
        return this.eventLevel;
    }

    public final boolean component4() {
        return this.isRealTime;
    }

    public final String component5() {
        return this.acceptNetType;
    }

    public final long component6() {
        return this.headSwitch;
    }

    public final int component7() {
        return this.trackType;
    }

    public final int component8() {
        return this.uploadType;
    }

    public final int component9() {
        return this.dataType;
    }

    public final EventRuleEntity copy(String str, String str2, int i, boolean z, String str3, long j, int i2, int i3, int i4, String str4, long j2) {
        Intrinsics.checkParameterIsNotNull(str, "eventType");
        Intrinsics.checkParameterIsNotNull(str2, "eventId");
        Intrinsics.checkParameterIsNotNull(str3, "acceptNetType");
        Intrinsics.checkParameterIsNotNull(str4, "samplingIntervals");
        return new EventRuleEntity(str, str2, i, z, str3, j, i2, i3, i4, str4, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventRuleEntity)) {
            return false;
        }
        EventRuleEntity eventRuleEntity = (EventRuleEntity) obj;
        if (Intrinsics.areEqual(this.eventType, eventRuleEntity.eventType) && Intrinsics.areEqual(this.eventId, eventRuleEntity.eventId) && this.eventLevel == eventRuleEntity.eventLevel && this.isRealTime == eventRuleEntity.isRealTime && Intrinsics.areEqual(this.acceptNetType, eventRuleEntity.acceptNetType) && this.headSwitch == eventRuleEntity.headSwitch && this.trackType == eventRuleEntity.trackType && this.uploadType == eventRuleEntity.uploadType && this.dataType == eventRuleEntity.dataType && Intrinsics.areEqual(this.samplingIntervals, eventRuleEntity.samplingIntervals) && this.bitMapConfig == eventRuleEntity.bitMapConfig) {
            return true;
        }
        return false;
    }

    public final String getAcceptNetType() {
        return this.acceptNetType;
    }

    public final long getBitMapConfig() {
        return this.bitMapConfig;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final int getEventLevel() {
        return this.eventLevel;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final long getHeadSwitch() {
        return this.headSwitch;
    }

    public final String getSamplingIntervals() {
        return this.samplingIntervals;
    }

    public final int getTrackType() {
        return this.trackType;
    }

    public final int getUploadType() {
        return this.uploadType;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.eventType;
        int i4 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i5 = i * 31;
        String str2 = this.eventId;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int a2 = l65.a(this.eventLevel, (i5 + i2) * 31, 31);
        boolean z = this.isRealTime;
        if (z) {
            z = true;
        }
        int i6 = z ? 1 : 0;
        int i7 = z ? 1 : 0;
        int i8 = z ? 1 : 0;
        int i9 = (a2 + i6) * 31;
        String str3 = this.acceptNetType;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int a3 = l65.a(this.dataType, l65.a(this.uploadType, l65.a(this.trackType, u8b.a(this.headSwitch, (i9 + i3) * 31, 31), 31), 31), 31);
        String str4 = this.samplingIntervals;
        if (str4 != null) {
            i4 = str4.hashCode();
        }
        return Long.hashCode(this.bitMapConfig) + ((a3 + i4) * 31);
    }

    public final boolean isRealTime() {
        return this.isRealTime;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("EventRuleEntity(eventType=");
        sb.append(this.eventType);
        sb.append(", eventId=");
        sb.append(this.eventId);
        sb.append(", eventLevel=");
        sb.append(this.eventLevel);
        sb.append(", isRealTime=");
        sb.append(this.isRealTime);
        sb.append(", acceptNetType=");
        sb.append(this.acceptNetType);
        sb.append(", headSwitch=");
        sb.append(this.headSwitch);
        sb.append(", trackType=");
        sb.append(this.trackType);
        sb.append(", uploadType=");
        sb.append(this.uploadType);
        sb.append(", dataType=");
        sb.append(this.dataType);
        sb.append(", samplingIntervals=");
        sb.append(this.samplingIntervals);
        sb.append(", bitMapConfig=");
        return tmc.a(sb, this.bitMapConfig, ")");
    }

    public EventRuleEntity(String str, String str2, int i, boolean z, String str3, long j, int i2, int i3, int i4, String str4, long j2) {
        Intrinsics.checkParameterIsNotNull(str, "eventType");
        Intrinsics.checkParameterIsNotNull(str2, "eventId");
        Intrinsics.checkParameterIsNotNull(str3, "acceptNetType");
        Intrinsics.checkParameterIsNotNull(str4, "samplingIntervals");
        this.eventType = str;
        this.eventId = str2;
        this.eventLevel = i;
        this.isRealTime = z;
        this.acceptNetType = str3;
        this.headSwitch = j;
        this.trackType = i2;
        this.uploadType = i3;
        this.dataType = i4;
        this.samplingIntervals = str4;
        this.bitMapConfig = j2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ EventRuleEntity(java.lang.String r15, java.lang.String r16, int r17, boolean r18, java.lang.String r19, long r20, int r22, int r23, int r24, java.lang.String r25, long r26, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
        /*
            r14 = this;
            r0 = r28
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000b
        L_0x000a:
            r1 = r15
        L_0x000b:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            goto L_0x0012
        L_0x0010:
            r2 = r16
        L_0x0012:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x001d
            com.oplus.nearx.track.internal.common.EventNetType r3 = com.oplus.nearx.track.internal.common.EventNetType.NET_TYPE_ALL_NET
            int r3 = r3.value()
            goto L_0x001f
        L_0x001d:
            r3 = r17
        L_0x001f:
            r4 = r0 & 8
            r5 = 0
            if (r4 == 0) goto L_0x0026
            r4 = r5
            goto L_0x0028
        L_0x0026:
            r4 = r18
        L_0x0028:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x002f
            java.lang.String r6 = "ALL"
            goto L_0x0031
        L_0x002f:
            r6 = r19
        L_0x0031:
            r7 = r0 & 32
            r8 = 0
            if (r7 == 0) goto L_0x0039
            r10 = r8
            goto L_0x003b
        L_0x0039:
            r10 = r20
        L_0x003b:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x0040
            goto L_0x0042
        L_0x0040:
            r5 = r22
        L_0x0042:
            r7 = r0 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L_0x004d
            com.oplus.nearx.track.internal.common.UploadType r7 = com.oplus.nearx.track.internal.common.UploadType.TIMING
            int r7 = r7.value()
            goto L_0x004f
        L_0x004d:
            r7 = r23
        L_0x004f:
            r12 = r0 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L_0x005a
            com.oplus.nearx.track.internal.common.DataType r12 = com.oplus.nearx.track.internal.common.DataType.BIZ
            int r12 = r12.value()
            goto L_0x005c
        L_0x005a:
            r12 = r24
        L_0x005c:
            r13 = r0 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L_0x0063
            java.lang.String r13 = "[0-100000]"
            goto L_0x0065
        L_0x0063:
            r13 = r25
        L_0x0065:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x006a
            goto L_0x006c
        L_0x006a:
            r8 = r26
        L_0x006c:
            r15 = r1
            r16 = r2
            r17 = r3
            r18 = r4
            r19 = r6
            r20 = r10
            r22 = r5
            r23 = r7
            r24 = r12
            r25 = r13
            r26 = r8
            r14.<init>(r15, r16, r17, r18, r19, r20, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity.<init>(java.lang.String, java.lang.String, int, boolean, java.lang.String, long, int, int, int, java.lang.String, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
