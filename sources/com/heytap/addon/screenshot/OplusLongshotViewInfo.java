package com.heytap.addon.screenshot;

import android.os.Parcel;
import android.os.Parcelable;
import com.color.screenshot.ColorLongshotViewInfo;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusLongshotViewInfo implements Parcelable {
    public static final Parcelable.Creator<OplusLongshotViewInfo> CREATOR = new Parcelable.Creator<OplusLongshotViewInfo>() { // from class: com.heytap.addon.screenshot.OplusLongshotViewInfo.1
        @Override // android.os.Parcelable.Creator
        public OplusLongshotViewInfo createFromParcel(Parcel parcel) {
            return new OplusLongshotViewInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public OplusLongshotViewInfo[] newArray(int i) {
            return new OplusLongshotViewInfo[i];
        }
    };
    private ColorLongshotViewInfo colorLongshotViewInfo;
    private com.oplus.screenshot.OplusLongshotViewInfo oplusLongshotViewInfo;

    public OplusLongshotViewInfo(ColorLongshotViewInfo colorLongshotViewInfo) {
        this.colorLongshotViewInfo = colorLongshotViewInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.oplusLongshotViewInfo.describeContents();
        }
        return this.colorLongshotViewInfo.describeContents();
    }

    public ColorLongshotViewInfo getColorLongshotViewInfo() {
        return this.colorLongshotViewInfo;
    }

    public com.oplus.screenshot.OplusLongshotViewInfo getOplusLongshotViewInfo() {
        return this.oplusLongshotViewInfo;
    }

    public boolean isUnsupported() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.oplusLongshotViewInfo.isUnsupported();
        }
        return this.colorLongshotViewInfo.isUnsupported();
    }

    public void readFromParcel(Parcel parcel) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.oplusLongshotViewInfo.readFromParcel(parcel);
        } else {
            this.colorLongshotViewInfo.readFromParcel(parcel);
        }
    }

    public void reset() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.oplusLongshotViewInfo.reset();
        } else {
            this.colorLongshotViewInfo.reset();
        }
    }

    public void setUnsupported() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.oplusLongshotViewInfo.setUnsupported();
        } else {
            this.colorLongshotViewInfo.setUnsupported();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.oplusLongshotViewInfo.writeToParcel(parcel, i);
        } else {
            this.colorLongshotViewInfo.writeToParcel(parcel, i);
        }
    }

    public OplusLongshotViewInfo(com.oplus.screenshot.OplusLongshotViewInfo oplusLongshotViewInfo) {
        this.oplusLongshotViewInfo = oplusLongshotViewInfo;
    }

    public OplusLongshotViewInfo() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.oplusLongshotViewInfo = new com.oplus.screenshot.OplusLongshotViewInfo();
        } else {
            this.colorLongshotViewInfo = new ColorLongshotViewInfo();
        }
    }

    public OplusLongshotViewInfo(Parcel parcel) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.oplusLongshotViewInfo = new com.oplus.screenshot.OplusLongshotViewInfo(parcel);
        } else {
            this.colorLongshotViewInfo = new ColorLongshotViewInfo(parcel);
        }
    }
}
