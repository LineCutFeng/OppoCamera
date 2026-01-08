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

/* compiled from: DmpLocalMediaProcessor.kt */
@SourceDebugExtension({"SMAP\nDmpLocalMediaProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpLocalMediaProcessor.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/processor/DmpLocalMediaProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 DmpTableChangeProcessor.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/processor/DmpTableChangeProcessor\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1855#2,2:99\n1549#2:116\n1620#2,3:117\n1549#2:122\n1620#2,3:123\n1855#2,2:126\n1603#2,9:128\n1855#2:137\n1856#2:140\n1612#2:141\n1549#2:157\n1620#2,3:158\n1855#2,2:163\n1855#2,2:165\n1549#2:182\n1620#2,3:183\n1549#2:188\n1620#2,3:189\n1855#2,2:192\n1549#2:209\n1620#2,3:210\n1549#2:215\n1620#2,3:216\n1855#2,2:219\n1549#2:236\n1620#2,3:237\n1549#2:242\n1620#2,3:243\n1855#2,2:246\n75#3,15:101\n75#3,15:142\n75#3,15:167\n75#3,15:194\n75#3,15:221\n37#4,2:120\n37#4,2:161\n37#4,2:186\n37#4,2:213\n37#4,2:240\n1#5:138\n1#5:139\n*S KotlinDebug\n*F\n+ 1 DmpLocalMediaProcessor.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/processor/DmpLocalMediaProcessor\n*L\n39#1:99,2\n45#1:116\n45#1:117,3\n45#1:122\n45#1:123,3\n45#1:126,2\n51#1:128,9\n51#1:137\n51#1:140\n51#1:141\n53#1:157\n53#1:158,3\n53#1:163,2\n62#1:165,2\n89#1:182\n89#1:183,3\n89#1:188\n89#1:189,3\n89#1:192,2\n90#1:209\n90#1:210,3\n90#1:215\n90#1:216,3\n90#1:219,2\n91#1:236\n91#1:237,3\n91#1:242\n91#1:243,3\n91#1:246,2\n45#1:101,15\n53#1:142,15\n89#1:167,15\n90#1:194,15\n91#1:221,15\n45#1:120,2\n53#1:161,2\n89#1:186,2\n90#1:213,2\n91#1:240,2\n51#1:139\n*E\n"})
/* loaded from: classes9.dex */
public final class kn5 extends wo5 {
    public static final List<Integer> b = CollectionsKt.listOf((Object[]) new Integer[]{0, 4});

    /* compiled from: DmpLocalMediaProcessor.kt */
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

    /* compiled from: DmpLocalMediaProcessor.kt */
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

    /* compiled from: DmpLocalMediaProcessor.kt */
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
            kg8.c("DmpLocalMediaProcessor", 3, new a(list));
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                Long asLong = ((ContentValues) ((Pair) it.next()).getFirst()).getAsLong(GalleryOpenProvider.COLUMN_MEDIA_ID);
                if (asLong == null || asLong.longValue() != 0) {
                    z = true;
                }
                if (!z) {
                    asLong = null;
                }
                if (asLong != null) {
                    arrayList.add(asLong);
                }
            }
            HashSet<Object> hashSet = CollectionsKt___CollectionsKt.toHashSet(arrayList);
            if (!hashSet.isEmpty()) {
                ArrayList arrayList2 = this.f11796a;
                if (!arrayList2.isEmpty()) {
                    kg8.c("DmpLocalMediaProcessor", 3, new DmpTableChangeProcessor$onTableChange$1(hashSet, 3));
                    Bundle bundle = new Bundle();
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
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
                        ((q8a) it2.next()).a(3, bundle);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.wo5
    public final void b(List<Pair<ContentValues, ContentValues>> list) {
        Intrinsics.checkNotNullParameter(list, "contentValuePairList");
        if (!list.isEmpty()) {
            kg8.c("DmpLocalMediaProcessor", 3, new b(list));
            HashSet hashSet = new HashSet();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Long asLong = ((ContentValues) ((Pair) it.next()).getFirst()).getAsLong(GalleryOpenProvider.COLUMN_MEDIA_ID);
                if (asLong == null || asLong.longValue() != 0) {
                    hashSet.add(asLong);
                }
            }
            if (!hashSet.isEmpty()) {
                ArrayList arrayList = this.f11796a;
                if (!arrayList.isEmpty()) {
                    kg8.c("DmpLocalMediaProcessor", 3, new DmpTableChangeProcessor$onTableChange$1(hashSet, 4));
                    Bundle bundle = new Bundle();
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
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
        Long l;
        Intrinsics.checkNotNullParameter(list, "contentValuePairList");
        if (!list.isEmpty()) {
            kg8.c("DmpLocalMediaProcessor", 3, new c(list));
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Long asLong = ((ContentValues) pair.getFirst()).getAsLong(GalleryOpenProvider.COLUMN_MEDIA_ID);
                ContentValues contentValues = (ContentValues) pair.getSecond();
                String str = null;
                if (contentValues != null) {
                    l = contentValues.getAsLong(GalleryOpenProvider.COLUMN_MEDIA_ID);
                } else {
                    l = null;
                }
                Integer asInteger = ((ContentValues) pair.getFirst()).getAsInteger("invalid");
                Integer asInteger2 = ((ContentValues) pair.getFirst()).getAsInteger("is_trashed");
                String asString = ((ContentValues) pair.getFirst()).getAsString("_data");
                ContentValues contentValues2 = (ContentValues) pair.getSecond();
                if (contentValues2 != null) {
                    str = contentValues2.getAsString("_data");
                }
                if (asLong == null || asLong.longValue() != 0) {
                    if (!(l == null || str == null)) {
                        if (!Intrinsics.areEqual(asLong, l)) {
                            hashSet.add(asLong);
                            hashSet2.add(l);
                        } else if (!b.contains(asInteger) || (asInteger2 != null && asInteger2.intValue() == 1)) {
                            hashSet2.add(asLong);
                        } else if (!Intrinsics.areEqual(asString, str)) {
                            hashSet3.add(asLong);
                        }
                    }
                }
            }
            boolean isEmpty = hashSet.isEmpty();
            ArrayList arrayList = this.f11796a;
            if (!isEmpty && !arrayList.isEmpty()) {
                kg8.c("DmpLocalMediaProcessor", 3, new DmpTableChangeProcessor$onTableChange$1(hashSet, 4));
                Bundle bundle = new Bundle();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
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
            if (!hashSet2.isEmpty() && !arrayList.isEmpty()) {
                kg8.c("DmpLocalMediaProcessor", 3, new DmpTableChangeProcessor$onTableChange$1(hashSet2, 3));
                Bundle bundle2 = new Bundle();
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Long.class);
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet2, 10));
                    Iterator it5 = hashSet2.iterator();
                    while (it5.hasNext()) {
                        arrayList4.add(it5.next().toString());
                    }
                    bundle2.putStringArray("path", (String[]) arrayList4.toArray(new String[0]));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.class))) {
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet2, 10));
                    Iterator it6 = hashSet2.iterator();
                    while (it6.hasNext()) {
                        Object next2 = it6.next();
                        Intrinsics.checkNotNull(next2, "null cannot be cast to non-null type kotlin.Long");
                        arrayList5.add(Long.valueOf(((Long) next2).longValue()));
                    }
                    bundle2.putLongArray(GalleryOpenProvider.COLUMN_MEDIA_ID, CollectionsKt.toLongArray(arrayList5));
                }
                Iterator it7 = arrayList.iterator();
                while (it7.hasNext()) {
                    ((q8a) it7.next()).a(3, bundle2);
                }
            }
            if (!hashSet3.isEmpty() && !arrayList.isEmpty()) {
                kg8.c("DmpLocalMediaProcessor", 3, new DmpTableChangeProcessor$onTableChange$1(hashSet3, 4));
                Bundle bundle3 = new Bundle();
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Long.class);
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet3, 10));
                    Iterator it8 = hashSet3.iterator();
                    while (it8.hasNext()) {
                        arrayList6.add(it8.next().toString());
                    }
                    bundle3.putStringArray("path", (String[]) arrayList6.toArray(new String[0]));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.class))) {
                    ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet3, 10));
                    Iterator it9 = hashSet3.iterator();
                    while (it9.hasNext()) {
                        Object next3 = it9.next();
                        Intrinsics.checkNotNull(next3, "null cannot be cast to non-null type kotlin.Long");
                        arrayList7.add(Long.valueOf(((Long) next3).longValue()));
                    }
                    bundle3.putLongArray(GalleryOpenProvider.COLUMN_MEDIA_ID, CollectionsKt.toLongArray(arrayList7));
                }
                Iterator it10 = arrayList.iterator();
                while (it10.hasNext()) {
                    ((q8a) it10.next()).a(4, bundle3);
                }
            }
        }
    }
}
