package com.oplus.deepthinker.sdk.app.aidl.eventfountain;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public class EventConfig implements Parcelable {
    public static final Parcelable.Creator<EventConfig> CREATOR = new Parcelable.Creator<EventConfig>() { // from class: com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventConfig.1
        @Override // android.os.Parcelable.Creator
        public EventConfig createFromParcel(Parcel parcel) {
            return new EventConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public EventConfig[] newArray(int i) {
            return new EventConfig[i];
        }
    };
    private Set<Event> mEventSet = new HashSet();

    public EventConfig(HashSet<Event> hashSet) {
        if (hashSet != null && !hashSet.isEmpty()) {
            this.mEventSet.addAll(hashSet);
        }
    }

    public void addEvent(Event event) {
        if (this.mEventSet == null) {
            this.mEventSet = new HashSet();
        }
        this.mEventSet.add(event);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Set<Integer> getAllEvents() {
        HashSet hashSet = new HashSet();
        Set<Event> set = this.mEventSet;
        if (set != null && !set.isEmpty()) {
            for (Event event : this.mEventSet) {
                hashSet.add(Integer.valueOf(event.getEventType()));
            }
        }
        return hashSet;
    }

    public Set<Event> getEventSet() {
        if (this.mEventSet == null) {
            this.mEventSet = new HashSet();
        }
        return this.mEventSet;
    }

    public boolean removeEvent(Event event) {
        Set<Event> set = this.mEventSet;
        if (set == null) {
            return false;
        }
        return set.remove(event);
    }

    @Override // java.lang.Object
    public String toString() {
        Set<Event> set = this.mEventSet;
        if (set == null || set.isEmpty()) {
            return "EventConfig empty.";
        }
        return "EventConfig{mEventSet=" + Arrays.toString(this.mEventSet.toArray()) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.mEventSet != null) {
            parcel.writeList(new ArrayList(this.mEventSet));
        }
    }

    public EventConfig(Parcel parcel) {
        ClassLoader classLoader = EventConfig.class.getClassLoader();
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, classLoader);
        if (!arrayList.isEmpty()) {
            this.mEventSet.addAll(arrayList);
        }
    }
}
