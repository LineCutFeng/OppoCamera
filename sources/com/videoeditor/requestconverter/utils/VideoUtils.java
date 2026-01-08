package com.videoeditor.requestconverter.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Environment;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.RequiresApi;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.wdo;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbl.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class VideoUtils {
    public static final String AUDIO_AAC = "audio/aac";
    public static final String AUDIO_AAC_ADT = "audio/aac-adts";
    public static final String AUDIO_FLAC = "audio/flac";
    public static final String AUDIO_MP3 = "audio/mp3";
    public static final String AUDIO_MP4 = "audio/mp4";
    public static final String AUDIO_MPEG = "audio/mpeg";
    public static final String AUDIO_MPEG3 = "audio/mpeg3";
    public static final String AUDIO_MPG = "audio/mpg";
    public static final String AUDIO_TYPE = "audio";
    public static final String AUDIO_UNSPECIFIED = "audio/*";
    public static final String CONTENT_URI = "content://media/external/video/media";
    public static final String HAS_SHOW_MAIN_USER_GUIDE_TIPS = "has_show_main_user_guide_tips_second_ver";
    public static final String HAS_SHOW_NOT_WIFI_TOAST = "has_show_not_wifi_toast";
    private static final int HEIGHT_MULTIPLE = 2;
    public static final String IMAGE_JPEG = "image/jpeg";
    public static final String IMAGE_JPG = "image/jpg";
    public static final String IMAGE_TYPE = "image";
    public static final String IMAGE_UNSPECIFIED = "image/*";
    public static final String IMAGE_URI = "content://media/external/images/media";
    public static final String IS_QQ_SHARE_USE_DEFAULT_IAMGE = "is_qq_share_use_default_iamge";
    public static final int MILLISECOND_TO_MICROSECOND = 1000;
    public static final int MINUTES_60 = 60;
    public static final long MINUTES_TO_MICROSECOND = 60000000;
    private static final int MIN_RATIO = 100;
    public static final String OPPO_COMPONENT_SAFE_PERMISSION = "oppo.permission.OPPO_COMPONENT_SAFE";
    private static final String PATH_FLAG_CONTENT = "content";
    private static final String PATH_FLAG_DOC = "com.android.providers.media.documents";
    private static final String PATH_FLAG_FILE = "file";
    public static final String PREF_FIRST_CLIP_WITH_SLOW_MODE = "pref_first_clip_with_slow_mode";
    public static final String PREF_VIDEO_RESOLUTION_RATIO = "pref_video_resolution_ratio";
    public static final String PREF_VIDEO_WATERMARK = "pref_video_watermark";
    public static final float RATIO_16_9_1 = 9.33f;
    public static final float RATIO_16_9_2 = 10.0f;
    public static final float RATIO_1_1_1 = 18.0f;
    public static final float RATIO_1_1_2 = 20.0f;
    public static final float RATIO_3_4_1 = 14.0f;
    public static final float RATIO_3_4_2 = 15.33f;
    public static final float RATIO_4_3_1 = 13.0f;
    public static final float RATIO_4_3_2 = 14.0f;
    public static final float RATIO_9_16_1 = 11.0f;
    public static final float RATIO_9_16_2 = 12.0f;
    public static final float RATIO_OTHER = 12.0f;
    public static final int ROTATION_0 = 0;
    public static final int ROTATION_180 = 180;
    public static final int ROTATION_270 = 270;
    public static final int ROTATION_360 = 360;
    public static final int ROTATION_90 = 90;
    private static final String SCREEN_HETEROMORPHISM = "com.oppo.feature.screen.heteromorphism";
    public static final int SECONDS_1000 = 1000;
    public static final int SECONDS_ROUND_IN_MICROSECOND = 150000;
    private static final String SEND_ACTION = "oppo.intent.action.galleryshare";
    private static final String SEND_PACKAGE = "com.coloros.gallery3d";
    public static final int SIX_MINUTES_3600 = 3600;
    public static final int SIZE_NUM = 1024;
    private static final int SLOW_INDEX_0 = 0;
    private static final int SLOW_INDEX_1 = 1;
    private static final int SLOW_INDEX_2 = 2;
    private static final int SLOW_INDEX_3 = 3;
    public static final String START_MAIN = "start_main";
    public static final String STRING_VIDEO_ASPECT_RATIO_16_9 = "16:9";
    public static final String STRING_VIDEO_ASPECT_RATIO_1_1 = "1:1";
    public static final String STRING_VIDEO_ASPECT_RATIO_3_4 = "3:4";
    public static final String STRING_VIDEO_ASPECT_RATIO_4_3 = "4:3";
    public static final String STRING_VIDEO_ASPECT_RATIO_9_16 = "9:16";
    public static final String STRING_VIDEO_ASPECT_RATIO_ORIGINAL = "original";
    private static final String TAG = "VideoUtils";
    private static final String TALKBACK_COMPONENT_NAME = "com.google.android.marvin.talkback/com.google.android.marvin.talkback.TalkBackService";
    public static final String TEMPLATE_SHARE_IS_OPEN = "template_share_is_open";
    public static final String UNKNOWN_TYPE = "none";
    public static final int VIDEO_ASPECT_RATIO_16_9 = 3;
    public static final int VIDEO_ASPECT_RATIO_1_1 = 0;
    public static final int VIDEO_ASPECT_RATIO_3_4 = 2;
    public static final int VIDEO_ASPECT_RATIO_4_3 = 1;
    public static final int VIDEO_ASPECT_RATIO_9_16 = 4;
    public static final float VIDEO_ASPECT_RATIO_FLOAT_16V9 = 1.7777778f;
    public static final float VIDEO_ASPECT_RATIO_FLOAT_1V1 = 1.0f;
    public static final float VIDEO_ASPECT_RATIO_FLOAT_21V9 = 2.3333333f;
    public static final float VIDEO_ASPECT_RATIO_FLOAT_3V4 = 0.75f;
    public static final float VIDEO_ASPECT_RATIO_FLOAT_4V3 = 1.3333334f;
    public static final float VIDEO_ASPECT_RATIO_FLOAT_9V16 = 0.5625f;
    public static final float VIDEO_ASPECT_RATIO_FLOAT_9V21 = 0.42857143f;
    public static final int VIDEO_ASPECT_RATIO_ORIGINAL = 5;
    public static final int VIDEO_ASPECT_RATIO_ORIGINAL_VERTICAL = 6;
    private static final String VIDEO_HFR_DISABLE = "0";
    private static final String VIDEO_HFR_ENABLE = "1";
    public static final String VIDEO_MP4 = "video/mp4";
    public static final float VIDEO_RATIO_FLOAT_COMPARE = 0.01f;
    public static final int VIDEO_RATIO_HORIZONTAL = 1;
    public static final int VIDEO_RATIO_ORIGINAL_HORIZONTAL = 3;
    public static final int VIDEO_RATIO_ORIGINAL_VERTICAL = 4;
    public static final int VIDEO_RATIO_SQUARE = 0;
    public static final int VIDEO_RATIO_UNKONOW = -1;
    public static final int VIDEO_RATIO_VERTICAL = 2;
    public static final int VIDEO_RESOLUTION_1080 = 1080;
    public static final int VIDEO_RESOLUTION_1280 = 1280;
    public static final int VIDEO_RESOLUTION_1440 = 1440;
    public static final int VIDEO_RESOLUTION_1920 = 1920;
    public static final int VIDEO_RESOLUTION_2520 = 2520;
    public static final int VIDEO_RESOLUTION_720 = 720;
    public static final int VIDEO_RESOLUTION_960 = 960;
    public static final String VIDEO_TYPE = "video";
    public static final String VIDEO_UNSPECIFIED = "video/*";
    public static final String WECHAT_SHARE_IS_OPEN = "wechat_share_is_open";
    private static final int WIDHT_MULTIPLE = 4;
    private static boolean sIsFilteredViewType = !Environment.isExternalStorageLegacy();
    private static boolean sIsHeteromorphismScreen = false;
    private static boolean sIsWXSupport = false;

    public static boolean checkCursorValid(Cursor cursor) {
        if (cursor == null || cursor.isClosed() || cursor.getCount() <= 0 || cursor.getColumnCount() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean checkTargetQAndFilteredView() {
        return sIsFilteredViewType;
    }

    public static boolean checkVideoSizeIsMovie(Size size) {
        if (size.getWidth() == 0 || size.getHeight() == 0) {
            Debugger.e(TAG, "checkVideoSizeIsMovie size is zero");
            return false;
        } else if (STRING_VIDEO_ASPECT_RATIO_ORIGINAL.equals(getAspectRatioFromVideoSizeString(size.getWidth(), size.getHeight()))) {
            return true;
        } else {
            return false;
        }
    }

    public static void cleanKeyValue(Context context, String str) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.remove(str);
        edit.commit();
    }

    public static int dp2px(Context context, float f) {
        return (int) Math.ceil((double) (f * context.getResources().getDisplayMetrics().density));
    }

    public static Size fixSize(int i, int i2) {
        return new Size((((i - 4) / 4) + 1) * 4, (((i2 - 2) / 2) + 1) * 2);
    }

    public static int getAspectRatioFromVideoSizeForNormal(int i, int i2) {
        float f = ((float) i) / ((float) i2);
        if (f >= 1.5555556f) {
            return 3;
        }
        if (f >= 1.1666667f) {
            return 1;
        }
        if (f >= 0.875f) {
            return 0;
        }
        if (f >= 0.65625f) {
            return 2;
        }
        return 4;
    }

    public static String getAspectRatioFromVideoSizeString(int i, int i2) {
        float f = ((float) i) / ((float) i2);
        if (f >= 2.0555556f) {
            return STRING_VIDEO_ASPECT_RATIO_ORIGINAL;
        }
        if (f >= 1.5555556f) {
            return STRING_VIDEO_ASPECT_RATIO_16_9;
        }
        if (f >= 1.1666667f) {
            return STRING_VIDEO_ASPECT_RATIO_4_3;
        }
        if (f >= 0.875f) {
            return STRING_VIDEO_ASPECT_RATIO_1_1;
        }
        if (f >= 0.65625f) {
            return STRING_VIDEO_ASPECT_RATIO_3_4;
        }
        if (f >= 0.49553573f) {
            return STRING_VIDEO_ASPECT_RATIO_9_16;
        }
        return STRING_VIDEO_ASPECT_RATIO_ORIGINAL;
    }

    public static boolean getBooleanPref(Context context, String str, boolean z) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(str, z);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x006e A[RETURN, SYNTHETIC] */
    @androidx.annotation.RequiresApi(api = 29)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int getExifOrientation(android.content.Context r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "getExifOrientation, exception "
            r1 = 0
            android.media.ExifInterface r2 = new android.media.ExifInterface     // Catch: IOException -> 0x003e, all -> 0x003c
            r2.<init>(r5)     // Catch: IOException -> 0x003e, all -> 0x003c
            boolean r3 = com.videoeditor.requestconverter.utils.UriUtils.isUri(r5)     // Catch: IOException -> 0x003a, all -> 0x003c
            if (r3 == 0) goto L_0x0030
            boolean r3 = checkTargetQAndFilteredView()     // Catch: IOException -> 0x003a, all -> 0x003c
            if (r3 == 0) goto L_0x0020
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch: IOException -> 0x003a, all -> 0x003c
            android.net.Uri r5 = android.provider.MediaStore.setRequireOriginal(r5)     // Catch: IOException -> 0x003a, all -> 0x003c
            java.lang.String r5 = r5.toString()     // Catch: IOException -> 0x003a, all -> 0x003c
        L_0x0020:
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch: IOException -> 0x003a, all -> 0x003c
            java.io.InputStream r1 = com.videoeditor.requestconverter.utils.UriUtils.openUriStream(r4, r5)     // Catch: IOException -> 0x003a, all -> 0x003c
            if (r1 == 0) goto L_0x0036
            android.media.ExifInterface r4 = new android.media.ExifInterface     // Catch: IOException -> 0x003a, all -> 0x003c
            r4.<init>(r1)     // Catch: IOException -> 0x003a, all -> 0x003c
            goto L_0x0035
        L_0x0030:
            android.media.ExifInterface r4 = new android.media.ExifInterface     // Catch: IOException -> 0x003a, all -> 0x003c
            r4.<init>(r5)     // Catch: IOException -> 0x003a, all -> 0x003c
        L_0x0035:
            r2 = r4
        L_0x0036:
            com.videoeditor.requestconverter.utils.Utils.closeSilently(r1)
            goto L_0x0052
        L_0x003a:
            r4 = move-exception
            goto L_0x0040
        L_0x003c:
            r4 = move-exception
            goto L_0x0073
        L_0x003e:
            r4 = move-exception
            r2 = r1
        L_0x0040:
            java.lang.String r5 = "VideoUtils"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x003c
            r3.<init>(r0)     // Catch: all -> 0x003c
            r3.append(r4)     // Catch: all -> 0x003c
            java.lang.String r4 = r3.toString()     // Catch: all -> 0x003c
            com.videoeditor.requestconverter.utils.Debugger.e(r5, r4)     // Catch: all -> 0x003c
            goto L_0x0036
        L_0x0052:
            if (r2 == 0) goto L_0x0071
            java.lang.String r4 = "Orientation"
            r5 = -1
            int r4 = r2.getAttributeInt(r4, r5)
            if (r4 == r5) goto L_0x0071
            r5 = 3
            if (r4 == r5) goto L_0x006e
            r5 = 6
            if (r4 == r5) goto L_0x006b
            r5 = 8
            if (r4 == r5) goto L_0x0068
            goto L_0x0071
        L_0x0068:
            r4 = 270(0x10e, float:3.78E-43)
            goto L_0x0072
        L_0x006b:
            r4 = 90
            goto L_0x0072
        L_0x006e:
            r4 = 180(0xb4, float:2.52E-43)
            goto L_0x0072
        L_0x0071:
            r4 = 0
        L_0x0072:
            return r4
        L_0x0073:
            com.videoeditor.requestconverter.utils.Utils.closeSilently(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.videoeditor.requestconverter.utils.VideoUtils.getExifOrientation(android.content.Context, java.lang.String):int");
    }

    public static long getFileSize(File file) {
        Throwable th;
        long j = 0;
        if (file == null) {
            return 0;
        }
        try {
            FileInputStream fileInputStream = null;
            try {
                if (file.exists()) {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        j = (long) (fileInputStream2.available() / 1024);
                        fileInputStream = fileInputStream2;
                    } catch (Exception unused) {
                        fileInputStream = fileInputStream2;
                        Debugger.e(TAG, "getFileSize error:");
                        Utils.closeSilently(fileInputStream);
                        return j;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        Utils.closeSilently(fileInputStream);
                        throw th;
                    }
                }
            } catch (Exception unused2) {
            }
            Utils.closeSilently(fileInputStream);
            return j;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String getFloatTimeCodeString(long j) {
        if (j < MINUTES_TO_MICROSECOND) {
            return String.format("%.1fS", Double.valueOf(((double) j) / 1000000.0d));
        }
        return getTimeCodeString(j);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x007b A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.net.Uri getImageContentUri(android.content.Context r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "_id"
            java.lang.String r1 = ""
            java.lang.String r2 = "get image uri error:"
            r3 = 0
            android.content.ContentResolver r4 = r10.getContentResolver()     // Catch: Exception -> 0x004e, all -> 0x004c
            android.net.Uri r5 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: Exception -> 0x004e, all -> 0x004c
            r6 = 1
            java.lang.String[] r6 = new java.lang.String[r6]     // Catch: Exception -> 0x004e, all -> 0x004c
            r7 = 0
            r6[r7] = r0     // Catch: Exception -> 0x004e, all -> 0x004c
            java.lang.String r7 = "_data=? "
            java.lang.String[] r8 = new java.lang.String[]{r11}     // Catch: Exception -> 0x004e, all -> 0x004c
            r9 = 0
            android.database.Cursor r4 = r4.query(r5, r6, r7, r8, r9)     // Catch: Exception -> 0x004e, all -> 0x004c
            if (r4 == 0) goto L_0x0047
            boolean r5 = r4.moveToFirst()     // Catch: Exception -> 0x0045, all -> 0x007c
            if (r5 == 0) goto L_0x0047
            int r0 = r4.getColumnIndex(r0)     // Catch: Exception -> 0x0045, all -> 0x007c
            int r0 = r4.getInt(r0)     // Catch: Exception -> 0x0045, all -> 0x007c
            java.lang.String r5 = "content://media/external/images/media"
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch: Exception -> 0x0045, all -> 0x007c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Exception -> 0x0045, all -> 0x007c
            r6.<init>(r1)     // Catch: Exception -> 0x0045, all -> 0x007c
            r6.append(r0)     // Catch: Exception -> 0x0045, all -> 0x007c
            java.lang.String r0 = r6.toString()     // Catch: Exception -> 0x0045, all -> 0x007c
            android.net.Uri r0 = android.net.Uri.withAppendedPath(r5, r0)     // Catch: Exception -> 0x0045, all -> 0x007c
            goto L_0x0048
        L_0x0045:
            r0 = move-exception
            goto L_0x0050
        L_0x0047:
            r0 = r3
        L_0x0048:
            com.videoeditor.requestconverter.utils.Utils.closeSilently(r4)
            goto L_0x0065
        L_0x004c:
            r10 = move-exception
            goto L_0x007e
        L_0x004e:
            r0 = move-exception
            r4 = r3
        L_0x0050:
            java.lang.String r1 = "VideoUtils"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x007c
            r5.<init>(r2)     // Catch: all -> 0x007c
            r5.append(r0)     // Catch: all -> 0x007c
            java.lang.String r0 = r5.toString()     // Catch: all -> 0x007c
            com.videoeditor.requestconverter.utils.Debugger.e(r1, r0)     // Catch: all -> 0x007c
            com.videoeditor.requestconverter.utils.Utils.closeSilently(r4)
            r0 = r3
        L_0x0065:
            if (r4 != 0) goto L_0x007b
            if (r11 == 0) goto L_0x007a
            java.lang.String r0 = "_data"
            android.content.ContentValues r11 = com.oplus.aiunit.vision.xn.a(r0, r11)
            android.content.ContentResolver r10 = r10.getContentResolver()
            android.net.Uri r0 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            android.net.Uri r10 = r10.insert(r0, r11)
            return r10
        L_0x007a:
            return r3
        L_0x007b:
            return r0
        L_0x007c:
            r10 = move-exception
            r3 = r4
        L_0x007e:
            com.videoeditor.requestconverter.utils.Utils.closeSilently(r3)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.videoeditor.requestconverter.utils.VideoUtils.getImageContentUri(android.content.Context, java.lang.String):android.net.Uri");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x0034 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0035 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x008c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.ArrayList<java.lang.String>, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v6 */
    public static ArrayList<Uri> getImageContentUriList(Context context, ArrayList<String> arrayList) {
        String str;
        int size = arrayList.size();
        ArrayList<Uri> arrayList2 = new ArrayList<>();
        if (size == 0) {
            return arrayList2;
        }
        String[] strArr = new String[size];
        String str2 = "";
        for (int i = 0; i < size; i++) {
            if (i != size - 1) {
                str = eq.a(str2, "_data=? or ");
            } else {
                str = eq.a(str2, "_data=?");
            }
            str2 = str;
            strArr[i] = (String) arrayList.get(i);
        }
        try {
            arrayList = 0;
            arrayList = 0;
            try {
                arrayList = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, str2, strArr, null);
                if (arrayList != 0) {
                    while (arrayList.moveToNext()) {
                        int i2 = arrayList.getInt(arrayList.getColumnIndex("_id"));
                        arrayList2.add(Uri.withAppendedPath(Uri.parse(IMAGE_URI), "" + i2));
                    }
                }
            } catch (Exception e) {
                Debugger.e(TAG, "get image uri list error:" + e);
            }
            return arrayList2;
        } finally {
            Utils.closeSilently((Cursor) arrayList);
        }
    }

    public static int getIntPref(Context context, String str, int i) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).getInt(str, i);
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }

    public static long getLongPref(Context context, String str, long j) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).getLong(str, j);
        } catch (Exception e) {
            e.printStackTrace();
            return j;
        }
    }

    @RequiresApi(api = 29)
    public static int getMediaRotation(Context context, String str, String str2, long j) {
        if (context == null) {
            return 0;
        }
        if (checkTargetQAndFilteredView()) {
            str = MediaStore.Files.getContentUri("external", j).toString();
        }
        if (str2.equals("video")) {
            return getVideoRotation(context, str);
        }
        if (str2.equals("image")) {
            return getExifOrientation(context, str);
        }
        return 0;
    }

    public static Size getMovieVideoSize(Size size) {
        if (((float) size.getWidth()) / ((float) size.getHeight()) > 1.0f) {
            return new Size(VIDEO_RESOLUTION_2520, VIDEO_RESOLUTION_1080);
        }
        return new Size(VIDEO_RESOLUTION_1080, VIDEO_RESOLUTION_2520);
    }

    public static int getOriginalVideoRatioType(int i, int i2) {
        float f = ((float) i) / ((float) i2);
        if (!(i == 0 || i2 == 0)) {
            if (Float.compare(f, 2.0555556f) != -1) {
                return 3;
            }
            if (Float.compare(f, 0.49553573f) == -1) {
                return 4;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x0074 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x00cc */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String getPath(android.content.Context r11, android.net.Uri r12) {
        /*
        // Method dump skipped, instructions count: 248
        */
        throw new UnsupportedOperationException("Method not decompiled: com.videoeditor.requestconverter.utils.VideoUtils.getPath(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static int getRatioTypeFromAspectRatio(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == 3 || i == 5) {
            return 1;
        }
        return 2;
    }

    public static int getRealVideoRatioTypeWithOutOriginal(int i, int i2, int i3) {
        if (i3 == 90 || i3 == 270) {
            i2 = i;
            i = i2;
        }
        return getVideoRatioTypeWithOutOriginal(i, i2);
    }

    public static String getStringPref(Context context, String str, String str2) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    public static String getTimeCodeString(long j) {
        return getTimeCodeString(j, false);
    }

    public static Uri getVideoContentUri(Context context, String str) {
        if (UriUtils.isUri(str)) {
            return Uri.parse(str);
        }
        Cursor query = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, "_data=? ", new String[]{str}, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    int i = query.getInt(query.getColumnIndex("_id"));
                    Uri parse = Uri.parse(CONTENT_URI);
                    return Uri.withAppendedPath(parse, "" + i);
                }
            } finally {
                Utils.closeSilently(query);
            }
        }
        if (str != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_data", str);
            contentValues.put("mime_type", "video/mp4");
            return context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        }
        Utils.closeSilently(query);
        return null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x0034 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0035 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x008c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.ArrayList<java.lang.String>, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v6 */
    public static ArrayList<Uri> getVideoContentUriList(Context context, ArrayList<String> arrayList) {
        String str;
        int size = arrayList.size();
        ArrayList<Uri> arrayList2 = new ArrayList<>();
        if (size == 0) {
            return arrayList2;
        }
        String[] strArr = new String[size];
        String str2 = "";
        for (int i = 0; i < size; i++) {
            if (i != size - 1) {
                str = eq.a(str2, "_data=? or ");
            } else {
                str = eq.a(str2, "_data=?");
            }
            str2 = str;
            strArr[i] = (String) arrayList.get(i);
        }
        try {
            arrayList = 0;
            arrayList = 0;
            try {
                arrayList = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, str2, strArr, null);
                if (arrayList != 0) {
                    while (arrayList.moveToNext()) {
                        int i2 = arrayList.getInt(arrayList.getColumnIndex("_id"));
                        arrayList2.add(Uri.withAppendedPath(Uri.parse(CONTENT_URI), "" + i2));
                    }
                }
            } catch (Exception e) {
                Debugger.e(TAG, "get video uri list error:" + e);
            }
            return arrayList2;
        } finally {
            Utils.closeSilently((Cursor) arrayList);
        }
    }

    public static int getVideoRatioTypeWithOutOriginal(int i, int i2) {
        float f = ((float) i) / ((float) i2);
        if (i == 0 || i2 == 0) {
            return -1;
        }
        if (i > i2) {
            if (Float.compare(f, 2.0555556f) != -1) {
                return -1;
            }
            return 1;
        } else if (i2 <= i) {
            return 0;
        } else {
            if (Float.compare(f, 0.49553573f) == -1) {
                return -1;
            }
            return 2;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x000c */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: android.media.MediaMetadataRetriever */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.media.MediaMetadataRetriever] */
    public static int getVideoRotation(Context context, String str) {
        MediaMetadataRetriever isEmpty;
        int i = 0;
        if (context == null || (isEmpty = TextUtils.isEmpty(str)) != 0) {
            return 0;
        }
        try {
            isEmpty = new MediaMetadataRetriever();
            try {
                if (UriUtils.isUri(str)) {
                    isEmpty.setDataSource(context, Uri.parse(str));
                } else {
                    isEmpty.setDataSource(str);
                }
                String extractMetadata = isEmpty.extractMetadata(24);
                if (!TextUtil.isEmpty(extractMetadata)) {
                    i = Integer.parseInt(extractMetadata);
                }
            } catch (Exception e) {
                Debugger.e(TAG, "getVideoRotation, exception " + e);
                e.printStackTrace();
            }
            return i;
        } finally {
            isEmpty.release();
        }
    }

    public static Size getVideoSizeFromAspectRatio(int i) {
        return getVideoSizeFromAspectRatio(i, VIDEO_RESOLUTION_1080);
    }

    public static void initSystemFeature(Context context) {
        PackageManager packageManager = context.getPackageManager();
        sIsWXSupport = context.getPackageManager().hasSystemFeature("oppo.runtime.permission.alert.support");
        sIsHeteromorphismScreen = packageManager.hasSystemFeature(SCREEN_HETEROMORPHISM);
    }

    public static boolean isContainsKeyValue(Context context, String str) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).contains(str);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isHeteromorphismScreen() {
        return sIsHeteromorphismScreen;
    }

    public static boolean isTalkbackEnabled(ContentResolver contentResolver) {
        boolean z;
        try {
            if (Settings.Secure.getInt(contentResolver, "accessibility_enabled", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (Settings.Secure.getString(contentResolver, "enabled_accessibility_services").contains(TALKBACK_COMPONENT_NAME)) {
                    return true;
                }
            }
        } catch (Exception e) {
            Debugger.e(TAG, "isTalkbackEnabled, Exception: " + e);
        }
        return false;
    }

    public static boolean isWXSupport() {
        return sIsWXSupport;
    }

    public static int px2dp(Context context, float f) {
        return (int) Math.ceil((double) (f * context.getResources().getDisplayMetrics().density));
    }

    public static int ratioCompare(float f, float f2) {
        if (Math.abs(f - f2) <= 0.01f) {
            return 0;
        }
        if (f > f2) {
            return 1;
        }
        return -1;
    }

    public static void setBooleanPref(Context context, String str, boolean z) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putBoolean(str, z);
        edit.commit();
    }

    public static void setIntPref(Context context, String str, int i) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putInt(str, i);
        edit.commit();
    }

    public static void setLongPref(Context context, String str, long j) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putLong(str, j);
        edit.commit();
    }

    public static void setStringPref(Context context, String str, String str2) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putString(str, str2);
        edit.commit();
    }

    public static long[] splitLongMilliTime(long j) {
        long j2 = j / 1000;
        return new long[]{j2 / 3600, (j2 % 3600) / 60, j2 % 60};
    }

    public static String getTimeCodeString(long j, boolean z) {
        long[] splitLongMilliTime = splitLongMilliTime((SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US + j) / 1000);
        String a2 = eq.a(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Long.valueOf(splitLongMilliTime[1])), EventType.EventAssociationExtra.JOINT);
        long j2 = splitLongMilliTime[2];
        if (z && j2 < 1 && j > 0) {
            j2 = 1;
        }
        StringBuilder a3 = wdo.a(a2);
        a3.append(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Long.valueOf(j2)));
        String sb = a3.toString();
        if (splitLongMilliTime[0] <= 0) {
            return sb;
        }
        return String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Long.valueOf(splitLongMilliTime[0])) + EventType.EventAssociationExtra.JOINT + sb;
    }

    public static Size getVideoSizeFromAspectRatio(int i, int i2) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i2 == 720) {
                            return new Size(720, VIDEO_RESOLUTION_1280);
                        }
                        return new Size(VIDEO_RESOLUTION_1080, VIDEO_RESOLUTION_1920);
                    } else if (i2 == 720) {
                        return new Size(VIDEO_RESOLUTION_1280, 720);
                    } else {
                        return new Size(VIDEO_RESOLUTION_1920, VIDEO_RESOLUTION_1080);
                    }
                } else if (i2 == 720) {
                    return new Size(720, 960);
                } else {
                    return new Size(VIDEO_RESOLUTION_1080, VIDEO_RESOLUTION_1440);
                }
            } else if (i2 == 720) {
                return new Size(960, 720);
            } else {
                return new Size(VIDEO_RESOLUTION_1440, VIDEO_RESOLUTION_1080);
            }
        } else if (i2 == 720) {
            return new Size(720, 720);
        } else {
            return new Size(VIDEO_RESOLUTION_1080, VIDEO_RESOLUTION_1080);
        }
    }

    public static int getOriginalVideoRatioType(int i, int i2, int i3) {
        if (i3 == 90 || i3 == 270) {
            i2 = i;
            i = i2;
        }
        return getOriginalVideoRatioType(i, i2);
    }
}
