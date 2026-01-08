package com.heytap.cloud.sdk.stream;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class StreamSyncDirectoryConfigResult implements Parcelable {
    public static final Parcelable.Creator<StreamSyncDirectoryConfigResult> CREATOR = new a();
    private int httpCode;
    private String jsonSyncDirectory;

    /* loaded from: classes6.dex */
    public static class a implements Parcelable.Creator<StreamSyncDirectoryConfigResult> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StreamSyncDirectoryConfigResult createFromParcel(Parcel parcel) {
            return new StreamSyncDirectoryConfigResult(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final StreamSyncDirectoryConfigResult[] newArray(int i) {
            return new StreamSyncDirectoryConfigResult[i];
        }
    }

    public StreamSyncDirectoryConfigResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getHttpCode() {
        return this.httpCode;
    }

    public String getJsonSyncDirectory() {
        return this.jsonSyncDirectory;
    }

    public void setHttpCode(int i) {
        this.httpCode = i;
    }

    public void setJsonSyncDirectory(String str) {
        this.jsonSyncDirectory = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.httpCode);
        parcel.writeString(this.jsonSyncDirectory);
    }

    public StreamSyncDirectoryConfigResult(Parcel parcel) {
        this.httpCode = parcel.readInt();
        this.jsonSyncDirectory = parcel.readString();
    }
}
