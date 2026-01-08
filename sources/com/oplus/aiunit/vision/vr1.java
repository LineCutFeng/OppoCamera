package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseLocalSyncDataVisitor.kt */
@SourceDebugExtension({"SMAP\nBaseLocalSyncDataVisitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseLocalSyncDataVisitor.kt\ncom/oplus/gallery/framework/abilities/basecloudability/sync/BaseLocalSyncDataVisitor$getFilePathByGalleryId$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,290:1\n1549#2:291\n1620#2,3:292\n37#3,2:295\n*S KotlinDebug\n*F\n+ 1 BaseLocalSyncDataVisitor.kt\ncom/oplus/gallery/framework/abilities/basecloudability/sync/BaseLocalSyncDataVisitor$getFilePathByGalleryId$1$1\n*L\n269#1:291\n269#1:292,3\n269#1:295,2\n*E\n"})
/* loaded from: classes9.dex */
public final class vr1 extends mz1<Integer> {
    public final /* synthetic */ pr1 d;
    public final /* synthetic */ String[] e;
    public final /* synthetic */ ArrayMap<Integer, String> f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vr1(ArrayList arrayList, pr1 pr1, String[] strArr, ArrayMap arrayMap) {
        super(arrayList, 100);
        this.d = pr1;
        this.e = strArr;
        this.f = arrayMap;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.Integer>] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: com.oplus.aiunit.vision.pr1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, java.lang.String] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<Integer> b(List<? extends Integer> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        th = 0;
        kg8.e("BaseLocalSyncDataVisito", "getFilePathByGalleryId, processOneBatch, items=" + list.size(), th);
        String G = m65.G(list.size(), "_id");
        List<? extends Integer> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Number number : list2) {
            arrayList.add(String.valueOf(number.intValue()));
        }
        Cursor c = this.d.c(this.e, G, (String[]) arrayList.toArray(new String[0]), th);
        if (c != null) {
            Cursor cursor = c;
            ArrayMap<Integer, String> arrayMap = this.f;
            try {
                Cursor cursor2 = cursor;
                int columnIndex = cursor2.getColumnIndex("_id");
                int columnIndex2 = cursor2.getColumnIndex("_data");
                while (cursor2.moveToNext()) {
                    arrayMap.put(Integer.valueOf(cursor2.getInt(columnIndex)), cursor2.getString(columnIndex2));
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return CollectionsKt.emptyList();
    }
}
