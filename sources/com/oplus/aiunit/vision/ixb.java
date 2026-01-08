package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LocalSyncDataVisitor.kt */
@SourceDebugExtension({"SMAP\nLocalSyncDataVisitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalSyncDataVisitor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/db/LocalSyncDataVisitor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,893:1\n1#2:894\n37#3,2:895\n*S KotlinDebug\n*F\n+ 1 LocalSyncDataVisitor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/db/LocalSyncDataVisitor\n*L\n622#1:895,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ixb implements pr1 {

    /* renamed from: a  reason: collision with root package name */
    public static final ixb f5668a = new ixb();
    public static final ArrayList<String> b = CollectionsKt.arrayListOf("COUNT(CASE WHEN _global_id IS NOT NULL AND _global_id IS NOT '' AND _file_id IS NOT NULL AND _file_id IS NOT '' AND _cloud_data_status = 0 THEN 1 END) AS cloud_data_normal_count", "COUNT(CASE WHEN _global_id IS NOT NULL AND _global_id IS NOT '' AND _file_id IS NOT NULL AND _file_id IS NOT '' AND _cloud_data_status = 2 THEN 1 END) AS cloud_data_recycle_count", "COUNT(CASE WHEN _global_id IS NOT NULL AND _global_id IS NOT '' AND invalid = 1 AND _cloud_data_status = 2 THEN 1 END) AS local_delete_count", "COUNT(CASE WHEN (_global_id IS NULL OR _global_id IS '') AND (_file_id IS NULL OR _file_id IS '') THEN 1 END) AS local_file_data_count", "COUNT(CASE WHEN (_global_id IS NULL OR _global_id IS '') AND _file_id IS NOT NULL AND _file_id IS NOT '' AND _file_upload_status = 2 THEN 1 END) AS cloud_file_local_data_count", "COUNT(CASE WHEN (_global_id IS NOT NULL OR _global_id IS NOT '') AND local_file_status = 1 THEN 1 END) AS not_file_cloud_data_count", "COUNT(CASE WHEN (_global_id IS NOT NULL OR _global_id IS NOT '') AND local_file_status = 4 THEN 1 END) AS thumbnail_file_cloud_data", "COUNT(CASE WHEN (_global_id IS NOT NULL OR _global_id IS NOT '') AND local_file_status = 8 THEN 1 END) AS original_file_cloud_data");

    @JvmStatic
    public static final void e(HashMap hashMap) {
        boolean z;
        Intrinsics.checkNotNullParameter(hashMap, "valuesMap");
        if (hashMap.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            nz1.a aVar = new nz1.a();
            aVar.f6623a = 0;
            aVar.b = 2;
            for (Map.Entry entry : hashMap.entrySet()) {
                h6n.a aVar2 = new h6n.a();
                aVar2.g = "_data = ? ";
                aVar2.h = new String[]{((a) entry.getKey()).F};
                aVar2.f6623a = 0;
                aVar2.b = 2;
                aVar2.e.put("no-notify", "1");
                aVar2.f = new ut4((ContentValues) entry.getValue());
                aVar.a(new h6n(aVar2));
            }
            oz1[] a2 = new nz1(aVar).a();
            u7n.b(null, 2, 0);
            int length = a2.length;
        }
    }

    @JvmStatic
    public static final int h() {
        Cursor e = ut1.e(0, 2, new String[]{"count(*)"}, "local_file_status < 4", null, null);
        if (e == null) {
            return -1;
        }
        Cursor cursor = e;
        try {
            Cursor cursor2 = cursor;
            th = null;
            if (cursor2.moveToNext()) {
                return cursor2.getInt(0);
            }
            Unit unit = Unit.INSTANCE;
            return -1;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                CloseableKt.closeFinally(cursor, th);
            }
        }
    }

    @JvmStatic
    public static final ArrayList j() {
        ArrayList arrayList = new ArrayList();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = "SELECT * FROM local_media WHERE _global_id IS NOT NULL AND _global_id IS NOT '' AND invalid = 1 AND is_trashed = 1 AND _operation = 0";
        Cursor cursor = (Cursor) cg2.a(aVar);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    a aVar2 = new a(cursor3, false);
                    aVar2.H = 2;
                    arrayList.add(aVar2);
                    if (gzc.h(aVar2)) {
                        kg8.H("LocalSyncDataVisitor", 3, new gxb(aVar2));
                    }
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        kg8.H("LocalSyncDataVisitor", 3, new hxb(arrayList));
        return arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.vision.ixb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, java.lang.String[], java.lang.String] */
    @JvmStatic
    public static final int l() {
        th = 0;
        Cursor c = f5668a.c(new String[]{"count(_id)"}, "_global_id IS NOT NULL", th, th);
        int i = 0;
        if (c != null) {
            Cursor cursor = c;
            try {
                Cursor cursor2 = cursor;
                int columnIndex = cursor2.getColumnIndex("count(_id)");
                if (cursor2.moveToNext()) {
                    i = cursor2.getInt(columnIndex);
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return i;
    }

    @JvmStatic
    public static final a n(String str) {
        ArrayList o = o(0, -1, str, null, null);
        if (!(!o.isEmpty())) {
            o = null;
        }
        if (o != null) {
            return (a) o.get(0);
        }
        return null;
    }

    @JvmStatic
    public static final ArrayList o(int i, int i2, String str, String str2, String[] strArr) {
        return f5668a.m(i, i2, str, str2, false, strArr);
    }

    @JvmStatic
    public static final Pair<Long, Long> p() {
        Pattern pattern = m65.f7057a;
        Cursor e = ut1.e(0, 2, new String[]{"count(*)", "sum(cloud_size)"}, "(local_file_status != 8 AND cloud_size > 0  AND invalid = 0)", null, null);
        if (e != null) {
            Cursor cursor = e;
            try {
                Cursor cursor2 = cursor;
                th = null;
                if (cursor2.moveToNext()) {
                    return new Pair<>(Long.valueOf(cursor2.getLong(0)), Long.valueOf(cursor2.getLong(1)));
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return new Pair<>(-1L, -1L);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.oplus.aiunit.vision.ixb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, java.lang.String[], java.lang.String] */
    @Override // com.oplus.aiunit.vision.pr1
    public final int a() {
        th = 0;
        Cursor c = c(m65.l(), "(local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)", th, th);
        int i = 0;
        if (c != null) {
            Cursor cursor = c;
            try {
                Cursor cursor2 = cursor;
                boolean z = true;
                if (!cursor2.moveToFirst()) {
                    z = false;
                }
                if (z) {
                    i = cursor2.getInt(0);
                } else {
                    kg8.o("CountAllConvert", "convert fail", th);
                }
                i = Integer.valueOf(i).intValue();
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.pr1
    public final int b(String str, String[] strArr) {
        return ut1.b(str, 0, 2, strArr);
    }

    @Override // com.oplus.aiunit.vision.pr1
    public final Cursor c(String[] strArr, String str, String[] strArr2, String str2) {
        return ut1.e(0, 2, strArr, str, strArr2, str2);
    }

    public final int d(String str, String str2, HashMap hashMap) {
        boolean z;
        Intrinsics.checkNotNullParameter(hashMap, "map");
        Intrinsics.checkNotNullParameter(str, "column");
        if (hashMap.isEmpty()) {
            return 0;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        nz1.a aVar = new nz1.a();
        aVar.f6623a = 0;
        aVar.b = 2;
        String concat = str.concat(" = ? ");
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            concat = fq.a(concat, " AND ", str2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            h6n.a aVar2 = new h6n.a();
            aVar2.f6623a = 0;
            aVar2.b = 2;
            aVar2.e.put("no-notify", "1");
            aVar2.f = new ut4((ContentValues) entry.getValue());
            aVar2.g = concat;
            aVar2.h = new String[]{(String) entry.getKey()};
            aVar.a(new h6n(aVar2));
        }
        oz1[] a2 = j35.b.a(new nz1(aVar));
        Intrinsics.checkNotNullExpressionValue(a2, "applyBatch(...)");
        for (oz1 oz1 : a2) {
            Integer num = oz1.b;
            if (num != null) {
                Intrinsics.checkNotNullExpressionValue(num, "getCount(...)");
                if (num.intValue() > 0) {
                    intRef.element++;
                }
            }
            kg8.s("BaseLocalSyncDataVisito", 3, null, new qr1(oz1), 4);
        }
        if (intRef.element > 0) {
            u7n.b(null, 2, 0);
        }
        kg8.H("BaseLocalSyncDataVisito", 3, new rr1(intRef, hashMap));
        return intRef.element;
    }

    public final int f(int i) {
        return b("_id IS " + i, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: com.oplus.aiunit.vision.ixb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, java.lang.String] */
    public final ArrayList g(String str, ArrayList arrayList) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(str, "where");
        Intrinsics.checkNotNullParameter(arrayList, "parents");
        String[] strArr = {"bucket_id"};
        int size = arrayList.size();
        StringBuilder sb = new StringBuilder();
        boolean z4 = false;
        if (size != 0 && !TextUtils.isEmpty("_data")) {
            for (int i = 0; i < size; i++) {
                sb.append("_data LIKE ? OR ");
            }
            if (sb.lastIndexOf("OR") == sb.length() - 3) {
                sb.delete((sb.length() - 3) - 1, sb.length() - 1);
            }
        }
        Intrinsics.checkNotNull(sb);
        if (sb.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (str.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                ydo.a(sb, " AND ", "(", str, ")");
            }
        } else {
            if (str.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                sb.append(str);
            }
        }
        if (sb.length() > 0) {
            z4 = true;
        }
        if (z4) {
            sb.append(") GROUP BY (bucket_id");
        }
        String[] C = m65.C(arrayList);
        ArrayList arrayList2 = new ArrayList();
        String sb2 = sb.toString();
        th = 0;
        Cursor c = c(strArr, sb2, C, th);
        if (c != null) {
            Cursor cursor = c;
            try {
                Cursor cursor2 = cursor;
                while (cursor2.moveToNext()) {
                    String string = cursor2.getString(cursor2.getColumnIndexOrThrow("bucket_id"));
                    if (string != null) {
                        arrayList2.add(Integer.valueOf(string));
                    }
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: com.oplus.aiunit.vision.ixb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, java.lang.String] */
    public final long i(String str) {
        Intrinsics.checkNotNullParameter(str, "gid");
        th = 0;
        Cursor c = c(new String[]{"datetaken", GalleryOpenProvider.COLUMN_ITEM_MODIFIED}, "_global_id = ? ", new String[]{str}, th);
        if (c != null) {
            Cursor cursor = c;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    long j = cursor2.getLong(cursor2.getColumnIndexOrThrow("datetaken"));
                    if (j <= 0) {
                        j = ((long) 1000) * cursor2.getLong(cursor2.getColumnIndexOrThrow(GalleryOpenProvider.COLUMN_ITEM_MODIFIED));
                    }
                    return j;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(cursor, th);
                }
            }
        }
        return -1;
    }

    public final ArrayMap k(ArrayList arrayList) {
        Object obj;
        Intrinsics.checkNotNullParameter(arrayList, "totalIdList");
        kg8.e("BaseLocalSyncDataVisito", "getFilePathByGalleryId, totalIdList=" + arrayList.size(), null);
        ArrayMap arrayMap = new ArrayMap();
        String[] strArr = {"_id", "_data"};
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(new vr1(arrayList, this, strArr, arrayMap).a());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            jq.a("getFilePathByGalleryId, failed! error=", r5, "BaseLocalSyncDataVisito", null);
        }
        kg8.e("BaseLocalSyncDataVisito", "getFilePathByGalleryId, idDataMap=" + arrayMap.size(), null);
        return arrayMap;
    }

    public final ArrayList m(int i, int i2, String str, String str2, boolean z, String[] strArr) {
        boolean z2;
        String str3;
        String[] strArr2;
        boolean z3 = false;
        if (str == null || str.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            Pattern pattern = m65.f7057a;
            str3 = "volume_name IN ('external_primary','external_multi')";
        } else {
            StringBuilder sb = new StringBuilder("volume_name IN ('external_primary','external_multi') AND ");
            Pattern pattern2 = m65.f7057a;
            sb.append(str);
            str3 = sb.toString();
        }
        Intrinsics.checkNotNull(str3);
        if (str2 == null || str2.length() == 0) {
            z3 = true;
        }
        if (z3) {
            str2 = "_id";
        }
        if (i2 != -1) {
            if (TextUtils.isEmpty(str2)) {
                str2 = cfi.a(" LIMIT ", i, ",", i2);
            } else {
                str2 = str2 + " LIMIT " + i + "," + i2;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            strArr2 = a.a0;
        } else {
            strArr2 = a.Z;
        }
        Cursor c = c(strArr2, str3, strArr, str2);
        if (c != null) {
            Cursor cursor = c;
            try {
                Cursor cursor2 = cursor;
                Result.Companion companion = Result.Companion;
                while (cursor2.moveToNext()) {
                    arrayList.add(new a(cursor2, z));
                }
                Object r6 = Result.m99constructorimpl(Unit.INSTANCE);
                th = null;
                if (Result.m102exceptionOrNullimpl(r6) != null) {
                    kg8.o("LocalSyncDataVisitor", "getImageFilesFromDB  error to get image file list.", th);
                }
                Result.m98boximpl(r6);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }

    public final int q(ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(contentValues, "values");
        if (contentValues.containsKey("_md5") && TextUtils.isEmpty(contentValues.getAsString("_md5"))) {
            kg8.s("BaseLocalSyncDataVisito", 3, null, tr1.INSTANCE, 4);
            contentValues.remove("_md5");
        }
        if (contentValues.containsKey("_data") && TextUtils.isEmpty(contentValues.getAsString("_data"))) {
            contentValues.remove("_data");
            kg8.s("BaseLocalSyncDataVisito", 3, null, ur1.INSTANCE, 4);
        }
        return ut1.f(0, 2, contentValues, str, strArr);
    }

    public final int r(int i, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(contentValues, "value");
        return q(contentValues, "_id IS " + i, null);
    }
}
