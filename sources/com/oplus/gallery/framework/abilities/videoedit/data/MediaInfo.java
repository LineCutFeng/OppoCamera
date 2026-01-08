package com.oplus.gallery.framework.abilities.videoedit.data;

import android.content.Context;
import android.graphics.RectF;
import android.text.TextUtils;
import com.oplus.aiunit.vision.wnc;

/* loaded from: classes9.dex */
public class MediaInfo {
    private static final String URI_CONTENT_PREFIX = "content://";
    public RectF mFace = new RectF();
    public long mFileTime;
    public int mGalleryId;
    public int mHeight;
    public boolean mInVideo;
    public boolean mIsBigCover;
    public boolean mIsCover;
    public int mMediaId;
    public boolean mOptimal;
    public String mPath;
    public float mScore;
    public int mSetId;
    public boolean mSingleFace;
    public int mTagId;
    public int mType;
    public String mUri;
    public int mWidth;

    public MediaInfo() {
    }

    public boolean equals(Object obj) {
        if (obj instanceof MediaInfo) {
            MediaInfo mediaInfo = (MediaInfo) obj;
            if (mediaInfo.mSetId == this.mSetId && mediaInfo.mMediaId == this.mMediaId && mediaInfo.mGalleryId == this.mGalleryId && mediaInfo.mTagId == this.mTagId && mediaInfo.mType == this.mType && mediaInfo.mWidth == this.mWidth && mediaInfo.mHeight == this.mHeight && mediaInfo.mFileTime == this.mFileTime && mediaInfo.mScore == this.mScore && mediaInfo.mOptimal == this.mOptimal && mediaInfo.mInVideo == this.mInVideo && mediaInfo.mIsBigCover == this.mIsBigCover && mediaInfo.mIsCover == this.mIsCover && mediaInfo.mSingleFace == this.mSingleFace && mediaInfo.mFace.equals(this.mFace)) {
                if (TextUtils.equals(mediaInfo.mPath, this.mPath)) {
                    return true;
                }
                if (!mediaInfo.mPath.startsWith("content://") && !this.mPath.startsWith("content://")) {
                    return false;
                }
                if (TextUtils.equals(mediaInfo.mPath, this.mUri) || TextUtils.equals(mediaInfo.mUri, this.mPath)) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public int hashCode() {
        int i;
        String str = this.mPath;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return i + this.mMediaId;
    }

    public MediaInfo obtain() {
        MediaInfo mediaInfo = new MediaInfo();
        mediaInfo.mSetId = this.mSetId;
        mediaInfo.mMediaId = this.mMediaId;
        mediaInfo.mGalleryId = this.mGalleryId;
        mediaInfo.mTagId = this.mTagId;
        mediaInfo.mType = this.mType;
        mediaInfo.mWidth = this.mWidth;
        mediaInfo.mHeight = this.mHeight;
        mediaInfo.mFileTime = this.mFileTime;
        mediaInfo.mScore = this.mScore;
        mediaInfo.mOptimal = this.mOptimal;
        mediaInfo.mInVideo = this.mInVideo;
        mediaInfo.mIsBigCover = this.mIsBigCover;
        mediaInfo.mIsCover = this.mIsCover;
        mediaInfo.mSingleFace = this.mSingleFace;
        mediaInfo.mPath = this.mPath;
        mediaInfo.mUri = this.mUri;
        mediaInfo.mFace.set(this.mFace);
        return mediaInfo;
    }

    public String toString() {
        return "Id:" + this.mSetId + ", mId:" + this.mMediaId + ", galleryId: " + this.mGalleryId + ", tId:" + this.mTagId + ", type:" + this.mType + ", w:" + this.mWidth + ", h:" + this.mHeight + ", fTime:" + this.mFileTime + ", score:" + this.mScore + ", optimal:" + this.mOptimal + ", inVideo:" + this.mInVideo + ", isBigCover:" + this.mIsBigCover + ", isCover:" + this.mIsCover + ", sFace:" + this.mSingleFace + ", face:" + this.mFace + ", uri:" + this.mUri;
    }

    public MediaInfo(Context context, String str) {
        this.mPath = str;
        if (str.startsWith("content://")) {
            this.mUri = this.mPath;
        } else {
            this.mUri = wnc.i(context, this.mPath, String.valueOf(this.mMediaId), true).toString();
        }
    }
}
