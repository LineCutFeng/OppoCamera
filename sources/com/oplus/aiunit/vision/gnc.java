package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.bw7;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.videoeditor.requestconverter.utils.VideoUtils;

/* compiled from: MediaStoreCreateFileHelper.java */
/* loaded from: classes9.dex */
public final class gnc {
    public static bw7 a(Context context, gjd gjd) {
        boolean z;
        long j;
        String str;
        Uri uri;
        ContentResolver contentResolver;
        boolean z2;
        Throwable th;
        bw7 bw7;
        String str2;
        ContentValues contentValues = null;
        kg8.e("MediaStoreCreateFileHelper", "newCreateFile request = " + gjd.toString(), null);
        long currentTimeMillis = System.currentTimeMillis();
        tt7 tt7 = gjd.f4607a;
        Boolean bool = gjd.c;
        Uri uri2 = gjd.b;
        if (uri2 == null) {
            if (bool != null) {
                String f = tt7.f();
                uri2 = wnc.d(f, wnc.q(context, bool, f));
            } else {
                kg8.l("MediaStoreUriHelper, MediaStoreAccessImp", 3, "error getInsertContentUri when uri is null isImage cannot null", null);
                throw new RuntimeException("error getInsertContentUri when uri is null isImage cannot null");
            }
        }
        kg8.b("MediaStoreUriHelper, MediaStoreAccessImp", 3, "getInsertContentUri newFileRequest uri = " + uri2);
        ContentResolver contentResolver2 = context.getContentResolver();
        ContentValues contentValues2 = gjd.d;
        if (contentValues2 != null) {
            contentValues = new ContentValues(contentValues2);
        }
        String f2 = tt7.f();
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = !wnc.r(context, f2);
        }
        if (contentValues == null) {
            if (z) {
                long currentTimeMillis2 = System.currentTimeMillis();
                long j2 = currentTimeMillis2 / 1000;
                str = "MediaStoreCreateFileHelper";
                String f3 = tt7.f();
                String t = a.t(f3, true);
                j = currentTimeMillis;
                String m = a.m(f3);
                String z3 = a.z(f3);
                ContentValues contentValues3 = new ContentValues();
                contentValues3.put("title", z3);
                contentValues3.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, m);
                contentValues3.put("relative_path", t);
                contentValues3.put("datetaken", Long.valueOf(currentTimeMillis2));
                contentValues3.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(j2));
                contentValues3.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(j2));
                contentValues3.put("bucket_id", a.c(tt7));
                contentValues3.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, a.g(tt7));
                contentValues = contentValues3;
                contentResolver = contentResolver2;
                uri = uri2;
            } else {
                str = "MediaStoreCreateFileHelper";
                j = currentTimeMillis;
                long currentTimeMillis3 = System.currentTimeMillis();
                long j3 = currentTimeMillis3 / 1000;
                String f4 = tt7.f();
                String t2 = a.t(f4, true);
                contentResolver = contentResolver2;
                String m2 = a.m(f4);
                String z4 = a.z(f4);
                uri = uri2;
                ContentValues contentValues4 = new ContentValues();
                contentValues4.put("title", z4);
                contentValues4.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, m2);
                contentValues4.put("datetaken", Long.valueOf(currentTimeMillis3));
                contentValues4.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(j3));
                contentValues4.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(j3));
                contentValues4.put("relative_path", t2);
                contentValues4.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt7.t()));
                contentValues4.put("bucket_id", a.c(tt7));
                contentValues4.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, a.g(tt7));
                contentValues = contentValues4;
            }
            z2 = true;
        } else {
            str = "MediaStoreCreateFileHelper";
            j = currentTimeMillis;
            contentResolver = contentResolver2;
            uri = uri2;
            String m3 = a.m(f2);
            String z5 = a.z(f2);
            contentValues.put("relative_path", a.t(f2, true));
            contentValues.put("title", z5);
            contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, m3);
            z2 = true;
        }
        int i = z2 ? 1 : 0;
        int i2 = z2 ? 1 : 0;
        int i3 = z2 ? 1 : 0;
        int i4 = z2 ? 1 : 0;
        contentValues.put("is_pending", Integer.valueOf(i));
        contentValues.remove("is_trashed");
        contentValues.remove("_data");
        if (!contentValues.containsKey("mime_type")) {
            if (z) {
                str2 = VideoUtils.IMAGE_UNSPECIFIED;
            } else {
                str2 = VideoUtils.VIDEO_UNSPECIFIED;
            }
            contentValues.put("mime_type", str2);
        }
        if (contentValues.containsKey("cshot_id")) {
            contentValues.remove("cshot_id");
            th = null;
            kg8.o("ContentValuesHelper", "builderMediaStoreContentValues  insert  MediaStore Should not contain cshot_id", null);
        } else {
            th = null;
        }
        if (contentValues.containsKey("tagflags")) {
            contentValues.remove("tagflags");
            kg8.o("ContentValuesHelper", "builderMediaStoreContentValues insert MediaStore Should not contain tagflags", th);
        }
        if (contentValues.containsKey("invalid")) {
            contentValues.remove("invalid");
            kg8.o("ContentValuesHelper", "builderMediaStoreContentValues insert MediaStore Should not contain invalid", th);
        }
        if (uri == null) {
            bw7.a aVar = new bw7.a();
            aVar.b = null;
            aVar.c = 2;
            aVar.f2553a = false;
            aVar.e = "uri is null";
            aVar.d = tt7;
            bw7 = new bw7(aVar);
        } else {
            try {
                Uri insert = contentResolver.insert(uri, contentValues);
                if (insert == null) {
                    z2 = false;
                }
                bw7.a aVar2 = new bw7.a();
                aVar2.b = insert;
                aVar2.c = 2;
                aVar2.f2553a = z2;
                aVar2.e = "";
                aVar2.d = tt7;
                bw7 = new bw7(aVar2);
            } catch (Exception e) {
                String message = e.getMessage();
                bw7.a aVar3 = new bw7.a();
                aVar3.b = null;
                aVar3.c = 2;
                aVar3.f2553a = false;
                aVar3.e = message;
                aVar3.d = tt7;
                bw7 = new bw7(aVar3);
            }
        }
        xn.c(j, new StringBuilder("newCreateFile cost time = "), str, null);
        return bw7;
    }
}
