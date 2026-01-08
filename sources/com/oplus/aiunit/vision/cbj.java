package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: SaveFileTask.java */
/* loaded from: classes8.dex */
public class cbj {
    public static final String[] n = {"datetaken", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "tagflags", "mime_type", "latitude", "longitude"};

    /* renamed from: a  reason: collision with root package name */
    public final Context f2712a;
    public final Uri b;
    public final c c;
    public tt7 e;
    public fue f;
    public fue g;
    public int i;
    public String j;
    public tt7 m;
    public final double[] k = new double[2];
    public int l = 0;
    public long h = System.currentTimeMillis();
    public final String d = new SimpleDateFormat("'IMG'_yyyyMMdd_HHmmss").format((Date) new java.sql.Date(this.h));

    /* compiled from: SaveFileTask.java */
    /* loaded from: classes8.dex */
    public interface a {
        void a(Cursor cursor);
    }

    /* compiled from: SaveFileTask.java */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final Bitmap.CompressFormat f2713a = Bitmap.CompressFormat.JPEG;
    }

    /* compiled from: SaveFileTask.java */
    /* loaded from: classes8.dex */
    public interface c {
        void a(int i);

        void b(Uri uri, fue fue, fue fue2, String str);
    }

    public cbj(Context context, Uri uri, km9 km9) {
        this.f2712a = context;
        this.b = uri;
        this.c = km9;
    }

    public final void a(String[] strArr, a aVar) {
        Exception e;
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            long parseId = ContentUris.parseId(this.b);
            ebi.a aVar2 = new ebi.a();
            aVar2.f6623a = 0;
            aVar2.b = 0;
            aVar2.f = strArr;
            aVar2.g = "media_id =  ? ";
            aVar2.h = new String[]{String.valueOf(parseId)};
            aVar2.m = new e93();
            cursor = (Cursor) j35.b.c(new ebi(aVar2));
            if (cursor != null) {
                try {
                    if (cursor.moveToNext()) {
                        aVar.a(cursor);
                    }
                } catch (Exception e2) {
                    e = e2;
                    try {
                        kg8.o("SaveFileTask", "querySource error:" + e, null);
                        yfa.a(cursor);
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        cursor = cursor2;
                        yfa.a(cursor);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    yfa.a(cursor);
                    throw th;
                }
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
            yfa.a(cursor);
            throw th;
        }
        yfa.a(cursor);
    }
}
