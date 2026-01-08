package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import com.oplus.aiunit.vision.mz1;
import com.oplus.gallery.business_lib.api.IRecycleBinDM;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudSyncFileOperation.kt */
@SourceDebugExtension({"SMAP\nCloudSyncFileOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncFileOperation.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/utils/CloudSyncFileOperation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,326:1\n215#2,2:327\n1855#3,2:329\n1855#3,2:331\n1549#3:333\n1620#3,3:334\n1855#3,2:337\n1855#3,2:339\n*S KotlinDebug\n*F\n+ 1 CloudSyncFileOperation.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/utils/CloudSyncFileOperation\n*L\n60#1:327,2\n72#1:329,2\n172#1:331,2\n272#1:333\n272#1:334,3\n289#1:337,2\n322#1:339,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ls3 {
    @JvmStatic
    public static final void a(List list, List list2, ArrayList arrayList) {
        boolean z;
        List list3 = list;
        if (list3 == null || list3.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && list.size() != list2.size()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!list.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
    }

    @JvmStatic
    public static final void b(ArrayList arrayList) {
        Object obj;
        List list;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            try {
                Result.Companion companion = Result.Companion;
                int size = arrayList.size();
                kg8.e("CloudSyncFileOperation", "[syncRecycleOperationDelete] delete size=" + size, null);
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((a) it.next()).d);
                }
                List list2 = CollectionsKt.toList(arrayList3);
                Intrinsics.checkNotNullParameter(list2, "list");
                int size2 = list2.size();
                if (size2 <= 0) {
                    list = CollectionsKt.emptyList();
                } else if (size2 <= 100) {
                    list = list2;
                } else {
                    if (100 <= size2) {
                        size2 = 100;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (int i = 0; i < size2; i++) {
                        arrayList4.add(list2.get(i));
                    }
                    list = arrayList4;
                }
                int i2 = 0;
                int i3 = 0;
                while (!list.isEmpty()) {
                    i2 += list.size();
                    String c = au3.d().c();
                    Intrinsics.checkNotNullExpressionValue(c, "getCloudPackageName(...)");
                    a(e01.h().j(c, list), list, arrayList2);
                    i3++;
                    Intrinsics.checkNotNullParameter(list2, "list");
                    int size3 = list2.size();
                    int i4 = i3 * 100;
                    if (i4 >= size3) {
                        list = CollectionsKt.emptyList();
                    } else if (size3 <= 100) {
                        list = list2;
                    } else {
                        int i5 = (i3 + 1) * 100;
                        if (i5 <= size3) {
                            size3 = i5;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        while (i4 < size3) {
                            arrayList5.add(list2.get(i4));
                            i4++;
                        }
                        list = arrayList5;
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append("[syncRecycleOperationDelete] refactor_db_batch count=");
                sb.append(i2);
                sb.append(" success=");
                if (i2 == size) {
                    z = true;
                }
                sb.append(z);
                kg8.e("CloudSyncFileOperation", sb.toString(), null);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                jq.a("[syncRecycleOperationDelete] Exception=", r2, "CloudSyncFileOperation", null);
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                a aVar = (a) it2.next();
                if (!gzc.h(aVar) || !arrayList2.contains(aVar.d)) {
                    arrayList6.add(aVar);
                }
            }
            ixb ixb = ixb.f5668a;
            Intrinsics.checkNotNullParameter(arrayList6, "list");
            mz1.a.a(arrayList6, 100, ywb.INSTANCE);
            lf3 c2 = lf3.c();
            c2.getClass();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                c2.d(((a) it3.next()).F, "RecycleDelete", "RecoveryDelete");
            }
            c2.b();
        }
    }

    @JvmStatic
    public static final void c(HashMap hashMap) {
        Object obj;
        a aVar;
        List list;
        boolean z = true;
        if (!hashMap.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            List<String> list2 = CollectionsKt.toList(hashMap.keySet());
            try {
                Result.Companion companion = Result.Companion;
                kg8.e("CloudSyncFileOperation", "[syncRecycleOperationRecycle] recycle size=" + list2.size(), null);
                Intrinsics.checkNotNullParameter(list2, "list");
                int size = list2.size();
                if (size <= 0) {
                    list = CollectionsKt.emptyList();
                } else if (size <= 100) {
                    list = list2;
                } else {
                    if (100 <= size) {
                        size = 100;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < size; i++) {
                        arrayList2.add(list2.get(i));
                    }
                    list = arrayList2;
                }
                int i2 = 0;
                int i3 = 0;
                while (!list.isEmpty()) {
                    i2 += list.size();
                    String c = au3.d().c();
                    Intrinsics.checkNotNullExpressionValue(c, "getCloudPackageName(...)");
                    a(e01.h().g(c, list), list, arrayList);
                    i3++;
                    Intrinsics.checkNotNullParameter(list2, "list");
                    int size2 = list2.size();
                    int i4 = i3 * 100;
                    if (i4 >= size2) {
                        list = CollectionsKt.emptyList();
                    } else if (size2 <= 100) {
                        list = list2;
                    } else {
                        int i5 = (i3 + 1) * 100;
                        if (i5 <= size2) {
                            size2 = i5;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        while (i4 < size2) {
                            arrayList3.add(list2.get(i4));
                            i4++;
                        }
                        list = arrayList3;
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append("[syncRecycleOperationRecycle] refactor_db_batch count=");
                sb.append(i2);
                sb.append("  success=");
                if (i2 != list2.size()) {
                    z = false;
                }
                sb.append(z);
                kg8.e("CloudSyncFileOperation", sb.toString(), null);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                jq.a("[syncRecycleOperationRecycle] Exception=", r0, "CloudSyncFileOperation", null);
            }
            for (String str : list2) {
                if (!arrayList.contains(str) && (aVar = (a) hashMap.get(str)) != null) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("date_recycled", Long.valueOf(aVar.g));
                    contentValues.put("_operation", (Integer) 0);
                    contentValues.put("_file_download_status", (Integer) 2);
                    ixb ixb = ixb.f5668a;
                    String str2 = aVar.d;
                    Intrinsics.checkNotNullParameter(contentValues, "value");
                    Intrinsics.checkNotNullParameter(str2, "originalData");
                    sum.a("[updateAfterRecycle] update ", ixb.q(contentValues, "_original_data = ? ", new String[]{str2}), "CloudSyncFileOperation", null);
                }
            }
            lf3.c().e("RecycleInsert", "RecoveryRecycle", list2);
        }
    }

    @JvmStatic
    public static final void d(HashMap hashMap) {
        Object obj;
        List list;
        if (!hashMap.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            List list2 = CollectionsKt.toList(hashMap.keySet());
            kg8.e("CloudSyncFileOperation", "[syncRecycleOperationRestore] restore size=" + list2.size(), null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                Result.Companion companion = Result.Companion;
                Ref.IntRef intRef = new Ref.IntRef();
                Intrinsics.checkNotNullParameter(list2, "list");
                int size = list2.size();
                if (size <= 0) {
                    list = CollectionsKt.emptyList();
                } else if (size <= 100) {
                    list = list2;
                } else {
                    if (100 <= size) {
                        size = 100;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < size; i++) {
                        arrayList2.add(list2.get(i));
                    }
                    list = arrayList2;
                }
                int i2 = 0;
                while (!list.isEmpty()) {
                    intRef.element += list.size();
                    String c = au3.d().c();
                    Intrinsics.checkNotNullExpressionValue(c, "getCloudPackageName(...)");
                    IRecycleBinDM h = e01.h();
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    HashMap h2 = h.h(context, c, list);
                    if (h2 != null && (!h2.isEmpty())) {
                        linkedHashMap.putAll(h2);
                    }
                    i2++;
                    Intrinsics.checkNotNullParameter(list2, "list");
                    int size2 = list2.size();
                    int i3 = i2 * 100;
                    if (i3 >= size2) {
                        list = CollectionsKt.emptyList();
                    } else if (size2 <= 100) {
                        list = list2;
                    } else {
                        int i4 = (i2 + 1) * 100;
                        if (i4 <= size2) {
                            size2 = i4;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        while (i3 < size2) {
                            arrayList3.add(list2.get(i3));
                            i3++;
                        }
                        list = arrayList3;
                    }
                }
                kg8.i("CloudSyncFileOperation", new ks3(intRef, list2), 2);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                jq.a("[syncRecycleOperationRestore] Exception=", r0, "CloudSyncFileOperation", null);
            }
            for (a aVar : hashMap.values()) {
                Long l = (Long) linkedHashMap.get(aVar.d);
                if (l != null) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_operation", (Integer) 0);
                    contentValues.put("_file_download_status", (Integer) 2);
                    contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, l);
                    ixb ixb = ixb.f5668a;
                    String str = aVar.d;
                    Intrinsics.checkNotNullParameter(contentValues, "value");
                    Intrinsics.checkNotNullParameter(str, "originalData");
                    sum.a("[updateAfterRestore] update ", ixb.q(contentValues, "_original_data = ? ", new String[]{str}), "CloudSyncFileOperation", null);
                } else {
                    arrayList.add(aVar.d);
                }
            }
            lf3.c().e("RecycleDelete", "RecoveryRestore", list2);
        }
    }
}
