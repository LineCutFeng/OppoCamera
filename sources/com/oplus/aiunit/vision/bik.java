package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.tck;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedDataProviderUtils.kt */
@SourceDebugExtension({"SMAP\nSharedDataProviderUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedDataProviderUtils.kt\ncom/oplus/sharealbum/helper/SharedDataProviderUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,645:1\n1855#2,2:646\n1855#2,2:650\n1855#2,2:652\n1855#2,2:654\n1855#2,2:656\n215#3,2:648\n37#4,2:658\n37#4,2:660\n37#4,2:662\n*S KotlinDebug\n*F\n+ 1 SharedDataProviderUtils.kt\ncom/oplus/sharealbum/helper/SharedDataProviderUtils\n*L\n151#1:646,2\n332#1:650,2\n456#1:652,2\n482#1:654,2\n508#1:656,2\n286#1:648,2\n574#1:658,2\n598#1:660,2\n622#1:662,2\n*E\n"})
/* loaded from: classes11.dex */
public final class bik extends ut1 {
    @JvmStatic
    public static final void g(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(list, "globalIdList");
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : list) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_delete", Boolean.FALSE);
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 29;
                aVar.e.put("no-notify", "1");
                aVar.g = "album_id = ?  AND global_id = ? ";
                aVar.h = new String[]{str, str2};
                aVar.f = new ut4(contentValues);
                h6n h6n = new h6n(aVar);
                Intrinsics.checkNotNull(h6n);
                arrayList.add(h6n);
            }
            nz1.a aVar2 = new nz1.a();
            aVar2.b(arrayList);
            new nz1(aVar2).a();
            u7n.b(null, 29, 0);
        }
    }

    /* JADX INFO: finally extract failed */
    @JvmStatic
    public static final List<String> h(Cursor cursor) {
        List<String> arrayList;
        try {
            if (cursor != null) {
                try {
                    if (cursor.getCount() > 0) {
                        arrayList = new ArrayList<>();
                        while (cursor.moveToNext()) {
                            String string = cursor.getString(0);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            arrayList.add(string);
                        }
                        yfa.a(cursor);
                        return arrayList;
                    }
                } catch (UnsupportedOperationException e) {
                    kg8.o("SharedDataProviderUtils", "getAlbumIdListByCursor", e);
                    yfa.a(cursor);
                    return CollectionsKt.emptyList();
                }
            }
            arrayList = CollectionsKt.emptyList();
            yfa.a(cursor);
            return arrayList;
        } catch (Throwable th) {
            yfa.a(cursor);
            throw th;
        }
    }

    @JvmStatic
    public static final List i(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "ids");
        StringBuilder c = ut1.c(arrayList.size(), "_id");
        Intrinsics.checkNotNullExpressionValue(c, "getWhereForInKeyword(...)");
        return tck.a.a(ut1.e(0, 29, null, c.toString(), (String[]) arrayList.toArray(new String[0]), null));
    }
}
