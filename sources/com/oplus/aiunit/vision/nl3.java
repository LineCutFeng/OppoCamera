package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: CloudMediaDataHelper.kt */
@SourceDebugExtension({"SMAP\nCloudMediaDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudMediaDataHelper.kt\ncom/oplus/gallery/business_lib/model/data/cloudsync/CloudMediaDataHelper\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,269:1\n37#2,2:270\n766#3:272\n857#3,2:273\n766#3:275\n857#3,2:276\n*S KotlinDebug\n*F\n+ 1 CloudMediaDataHelper.kt\ncom/oplus/gallery/business_lib/model/data/cloudsync/CloudMediaDataHelper\n*L\n170#1:270,2\n183#1:272\n183#1:273,2\n196#1:275\n196#1:276,2\n*E\n"})
/* loaded from: classes8.dex */
public final class nl3 {
    @JvmStatic
    public static final HashMap a() {
        HashMap hashMap = new HashMap();
        try {
            Cursor c = c(new String[]{"_data", "_md5"}, null);
            if (c != null) {
                Cursor cursor = c;
                Cursor cursor2 = cursor;
                int columnIndex = cursor2.getColumnIndex("_data");
                int columnIndex2 = cursor2.getColumnIndex("_md5");
                while (cursor2.moveToNext()) {
                    String string = cursor2.getString(columnIndex);
                    Object computeIfAbsent = hashMap.computeIfAbsent(cursor2.getString(columnIndex2), new bfc(ml3.INSTANCE, 1));
                    Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
                    Intrinsics.checkNotNull(string);
                    ((List) computeIfAbsent).add(string);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            }
        } catch (Exception e) {
            mq1.b("getMd5PathMapFromCloudDB, exception: ", e, "CloudMediaDataHelper", null);
        }
        return hashMap;
    }

    @JvmStatic
    public static final List b(List list) {
        Intrinsics.checkNotNullParameter(GalleryOpenProvider.COLUMN_MEDIA_ID, "dataColumnName");
        Intrinsics.checkNotNullParameter(list, "mediaIdList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (true ^ StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!(!arrayList.isEmpty())) {
            return CollectionsKt.emptyList();
        }
        if (e(arrayList)) {
            Intrinsics.checkNotNullParameter(GalleryOpenProvider.COLUMN_MEDIA_ID, "dataColumnName");
            Intrinsics.checkNotNullParameter(list, "mediaIdList");
            List mutableList = CollectionsKt.toMutableList((Collection) list);
            mutableList.removeIf(new fv8(erd.INSTANCE, 1));
            List list2 = mutableList;
            if (!list2.isEmpty()) {
                String[] strArr = {vdo.a(new StringBuilder("group_concat("), grd.f4717a.get(GalleryOpenProvider.COLUMN_MEDIA_ID), ",',')")};
                String str = m65.E("local_id", list2) + " AND id IS NOT NULL AND is_original_file = 0  AND media_type = 1";
                try {
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    SQLiteDatabase openDatabase = SQLiteDatabase.openDatabase(context.getDatabasePath("cloud_gallery.db").getPath(), null, 1);
                    Cursor query = openDatabase.query("media", strArr, str, null, null, null, null);
                    if (query != null) {
                        Cursor cursor = query;
                        Cursor cursor2 = cursor;
                        if (!cursor2.moveToFirst() || cursor2.getString(0) == null) {
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(cursor, null);
                        } else {
                            kg8.e("OPCloudMediaDataHelper", "getThumbnailDataByMediaId : " + cursor2.getString(0), null);
                            String string = cursor2.getString(0);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            List i = w07.i(string);
                            if (i == null) {
                                i = CollectionsKt.emptyList();
                            }
                            CloseableKt.closeFinally(cursor, null);
                            CloseableKt.closeFinally(openDatabase, null);
                            return i;
                        }
                    }
                    CloseableKt.closeFinally(openDatabase, null);
                } catch (SQLException e) {
                    kg8.o("OPCloudMediaDataHelper", "getThumbnailDataByMediaId e : " + e, null);
                }
            }
            return CollectionsKt.emptyList();
        }
        try {
            Cursor c = c(new String[]{"group_concat(" + GalleryOpenProvider.COLUMN_MEDIA_ID + ",',')"}, m65.E(GalleryOpenProvider.COLUMN_MEDIA_ID, list) + " AND _global_id IS NOT NULL AND local_file_status = 4 AND media_type = 1");
            if (c != null) {
                Cursor cursor3 = c;
                Cursor cursor4 = cursor3;
                if (!cursor4.moveToFirst() || cursor4.getString(0) == null) {
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor3, null);
                } else {
                    kg8.e("CloudMediaDataHelper", "getThumbnailDataByMediaIdInternal : " + cursor4.getString(0), null);
                    String string2 = cursor4.getString(0);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    List i2 = w07.i(string2);
                    if (i2 == null) {
                        i2 = CollectionsKt.emptyList();
                    }
                    CloseableKt.closeFinally(cursor3, null);
                    return i2;
                }
            }
        } catch (SQLException e2) {
            kg8.o("CloudMediaDataHelper", "getThumbnailDataByMediaIdInternal e : " + e2, null);
        }
        return CollectionsKt.emptyList();
    }

    @JvmStatic
    public static final Cursor c(String[] strArr, String str) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = str;
        aVar.h = null;
        aVar.k = null;
        aVar.m = new e93();
        return (Cursor) qci.a(aVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int d(android.content.ContentValues r7, java.lang.String[] r8) {
        /*
            java.lang.String r0 = "values"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r1 = "_md5"
            boolean r2 = r7.containsKey(r1)
            r3 = 0
            r4 = 0
            java.lang.String r5 = "hasInvalidUpdateValues, invalid Md5 Exception"
            java.lang.String r6 = "CloudMediaDataHelper"
            if (r2 == 0) goto L_0x0022
            java.lang.String r1 = r7.getAsString(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x0022
            com.oplus.aiunit.vision.kg8.o(r6, r5, r3)
            goto L_0x0037
        L_0x0022:
            java.lang.String r1 = "_data"
            boolean r2 = r7.containsKey(r1)
            if (r2 == 0) goto L_0x0039
            java.lang.String r1 = r7.getAsString(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x0039
            com.oplus.aiunit.vision.kg8.o(r6, r5, r3)
        L_0x0037:
            r1 = 1
            goto L_0x003a
        L_0x0039:
            r1 = r4
        L_0x003a:
            if (r1 == 0) goto L_0x003d
            goto L_0x0068
        L_0x003d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.oplus.aiunit.vision.h6n$a r0 = new com.oplus.aiunit.vision.h6n$a
            r0.<init>()
            r0.f6623a = r4
            r0.b = r4
            java.lang.String r1 = "_data = ? "
            r0.g = r1
            r0.h = r8
            com.oplus.aiunit.vision.ut4 r8 = new com.oplus.aiunit.vision.ut4
            r8.<init>(r7)
            r0.f = r8
            com.oplus.aiunit.vision.h6n r7 = new com.oplus.aiunit.vision.h6n
            r7.<init>(r0)
            java.lang.Integer r7 = r7.a()
            java.lang.String r8 = "exec(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            int r4 = r7.intValue()
        L_0x0068:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nl3.d(android.content.ContentValues, java.lang.String[]):int");
    }

    public static boolean e(ArrayList arrayList) {
        int i;
        boolean z;
        try {
            Cursor c = c(m65.l(), m65.E(GalleryOpenProvider.COLUMN_MEDIA_ID, arrayList));
            if (c != null) {
                Cursor cursor = c;
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    i = cursor2.getInt(0);
                } else {
                    i = 0;
                }
                if (i != arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                kg8.e("CloudMediaDataHelper", "useOPData, ids count (valid) : " + arrayList.size() + ", cloud_media table count : " + i + ", useOPData : " + z, null);
                CloseableKt.closeFinally(cursor, null);
                return z;
            }
        } catch (SQLException e) {
            kg8.o("CloudMediaDataHelper", "useOPData e : " + e, null);
        }
        return false;
    }
}
