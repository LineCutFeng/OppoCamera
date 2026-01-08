package com.oplus.deepthinker.sdk.app.awareness.capability.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.m8j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudLocationEvent.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\b\u0018\u0000 %2\u00020\u0001:\u0001&B\u0019\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010$J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\u0004HÆ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/CloudLocationEvent;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "toString", "component1", "component2", "type", "state", "copy", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "I", "getState", "()I", "Landroid/os/Bundle;", "extra", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "setExtra", "(Landroid/os/Bundle;)V", "<init>", "(Ljava/lang/String;I)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class CloudLocationEvent implements Parcelable {
    public static final String BUNDLE_KEY_CLOUD_LOCATION_EVENT = "cloud_location_event";
    public static final String BUNDLE_KEY_CONDITION_STATE = "conditionState";
    public static final String BUNDLE_KEY_EXPIRE = "expire";
    public static final String BUNDLE_KEY_POI_DETAILS = "poiDetails";
    public static final String BUNDLE_KEY_STATE = "state";
    public static final String BUNDLE_KEY_TYPE = "type";
    public static final int CONDITION_AVAILABLE = 1000;
    public static final int CONDITION_UNAVAILABLE_DT_SWITCH_OFF = 1003;
    public static final int CONDITION_UNAVAILABLE_LOCATION_NOT_GRANTED = 1002;
    public static final int CONDITION_UNAVAILABLE_LOCATION_OFF = 1001;
    public static final int CONDITION_UNAVAILABLE_POI_INVALID = 1004;
    public static final a CREATOR = new a();
    public static final String TAG = "CloudLocationEvent";
    private Bundle extra;
    private final int state;
    private final String type;

    /* compiled from: CloudLocationEvent.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<CloudLocationEvent> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CloudLocationEvent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CloudLocationEvent(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CloudLocationEvent[] newArray(int i) {
            return new CloudLocationEvent[i];
        }
    }

    public CloudLocationEvent(String str, int i) {
        this.type = str;
        this.state = i;
    }

    public static /* synthetic */ CloudLocationEvent copy$default(CloudLocationEvent cloudLocationEvent, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cloudLocationEvent.type;
        }
        if ((i2 & 2) != 0) {
            i = cloudLocationEvent.state;
        }
        return cloudLocationEvent.copy(str, i);
    }

    public final String component1() {
        return this.type;
    }

    public final int component2() {
        return this.state;
    }

    public final CloudLocationEvent copy(String str, int i) {
        return new CloudLocationEvent(str, i);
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
        if (!(obj instanceof CloudLocationEvent)) {
            return false;
        }
        CloudLocationEvent cloudLocationEvent = (CloudLocationEvent) obj;
        if (Intrinsics.areEqual(this.type, cloudLocationEvent.type) && this.state == cloudLocationEvent.state) {
            return true;
        }
        return false;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final int getState() {
        return this.state;
    }

    public final String getType() {
        return this.type;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        String str = this.type;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.state) + (i * 31);
    }

    public final void setExtra(Bundle bundle) {
        this.extra = bundle;
    }

    @Override // java.lang.Object
    public String toString() {
        String str;
        Long l;
        StringBuilder sb = new StringBuilder("CloudLocationEvent(type=");
        sb.append((Object) this.type);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", extra={poiDetails:");
        Bundle bundle = this.extra;
        Integer num = null;
        if (bundle == null) {
            str = null;
        } else {
            str = bundle.getString(BUNDLE_KEY_POI_DETAILS);
        }
        sb.append((Object) str);
        sb.append(", expire:");
        Bundle bundle2 = this.extra;
        if (bundle2 == null) {
            l = null;
        } else {
            l = Long.valueOf(bundle2.getLong(BUNDLE_KEY_EXPIRE));
        }
        sb.append(l);
        sb.append(", conditionState:");
        Bundle bundle3 = this.extra;
        if (bundle3 != null) {
            num = Integer.valueOf(bundle3.getInt(BUNDLE_KEY_CONDITION_STATE));
        }
        sb.append(num);
        sb.append("})");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.type);
        parcel.writeInt(this.state);
        parcel.writeBundle(this.extra);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public CloudLocationEvent(Parcel parcel) {
        this(parcel.readString(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        try {
            this.extra = parcel.readBundle(CloudLocationEvent.class.getClassLoader());
        } catch (IllegalStateException e) {
            m8j.g(TAG, Intrinsics.stringPlus("readBundle warning, ", e));
        }
    }
}
