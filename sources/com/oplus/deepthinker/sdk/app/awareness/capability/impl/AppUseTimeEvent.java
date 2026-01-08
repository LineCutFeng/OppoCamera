package com.oplus.deepthinker.sdk.app.awareness.capability.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.u8b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppUseTimeEvent.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u0000 \"2\u00020\u0001:\u0001#B%\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010!J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J\t\u0010\r\u001a\u00020\u000bHÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000bHÆ\u0001J\t\u0010\u0012\u001a\u00020\tHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006$"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/AppUseTimeEvent;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "component1", "", "component2", "component3", "packageName", "startTime", "endTime", "copy", "toString", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "getPackageName", "()Ljava/lang/String;", "J", "getStartTime", "()J", "getEndTime", "<init>", "(Ljava/lang/String;JJ)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class AppUseTimeEvent implements Parcelable {
    public static final String BUNDLE_KEY_APP_USE_TIME_EVENT = "app_use_time_event";
    public static final String BUNDLE_KEY_END_TIME = "end_time";
    public static final String BUNDLE_KEY_PACKAGE_NAME = "package_name";
    public static final String BUNDLE_KEY_START_TIME = "start_time";
    public static final a CREATOR = new a();
    private final long endTime;
    private final String packageName;
    private final long startTime;

    /* compiled from: AppUseTimeEvent.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<AppUseTimeEvent> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AppUseTimeEvent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AppUseTimeEvent(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AppUseTimeEvent[] newArray(int i) {
            return new AppUseTimeEvent[i];
        }
    }

    public AppUseTimeEvent(String str, long j, long j2) {
        this.packageName = str;
        this.startTime = j;
        this.endTime = j2;
    }

    public static /* synthetic */ AppUseTimeEvent copy$default(AppUseTimeEvent appUseTimeEvent, String str, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appUseTimeEvent.packageName;
        }
        if ((i & 2) != 0) {
            j = appUseTimeEvent.startTime;
        }
        if ((i & 4) != 0) {
            j2 = appUseTimeEvent.endTime;
        }
        return appUseTimeEvent.copy(str, j, j2);
    }

    public final String component1() {
        return this.packageName;
    }

    public final long component2() {
        return this.startTime;
    }

    public final long component3() {
        return this.endTime;
    }

    public final AppUseTimeEvent copy(String str, long j, long j2) {
        return new AppUseTimeEvent(str, j, j2);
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
        if (!(obj instanceof AppUseTimeEvent)) {
            return false;
        }
        AppUseTimeEvent appUseTimeEvent = (AppUseTimeEvent) obj;
        if (Intrinsics.areEqual(this.packageName, appUseTimeEvent.packageName) && this.startTime == appUseTimeEvent.startTime && this.endTime == appUseTimeEvent.endTime) {
            return true;
        }
        return false;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        String str = this.packageName;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Long.hashCode(this.endTime) + u8b.a(this.startTime, i * 31, 31);
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("AppUseTimeEvent(packageName=");
        sb.append((Object) this.packageName);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        return mu7.a(sb, this.endTime, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.packageName);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
    }

    public /* synthetic */ AppUseTimeEvent(String str, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? 0 : j, (i & 4) != 0 ? 0 : j2);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AppUseTimeEvent(Parcel parcel) {
        this(parcel.readString(), parcel.readLong(), parcel.readLong());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
