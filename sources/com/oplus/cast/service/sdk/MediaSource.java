package com.oplus.cast.service.sdk;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public class MediaSource implements Parcelable {
    public static final Parcelable.Creator<MediaSource> CREATOR = new a();
    public static final int MEDIA_TYPE_AUDIO = 2;
    public static final int MEDIA_TYPE_IMAGE = 1;
    public static final int MEDIA_TYPE_NONE = -1;
    public static final int MEDIA_TYPE_VIDEO = 3;
    public static final String SOURCE_APP_GALLERY = "gallery";
    public static final String SOURCE_APP_VIDEO = "video";
    private static final String TAG = "MediaSource";
    private String mAlbumName;
    private String mArtistName;
    private String mFileName;
    private String mFileSuffix;
    private Uri mLocalSourceUri;
    private long mMediaFileLength;
    private int mMediaType;
    private String mMimeType;
    private String mSourceApp;
    private int mStartPosition;
    private String mTrackName;

    /* loaded from: classes7.dex */
    public class a implements Parcelable.Creator<MediaSource> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final MediaSource createFromParcel(Parcel parcel) {
            return new MediaSource(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final MediaSource[] newArray(int i) {
            return new MediaSource[i];
        }
    }

    public MediaSource(Parcel parcel) {
        this.mLocalSourceUri = null;
        this.mMediaType = -1;
        this.mTrackName = null;
        this.mArtistName = null;
        this.mAlbumName = null;
        this.mMimeType = null;
        this.mFileName = null;
        this.mFileSuffix = null;
        this.mMediaFileLength = 0;
        this.mSourceApp = null;
        this.mStartPosition = 0;
        this.mLocalSourceUri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.mMediaType = parcel.readInt();
        this.mTrackName = parcel.readString();
        this.mArtistName = parcel.readString();
        this.mAlbumName = parcel.readString();
        this.mMimeType = parcel.readString();
        this.mFileName = parcel.readString();
        this.mFileSuffix = parcel.readString();
        this.mMediaFileLength = parcel.readLong();
        this.mSourceApp = parcel.readString();
        this.mStartPosition = parcel.readInt();
    }

    public void clear() {
        this.mLocalSourceUri = null;
        this.mMediaType = -1;
        this.mTrackName = null;
        this.mArtistName = null;
        this.mAlbumName = null;
        this.mMimeType = null;
        this.mFileName = null;
        this.mFileSuffix = null;
        this.mMediaFileLength = 0;
        this.mSourceApp = null;
        this.mStartPosition = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAlbumName() {
        return this.mAlbumName;
    }

    public String getArtistName() {
        return this.mArtistName;
    }

    public String getFileName() {
        return this.mFileName;
    }

    public String getFileSuffix() {
        return this.mFileSuffix;
    }

    public Uri getLocalSourceUri() {
        return this.mLocalSourceUri;
    }

    public long getMediaFileLength() {
        return this.mMediaFileLength;
    }

    public int getMediaType() {
        return this.mMediaType;
    }

    public String getMimeType() {
        return this.mMimeType;
    }

    public String getSourceApp() {
        return this.mSourceApp;
    }

    public int getStartPosition() {
        return this.mStartPosition;
    }

    public String getTrackName() {
        return this.mTrackName;
    }

    public void setAlbumName(String str) {
        this.mAlbumName = str;
    }

    public void setArtistName(String str) {
        this.mArtistName = str;
    }

    public void setFileName(String str) {
        this.mFileName = str;
    }

    public void setFileSuffix(String str) {
        this.mFileSuffix = str;
    }

    public void setLocalSourceUri(Uri uri) {
        this.mLocalSourceUri = uri;
    }

    public void setMediaFileLength(long j) {
        this.mMediaFileLength = j;
    }

    public void setMediaType(int i) {
        this.mMediaType = i;
    }

    public void setMimeType(String str) {
        this.mMimeType = str;
    }

    public void setSourceApp(String str) {
        this.mSourceApp = str;
    }

    public void setStartPosition(int i) {
        this.mStartPosition = i;
    }

    public void setTrackName(String str) {
        this.mTrackName = str;
    }

    @Override // java.lang.Object
    public String toString() {
        return "localSourceUri = " + this.mLocalSourceUri + ", mediaType = " + this.mMediaType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mLocalSourceUri, i);
        parcel.writeInt(this.mMediaType);
        parcel.writeString(this.mTrackName);
        parcel.writeString(this.mArtistName);
        parcel.writeString(this.mAlbumName);
        parcel.writeString(this.mMimeType);
        parcel.writeString(this.mFileName);
        parcel.writeString(this.mFileSuffix);
        parcel.writeLong(this.mMediaFileLength);
        parcel.writeString(this.mSourceApp);
        parcel.writeInt(this.mStartPosition);
    }

    public MediaSource() {
        this.mLocalSourceUri = null;
        this.mMediaType = -1;
        this.mTrackName = null;
        this.mArtistName = null;
        this.mAlbumName = null;
        this.mMimeType = null;
        this.mFileName = null;
        this.mFileSuffix = null;
        this.mMediaFileLength = 0;
        this.mSourceApp = null;
        this.mStartPosition = 0;
    }
}
