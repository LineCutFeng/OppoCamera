package com.oplus.breakpad;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.u8b;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SceneCrashInfo.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b.\b\b\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0001\\B¥\u0001\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u001d\u001a\u00020\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010 \u001a\u00020\u0005\u0012\b\b\u0002\u0010!\u001a\u00020\u0005\u0012\b\b\u0002\u0010\"\u001a\u00020\u0005\u0012\b\b\u0002\u0010#\u001a\u00020\u0005\u0012\b\b\u0002\u0010$\u001a\u00020\u0005\u0012\b\b\u0002\u0010%\u001a\u00020\u0005\u0012\b\b\u0002\u0010&\u001a\u00020\u0005\u0012\b\b\u0002\u0010'\u001a\u00020\u0005\u0012\b\b\u0002\u0010(\u001a\u00020\r\u0012\b\b\u0002\u0010)\u001a\u00020\u0005¢\u0006\u0004\bX\u0010YB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bX\u0010ZJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u000e\u001a\u00020\rHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\rHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J§\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u001d\u001a\u00020\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u00052\b\b\u0002\u0010%\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\r2\b\b\u0002\u0010)\u001a\u00020\u0005HÆ\u0001J\t\u0010+\u001a\u00020\nHÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001J\u0013\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003R$\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u00101\u001a\u0004\b6\u00103\"\u0004\b7\u00105R\"\u0010\u001d\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u00101\u001a\u0004\b=\u00103\"\u0004\b>\u00105R$\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u00101\u001a\u0004\b?\u00103\"\u0004\b@\u00105R\"\u0010 \u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010!\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010A\u001a\u0004\bF\u0010C\"\u0004\bG\u0010ER\"\u0010\"\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010A\u001a\u0004\bH\u0010C\"\u0004\bI\u0010ER\"\u0010#\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010A\u001a\u0004\bJ\u0010C\"\u0004\bK\u0010ER\"\u0010$\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010A\u001a\u0004\bL\u0010C\"\u0004\bM\u0010ER\"\u0010%\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010A\u001a\u0004\bN\u0010C\"\u0004\bO\u0010ER\"\u0010&\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010A\u001a\u0004\bP\u0010C\"\u0004\bQ\u0010ER\"\u0010'\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010A\u001a\u0004\bR\u0010C\"\u0004\bS\u0010ER\"\u0010(\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u00108\u001a\u0004\bT\u0010:\"\u0004\bU\u0010<R\"\u0010)\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010A\u001a\u0004\bV\u0010C\"\u0004\bW\u0010E¨\u0006]"}, d2 = {"Lcom/oplus/breakpad/SceneCrashInfo;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "component1", "component2", "", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "scene", "carriedMsg", "crashTime", "backtrace", "strerror", "si_signo", "si_errno", "si_code", "si_tid", "si_overrun", "si_pid", "si_uid", "si_status", "si_band", "si_fd", "copy", "toString", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "getScene", "()Ljava/lang/String;", "setScene", "(Ljava/lang/String;)V", "getCarriedMsg", "setCarriedMsg", "J", "getCrashTime", "()J", "setCrashTime", "(J)V", "getBacktrace", "setBacktrace", "getStrerror", "setStrerror", "I", "getSi_signo", "()I", "setSi_signo", "(I)V", "getSi_errno", "setSi_errno", "getSi_code", "setSi_code", "getSi_tid", "setSi_tid", "getSi_overrun", "setSi_overrun", "getSi_pid", "setSi_pid", "getSi_uid", "setSi_uid", "getSi_status", "setSi_status", "getSi_band", "setSi_band", "getSi_fd", "setSi_fd", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;IIIIIIIIJI)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "libbreakpad_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class SceneCrashInfo implements Parcelable, Serializable {
    public static final a CREATOR = new a();
    private static final long serialVersionUID = 0;
    private String backtrace;
    private String carriedMsg;
    private long crashTime;
    private String scene;
    private long si_band;
    private int si_code;
    private int si_errno;
    private int si_fd;
    private int si_overrun;
    private int si_pid;
    private int si_signo;
    private int si_status;
    private int si_tid;
    private int si_uid;
    private String strerror;

    /* compiled from: SceneCrashInfo.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<SceneCrashInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SceneCrashInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SceneCrashInfo(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SceneCrashInfo[] newArray(int i) {
            return new SceneCrashInfo[i];
        }
    }

    public SceneCrashInfo() {
        this(null, null, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, null);
    }

    public final String component1() {
        return this.scene;
    }

    public final int component10() {
        return this.si_overrun;
    }

    public final int component11() {
        return this.si_pid;
    }

    public final int component12() {
        return this.si_uid;
    }

    public final int component13() {
        return this.si_status;
    }

    public final long component14() {
        return this.si_band;
    }

    public final int component15() {
        return this.si_fd;
    }

    public final String component2() {
        return this.carriedMsg;
    }

    public final long component3() {
        return this.crashTime;
    }

    public final String component4() {
        return this.backtrace;
    }

    public final String component5() {
        return this.strerror;
    }

    public final int component6() {
        return this.si_signo;
    }

    public final int component7() {
        return this.si_errno;
    }

    public final int component8() {
        return this.si_code;
    }

    public final int component9() {
        return this.si_tid;
    }

    public final SceneCrashInfo copy(String str, String str2, long j, String str3, String str4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9) {
        return new SceneCrashInfo(str, str2, j, str3, str4, i, i2, i3, i4, i5, i6, i7, i8, j2, i9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneCrashInfo)) {
            return false;
        }
        SceneCrashInfo sceneCrashInfo = (SceneCrashInfo) obj;
        if (Intrinsics.areEqual(this.scene, sceneCrashInfo.scene) && Intrinsics.areEqual(this.carriedMsg, sceneCrashInfo.carriedMsg) && this.crashTime == sceneCrashInfo.crashTime && Intrinsics.areEqual(this.backtrace, sceneCrashInfo.backtrace) && Intrinsics.areEqual(this.strerror, sceneCrashInfo.strerror) && this.si_signo == sceneCrashInfo.si_signo && this.si_errno == sceneCrashInfo.si_errno && this.si_code == sceneCrashInfo.si_code && this.si_tid == sceneCrashInfo.si_tid && this.si_overrun == sceneCrashInfo.si_overrun && this.si_pid == sceneCrashInfo.si_pid && this.si_uid == sceneCrashInfo.si_uid && this.si_status == sceneCrashInfo.si_status && this.si_band == sceneCrashInfo.si_band && this.si_fd == sceneCrashInfo.si_fd) {
            return true;
        }
        return false;
    }

    public final String getBacktrace() {
        return this.backtrace;
    }

    public final String getCarriedMsg() {
        return this.carriedMsg;
    }

    public final long getCrashTime() {
        return this.crashTime;
    }

    public final String getScene() {
        return this.scene;
    }

    public final long getSi_band() {
        return this.si_band;
    }

    public final int getSi_code() {
        return this.si_code;
    }

    public final int getSi_errno() {
        return this.si_errno;
    }

    public final int getSi_fd() {
        return this.si_fd;
    }

    public final int getSi_overrun() {
        return this.si_overrun;
    }

    public final int getSi_pid() {
        return this.si_pid;
    }

    public final int getSi_signo() {
        return this.si_signo;
    }

    public final int getSi_status() {
        return this.si_status;
    }

    public final int getSi_tid() {
        return this.si_tid;
    }

    public final int getSi_uid() {
        return this.si_uid;
    }

    public final String getStrerror() {
        return this.strerror;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.scene;
        int i4 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i5 = i * 31;
        String str2 = this.carriedMsg;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a2 = u8b.a(this.crashTime, (i5 + i2) * 31, 31);
        String str3 = this.backtrace;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i6 = (a2 + i3) * 31;
        String str4 = this.strerror;
        if (str4 != null) {
            i4 = str4.hashCode();
        }
        return Integer.hashCode(this.si_fd) + u8b.a(this.si_band, l65.a(this.si_status, l65.a(this.si_uid, l65.a(this.si_pid, l65.a(this.si_overrun, l65.a(this.si_tid, l65.a(this.si_code, l65.a(this.si_errno, l65.a(this.si_signo, (i6 + i4) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setBacktrace(String str) {
        this.backtrace = str;
    }

    public final void setCarriedMsg(String str) {
        this.carriedMsg = str;
    }

    public final void setCrashTime(long j) {
        this.crashTime = j;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setSi_band(long j) {
        this.si_band = j;
    }

    public final void setSi_code(int i) {
        this.si_code = i;
    }

    public final void setSi_errno(int i) {
        this.si_errno = i;
    }

    public final void setSi_fd(int i) {
        this.si_fd = i;
    }

    public final void setSi_overrun(int i) {
        this.si_overrun = i;
    }

    public final void setSi_pid(int i) {
        this.si_pid = i;
    }

    public final void setSi_signo(int i) {
        this.si_signo = i;
    }

    public final void setSi_status(int i) {
        this.si_status = i;
    }

    public final void setSi_tid(int i) {
        this.si_tid = i;
    }

    public final void setSi_uid(int i) {
        this.si_uid = i;
    }

    public final void setStrerror(String str) {
        this.strerror = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("SceneCrashInfo(scene=");
        sb.append(this.scene);
        sb.append(", carriedMsg=");
        sb.append(this.carriedMsg);
        sb.append(", crashTime=");
        sb.append(this.crashTime);
        sb.append(", backtrace=");
        sb.append(this.backtrace);
        sb.append(", strerror=");
        sb.append(this.strerror);
        sb.append(", si_signo=");
        sb.append(this.si_signo);
        sb.append(", si_errno=");
        sb.append(this.si_errno);
        sb.append(", si_code=");
        sb.append(this.si_code);
        sb.append(", si_tid=");
        sb.append(this.si_tid);
        sb.append(", si_overrun=");
        sb.append(this.si_overrun);
        sb.append(", si_pid=");
        sb.append(this.si_pid);
        sb.append(", si_uid=");
        sb.append(this.si_uid);
        sb.append(", si_status=");
        sb.append(this.si_status);
        sb.append(", si_band=");
        sb.append(this.si_band);
        sb.append(", si_fd=");
        return kj1.a(sb, this.si_fd, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.scene);
        parcel.writeString(this.carriedMsg);
        parcel.writeLong(this.crashTime);
        parcel.writeString(this.backtrace);
        parcel.writeString(this.strerror);
        parcel.writeInt(this.si_signo);
        parcel.writeInt(this.si_errno);
        parcel.writeInt(this.si_code);
        parcel.writeInt(this.si_tid);
        parcel.writeInt(this.si_overrun);
        parcel.writeInt(this.si_pid);
        parcel.writeInt(this.si_uid);
        parcel.writeInt(this.si_status);
        parcel.writeLong(this.si_band);
        parcel.writeInt(this.si_fd);
    }

    public SceneCrashInfo(String str, String str2, long j, String str3, String str4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9) {
        this.scene = str;
        this.carriedMsg = str2;
        this.crashTime = j;
        this.backtrace = str3;
        this.strerror = str4;
        this.si_signo = i;
        this.si_errno = i2;
        this.si_code = i3;
        this.si_tid = i4;
        this.si_overrun = i5;
        this.si_pid = i6;
        this.si_uid = i7;
        this.si_status = i8;
        this.si_band = j2;
        this.si_fd = i9;
    }

    public /* synthetic */ SceneCrashInfo(String str, String str2, long j, String str3, String str4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? 0 : j, (i10 & 8) != 0 ? null : str3, (i10 & 16) == 0 ? str4 : null, (i10 & 32) != 0 ? 0 : i, (i10 & 64) != 0 ? 0 : i2, (i10 & 128) != 0 ? 0 : i3, (i10 & 256) != 0 ? 0 : i4, (i10 & 512) != 0 ? 0 : i5, (i10 & 1024) != 0 ? 0 : i6, (i10 & 2048) != 0 ? 0 : i7, (i10 & 4096) != 0 ? 0 : i8, (i10 & 8192) != 0 ? 0 : j2, (i10 & 16384) != 0 ? 0 : i9);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public SceneCrashInfo(Parcel parcel) {
        this(null, null, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, null);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.scene = parcel.readString();
        this.carriedMsg = parcel.readString();
        this.crashTime = parcel.readLong();
        this.backtrace = parcel.readString();
        this.strerror = parcel.readString();
        this.si_signo = parcel.readInt();
        this.si_errno = parcel.readInt();
        this.si_code = parcel.readInt();
        this.si_tid = parcel.readInt();
        this.si_overrun = parcel.readInt();
        this.si_pid = parcel.readInt();
        this.si_uid = parcel.readInt();
        this.si_status = parcel.readInt();
        this.si_band = parcel.readLong();
        this.si_fd = parcel.readInt();
    }
}
