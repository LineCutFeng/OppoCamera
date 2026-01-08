package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditInfoScanner.kt */
@SourceDebugExtension({"SMAP\nEditInfoScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditInfoScanner.kt\ncom/oplus/gallery/framework/abilities/scan/edit/EditInfoScanner\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,186:1\n29#2:187\n81#3:188\n766#4:189\n857#4,2:190\n1603#4,9:192\n1855#4:201\n1856#4:204\n1612#4:205\n1855#4,2:206\n1603#4,9:208\n1855#4:217\n1856#4:219\n1612#4:220\n1603#4,9:221\n1855#4:230\n1856#4:232\n1612#4:233\n1603#4,9:234\n1855#4:243\n1856#4:245\n1612#4:246\n766#4:247\n857#4,2:248\n1774#4,4:250\n1360#4:258\n1446#4,5:259\n1774#4,4:264\n1#5:202\n1#5:203\n1#5:218\n1#5:231\n1#5:244\n11065#6:254\n11400#6,3:255\n*S KotlinDebug\n*F\n+ 1 EditInfoScanner.kt\ncom/oplus/gallery/framework/abilities/scan/edit/EditInfoScanner\n*L\n92#1:187\n92#1:188\n108#1:189\n108#1:190,2\n128#1:192,9\n128#1:201\n128#1:204\n128#1:205\n133#1:206,2\n137#1:208,9\n137#1:217\n137#1:219\n137#1:220\n138#1:221,9\n138#1:230\n138#1:232\n138#1:233\n139#1:234,9\n139#1:243\n139#1:245\n139#1:246\n148#1:247\n148#1:248,2\n150#1:250,4\n170#1:258\n170#1:259,5\n177#1:264,4\n128#1:203\n137#1:218\n138#1:231\n139#1:244\n162#1:254\n162#1:255,3\n*E\n"})
/* loaded from: classes9.dex */
public final class f26 extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f3932a = true;

    /* compiled from: EditInfoScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<lse> $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<lse> list) {
            super(0);
            this.$it = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$it, new StringBuilder("scanRedundantProject, not in local size="));
        }
    }

    /* compiled from: EditInfoScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<lse> $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<lse> list) {
            super(0);
            this.$it = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$it, new StringBuilder("scanRedundantProject, tagFlag invalid size="));
        }
    }

    /* compiled from: EditInfoScanner.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ oz1[] $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(oz1[] oz1Arr) {
            super(0);
            this.$it = oz1Arr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "scanRedundantProject, " + oz1.b(this.$it);
        }
    }

    /* compiled from: EditInfoScanner.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Set<String> $dbFileSet;
        final /* synthetic */ List<String> $diskFileList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Set<String> set, List<String> list) {
            super(0);
            this.$dbFileSet = set;
            this.$diskFileList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("deleteRedundantFiles, dbFileSet=");
            sb.append(this.$dbFileSet.size());
            sb.append(", diskFileList=");
            return dic.a(this.$diskFileList, sb);
        }
    }

    /* compiled from: EditInfoScanner.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ List<String> $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<String> list) {
            super(0);
            this.$it = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$it, new StringBuilder("deleteRedundantFiles, redundantFile count="));
        }
    }

    /* compiled from: EditInfoScanner.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i) {
            super(0);
            this.$it = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteRedundantFiles, delete count=" + this.$it;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.LinkedHashMap, java.lang.Throwable] */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x00ef A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x00a1 A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a() {
        /*
        // Method dump skipped, instructions count: 478
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f26.a():void");
    }

    public static void d(String str, ArrayList arrayList) {
        List list;
        ArrayList<String> arrayList2;
        boolean z;
        wse.f11839a.getClass();
        Intrinsics.checkNotNullParameter(arrayList, "filePathList");
        Intrinsics.checkNotNullParameter(str, "fileColumns");
        Integer num = null;
        if (arrayList.isEmpty()) {
            list = null;
        } else {
            Iterable d2 = wse.d(str, arrayList);
            if (d2 == null) {
                d2 = CollectionsKt.emptyList();
            }
            list = CollectionsKt.minus((Iterable) arrayList, (Iterable) CollectionsKt.toSet(d2));
        }
        int i = 0;
        if (list != null) {
            arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((String) obj).length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList2.add(obj);
                }
            }
        } else {
            arrayList2 = null;
        }
        kg8.c("GalleryScan.EditInfoScanner", 3, new g26(arrayList2));
        if (arrayList2 != null) {
            if (!arrayList2.isEmpty()) {
                for (String str2 : arrayList2) {
                    if (pv7.q(new tt7(com.oplus.gallery.standard_lib.file.utils.a.k(str2))) && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            num = Integer.valueOf(i);
        }
        kg8.i("GalleryScan.EditInfoScanner", new h26(str, num), 2);
    }

    public final void b() {
        ArrayList arrayList;
        boolean z;
        Object obj;
        ArrayList arrayList2;
        tt7[] u = new tt7(this.mContext.getFilesDir(), "edit/parametric/files").u();
        int i = 0;
        if (u != null) {
            arrayList = new ArrayList(u.length);
            for (tt7 tt7 : u) {
                arrayList.add(tt7.f());
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.e("GalleryScan.EditInfoScanner", "deleteRedundantFiles, no disk file!", null);
            return;
        }
        wse.f11839a.getClass();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 35;
            aVar.g = null;
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                ArrayList arrayList3 = new ArrayList();
                int columnIndex = cursor3.getColumnIndex("_data");
                int columnIndex2 = cursor3.getColumnIndex("_original_data");
                int columnIndex3 = cursor3.getColumnIndex("content_edit_data");
                int columnIndex4 = cursor3.getColumnIndex("invalid");
                int columnIndex5 = cursor3.getColumnIndex("origin_res_dir");
                while (cursor3.moveToNext()) {
                    arrayList3.add(new lse(cursor3.getInt(columnIndex4), cursor3.getString(columnIndex), cursor3.getString(columnIndex2), cursor3.getString(columnIndex3), cursor3.getString(columnIndex5)));
                }
                CloseableKt.closeFinally(cursor2, null);
                arrayList2 = arrayList3;
            } else {
                arrayList2 = CollectionsKt.emptyList();
            }
            obj = Result.m99constructorimpl(arrayList2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.o("ParametricProjectDataHelper", "queryAllProject, failed! error=", r2);
        }
        List emptyList = CollectionsKt.emptyList();
        boolean r5 = Result.m105isFailureimpl(obj);
        List list = obj;
        if (r5) {
            list = emptyList;
        }
        ArrayList arrayList4 = new ArrayList();
        for (lse lse : (List) list) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList4, CollectionsKt.listOfNotNull((Object[]) new String[]{lse.c(), lse.a(), lse.b()}));
        }
        Set set = CollectionsKt.toSet(arrayList4);
        kg8.i("GalleryScan.EditInfoScanner", new d(set, arrayList), 2);
        List minus = CollectionsKt.minus((Iterable) arrayList, (Iterable) set);
        kg8.i("GalleryScan.EditInfoScanner", new e(minus), 2);
        List<String> list2 = minus;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (String str : list2) {
                if (pv7.q(new tt7(str)) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        kg8.i("GalleryScan.EditInfoScanner", new f(i), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.oplus.aiunit.vision.bia, java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.oplus.aiunit.vision.oz1[]] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r9 = this;
            com.oplus.aiunit.vision.wse r0 = com.oplus.aiunit.vision.wse.f11839a
            r0.getClass()
            java.lang.String r0 = " SELECT  _data, media_id  FROM  local_media  WHERE  tagflags & 16777216  =  16777216  AND  ( SELECT  count(1)  FROM  edit_info  WHERE  edit_info._data  =  local_media._data)  = 0 "
            android.database.Cursor r0 = com.oplus.aiunit.vision.wse.k(r0)
            r1 = 0
            if (r0 == 0) goto L_0x004a
            java.io.Closeable r0 = (java.io.Closeable) r0
            r2 = r0
            android.database.Cursor r2 = (android.database.Cursor) r2     // Catch: all -> 0x0043
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap     // Catch: all -> 0x0043
            r3.<init>()     // Catch: all -> 0x0043
            java.lang.String r4 = "_data"
            int r4 = r2.getColumnIndex(r4)     // Catch: all -> 0x0043
            java.lang.String r5 = "media_id"
            int r5 = r2.getColumnIndex(r5)     // Catch: all -> 0x0043
        L_0x0024:
            boolean r6 = r2.moveToNext()     // Catch: all -> 0x0043
            if (r6 == 0) goto L_0x003f
            int r6 = r2.getInt(r5)     // Catch: all -> 0x0043
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: all -> 0x0043
            java.lang.String r7 = r2.getString(r4)     // Catch: all -> 0x0043
            java.lang.String r8 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)     // Catch: all -> 0x0043
            r3.put(r6, r7)     // Catch: all -> 0x0043
            goto L_0x0024
        L_0x003f:
            kotlin.io.CloseableKt.closeFinally(r0, r1)
            goto L_0x004b
        L_0x0043:
            r9 = move-exception
            throw r9     // Catch: all -> 0x0045
        L_0x0045:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r0, r9)
            throw r1
        L_0x004a:
            r3 = r1
        L_0x004b:
            if (r3 == 0) goto L_0x00ac
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "insertNewProject, new parametric project size="
            r0.<init>(r2)
            int r2 = r3.size()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "GalleryScan.EditInfoScanner"
            com.oplus.aiunit.vision.kg8.e(r2, r0, r1)
            android.content.Context r9 = r9.mContext
            java.lang.String r0 = "mContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            android.content.Context r9 = r9.getApplicationContext()
            boolean r0 = r9 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r0 == 0) goto L_0x0076
            com.oplus.gallery.framework.app.GalleryApplication r9 = (com.oplus.gallery.framework.app.GalleryApplication) r9
            goto L_0x0077
        L_0x0076:
            r9 = r1
        L_0x0077:
            if (r9 == 0) goto L_0x0080
            java.lang.Class<com.oplus.aiunit.vision.bia> r0 = com.oplus.aiunit.vision.bia.class
            java.lang.AutoCloseable r9 = r9.a(r0)
            goto L_0x0081
        L_0x0080:
            r9 = r1
        L_0x0081:
            com.oplus.aiunit.vision.bia r9 = (com.oplus.aiunit.vision.bia) r9
            if (r9 == 0) goto L_0x0094
            com.oplus.aiunit.vision.oz1[] r0 = r9.K(r3)     // Catch: all -> 0x008d
            kotlin.jdk7.AutoCloseableKt.closeFinally(r9, r1)
            goto L_0x0095
        L_0x008d:
            r0 = move-exception
            throw r0     // Catch: all -> 0x008f
        L_0x008f:
            r1 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r9, r0)
            throw r1
        L_0x0094:
            r0 = r1
        L_0x0095:
            if (r0 == 0) goto L_0x00ac
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r3 = "insertNewProject, "
            r9.<init>(r3)
            java.lang.String r0 = com.oplus.aiunit.vision.oz1.b(r0)
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            com.oplus.aiunit.vision.kg8.e(r2, r9, r1)
        L_0x00ac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f26.c():void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 65536;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "EditInfoScanner";
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final void onScan(int i, aej aej) {
        Object obj;
        sum.a("onScan, triggerType=", i, "GalleryScan.EditInfoScanner", null);
        super.onScan(i, aej);
        if (!bq4.e("feature_is_support_project_save", false, 4)) {
            kg8.e("GalleryScan.EditInfoScanner", "onScan, not support feature!", null);
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!f3932a) {
            kg8.b("GalleryScan.EditInfoScanner", 5, "onScan, isEnable = false, return");
        } else if (!e01.f().k()) {
            kg8.e("GalleryScan.EditInfoScanner", "onScan, expend data parse not finished!", null);
        } else {
            c();
            a();
            b();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.l("GalleryScan.EditInfoScanner", 3, "[onScan] scan failed! error=", r3);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return false;
    }
}
