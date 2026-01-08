package com.heytap.addon.eventhub.sdk.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.eventhub.sdk.aidl.DeviceEvent;
import com.heytap.addon.utils.VersionUtils;
import com.oplus.eventhub.sdk.aidl.DeviceEvent;

/* loaded from: classes6.dex */
public class DeviceEvent implements Parcelable {
    public static final Parcelable.Creator<DeviceEvent> CREATOR = new Parcelable.Creator<DeviceEvent>() { // from class: com.heytap.addon.eventhub.sdk.aidl.DeviceEvent.1
        @Override // android.os.Parcelable.Creator
        public DeviceEvent createFromParcel(Parcel parcel) {
            return new DeviceEvent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public DeviceEvent[] newArray(int i) {
            return new DeviceEvent[i];
        }
    };
    private com.coloros.eventhub.sdk.aidl.DeviceEvent mDeviceEventQ;
    private com.oplus.eventhub.sdk.aidl.DeviceEvent mDeviceEventR;

    public DeviceEvent(com.oplus.eventhub.sdk.aidl.DeviceEvent deviceEvent) {
        this.mDeviceEventR = deviceEvent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public com.coloros.eventhub.sdk.aidl.DeviceEvent getDeviceEventQ() {
        return this.mDeviceEventQ;
    }

    public com.oplus.eventhub.sdk.aidl.DeviceEvent getDeviceEventR() {
        return this.mDeviceEventR;
    }

    public int getEventStateType() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mDeviceEventR.getEventStateType();
        }
        return this.mDeviceEventQ.getEventStateType();
    }

    public int getEventType() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mDeviceEventR.getEventType();
        }
        return this.mDeviceEventQ.getEventType();
    }

    public DeviceEvent(com.coloros.eventhub.sdk.aidl.DeviceEvent deviceEvent) {
        this.mDeviceEventQ = deviceEvent;
    }

    /* loaded from: classes6.dex */
    public static class Builder {
        private DeviceEvent.Builder builderQ;
        private DeviceEvent.Builder builderR;

        public Builder() {
            if (VersionUtils.greaterOrEqualsToR()) {
                this.builderR = new DeviceEvent.Builder();
            } else {
                this.builderQ = new DeviceEvent.Builder();
            }
        }

        public DeviceEvent build() {
            if (VersionUtils.greaterOrEqualsToR()) {
                return new DeviceEvent(this.builderR.build());
            }
            return new DeviceEvent(this.builderQ.build());
        }

        public Builder setEventStateType(int i) {
            if (VersionUtils.greaterOrEqualsToR()) {
                this.builderR.setEventStateType(i);
            } else {
                this.builderQ.setEventStateType(i);
            }
            return this;
        }

        public Builder setEventType(int i) {
            if (VersionUtils.greaterOrEqualsToR()) {
                this.builderR.setEventType(i);
            } else {
                this.builderQ.setEventType(i);
            }
            return this;
        }

        public Builder(DeviceEvent.Builder builder) {
            this.builderR = builder;
        }

        public Builder(DeviceEvent.Builder builder) {
            this.builderQ = builder;
        }
    }

    public DeviceEvent(Parcel parcel) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mDeviceEventR = new com.oplus.eventhub.sdk.aidl.DeviceEvent(parcel);
        } else {
            this.mDeviceEventQ = new com.coloros.eventhub.sdk.aidl.DeviceEvent(parcel);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
