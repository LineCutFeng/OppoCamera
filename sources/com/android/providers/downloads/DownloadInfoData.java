package com.android.providers.downloads;

import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.text.TextUtils;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.gt5;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes.dex */
public class DownloadInfoData {
    public long mCurrentBytes;
    public String mDescription;
    public int mDestination;
    public long mDownloadSpeed;
    public String mErrorMsg;
    public String mExtra;
    public String mFileName;
    public String mHint;
    public long mId;
    public long mLastMod;
    public String mMimeType;
    public String mPackage;
    public long mReason;
    public int mStatisticsId;
    public int mStatus;
    public String mTitle;
    public long mTotalBytes;
    public int mUIVisibility;
    public String mUri;
    public String mUuid;

    /* loaded from: classes.dex */
    public static class BaseReader {
        protected final Cursor mCursor;
        protected final ContentResolver mResolver;

        public BaseReader(ContentResolver contentResolver, Cursor cursor) {
            this.mResolver = contentResolver;
            this.mCursor = cursor;
        }

        public Integer getInt(String str) {
            int i;
            int columnIndex = this.mCursor.getColumnIndex(str);
            if (columnIndex >= 0) {
                i = this.mCursor.getInt(columnIndex);
            } else {
                i = -1;
            }
            return Integer.valueOf(i);
        }

        public Long getLong(String str) {
            long j;
            int columnIndex = this.mCursor.getColumnIndex(str);
            if (columnIndex >= 0) {
                j = this.mCursor.getLong(columnIndex);
            } else {
                j = -1;
            }
            return Long.valueOf(j);
        }

        public String getString(String str) {
            String str2;
            int columnIndexOrThrow = this.mCursor.getColumnIndexOrThrow(str);
            if (columnIndexOrThrow >= 0) {
                str2 = this.mCursor.getString(columnIndexOrThrow);
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            return str2;
        }

        public DownloadInfoData newDownloadInfoSimple() {
            DownloadInfoData downloadInfoData = new DownloadInfoData();
            updateFromDatabaseSimple(downloadInfoData);
            return downloadInfoData;
        }

        public void updateFromDatabaseSimple(DownloadInfoData downloadInfoData) {
            long j;
            downloadInfoData.mId = getLong("_id").longValue();
            downloadInfoData.mUri = getString("uri");
            downloadInfoData.mHint = getString(Downloads.Impl.COLUMN_FILE_NAME_HINT);
            downloadInfoData.mFileName = getString("local_filename");
            downloadInfoData.mMimeType = Intent.normalizeMimeType(getString("media_type"));
            downloadInfoData.mTitle = getString("title");
            downloadInfoData.mDescription = getString("description");
            downloadInfoData.mErrorMsg = getString("errorMsg");
            downloadInfoData.mDestination = getInt(Downloads.Impl.COLUMN_DESTINATION).intValue();
            int intValue = getInt("status_detailed").intValue();
            downloadInfoData.mStatus = gt5.a(intValue);
            int a2 = gt5.a(intValue);
            if (a2 == 4) {
                switch (intValue) {
                    case Downloads.Impl.STATUS_PAUSED_BY_APP:
                        j = 5;
                        break;
                    case Downloads.Impl.STATUS_WAITING_TO_RETRY:
                        j = 1;
                        break;
                    case Downloads.Impl.STATUS_WAITING_FOR_NETWORK:
                        j = 2;
                        break;
                    case Downloads.Impl.STATUS_QUEUED_FOR_WIFI:
                        j = 3;
                        break;
                    case 197:
                    default:
                        j = 4;
                        break;
                    case Downloads.Impl.STATUS_INSUFFICIENT_SPACE_ERROR:
                        j = 6;
                        break;
                }
            } else if (a2 != 16) {
                j = 0;
            } else if ((400 > intValue || intValue >= 488) && (500 > intValue || intValue >= 600)) {
                if (intValue == 198) {
                    j = 1006;
                } else if (intValue == 199) {
                    j = 1007;
                } else if (intValue == 488) {
                    j = 1009;
                } else if (intValue == 489) {
                    j = 1008;
                } else if (intValue != 497) {
                    switch (intValue) {
                        case Downloads.Impl.STATUS_FILE_ERROR:
                            j = 1001;
                            break;
                        case Downloads.Impl.STATUS_UNHANDLED_REDIRECT:
                        case Downloads.Impl.STATUS_UNHANDLED_HTTP_CODE:
                            j = 1002;
                            break;
                        case Downloads.Impl.STATUS_HTTP_DATA_ERROR:
                            j = 1004;
                            break;
                        default:
                            j = 1000;
                            break;
                    }
                } else {
                    j = 1005;
                }
            } else if (400 > intValue || intValue >= 488) {
                j = 1011;
            } else {
                j = 1012;
            }
            downloadInfoData.mReason = j;
            downloadInfoData.mLastMod = getLong("last_modified_timestamp").longValue();
            downloadInfoData.mPackage = getString(Downloads.Impl.COLUMN_NOTIFICATION_PACKAGE);
            downloadInfoData.mTotalBytes = getLong("total_size").longValue();
            downloadInfoData.mCurrentBytes = getLong("bytes_so_far").longValue();
            downloadInfoData.mUIVisibility = getInt(Downloads.Impl.COLUMN_IS_VISIBLE_IN_DOWNLOADS_UI).intValue();
            downloadInfoData.mDownloadSpeed = getLong("download_speed").longValue();
            downloadInfoData.mExtra = getString("extra");
            downloadInfoData.mUuid = getString("uuid");
            downloadInfoData.mStatisticsId = getInt("statistics_id").intValue();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DownloadInfoData [mId=");
        sb.append(this.mId);
        sb.append(", mUri=");
        sb.append(this.mUri);
        sb.append(", mFileName=");
        sb.append(this.mFileName);
        sb.append(", mMimeType=");
        sb.append(this.mMimeType);
        sb.append(", mStatus=");
        sb.append(this.mStatus);
        sb.append(", mTotalBytes=");
        sb.append(this.mTotalBytes);
        sb.append(", mCurrentBytes=");
        sb.append(this.mCurrentBytes);
        sb.append(", mDestination=");
        sb.append(this.mDestination);
        sb.append(", mErrorMsg=");
        sb.append(this.mErrorMsg);
        sb.append(", mReason=");
        sb.append(this.mReason);
        sb.append(", mPackage=");
        sb.append(this.mPackage);
        sb.append(", mUuid=");
        return vdo.a(sb, this.mUuid, "]");
    }
}
