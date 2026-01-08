package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RecycleMediaMigrate.java */
/* loaded from: classes9.dex */
public final class bli extends yr1 {
    public static final String[] b = {"_recycle_data", "date_recycled", "_data", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, GalleryOpenProvider.COLUMN_DATE_ADD, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "datetaken", "mime_type", "title", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "orientation", "latitude", "longitude", "bucket_id", "duration", "resolution", "media_type", "width", "height", "cshot_id", "tagflags"};
    public static final int c = 1;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public static final int l;
    public static final int m;
    public static final int n;
    public static final int o;
    public static final int p;
    public static final int q;
    public static final int r;
    public static final int s;
    public static final int t;
    public static final int u;
    public static final int v;

    /* compiled from: RecycleMediaMigrate.java */
    /* loaded from: classes9.dex */
    public class a extends mz1<String> {
        public final /* synthetic */ SQLiteDatabase d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList arrayList, SQLiteDatabase sQLiteDatabase) {
            super(arrayList, 999);
            this.d = sQLiteDatabase;
        }

        @Override // com.oplus.aiunit.vision.mz1
        public final List<String> b(List<? extends String> list) {
            StringBuilder D = m65.D("_data", list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            bli.this.f12678a += this.d.delete("files", D.toString(), strArr);
            return new ArrayList();
        }
    }

    /* compiled from: RecycleMediaMigrate.java */
    /* loaded from: classes9.dex */
    public class b extends mz1<String> {
        public final /* synthetic */ SQLiteDatabase d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ArrayList arrayList, SQLiteDatabase sQLiteDatabase) {
            super(arrayList, 999);
            this.d = sQLiteDatabase;
        }

        @Override // com.oplus.aiunit.vision.mz1
        public final List<String> b(List<? extends String> list) {
            StringBuilder D = m65.D("_data", list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            bli.this.f12678a += this.d.delete("files", D.toString(), strArr);
            return new ArrayList();
        }
    }

    static {
        Pattern pattern = m65.f7057a;
        int i2 = 1 + 1;
        d = i2;
        int i3 = i2 + 1;
        e = i3;
        int i4 = i3 + 1;
        f = i4;
        int i5 = i4 + 1;
        g = i5;
        int i6 = i5 + 1;
        h = i6;
        int i7 = i6 + 1;
        i = i7;
        int i8 = i7 + 1;
        j = i8;
        int i9 = i8 + 1;
        k = i9;
        int i10 = i9 + 1;
        l = i10;
        int i11 = i10 + 1;
        m = i11;
        int i12 = i11 + 1;
        n = i12;
        int i13 = i12 + 1;
        o = i13;
        int i14 = i13 + 1;
        p = i14;
        int i15 = i14 + 1;
        q = i15;
        int i16 = i15 + 1;
        r = i16;
        int i17 = i16 + 1;
        s = i17;
        int i18 = i17 + 1;
        t = i18;
        int i19 = i18 + 1;
        u = i19;
        v = i19 + 1;
    }

    public static String q(Context context) {
        String str;
        try {
            String[] databaseList = context.databaseList();
            if (databaseList != null && databaseList.length > 0) {
                int length = databaseList.length;
                for (int i2 = 0; i2 < length; i2++) {
                    str = databaseList[i2];
                    if (!TextUtils.isEmpty(str) && str.startsWith("external_recycle-")) {
                        break;
                    }
                }
            }
        } catch (Exception e2) {
            r6o.a("getExternalDB, error: ", e2, "g_db.RecycleMediaMigrate", null);
        }
        str = null;
        if3.b("getExternalDB, externalRecycleDb: ", str, "g_db.RecycleMediaMigrate", null);
        return str;
    }

    @Override // com.oplus.aiunit.vision.yr1
    @SuppressLint({HttpHeaders.RANGE})
    public final ContentValues a(Cursor cursor) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = b;
        contentValues.put(strArr[0], cursor.getString(cursor.getColumnIndex("_data")));
        String str = strArr[c];
        contentValues.put(str, Long.valueOf(cursor.getLong(cursor.getColumnIndex(str))));
        contentValues.put(strArr[d], cursor.getString(cursor.getColumnIndex("original_data")));
        String str2 = strArr[e];
        contentValues.put(str2, Long.valueOf(cursor.getLong(cursor.getColumnIndex(str2))));
        String str3 = strArr[f];
        contentValues.put(str3, Long.valueOf(cursor.getLong(cursor.getColumnIndex(str3))));
        String str4 = strArr[g];
        contentValues.put(str4, Long.valueOf(cursor.getLong(cursor.getColumnIndex(str4))));
        String str5 = strArr[h];
        contentValues.put(str5, Long.valueOf(cursor.getLong(cursor.getColumnIndex(str5))));
        String str6 = strArr[i];
        contentValues.put(str6, cursor.getString(cursor.getColumnIndex(str6)));
        String str7 = strArr[j];
        contentValues.put(str7, cursor.getString(cursor.getColumnIndex(str7)));
        String str8 = strArr[k];
        contentValues.put(str8, cursor.getString(cursor.getColumnIndex(str8)));
        String str9 = strArr[l];
        zr2.b(cursor, str9, contentValues, str9);
        String str10 = strArr[m];
        contentValues.put(str10, Double.valueOf(cursor.getDouble(cursor.getColumnIndex(str10))));
        String str11 = strArr[n];
        contentValues.put(str11, Double.valueOf(cursor.getDouble(cursor.getColumnIndex(str11))));
        String str12 = strArr[o];
        zr2.b(cursor, str12, contentValues, str12);
        String str13 = strArr[p];
        zr2.b(cursor, str13, contentValues, str13);
        String str14 = strArr[q];
        contentValues.put(str14, cursor.getString(cursor.getColumnIndex(str14)));
        String str15 = strArr[r];
        zr2.b(cursor, str15, contentValues, str15);
        String str16 = strArr[s];
        zr2.b(cursor, str16, contentValues, str16);
        String str17 = strArr[t];
        zr2.b(cursor, str17, contentValues, str17);
        String str18 = strArr[u];
        zr2.b(cursor, str18, contentValues, str18);
        String str19 = strArr[v];
        zr2.b(cursor, str19, contentValues, str19);
        Pattern pattern = m65.f7057a;
        contentValues.remove("bucket_id");
        contentValues.remove(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME);
        contentValues.remove(GalleryOpenProvider.COLUMN_VOLUME_NAME);
        contentValues.remove("relative_path");
        contentValues.remove("primary_directory");
        contentValues.remove("secondary_directory");
        String asString = contentValues.getAsString("_data");
        if (!TextUtils.isEmpty(asString)) {
            contentValues.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, com.oplus.gallery.standard_lib.file.utils.a.q(asString));
            contentValues.put("relative_path", com.oplus.gallery.standard_lib.file.utils.a.t(asString, true));
            contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, com.oplus.gallery.standard_lib.file.utils.a.m(asString));
            contentValues.put("bucket_id", com.oplus.gallery.standard_lib.file.utils.a.d(asString));
            contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, com.oplus.gallery.standard_lib.file.utils.a.h(asString));
            Integer asInteger = contentValues.getAsInteger("cshot_id");
            if (asInteger != null && asInteger.intValue() > 0) {
                contentValues.put("cshot_id", contentValues.getAsInteger("bucket_id"));
            }
            String asString2 = contentValues.getAsString("relative_path");
            if (!TextUtils.isEmpty(asString2)) {
                String[] split = asString2.split("/");
                if (split.length > 0) {
                    contentValues.put("primary_directory", split[0]);
                }
                if (split.length > 1) {
                    contentValues.put("secondary_directory", split[1]);
                }
            }
        }
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final boolean c(Context context) {
        boolean z;
        boolean c2 = super.c(context);
        if (p(context) > 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z | c2;
        kg8.d("g_db.RecycleMediaMigrate", "canMigrate, result: " + z2);
        return z2;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        this.f12678a = 0;
        try {
            Cursor query = context.getContentResolver().query(q0d.a(), new String[]{b[0]}, null, null, null);
            if (query != null && query.getCount() > 0) {
                ArrayList arrayList = new ArrayList();
                while (query.moveToNext()) {
                    arrayList.add(query.getString(0));
                }
                new a(arrayList, sQLiteDatabase).a();
            }
            if (query != null) {
                query.close();
            }
        } catch (Exception e2) {
            kg8.o("g_db.RecycleMediaMigrate", "compareAndDeleteSameMedias, error: ", e2);
        }
        return this.f12678a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int e(Context context, SQLiteDatabase sQLiteDatabase, ContentValues[] contentValuesArr) {
        this.f12678a = 0;
        if (contentValuesArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (ContentValues contentValues : contentValuesArr) {
                arrayList.add(contentValues.getAsString(b[0]));
            }
            new b(arrayList, sQLiteDatabase).a();
        }
        return this.f12678a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int f(Context context) {
        int b2 = r0d.b(1, context);
        if (b2 > 0) {
            return 100 / (b2 + 1);
        }
        return 100;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        return q0d.a();
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "interal_recycle.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z) {
        if (z) {
            return "select count(*) from files";
        }
        return "select _data,date_recycled,original_data,_size,date_added,date_modified,datetaken,mime_type,title,_display_name,orientation,latitude,longitude,bucket_id,duration,resolution,media_type,width,height,cshot_id,tagflags from files";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.RecycleMediaMigrate";
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 1, insn: 0x00b6: MOVE  (r5 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:31:0x00b6
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    @Override // com.oplus.aiunit.vision.yr1
    public final int m(
/*
[190] Method generation error in method: com.oplus.aiunit.vision.bli.m(android.content.Context):int, file: classes9.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:195)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:344)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    
*/

    @Override // com.oplus.aiunit.vision.yr1
    public final int n(Context context) {
        int p2 = p(context) + super.n(context);
        hx2.b("needMigrateCount, cnt: ", p2, "g_db.RecycleMediaMigrate");
        return p2;
    }

    public final int p(Context context) {
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        int i2;
        Cursor cursor;
        Exception e2;
        Exception e3;
        Cursor cursor2;
        String q2 = q(context);
        Cursor cursor3 = null;
        try {
            sQLiteDatabase = m65.O(context, q2);
        } catch (Exception e4) {
            e2 = e4;
            i2 = 0;
            cursor = null;
            sQLiteDatabase = null;
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = null;
        }
        try {
        } catch (Exception e5) {
            e3 = e5;
            cursor2 = null;
        } catch (Throwable th3) {
            th = th3;
            yfa.c(cursor3, sQLiteDatabase);
            throw th;
        }
        if (sQLiteDatabase == null) {
            kg8.K("g_db.RecycleMediaMigrate", "externalMigrateCount, external database is null, no need to migrate. externalDb: " + q2, null);
            yfa.c(null, sQLiteDatabase);
            return 0;
        }
        cursor = o(sQLiteDatabase, true);
        if (cursor != null) {
            try {
                try {
                    cursor.moveToFirst();
                    i2 = cursor.getInt(0);
                    try {
                        kg8.e("g_db.RecycleMediaMigrate", "externalMigrateCount, count: " + i2, null);
                    } catch (Exception e6) {
                        e2 = e6;
                        kg8.K("g_db.RecycleMediaMigrate", "externalMigrateCount, error: " + e2, null);
                        yfa.c(cursor, sQLiteDatabase);
                        return i2;
                    }
                } catch (Throwable th4) {
                    cursor3 = cursor;
                    th = th4;
                    yfa.c(cursor3, sQLiteDatabase);
                    throw th;
                }
            } catch (Exception e7) {
                cursor2 = cursor;
                e3 = e7;
                i2 = 0;
                e2 = e3;
                cursor = cursor2;
                kg8.K("g_db.RecycleMediaMigrate", "externalMigrateCount, error: " + e2, null);
                yfa.c(cursor, sQLiteDatabase);
                return i2;
            }
        } else {
            i2 = 0;
        }
        yfa.c(cursor, sQLiteDatabase);
        return i2;
    }
}
