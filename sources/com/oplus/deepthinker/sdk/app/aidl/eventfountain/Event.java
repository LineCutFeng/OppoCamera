package com.oplus.deepthinker.sdk.app.aidl.eventfountain;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.hsd;
import java.util.Arrays;

/* loaded from: classes7.dex */
public class Event implements Parcelable {
    public static final Parcelable.Creator<Event> CREATOR = new Parcelable.Creator<Event>() { // from class: com.oplus.deepthinker.sdk.app.aidl.eventfountain.Event.1
        @Override // android.os.Parcelable.Creator
        public Event createFromParcel(Parcel parcel) {
            return new Event(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public Event[] newArray(int i) {
            return new Event[i];
        }
    };
    private static final String TAG = "Event";
    private int mEventType;
    private Bundle mExtra;

    public Event(int i, Bundle bundle) {
        this.mEventType = i;
        this.mExtra = bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Event) || this.mEventType != ((Event) obj).getEventType()) {
            return false;
        }
        return true;
    }

    public int getEventType() {
        return this.mEventType;
    }

    public Bundle getExtra() {
        return this.mExtra;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.mEventType)});
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("Event{mEventType=");
        sb.append(this.mEventType);
        sb.append(", mExtra=");
        Object obj = this.mExtra;
        if (obj == null) {
            obj = "null";
        }
        return hsd.a(sb, obj, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mEventType);
        parcel.writeBundle(this.mExtra);
    }

    public Event(Parcel parcel) {
        this.mEventType = parcel.readInt();
        this.mExtra = parcel.readBundle(getClass().getClassLoader());
    }
}
