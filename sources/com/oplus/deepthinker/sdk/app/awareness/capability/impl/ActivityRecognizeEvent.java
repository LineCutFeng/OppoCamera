package com.oplus.deepthinker.sdk.app.awareness.capability.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.mu7;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivityRecognizeEvent.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u0000 \"2\u00020\u0001:\u0001#B\u001f\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010!J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\t\u0010\n\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/ActivityRecognizeEvent;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "component1", "component2", "", "component3", "activityType", "transitionType", "eventTimeMillis", "copy", "", "toString", "hashCode", "", "other", "", "equals", "I", "getActivityType", "()I", "getTransitionType", "J", "getEventTimeMillis", "()J", "<init>", "(IIJ)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class ActivityRecognizeEvent implements Parcelable {
    public static final int ACTIVITY_MODE_IN_ELEVATOR = 312;
    public static final int ACTIVITY_MODE_IN_FOUR_WHEELER_VEHICLE = 311;
    public static final int ACTIVITY_MODE_IN_RAIL_VEHICLE = 309;
    public static final int ACTIVITY_MODE_IN_ROAD_VEHICLE = 308;
    public static final int ACTIVITY_MODE_IN_TRANSPORTATION = 313;
    public static final int ACTIVITY_MODE_IN_TWO_WHEELER_VEHICLE = 310;
    public static final int ACTIVITY_MODE_IN_VEHICLE = 300;
    public static final int ACTIVITY_MODE_ON_BICYCLE = 301;
    public static final int ACTIVITY_MODE_ON_FOOT = 302;
    public static final int ACTIVITY_MODE_RUNNING = 307;
    public static final int ACTIVITY_MODE_STILL = 303;
    public static final int ACTIVITY_MODE_TILTING = 305;
    public static final int ACTIVITY_MODE_UNKNOWN_ACTIVITY = 304;
    public static final int ACTIVITY_MODE_WALKING = 306;
    public static final String BUNDLE_KEY_ACTIVITY_RECOGNIZE_EVENT = "activity_recognize_event";
    public static final String BUNDLE_KEY_ACTIVITY_TYPE = "activity_type";
    public static final String BUNDLE_KEY_EVENT_TIME = "event_time";
    public static final String BUNDLE_KEY_TRANSITION_TYPE = "transition_type";
    public static final a CREATOR = new a();
    private final int activityType;
    private final long eventTimeMillis;
    private final int transitionType;

    /* compiled from: ActivityRecognizeEvent.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<ActivityRecognizeEvent> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ActivityRecognizeEvent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ActivityRecognizeEvent(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ActivityRecognizeEvent[] newArray(int i) {
            return new ActivityRecognizeEvent[i];
        }
    }

    public ActivityRecognizeEvent(int i, int i2, long j) {
        this.activityType = i;
        this.transitionType = i2;
        this.eventTimeMillis = j;
    }

    public static /* synthetic */ ActivityRecognizeEvent copy$default(ActivityRecognizeEvent activityRecognizeEvent, int i, int i2, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = activityRecognizeEvent.activityType;
        }
        if ((i3 & 2) != 0) {
            i2 = activityRecognizeEvent.transitionType;
        }
        if ((i3 & 4) != 0) {
            j = activityRecognizeEvent.eventTimeMillis;
        }
        return activityRecognizeEvent.copy(i, i2, j);
    }

    public final int component1() {
        return this.activityType;
    }

    public final int component2() {
        return this.transitionType;
    }

    public final long component3() {
        return this.eventTimeMillis;
    }

    public final ActivityRecognizeEvent copy(int i, int i2, long j) {
        return new ActivityRecognizeEvent(i, i2, j);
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
        if (!(obj instanceof ActivityRecognizeEvent)) {
            return false;
        }
        ActivityRecognizeEvent activityRecognizeEvent = (ActivityRecognizeEvent) obj;
        if (this.activityType == activityRecognizeEvent.activityType && this.transitionType == activityRecognizeEvent.transitionType && this.eventTimeMillis == activityRecognizeEvent.eventTimeMillis) {
            return true;
        }
        return false;
    }

    public final int getActivityType() {
        return this.activityType;
    }

    public final long getEventTimeMillis() {
        return this.eventTimeMillis;
    }

    public final int getTransitionType() {
        return this.transitionType;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Long.hashCode(this.eventTimeMillis) + l65.a(this.transitionType, Integer.hashCode(this.activityType) * 31, 31);
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("ActivityRecognizeEvent(activityType=");
        sb.append(this.activityType);
        sb.append(", transitionType=");
        sb.append(this.transitionType);
        sb.append(", eventTimeMillis=");
        return mu7.a(sb, this.eventTimeMillis, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.activityType);
        parcel.writeInt(this.transitionType);
        parcel.writeLong(this.eventTimeMillis);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public ActivityRecognizeEvent(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readLong());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
