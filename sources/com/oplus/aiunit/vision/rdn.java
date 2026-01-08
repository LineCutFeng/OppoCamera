package com.oplus.aiunit.vision;

import android.app.ActivityOptions;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import androidx.preference.PreferenceManager;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.oplus.gallery.videoeditorpage.R$string;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: VideoEditorHelper.java */
/* loaded from: classes11.dex */
public final class rdn {
    public static void a(Cursor cursor) {
        if (cursor != null) {
            try {
                if (!cursor.isClosed()) {
                    cursor.close();
                }
            } catch (Exception e) {
                kg8.K("VideoUtils", "closeSilently.Cursor fail to close", e);
            }
        }
    }

    public static String b(long j, Context context) {
        if (context == null) {
            return null;
        }
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        long j4 = (j2 % 3600) / 60;
        long j5 = j2 % 60;
        if (j == 0) {
            return String.format(context.getString(R$string.videoeditor_video_editor_details_ms), 0, 0);
        }
        if (j3 > 0) {
            return String.format(context.getString(R$string.videoeditor_video_editor_details_hms), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5));
        }
        return String.format(context.getString(R$string.videoeditor_video_editor_details_ms), Long.valueOf(j4), Long.valueOf(j5));
    }

    public static String c(long j) {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date(j));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:9:0x0024 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int d(com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo r4) {
        /*
            java.lang.String r0 = "VideoUtils"
            r1 = 0
            com.oplus.aiunit.vision.ut7 r2 = com.oplus.aiunit.vision.ut7.j()     // Catch: FileNotFoundException -> 0x002e, IOException -> 0x0026, all -> 0x0024
            android.content.Context r3 = com.oplus.aiunit.vision.zt4.f13129a     // Catch: FileNotFoundException -> 0x002e, IOException -> 0x0026, all -> 0x0024
            java.lang.String r4 = r4.mUri     // Catch: FileNotFoundException -> 0x002e, IOException -> 0x0026, all -> 0x0024
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch: FileNotFoundException -> 0x002e, IOException -> 0x0026, all -> 0x0024
            android.os.ParcelFileDescriptor r4 = r2.e(r3, r4)     // Catch: FileNotFoundException -> 0x002e, IOException -> 0x0026, all -> 0x0024
            if (r4 == 0) goto L_0x0035
            android.media.ExifInterface r2 = new android.media.ExifInterface     // Catch: FileNotFoundException -> 0x0022, IOException -> 0x0020, all -> 0x0055
            java.io.FileDescriptor r3 = r4.getFileDescriptor()     // Catch: FileNotFoundException -> 0x0022, IOException -> 0x0020, all -> 0x0055
            r2.<init>(r3)     // Catch: FileNotFoundException -> 0x0022, IOException -> 0x0020, all -> 0x0055
            r1 = r2
            goto L_0x0035
        L_0x0020:
            r2 = move-exception
            goto L_0x0028
        L_0x0022:
            r2 = move-exception
            goto L_0x0030
        L_0x0024:
            r0 = move-exception
            goto L_0x0057
        L_0x0026:
            r2 = move-exception
            r4 = r1
        L_0x0028:
            java.lang.String r3 = "getImageDegree ExifInterface error:"
            com.oplus.aiunit.vision.kg8.K(r0, r3, r2)     // Catch: all -> 0x0055
            goto L_0x0035
        L_0x002e:
            r2 = move-exception
            r4 = r1
        L_0x0030:
            java.lang.String r3 = "getImageDegree openFile error:"
            com.oplus.aiunit.vision.kg8.K(r0, r3, r2)     // Catch: all -> 0x0055
        L_0x0035:
            com.oplus.aiunit.vision.yfa.a(r4)
            r4 = 0
            if (r1 == 0) goto L_0x0054
            java.lang.String r0 = "Orientation"
            int r0 = r1.getAttributeInt(r0, r4)
            r1 = 3
            if (r0 == r1) goto L_0x0052
            r1 = 6
            if (r0 == r1) goto L_0x004f
            r1 = 8
            if (r0 == r1) goto L_0x004c
            goto L_0x0054
        L_0x004c:
            r4 = 270(0x10e, float:3.78E-43)
            goto L_0x0054
        L_0x004f:
            r4 = 90
            goto L_0x0054
        L_0x0052:
            r4 = 180(0xb4, float:2.52E-43)
        L_0x0054:
            return r4
        L_0x0055:
            r0 = move-exception
            r1 = r4
        L_0x0057:
            com.oplus.aiunit.vision.yfa.a(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rdn.d(com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo):int");
    }

    public static String e(Context context, String str, String str2) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    public static Uri f(Context context, tt7 tt7, String str, long j) {
        long j2 = j / 1000;
        String f = tt7.f();
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", str.replace(".mp4", ""));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, str);
        contentValues.put("mime_type", "video/mp4");
        contentValues.put("datetaken", Long.valueOf(j));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(j2));
        contentValues.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(j2));
        contentValues.put("relative_path", a.t(f, true));
        contentValues.put("is_pending", (Integer) 1);
        Uri d = wnc.d(f, false);
        if (d == null) {
            return null;
        }
        Uri insert = context.getContentResolver().insert(d, contentValues);
        if (insert != null) {
            long parseId = ContentUris.parseId(insert);
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new s7a(parseId, contentValues, tt7) { // from class: com.oplus.aiunit.vision.pdn

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ ContentValues f8456a;
                public final /* synthetic */ tt7 b;
                public final /* synthetic */ long c;

                {
                    this.f8456a = r3;
                    this.b = r4;
                    this.c = r1;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj) {
                    Void r6 = (Void) obj;
                    tt7 tt72 = this.b;
                    String f2 = tt72.f();
                    ContentValues contentValues2 = this.f8456a;
                    contentValues2.put("_data", f2);
                    contentValues2.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(this.c));
                    contentValues2.put("media_type", (Integer) 3);
                    contentValues2.put("bucket_id", a.c(tt72));
                    contentValues2.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, a.g(tt72));
                    contentValues2.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, a.q(tt72.f()));
                    contentValues2.put("is_pending", (Integer) 1);
                    return contentValues2;
                }
            };
            q15.c(aVar);
        }
        return insert;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean g(int r9) {
        /*
            r0 = r9 & 4
            r1 = 1
            r2 = 0
            r3 = 4
            if (r0 != r3) goto L_0x0009
            r0 = r1
            goto L_0x000a
        L_0x0009:
            r0 = r2
        L_0x000a:
            r3 = 0
            java.lang.String r4 = "VideoUtils"
            java.lang.Class<com.oplus.aiunit.vision.h7a> r5 = com.oplus.aiunit.vision.h7a.class
            if (r0 == 0) goto L_0x0043
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            com.oplus.gallery.framework.app.GalleryApplication r0 = (com.oplus.gallery.framework.app.GalleryApplication) r0
            java.lang.AutoCloseable r0 = r0.a(r5)
            com.oplus.aiunit.vision.h7a r0 = (com.oplus.aiunit.vision.h7a) r0
            if (r0 == 0) goto L_0x003e
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            java.lang.String r7 = "is_support_dolby_encode"
            java.lang.Boolean r7 = r0.l6(r7, r2)
            boolean r6 = r6.equals(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "isSupportDolbyEncode isDolbyEncode: "
            r7.<init>(r8)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            com.oplus.aiunit.vision.kg8.e(r4, r7, r3)
            com.oplus.aiunit.vision.yfa.b(r0)
            goto L_0x003f
        L_0x003e:
            r6 = r2
        L_0x003f:
            if (r6 == 0) goto L_0x0043
            r0 = r1
            goto L_0x0044
        L_0x0043:
            r0 = r2
        L_0x0044:
            if (r0 != 0) goto L_0x0086
            r0 = 2
            r9 = r9 & r0
            if (r9 != r0) goto L_0x004c
            r9 = r1
            goto L_0x004d
        L_0x004c:
            r9 = r2
        L_0x004d:
            if (r9 == 0) goto L_0x0081
            android.content.Context r9 = com.oplus.aiunit.vision.zt4.f13129a
            com.oplus.gallery.framework.app.GalleryApplication r9 = (com.oplus.gallery.framework.app.GalleryApplication) r9
            java.lang.AutoCloseable r9 = r9.a(r5)
            com.oplus.aiunit.vision.h7a r9 = (com.oplus.aiunit.vision.h7a) r9
            if (r9 == 0) goto L_0x007c
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.String r5 = "is_support_hlg_encode"
            java.lang.Boolean r5 = r9.l6(r5, r2)
            boolean r0 = r0.equals(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "isSupportHlgEncode isHlgEncode: "
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            com.oplus.aiunit.vision.kg8.e(r4, r5, r3)
            com.oplus.aiunit.vision.yfa.b(r9)
            goto L_0x007d
        L_0x007c:
            r0 = r2
        L_0x007d:
            if (r0 == 0) goto L_0x0081
            r9 = r1
            goto L_0x0082
        L_0x0081:
            r9 = r2
        L_0x0082:
            if (r9 == 0) goto L_0x0085
            goto L_0x0086
        L_0x0085:
            r1 = r2
        L_0x0086:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rdn.g(int):boolean");
    }

    public static void h(Context context, String str, String str2) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putString(str, str2);
        edit.commit();
    }

    public static void i(Context context, Uri uri) {
        if (context != null) {
            try {
                Intent intent = new Intent((String) y11.a.y.getValue());
                intent.setPackage(context.getPackageName());
                intent.setDataAndType(uri, "video/mp4");
                context.startActivity(intent, ActivityOptions.makeCustomAnimation(context, 0, 0).toBundle());
            } catch (Exception e) {
                kg8.o("VideoUtils", "startShareVideoActivity, e:", e);
            }
        } else {
            kg8.o("VideoUtils", "startShareVideoActivity, arg error", null);
        }
    }

    public static void j(Context context, Uri uri, tt7 tt7) {
        int i;
        int i2;
        int i3;
        int i4;
        if (uri != null) {
            long parseId = ContentUris.parseId(uri);
            int[] iArr = new int[2];
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            ContentValues contentValues = new ContentValues();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(context, uri);
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    String extractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                    String extractMetadata4 = mediaMetadataRetriever.extractMetadata(31);
                    String extractMetadata5 = mediaMetadataRetriever.extractMetadata(40);
                    if (extractMetadata5 == null) {
                        extractMetadata5 = "";
                        kg8.e("VideoUtils", "updateLocalMedia, empty string for null codecType", null);
                    }
                    if (TextUtils.isEmpty(extractMetadata)) {
                        i = 0;
                    } else {
                        i = Integer.parseInt(extractMetadata);
                    }
                    iArr[0] = i;
                    if (TextUtils.isEmpty(extractMetadata2)) {
                        i2 = 0;
                    } else {
                        i2 = Integer.parseInt(extractMetadata2);
                    }
                    iArr[1] = i2;
                    if (TextUtils.isEmpty(extractMetadata3)) {
                        i3 = 0;
                    } else {
                        i3 = Integer.parseInt(extractMetadata3);
                    }
                    if (TextUtils.isEmpty(extractMetadata4)) {
                        i4 = 0;
                    } else {
                        i4 = Integer.parseInt(extractMetadata4);
                    }
                    contentValues.put("_data", tt7.f());
                    contentValues.put("is_pending", (Integer) 0);
                    contentValues.put("width", Integer.valueOf(iArr[0]));
                    contentValues.put("height", Integer.valueOf(iArr[1]));
                    contentValues.put("duration", Integer.valueOf(i3));
                    contentValues.put("orientation", Integer.valueOf(i4));
                    contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt7.t()));
                    contentValues.put("codec_type", extractMetadata5);
                } catch (Exception e) {
                    kg8.o("VideoUtils", "updateLocalMedia, e: ", e);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception e2) {
                    kg8.o("VideoUtils", "updateLocalMedia, retriever release exception, e: ", e2);
                }
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.g = "media_id = ? ";
                aVar.h = new String[]{String.valueOf(parseId)};
                aVar.f = new u8d(contentValues, 2);
                new h6n(aVar).a();
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception e3) {
                    kg8.o("VideoUtils", "updateLocalMedia, retriever release exception, e: ", e3);
                }
                throw th;
            }
        }
    }
}
