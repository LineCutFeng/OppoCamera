package com.oplus.deepthinker.sdk.app.aidl.proton.deepsleep;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public class SleepRecord implements Parcelable {
    public static final Parcelable.Creator<SleepRecord> CREATOR = new Parcelable.Creator<SleepRecord>() { // from class: com.oplus.deepthinker.sdk.app.aidl.proton.deepsleep.SleepRecord.1
        @Override // android.os.Parcelable.Creator
        public SleepRecord createFromParcel(Parcel parcel) {
            SleepRecord sleepRecord = new SleepRecord(0, 0);
            sleepRecord.mSleepTime = parcel.readLong();
            sleepRecord.mWakeTime = parcel.readLong();
            return sleepRecord;
        }

        @Override // android.os.Parcelable.Creator
        public SleepRecord[] newArray(int i) {
            return new SleepRecord[i];
        }
    };
    private long mSleepTime;
    private long mWakeTime;

    public SleepRecord(long j, long j2) {
        this.mSleepTime = j;
        this.mWakeTime = j2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getSleepTime() {
        return this.mSleepTime;
    }

    public long getWakeTime() {
        return this.mWakeTime;
    }

    public void setSleepTime(long j) {
        this.mSleepTime = j;
    }

    public void setWakeTime(long j) {
        this.mWakeTime = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.mSleepTime);
        parcel.writeLong(this.mWakeTime);
    }
}
