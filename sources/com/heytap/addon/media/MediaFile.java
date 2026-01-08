package com.heytap.addon.media;

import android.content.Context;
import android.net.Uri;
import com.heytap.addon.utils.VersionUtils;
import com.oplus.media.MediaFile;
import com.oppo.media.MediaFile;

/* loaded from: classes6.dex */
public class MediaFile {
    public static int FILE_TYPE_JPEG;
    public static int FILE_TYPE_TEXT;
    public static int MEDIA_TYPE_APK;
    public static int MEDIA_TYPE_COMPRESS;
    public static int MEDIA_TYPE_DOC;
    public static int SCAN_AUDIO_FILE;
    public static int SCAN_IMAGE_FILE;
    public static int SCAN_OTHER_FILE;
    public static int SCAN_VIDEO_FILE;

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            FILE_TYPE_TEXT = 100;
            FILE_TYPE_JPEG = 31;
            SCAN_AUDIO_FILE = 1;
            SCAN_IMAGE_FILE = 2;
            SCAN_VIDEO_FILE = 4;
            SCAN_OTHER_FILE = 8;
            MEDIA_TYPE_APK = 10002;
            MEDIA_TYPE_COMPRESS = 10001;
            MEDIA_TYPE_DOC = 10003;
            return;
        }
        FILE_TYPE_TEXT = 100;
        FILE_TYPE_JPEG = 31;
        SCAN_AUDIO_FILE = 1;
        SCAN_IMAGE_FILE = 2;
        SCAN_VIDEO_FILE = 4;
        SCAN_OTHER_FILE = 8;
        MEDIA_TYPE_APK = 10002;
        MEDIA_TYPE_COMPRESS = 10001;
        MEDIA_TYPE_DOC = 10003;
    }

    public static Uri getDefaultAlarmUri(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.getDefaultAlarmUri(context);
        }
        return com.oppo.media.MediaFile.getDefaultAlarmUri(context);
    }

    public static Uri getDefaultNotificationUri(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.getDefaultNotificationUri(context);
        }
        return com.oppo.media.MediaFile.getDefaultNotificationUri(context);
    }

    public static Uri getDefaultSmsNotificationUri(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.getDefaultSmsNotificationUri(context);
        }
        return com.oppo.media.MediaFile.getDefaultSmsNotificationUri(context);
    }

    public static MediaFileType getFileType(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            MediaFile.MediaFileType fileType = com.oplus.media.MediaFile.getFileType(str);
            if (fileType != null) {
                return new MediaFileType(fileType);
            }
            return null;
        }
        MediaFile.MediaFileType fileType2 = com.oppo.media.MediaFile.getFileType(str);
        if (fileType2 != null) {
            return new MediaFileType(fileType2);
        }
        return null;
    }

    public static int getFileTypeForMimeType(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.getFileTypeForMimeType(str);
        }
        return com.oppo.media.MediaFile.getFileTypeForMimeType(str);
    }

    public static String getMimeType(String str, int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.getMimeType(str, i);
        }
        return com.oppo.media.MediaFile.getMimeType(str, i);
    }

    public static String getMimeTypeForFile(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.getMimeTypeForFile(str);
        }
        return com.oppo.media.MediaFile.getMimeTypeForFile(str);
    }

    public static boolean isApkFileType(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isApkFileType(i);
        }
        return com.oppo.media.MediaFile.isApkFileType(i);
    }

    public static boolean isApkMimeType(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isApkMimeType(str);
        }
        return com.oppo.media.MediaFile.isApkMimeType(str);
    }

    public static boolean isAudioFileType(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isAudioFileType(i);
        }
        return com.oppo.media.MediaFile.isAudioFileType(i);
    }

    public static boolean isAudioMimeType(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isAudioMimeType(str);
        }
        return com.oppo.media.MediaFile.isAudioMimeType(str);
    }

    public static boolean isCompressFileType(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isCompressFileType(i);
        }
        return com.oppo.media.MediaFile.isCompressFileType(i);
    }

    public static boolean isDocFileType(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isDocFileType(i);
        }
        return com.oppo.media.MediaFile.isDocFileType(i);
    }

    public static boolean isDocMimeType(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isDocMimeType(str);
        }
        return com.oppo.media.MediaFile.isDocMimeType(str);
    }

    public static boolean isDrmFileType(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isDrmFileType(i);
        }
        return com.oppo.media.MediaFile.isDrmFileType(i);
    }

    public static boolean isImageFileType(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isImageFileType(i);
        }
        return com.oppo.media.MediaFile.isImageFileType(i);
    }

    public static boolean isImageMimeType(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isImageMimeType(str);
        }
        return com.oppo.media.MediaFile.isImageMimeType(str);
    }

    public static boolean isRawImageMimeType(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isRawImageMimeType(str);
        }
        return com.oppo.media.MediaFile.isRawImageMimeType(str);
    }

    public static boolean isVideoFileType(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isVideoFileType(i);
        }
        return com.oppo.media.MediaFile.isVideoFileType(i);
    }

    public static boolean isVideoMimeType(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.media.MediaFile.isVideoMimeType(str);
        }
        return com.oppo.media.MediaFile.isVideoMimeType(str);
    }

    /* loaded from: classes6.dex */
    public static class MediaFileType {
        public final int fileType;
        public final String mimeType;

        public MediaFileType(MediaFile.MediaFileType mediaFileType) {
            this.fileType = mediaFileType.fileType;
            this.mimeType = mediaFileType.mimeType;
        }

        public MediaFileType(MediaFile.MediaFileType mediaFileType) {
            this.fileType = mediaFileType.fileType;
            this.mimeType = mediaFileType.mimeType;
        }
    }
}
