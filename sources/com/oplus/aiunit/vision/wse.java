package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.x2b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: ParametricProjectDataHelper.kt */
@SourceDebugExtension({"SMAP\nParametricProjectDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParametricProjectDataHelper.kt\ncom/oplus/gallery/business_lib/photoeditor/ParametricProjectDataHelper\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,715:1\n26#2:716\n26#2:717\n26#2:718\n26#2:719\n26#2:720\n26#2:721\n1#3:722\n*S KotlinDebug\n*F\n+ 1 ParametricProjectDataHelper.kt\ncom/oplus/gallery/business_lib/photoeditor/ParametricProjectDataHelper\n*L\n106#1:716\n118#1:717\n165#1:718\n177#1:719\n203#1:720\n215#1:721\n*E\n"})
/* loaded from: classes8.dex */
public final class wse {

    /* renamed from: a  reason: collision with root package name */
    public static final wse f11839a = new wse();

    public static oz1[] a(ArrayList arrayList) {
        oz1[] oz1Arr;
        Intrinsics.checkNotNullParameter(arrayList, "insertReqList");
        if (arrayList.isEmpty()) {
            return new oz1[0];
        }
        try {
            Result.Companion companion = Result.Companion;
            nz1.a aVar = new nz1.a();
            aVar.f6623a = 0;
            aVar.b(arrayList);
            oz1[] a2 = new nz1(aVar).a();
            u7n.b(null, 35, 0);
            oz1Arr = Result.m99constructorimpl(a2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            oz1Arr = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(oz1Arr);
        if (r0 != null) {
            kg8.o("ParametricProjectDataHelper", "batchInsert, failed! error=", r0);
        }
        oz1[] oz1Arr2 = new oz1[0];
        if (Result.m105isFailureimpl(oz1Arr)) {
            oz1Arr = oz1Arr2;
        }
        return (oz1[]) oz1Arr;
    }

    public static oz1[] b(ArrayList arrayList) {
        oz1[] oz1Arr;
        Intrinsics.checkNotNullParameter(arrayList, "updateReqList");
        if (arrayList.isEmpty()) {
            return new oz1[0];
        }
        try {
            Result.Companion companion = Result.Companion;
            nz1.a aVar = new nz1.a();
            aVar.f6623a = 0;
            aVar.b(arrayList);
            oz1[] a2 = new nz1(aVar).a();
            u7n.b(null, 35, 0);
            oz1Arr = Result.m99constructorimpl(a2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            oz1Arr = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(oz1Arr);
        if (r0 != null) {
            kg8.o("ParametricProjectDataHelper", "batchUpdate, failed! error=", r0);
        }
        oz1[] oz1Arr2 = new oz1[0];
        if (Result.m105isFailureimpl(oz1Arr)) {
            oz1Arr = oz1Arr2;
        }
        return (oz1[]) oz1Arr;
    }

    public static ArrayList c(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int columnIndex = cursor.getColumnIndex("_data");
        int columnIndex2 = cursor.getColumnIndex("_original_data");
        int columnIndex3 = cursor.getColumnIndex("content_edit_data");
        int columnIndex4 = cursor.getColumnIndex("invalid");
        int columnIndex5 = cursor.getColumnIndex("origin_res_dir");
        while (cursor.moveToNext()) {
            arrayList.add(new lse(cursor.getInt(columnIndex4), cursor.getString(columnIndex), cursor.getString(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex5)));
        }
        return arrayList;
    }

    public static ArrayList d(String str, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "filePathList");
        Intrinsics.checkNotNullParameter(str, "fileColumns");
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        vse vse = new vse(str, arrayList2);
        Intrinsics.checkNotNullParameter(arrayList, "list");
        Intrinsics.checkNotNullParameter(vse, "onBatch");
        new lz1(arrayList, 999, vse).a();
        return arrayList2;
    }

    public static x2b e(ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (contentValues.isEmpty()) {
            return null;
        }
        x2b.a aVar = new x2b.a();
        aVar.f6623a = 0;
        aVar.b = 35;
        aVar.e.put("no-notify", "1");
        aVar.f = new sse(0, contentValues);
        return new x2b(aVar);
    }

    public static h6n f(String str, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (contentValues.isEmpty()) {
            return null;
        }
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 35;
        aVar.e.put("no-notify", "1");
        aVar.g = "_data  = ? ";
        aVar.h = new String[]{str};
        aVar.f = new qse(0, contentValues);
        return new h6n(aVar);
    }

    public static Uri g(ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (contentValues.isEmpty()) {
            return null;
        }
        x2b.a aVar = new x2b.a();
        aVar.f6623a = 0;
        aVar.b = 35;
        aVar.f = new use(contentValues, 0);
        return new x2b(aVar).a();
    }

    public static boolean h(String str, String[] strArr, int i) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(strArr, "projection");
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            boolean z = false;
            aVar.f6623a = 0;
            aVar.f = strArr;
            aVar.b = i;
            aVar.g = "_data  = ? ";
            aVar.h = new String[]{str};
            aVar.m = new gw4();
            Object a2 = new ebi(aVar).a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            if (((Number) a2).intValue() > 0) {
                z = true;
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(bool);
        if (r3 != null) {
            kg8.l("ParametricProjectDataHelper", 3, "queryFilePathExist, failed! error=", r3);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.lse i(java.lang.String r12) {
        /*
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            int r0 = r12.length()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x000f
            r0 = r1
            goto L_0x0010
        L_0x000f:
            r0 = r2
        L_0x0010:
            r3 = 0
            if (r0 == 0) goto L_0x0014
            return r3
        L_0x0014:
            java.lang.String r0 = "origin_res_dir"
            java.lang.String r4 = "_original_data"
            java.lang.String r5 = "content_edit_data"
            java.lang.String[] r0 = new java.lang.String[]{r4, r5, r0}
            java.lang.String r4 = "_data  = ? "
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: all -> 0x0089
            com.oplus.aiunit.vision.ebi$a r5 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x0089
            r5.<init>()     // Catch: all -> 0x0089
            r5.f6623a = r2     // Catch: all -> 0x0089
            r6 = 35
            r5.b = r6     // Catch: all -> 0x0089
            r5.f = r0     // Catch: all -> 0x0089
            r5.g = r4     // Catch: all -> 0x0089
            java.lang.String[] r0 = new java.lang.String[]{r12}     // Catch: all -> 0x0089
            r5.h = r0     // Catch: all -> 0x0089
            com.oplus.aiunit.vision.e93 r0 = new com.oplus.aiunit.vision.e93     // Catch: all -> 0x0089
            r0.<init>()     // Catch: all -> 0x0089
            r5.m = r0     // Catch: all -> 0x0089
            com.oplus.aiunit.vision.ebi r0 = new com.oplus.aiunit.vision.ebi     // Catch: all -> 0x0089
            r0.<init>(r5)     // Catch: all -> 0x0089
            java.lang.Object r0 = r0.a()     // Catch: all -> 0x0089
            android.database.Cursor r0 = (android.database.Cursor) r0     // Catch: all -> 0x0089
            if (r0 == 0) goto L_0x0083
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: all -> 0x0089
            java.io.Closeable r0 = (java.io.Closeable) r0     // Catch: all -> 0x0089
            r4 = r0
            android.database.Cursor r4 = (android.database.Cursor) r4     // Catch: all -> 0x007c
            boolean r5 = r4.moveToNext()     // Catch: all -> 0x007c
            if (r5 == 0) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r4 = r3
        L_0x005c:
            if (r4 == 0) goto L_0x0078
            com.oplus.aiunit.vision.lse r11 = new com.oplus.aiunit.vision.lse     // Catch: all -> 0x007c
            java.lang.String r7 = r4.getString(r2)     // Catch: all -> 0x007c
            java.lang.String r8 = r4.getString(r1)     // Catch: all -> 0x007c
            r1 = 2
            java.lang.String r9 = r4.getString(r1)     // Catch: all -> 0x007c
            r10 = 8
            r5 = r11
            r6 = r12
            r5.<init>(r6, r7, r8, r9, r10)     // Catch: all -> 0x007c
            kotlin.io.CloseableKt.closeFinally(r0, r3)     // Catch: all -> 0x0089
            goto L_0x0084
        L_0x0078:
            kotlin.io.CloseableKt.closeFinally(r0, r3)     // Catch: all -> 0x0089
            goto L_0x0083
        L_0x007c:
            r12 = move-exception
            throw r12     // Catch: all -> 0x007e
        L_0x007e:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r0, r12)     // Catch: all -> 0x0089
            throw r1     // Catch: all -> 0x0089
        L_0x0083:
            r11 = r3
        L_0x0084:
            java.lang.Object r12 = kotlin.Result.m99constructorimpl(r11)     // Catch: all -> 0x0089
            goto L_0x0094
        L_0x0089:
            r12 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r12 = kotlin.Result.m99constructorimpl(r12)
        L_0x0094:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r12)
            if (r0 == 0) goto L_0x00a2
            java.lang.String r1 = "ParametricProjectDataHelper"
            java.lang.String r2 = "queryProjectEntityByFilePath, failed! error="
            com.oplus.aiunit.vision.kg8.o(r1, r2, r0)
        L_0x00a2:
            boolean r0 = kotlin.Result.m105isFailureimpl(r12)
            if (r0 == 0) goto L_0x00a9
            goto L_0x00aa
        L_0x00a9:
            r3 = r12
        L_0x00aa:
            com.oplus.aiunit.vision.lse r3 = (com.oplus.aiunit.vision.lse) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wse.i(java.lang.String):com.oplus.aiunit.vision.lse");
    }

    /* JADX INFO: finally extract failed */
    public static lse j(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        long i = oc7.i(Uri.parse(uri.toString()));
        if (i == -1) {
            kg8.o("ParametricProjectDataHelper", "queryProjectEntityByUri, parseId failed! uri=" + uri, null);
            return null;
        }
        Cursor k = k(StringsKt.trimIndent("\n             SELECT  edit_info._data, \n            edit_info._original_data,\n            edit_info.content_edit_data,\n            edit_info.invalid,\n            edit_info.origin_res_dir\n             FROM  edit_info \n             INNER JOIN  local_media  ON  \n            edit_info._data  =  local_media._data\n             WHERE  local_media.media_id  =  " + i + "\n        "));
        if (k == null) {
            return null;
        }
        Cursor cursor = k;
        try {
            f11839a.getClass();
            ArrayList c = c(cursor);
            CloseableKt.closeFinally(cursor, null);
            return (lse) CollectionsKt.firstOrNull((List<? extends Object>) c);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor, th);
                throw th2;
            }
        }
    }

    public static Cursor k(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "sql");
        Cursor cursor = null;
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = str;
            aVar.g = null;
            obj = Result.m99constructorimpl((Cursor) new gfi(aVar).a());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.o("ParametricProjectDataHelper", "rawQuery, failed! error=", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            cursor = obj;
        }
        return cursor;
    }

    public static int l(ContentValues contentValues, String str) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        try {
            Result.Companion companion = Result.Companion;
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.g = "_data  = ? ";
            aVar.h = new String[]{str};
            aVar.f = new rse(0, contentValues);
            num = Result.m99constructorimpl(new h6n(aVar).a());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(num);
        if (r5 != null) {
            kg8.l("ParametricProjectDataHelper", 3, "updateLocalMediaByFilePath, failed! error=", r5);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        Intrinsics.checkNotNullExpressionValue(num, "getOrDefault(...)");
        return ((Number) num).intValue();
    }

    public static int m(ContentValues contentValues, String str) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (contentValues.isEmpty()) {
            return 0;
        }
        try {
            Result.Companion companion = Result.Companion;
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 35;
            aVar.g = "_data  = ? ";
            aVar.h = new String[]{str};
            aVar.f = new tse(contentValues, 0);
            num = Result.m99constructorimpl(new h6n(aVar).a());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(num);
        if (r5 != null) {
            kg8.o("ParametricProjectDataHelper", "updateProjectByFilePath, failed!", r5);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        Intrinsics.checkNotNullExpressionValue(num, "getOrDefault(...)");
        return ((Number) num).intValue();
    }
}
