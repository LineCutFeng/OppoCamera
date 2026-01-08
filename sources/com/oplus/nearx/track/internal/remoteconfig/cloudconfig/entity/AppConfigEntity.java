package com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity;

import androidx.annotation.Keep;
import com.heytap.nearx.cloudconfig.anotation.FieldIndex;
import com.oplus.aiunit.vision.c21;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.u8b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppConfigEntity.kt */
@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b<\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007¢\u0006\u0002\u0010\u0013J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0007HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\fHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0007HÆ\u0001J\u0013\u0010D\u001a\u00020\u00072\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\u0005HÖ\u0001J\t\u0010G\u001a\u00020\fHÖ\u0001R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001e\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001e\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010\u0017¨\u0006H"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigEntity;", "", "uploadIntervalTime", "", "uploadIntervalCount", "", "enableFlush", "", "balanceIntervalTime", "balanceSwitch", "balanceFlushIntervalTime", "testDeviceList", "", "balanceHeadSwitch", "hashTimeFrom", "hashTimeUntil", "hashUploadIntervalCount", "disableNetConnectedFlush", "enableHLog", "(JIZJZJLjava/lang/String;JJJIZZ)V", "getBalanceFlushIntervalTime", "()J", "setBalanceFlushIntervalTime", "(J)V", "getBalanceHeadSwitch", "setBalanceHeadSwitch", "getBalanceIntervalTime", "setBalanceIntervalTime", "getBalanceSwitch", "()Z", "setBalanceSwitch", "(Z)V", "getDisableNetConnectedFlush", "setDisableNetConnectedFlush", "getEnableFlush", "setEnableFlush", "getEnableHLog", "setEnableHLog", "getHashTimeFrom", "setHashTimeFrom", "getHashTimeUntil", "setHashTimeUntil", "getHashUploadIntervalCount", "()I", "setHashUploadIntervalCount", "(I)V", "getTestDeviceList", "()Ljava/lang/String;", "setTestDeviceList", "(Ljava/lang/String;)V", "getUploadIntervalCount", "setUploadIntervalCount", "getUploadIntervalTime", "setUploadIntervalTime", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "core-statistics_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes11.dex */
public final class AppConfigEntity {
    @FieldIndex(index = 8)
    private long balanceFlushIntervalTime;
    @FieldIndex(index = 10)
    private long balanceHeadSwitch;
    @FieldIndex(index = 6)
    private long balanceIntervalTime;
    @FieldIndex(index = 7)
    private boolean balanceSwitch;
    @FieldIndex(index = 14)
    private boolean disableNetConnectedFlush;
    @FieldIndex(index = 5)
    private boolean enableFlush;
    @FieldIndex(index = 15)
    private boolean enableHLog;
    @FieldIndex(index = 11)
    private long hashTimeFrom;
    @FieldIndex(index = 12)
    private long hashTimeUntil;
    @FieldIndex(index = 13)
    private int hashUploadIntervalCount;
    @FieldIndex(index = 9)
    private String testDeviceList;
    @FieldIndex(index = 2)
    private int uploadIntervalCount;
    @FieldIndex(index = 1)
    private long uploadIntervalTime;

    public AppConfigEntity() {
        this(0, 0, false, 0, false, 0, null, 0, 0, 0, 0, false, false, 8191, null);
    }

    public final long component1() {
        return this.uploadIntervalTime;
    }

    public final long component10() {
        return this.hashTimeUntil;
    }

    public final int component11() {
        return this.hashUploadIntervalCount;
    }

    public final boolean component12() {
        return this.disableNetConnectedFlush;
    }

    public final boolean component13() {
        return this.enableHLog;
    }

    public final int component2() {
        return this.uploadIntervalCount;
    }

    public final boolean component3() {
        return this.enableFlush;
    }

    public final long component4() {
        return this.balanceIntervalTime;
    }

    public final boolean component5() {
        return this.balanceSwitch;
    }

    public final long component6() {
        return this.balanceFlushIntervalTime;
    }

    public final String component7() {
        return this.testDeviceList;
    }

    public final long component8() {
        return this.balanceHeadSwitch;
    }

    public final long component9() {
        return this.hashTimeFrom;
    }

    public final AppConfigEntity copy(long j, int i, boolean z, long j2, boolean z2, long j3, String str, long j4, long j5, long j6, int i2, boolean z3, boolean z4) {
        Intrinsics.checkParameterIsNotNull(str, "testDeviceList");
        return new AppConfigEntity(j, i, z, j2, z2, j3, str, j4, j5, j6, i2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppConfigEntity)) {
            return false;
        }
        AppConfigEntity appConfigEntity = (AppConfigEntity) obj;
        if (this.uploadIntervalTime == appConfigEntity.uploadIntervalTime && this.uploadIntervalCount == appConfigEntity.uploadIntervalCount && this.enableFlush == appConfigEntity.enableFlush && this.balanceIntervalTime == appConfigEntity.balanceIntervalTime && this.balanceSwitch == appConfigEntity.balanceSwitch && this.balanceFlushIntervalTime == appConfigEntity.balanceFlushIntervalTime && Intrinsics.areEqual(this.testDeviceList, appConfigEntity.testDeviceList) && this.balanceHeadSwitch == appConfigEntity.balanceHeadSwitch && this.hashTimeFrom == appConfigEntity.hashTimeFrom && this.hashTimeUntil == appConfigEntity.hashTimeUntil && this.hashUploadIntervalCount == appConfigEntity.hashUploadIntervalCount && this.disableNetConnectedFlush == appConfigEntity.disableNetConnectedFlush && this.enableHLog == appConfigEntity.enableHLog) {
            return true;
        }
        return false;
    }

    public final long getBalanceFlushIntervalTime() {
        return this.balanceFlushIntervalTime;
    }

    public final long getBalanceHeadSwitch() {
        return this.balanceHeadSwitch;
    }

    public final long getBalanceIntervalTime() {
        return this.balanceIntervalTime;
    }

    public final boolean getBalanceSwitch() {
        return this.balanceSwitch;
    }

    public final boolean getDisableNetConnectedFlush() {
        return this.disableNetConnectedFlush;
    }

    public final boolean getEnableFlush() {
        return this.enableFlush;
    }

    public final boolean getEnableHLog() {
        return this.enableHLog;
    }

    public final long getHashTimeFrom() {
        return this.hashTimeFrom;
    }

    public final long getHashTimeUntil() {
        return this.hashTimeUntil;
    }

    public final int getHashUploadIntervalCount() {
        return this.hashUploadIntervalCount;
    }

    public final String getTestDeviceList() {
        return this.testDeviceList;
    }

    public final int getUploadIntervalCount() {
        return this.uploadIntervalCount;
    }

    public final long getUploadIntervalTime() {
        return this.uploadIntervalTime;
    }

    public int hashCode() {
        int i;
        int a2 = l65.a(this.uploadIntervalCount, Long.hashCode(this.uploadIntervalTime) * 31, 31);
        boolean z = this.enableFlush;
        int i2 = 1;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        int a3 = u8b.a(this.balanceIntervalTime, (a2 + i3) * 31, 31);
        boolean z2 = this.balanceSwitch;
        if (z2) {
            z2 = true;
        }
        int i6 = z2 ? 1 : 0;
        int i7 = z2 ? 1 : 0;
        int i8 = z2 ? 1 : 0;
        int a4 = u8b.a(this.balanceFlushIntervalTime, (a3 + i6) * 31, 31);
        String str = this.testDeviceList;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int a5 = l65.a(this.hashUploadIntervalCount, u8b.a(this.hashTimeUntil, u8b.a(this.hashTimeFrom, u8b.a(this.balanceHeadSwitch, (a4 + i) * 31, 31), 31), 31), 31);
        boolean z3 = this.disableNetConnectedFlush;
        if (z3) {
            z3 = true;
        }
        int i9 = z3 ? 1 : 0;
        int i10 = z3 ? 1 : 0;
        int i11 = z3 ? 1 : 0;
        int i12 = (a5 + i9) * 31;
        boolean z4 = this.enableHLog;
        if (!z4) {
            i2 = z4 ? 1 : 0;
        }
        return i12 + i2;
    }

    public final void setBalanceFlushIntervalTime(long j) {
        this.balanceFlushIntervalTime = j;
    }

    public final void setBalanceHeadSwitch(long j) {
        this.balanceHeadSwitch = j;
    }

    public final void setBalanceIntervalTime(long j) {
        this.balanceIntervalTime = j;
    }

    public final void setBalanceSwitch(boolean z) {
        this.balanceSwitch = z;
    }

    public final void setDisableNetConnectedFlush(boolean z) {
        this.disableNetConnectedFlush = z;
    }

    public final void setEnableFlush(boolean z) {
        this.enableFlush = z;
    }

    public final void setEnableHLog(boolean z) {
        this.enableHLog = z;
    }

    public final void setHashTimeFrom(long j) {
        this.hashTimeFrom = j;
    }

    public final void setHashTimeUntil(long j) {
        this.hashTimeUntil = j;
    }

    public final void setHashUploadIntervalCount(int i) {
        this.hashUploadIntervalCount = i;
    }

    public final void setTestDeviceList(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.testDeviceList = str;
    }

    public final void setUploadIntervalCount(int i) {
        this.uploadIntervalCount = i;
    }

    public final void setUploadIntervalTime(long j) {
        this.uploadIntervalTime = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AppConfigEntity(uploadIntervalTime=");
        sb.append(this.uploadIntervalTime);
        sb.append(", uploadIntervalCount=");
        sb.append(this.uploadIntervalCount);
        sb.append(", enableFlush=");
        sb.append(this.enableFlush);
        sb.append(", balanceIntervalTime=");
        sb.append(this.balanceIntervalTime);
        sb.append(", balanceSwitch=");
        sb.append(this.balanceSwitch);
        sb.append(", balanceFlushIntervalTime=");
        sb.append(this.balanceFlushIntervalTime);
        sb.append(", testDeviceList=");
        sb.append(this.testDeviceList);
        sb.append(", balanceHeadSwitch=");
        sb.append(this.balanceHeadSwitch);
        sb.append(", hashTimeFrom=");
        sb.append(this.hashTimeFrom);
        sb.append(", hashTimeUntil=");
        sb.append(this.hashTimeUntil);
        sb.append(", hashUploadIntervalCount=");
        sb.append(this.hashUploadIntervalCount);
        sb.append(", disableNetConnectedFlush=");
        sb.append(this.disableNetConnectedFlush);
        sb.append(", enableHLog=");
        return c21.b(sb, this.enableHLog, ")");
    }

    public AppConfigEntity(long j, int i, boolean z, long j2, boolean z2, long j3, String str, long j4, long j5, long j6, int i2, boolean z3, boolean z4) {
        Intrinsics.checkParameterIsNotNull(str, "testDeviceList");
        this.uploadIntervalTime = j;
        this.uploadIntervalCount = i;
        this.enableFlush = z;
        this.balanceIntervalTime = j2;
        this.balanceSwitch = z2;
        this.balanceFlushIntervalTime = j3;
        this.testDeviceList = str;
        this.balanceHeadSwitch = j4;
        this.hashTimeFrom = j5;
        this.hashTimeUntil = j6;
        this.hashUploadIntervalCount = i2;
        this.disableNetConnectedFlush = z3;
        this.enableHLog = z4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AppConfigEntity(long r21, int r23, boolean r24, long r25, boolean r27, long r28, java.lang.String r30, long r31, long r33, long r35, int r37, boolean r38, boolean r39, int r40, kotlin.jvm.internal.DefaultConstructorMarker r41) {
        /*
            r20 = this;
            r0 = r40
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0009
            r4 = 15000(0x3a98, double:7.411E-320)
            goto L_0x000b
        L_0x0009:
            r4 = r21
        L_0x000b:
            r1 = r0 & 2
            if (r1 == 0) goto L_0x0012
            r1 = 100
            goto L_0x0014
        L_0x0012:
            r1 = r23
        L_0x0014:
            r6 = r0 & 4
            r7 = 1
            if (r6 == 0) goto L_0x001b
            r6 = r7
            goto L_0x001d
        L_0x001b:
            r6 = r24
        L_0x001d:
            r8 = r0 & 8
            r9 = 3600000(0x36ee80, double:1.7786363E-317)
            if (r8 == 0) goto L_0x0026
            r11 = r9
            goto L_0x0028
        L_0x0026:
            r11 = r25
        L_0x0028:
            r8 = r0 & 16
            if (r8 == 0) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r7 = r27
        L_0x002f:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0035
            r13 = r9
            goto L_0x0037
        L_0x0035:
            r13 = r28
        L_0x0037:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x003e
            java.lang.String r8 = ""
            goto L_0x0040
        L_0x003e:
            r8 = r30
        L_0x0040:
            r15 = r0 & 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L_0x004a
            r15 = 4294901760(0xffff0000, double:2.121963412E-314)
            goto L_0x004c
        L_0x004a:
            r15 = r31
        L_0x004c:
            r2 = r0 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L_0x0053
            r17 = 15000(0x3a98, double:7.411E-320)
            goto L_0x0055
        L_0x0053:
            r17 = r33
        L_0x0055:
            r2 = r0 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L_0x005a
            goto L_0x005c
        L_0x005a:
            r9 = r35
        L_0x005c:
            r2 = r0 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L_0x0063
            r2 = 300(0x12c, float:4.2E-43)
            goto L_0x0065
        L_0x0063:
            r2 = r37
        L_0x0065:
            r3 = r0 & 2048(0x800, float:2.87E-42)
            r19 = 0
            if (r3 == 0) goto L_0x006e
            r3 = r19
            goto L_0x0070
        L_0x006e:
            r3 = r38
        L_0x0070:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x0075
            goto L_0x0077
        L_0x0075:
            r19 = r39
        L_0x0077:
            r21 = r4
            r23 = r1
            r24 = r6
            r25 = r11
            r27 = r7
            r28 = r13
            r30 = r8
            r31 = r15
            r33 = r17
            r35 = r9
            r37 = r2
            r38 = r3
            r39 = r19
            r20.<init>(r21, r23, r24, r25, r27, r28, r30, r31, r33, r35, r37, r38, r39)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigEntity.<init>(long, int, boolean, long, boolean, long, java.lang.String, long, long, long, int, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
