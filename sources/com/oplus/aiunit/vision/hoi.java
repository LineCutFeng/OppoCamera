package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.wn2;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ReleaseCShotHelper.kt */
@SourceDebugExtension({"SMAP\nReleaseCShotHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReleaseCShotHelper.kt\ncom/oplus/gallery/business_lib/cshot/ReleaseCShotHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1087:1\n1855#2,2:1088\n1549#2:1090\n1620#2,3:1091\n1549#2:1094\n1620#2,3:1095\n1#3:1098\n*S KotlinDebug\n*F\n+ 1 ReleaseCShotHelper.kt\ncom/oplus/gallery/business_lib/cshot/ReleaseCShotHelper\n*L\n130#1:1088,2\n154#1:1090\n154#1:1091,3\n181#1:1094\n181#1:1095,3\n*E\n"})
/* loaded from: classes8.dex */
public final class hoi {

    /* renamed from: a  reason: collision with root package name */
    public static final hoi f5160a = new hoi();
    public static final String[] b = {GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "datetaken", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "tagflags", "_id"};
    public static long c;

    public static String a(tt7 tt7) {
        Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        String j = tt7.j();
        if (m65.g.matcher(j).matches()) {
            Intrinsics.checkNotNull(j);
            return w07.m(StringsKt__StringsKt.lastIndexOf$default(j, "_", 0, false, 6, (Object) null) + 1, j, "0");
        }
        Intrinsics.checkNotNull(j);
        return j;
    }

    public static ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2;
        Unit unit;
        ArrayList arrayList3;
        Throwable th;
        Throwable th2;
        Cursor cursor;
        try {
            Result.Companion companion = Result.Companion;
            ArrayList arrayList4 = new ArrayList();
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = b;
            aVar.g = m65.E("_id", arrayList);
            aVar.m = new e93();
            Cursor cursor2 = (Cursor) new ebi(aVar).a();
            if (cursor2 != null) {
                Intrinsics.checkNotNull(cursor2);
                Cursor cursor3 = cursor2;
                try {
                    Cursor cursor4 = cursor3;
                    int columnIndex = cursor4.getColumnIndex("_data");
                    int columnIndex2 = cursor4.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                    int columnIndex3 = cursor4.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE);
                    int columnIndex4 = cursor4.getColumnIndex("datetaken");
                    int columnIndex5 = cursor4.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
                    int columnIndex6 = cursor4.getColumnIndex("tagflags");
                    int columnIndex7 = cursor4.getColumnIndex("_id");
                    while (cursor4.moveToNext()) {
                        try {
                            String string = cursor4.getString(columnIndex);
                            long j = cursor4.getLong(columnIndex2);
                            long j2 = cursor4.getLong(columnIndex3);
                            long j3 = cursor4.getLong(columnIndex4);
                            long j4 = cursor4.getLong(columnIndex5);
                            try {
                                long j5 = cursor4.getLong(columnIndex6);
                                long j6 = cursor4.getLong(columnIndex7);
                                bua bua = new bua();
                                bua.b = j;
                                bua.f = string;
                                bua.k = j2;
                                bua.e = j3;
                                bua.d = j4;
                                bua.n = j5;
                                bua.f2950a = j6;
                                arrayList4.add(bua);
                                columnIndex = columnIndex;
                                arrayList4 = arrayList4;
                                columnIndex2 = columnIndex2;
                                columnIndex3 = columnIndex3;
                                columnIndex4 = columnIndex4;
                                cursor3 = cursor3;
                                columnIndex5 = columnIndex5;
                                columnIndex6 = columnIndex6;
                                columnIndex7 = columnIndex7;
                            } catch (Throwable th3) {
                                th = th3;
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            cursor = cursor3;
                            th = th2;
                            throw th;
                        }
                    }
                    arrayList3 = arrayList4;
                    cursor = cursor3;
                    try {
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor, null);
                        unit = Unit.INSTANCE;
                    } catch (Throwable th5) {
                        th2 = th5;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                }
            } else {
                arrayList3 = arrayList4;
                unit = null;
            }
            if (unit == null) {
                kg8.H("ReleaseCShotHelper", 3, yni.INSTANCE);
            }
            arrayList2 = Result.m99constructorimpl(arrayList3);
        } catch (Throwable th7) {
            Result.Companion companion2 = Result.Companion;
            arrayList2 = Result.m99constructorimpl(ResultKt.createFailure(th7));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(arrayList2);
        if (r2 != null) {
            kg8.c("ReleaseCShotHelper", 3, new zni(r2));
        }
        ArrayList arrayList5 = new ArrayList();
        if (Result.m105isFailureimpl(arrayList2)) {
            arrayList2 = arrayList5;
        }
        return (ArrayList) arrayList2;
    }

    public static void c(List list) {
        zoi zoi;
        Intrinsics.checkNotNullParameter(list, "dataList");
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wni wni = (wni) it.next();
                f5160a.getClass();
                wn2.b bVar = wni.d;
                if (bVar == null) {
                    kg8.s("ReleaseCShotHelper", 3, null, doi.INSTANCE, 4);
                } else {
                    boolean z = bVar.f11775a;
                    String str = bVar.b;
                    List<fue> list2 = wni.b;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    for (fue fue : list2) {
                        String str2 = fue.b;
                        Intrinsics.checkNotNullExpressionValue(str2, "getSuffix(...)");
                        arrayList.add(Integer.valueOf(Integer.parseInt(str2)));
                    }
                    if (arrayList.isEmpty()) {
                        kg8.s("ReleaseCShotHelper", 3, null, eoi.INSTANCE, 4);
                    } else {
                        ArrayList b2 = b(arrayList);
                        if (b2.isEmpty()) {
                            kg8.s("ReleaseCShotHelper", 3, null, foi.INSTANCE, 4);
                        } else {
                            kg8.c("ReleaseCShotHelper", 3, new goi(arrayList, b2));
                            if (m65.M(a.t(((cq1) b2.get(0)).f, true))) {
                                zoi = new cpi(wni, arrayList, b2, z, str);
                            } else {
                                zoi = new epi(wni, arrayList, b2, z, str);
                            }
                            zoi.run();
                        }
                    }
                }
            }
            e01.c().t("sync_incr", "sync_type_release_cshot");
        }
    }
}
