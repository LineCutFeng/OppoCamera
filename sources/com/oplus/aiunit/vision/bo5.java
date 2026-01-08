package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.os.Bundle;
import com.oplus.gallery.framework.abilities.search.dmpsync.processor.DmpTableChangeProcessor$onTableChange$1;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* compiled from: DmpScanLabelProcessor.kt */
@SourceDebugExtension({"SMAP\nDmpScanLabelProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpScanLabelProcessor.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/processor/DmpScanLabelProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 DmpTableChangeProcessor.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/processor/DmpTableChangeProcessor\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1855#2,2:81\n1549#2:98\n1620#2,3:99\n1549#2:104\n1620#2,3:105\n1855#2,2:108\n1603#2,9:110\n1855#2:119\n1856#2:122\n1612#2:123\n1549#2:139\n1620#2,3:140\n1855#2,2:145\n1855#2,2:147\n1549#2:164\n1620#2,3:165\n1549#2:170\n1620#2,3:171\n1855#2,2:174\n75#3,15:83\n75#3,15:124\n75#3,15:149\n37#4,2:102\n37#4,2:143\n37#4,2:168\n1#5:120\n1#5:121\n*S KotlinDebug\n*F\n+ 1 DmpScanLabelProcessor.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/processor/DmpScanLabelProcessor\n*L\n36#1:81,2\n44#1:98\n44#1:99,3\n44#1:104\n44#1:105,3\n44#1:108,2\n50#1:110,9\n50#1:119\n50#1:122\n50#1:123\n52#1:139\n52#1:140,3\n52#1:145,2\n59#1:147,2\n73#1:164\n73#1:165,3\n73#1:170\n73#1:171,3\n73#1:174,2\n44#1:83,15\n52#1:124,15\n73#1:149,15\n44#1:102,2\n52#1:143,2\n73#1:168,2\n50#1:121\n*E\n"})
/* loaded from: classes9.dex */
public final class bo5 extends wo5 {

    /* compiled from: DmpScanLabelProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<Pair<ContentValues, ContentValues>> $contentValuePairList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<Pair<ContentValues, ContentValues>> list) {
            super(0);
            this.$contentValuePairList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$contentValuePairList, new StringBuilder("processDelete size:"));
        }
    }

    /* compiled from: DmpScanLabelProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<Pair<ContentValues, ContentValues>> $contentValuePairList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<Pair<ContentValues, ContentValues>> list) {
            super(0);
            this.$contentValuePairList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$contentValuePairList, new StringBuilder("processInsert size:"));
        }
    }

    /* compiled from: DmpScanLabelProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ List<Pair<ContentValues, ContentValues>> $contentValuePairList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<Pair<ContentValues, ContentValues>> list) {
            super(0);
            this.$contentValuePairList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$contentValuePairList, new StringBuilder("processUpdate size:"));
        }
    }

    @Override // com.oplus.aiunit.vision.wo5
    public final void a(List<Pair<ContentValues, ContentValues>> list) {
        Intrinsics.checkNotNullParameter(list, "contentValuePairList");
        if (!list.isEmpty()) {
            kg8.c("DmpScanLabelProcessor", 3, new a(list));
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                String asString = ((ContentValues) ((Pair) it.next()).getFirst()).getAsString("_data");
                if (asString == null || asString.length() == 0) {
                    z = true;
                }
                if (!(!z)) {
                    asString = null;
                }
                if (asString != null) {
                    arrayList.add(asString);
                }
            }
            HashSet<Object> hashSet = CollectionsKt___CollectionsKt.toHashSet(arrayList);
            if (!hashSet.isEmpty()) {
                ArrayList arrayList2 = this.f11796a;
                if (!arrayList2.isEmpty()) {
                    kg8.c("DmpScanLabelProcessor", 3, new DmpTableChangeProcessor$onTableChange$1(hashSet, 4));
                    Bundle bundle = new Bundle();
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
                        for (Object obj : hashSet) {
                            arrayList3.add(obj.toString());
                        }
                        bundle.putStringArray("path", (String[]) arrayList3.toArray(new String[0]));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.class))) {
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
                        for (Object obj2 : hashSet) {
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
                            arrayList4.add(Long.valueOf(((Long) obj2).longValue()));
                        }
                        bundle.putLongArray(GalleryOpenProvider.COLUMN_MEDIA_ID, CollectionsKt.toLongArray(arrayList4));
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ((q8a) it2.next()).a(4, bundle);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.wo5
    public final void b(List<Pair<ContentValues, ContentValues>> list) {
        Intrinsics.checkNotNullParameter(list, "contentValuePairList");
        if (!list.isEmpty()) {
            kg8.c("DmpScanLabelProcessor", 3, new b(list));
            HashSet hashSet = new HashSet();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String asString = ((ContentValues) pair.getFirst()).getAsString("_data");
                Integer asInteger = ((ContentValues) pair.getFirst()).getAsInteger("invalid");
                Integer asInteger2 = ((ContentValues) pair.getFirst()).getAsInteger("scene_id");
                if (asInteger != null && asInteger.intValue() == 0 && (asInteger2 == null || asInteger2.intValue() != 0)) {
                    hashSet.add(asString);
                }
            }
            if (!hashSet.isEmpty()) {
                ArrayList arrayList = this.f11796a;
                if (!arrayList.isEmpty()) {
                    kg8.c("DmpScanLabelProcessor", 3, new DmpTableChangeProcessor$onTableChange$1(hashSet, 4));
                    Bundle bundle = new Bundle();
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(it2.next().toString());
                        }
                        bundle.putStringArray("path", (String[]) arrayList2.toArray(new String[0]));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.class))) {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.Long");
                            arrayList3.add(Long.valueOf(((Long) next).longValue()));
                        }
                        bundle.putLongArray(GalleryOpenProvider.COLUMN_MEDIA_ID, CollectionsKt.toLongArray(arrayList3));
                    }
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        ((q8a) it4.next()).a(4, bundle);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.wo5
    public final void c(List<Pair<ContentValues, ContentValues>> list) {
        String str;
        Intrinsics.checkNotNullParameter(list, "contentValuePairList");
        if (!list.isEmpty()) {
            kg8.c("DmpScanLabelProcessor", 3, new c(list));
            HashSet hashSet = new HashSet();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String asString = ((ContentValues) pair.getFirst()).getAsString("_data");
                ContentValues contentValues = (ContentValues) pair.getSecond();
                String str2 = null;
                if (contentValues != null) {
                    str = contentValues.getAsString("_data");
                } else {
                    str = null;
                }
                String asString2 = ((ContentValues) pair.getFirst()).getAsString("scene_id");
                ContentValues contentValues2 = (ContentValues) pair.getSecond();
                if (contentValues2 != null) {
                    str2 = contentValues2.getAsString("scene_id");
                }
                if (str != null && !Intrinsics.areEqual(asString2, str2)) {
                    hashSet.add(asString);
                }
            }
            if (!hashSet.isEmpty()) {
                ArrayList arrayList = this.f11796a;
                if (!arrayList.isEmpty()) {
                    kg8.c("DmpScanLabelProcessor", 3, new DmpTableChangeProcessor$onTableChange$1(hashSet, 4));
                    Bundle bundle = new Bundle();
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(it2.next().toString());
                        }
                        bundle.putStringArray("path", (String[]) arrayList2.toArray(new String[0]));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.class))) {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.Long");
                            arrayList3.add(Long.valueOf(((Long) next).longValue()));
                        }
                        bundle.putLongArray(GalleryOpenProvider.COLUMN_MEDIA_ID, CollectionsKt.toLongArray(arrayList3));
                    }
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        ((q8a) it4.next()).a(4, bundle);
                    }
                }
            }
        }
    }
}
