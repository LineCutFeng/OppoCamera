package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExtOrderIdsPictureAlbum.kt */
@SourceDebugExtension({"SMAP\nExtOrderIdsPictureAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtOrderIdsPictureAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtOrderIdsPictureAlbum$filterValidLocalIdSet$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1549#2:360\n1620#2,3:361\n1549#2:364\n1620#2,3:365\n1#3:368\n*S KotlinDebug\n*F\n+ 1 ExtOrderIdsPictureAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtOrderIdsPictureAlbum$filterValidLocalIdSet$1\n*L\n167#1:360\n167#1:361,3\n171#1:364\n171#1:365,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ol7 extends mz1<Long> {
    public final /* synthetic */ Set<Long> d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ol7(ArrayList arrayList, LinkedHashSet linkedHashSet) {
        super(arrayList, 1000);
        this.d = linkedHashSet;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.Long>] */
    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<Long> b(List<? extends Long> list) {
        String string;
        List i;
        Intrinsics.checkNotNullParameter(list, "items");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{" group_concat (_id,',')"};
        List<? extends Long> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Number number : list2) {
            arrayList.add(String.valueOf(number.longValue()));
        }
        aVar.g = m65.E("_id", arrayList);
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        Unit unit = null;
        if (cursor != null) {
            Cursor cursor2 = cursor;
            Set<Long> set = this.d;
            try {
                Cursor cursor3 = cursor2;
                if (!(!cursor3.moveToFirst() || (string = cursor3.getString(0)) == null || (i = w07.i(string)) == null)) {
                    List<String> list3 = i;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    for (String str : list3) {
                        arrayList2.add(Long.valueOf(Long.parseLong(str)));
                    }
                    set.addAll(arrayList2);
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        }
        if (unit == null) {
            kg8.G(3, "ExtOrderIdsPictureAlbum", "filterValidLocalIdSet, cursor is null!");
        }
        return CollectionsKt.emptyList();
    }
}
