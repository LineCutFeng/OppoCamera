package com.oplus.deepthinker.sdk.app.awareness.capability.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.mu7;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AwakeDetectionEvent.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0019J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\t\u0010\n\u001a\u00020\tHÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/AwakeDetectionEvent;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "component1", "awakeTimeStamp", "copy", "", "toString", "hashCode", "", "other", "", "equals", "J", "getAwakeTimeStamp", "()J", "<init>", "(J)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class AwakeDetectionEvent implements Parcelable {
    public static final String BUNDLE_KEY_AWAKE_DETECTION_EVENT = "awake_detection_event";
    public static final String BUNDLE_KEY_AWAKE_TIME_STAMP = "awake_time_stamp";
    public static final a CREATOR = new a();
    private final long awakeTimeStamp;

    /* compiled from: AwakeDetectionEvent.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<AwakeDetectionEvent> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AwakeDetectionEvent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AwakeDetectionEvent(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AwakeDetectionEvent[] newArray(int i) {
            return new AwakeDetectionEvent[i];
        }
    }

    public AwakeDetectionEvent(long j) {
        this.awakeTimeStamp = j;
    }

    public static /* synthetic */ AwakeDetectionEvent copy$default(AwakeDetectionEvent awakeDetectionEvent, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = awakeDetectionEvent.awakeTimeStamp;
        }
        return awakeDetectionEvent.copy(j);
    }

    public final long component1() {
        return this.awakeTimeStamp;
    }

    public final AwakeDetectionEvent copy(long j) {
        return new AwakeDetectionEvent(j);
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
        if ((obj instanceof AwakeDetectionEvent) && this.awakeTimeStamp == ((AwakeDetectionEvent) obj).awakeTimeStamp) {
            return true;
        }
        return false;
    }

    public final long getAwakeTimeStamp() {
        return this.awakeTimeStamp;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Long.hashCode(this.awakeTimeStamp);
    }

    @Override // java.lang.Object
    public String toString() {
        return mu7.a(new StringBuilder("AwakeDetectionEvent(awakeTimeStamp="), this.awakeTimeStamp, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeLong(this.awakeTimeStamp);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AwakeDetectionEvent(Parcel parcel) {
        this(parcel.readLong());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
