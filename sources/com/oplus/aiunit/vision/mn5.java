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

/* compiled from: DmpOcrPagesContentProcessor.kt */
@SourceDebugExtension({"SMAP\nDmpOcrPagesContentProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpOcrPagesContentProcessor.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/processor/DmpOcrPagesContentProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 DmpTableChangeProcessor.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/processor/DmpTableChangeProcessor\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1855#2,2:80\n1549#2:97\n1620#2,3:98\n1549#2:103\n1620#2,3:104\n1855#2,2:107\n1603#2,9:109\n1855#2:118\n1856#2:121\n1612#2:122\n1549#2:138\n1620#2,3:139\n1855#2,2:144\n1855#2,2:146\n1549#2:163\n1620#2,3:164\n1549#2:169\n1620#2,3:170\n1855#2,2:173\n75#3,15:82\n75#3,15:123\n75#3,15:148\n37#4,2:101\n37#4,2:142\n37#4,2:167\n1#5:119\n1#5:120\n*S KotlinDebug\n*F\n+ 1 DmpOcrPagesContentProcessor.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/processor/DmpOcrPagesContentProcessor\n*L\n36#1:80,2\n44#1:97\n44#1:98,3\n44#1:103\n44#1:104,3\n44#1:107,2\n50#1:109,9\n50#1:118\n50#1:121\n50#1:122\n52#1:138\n52#1:139,3\n52#1:144,2\n59#1:146,2\n73#1:163\n73#1:164,3\n73#1:169\n73#1:170,3\n73#1:173,2\n44#1:82,15\n52#1:123,15\n73#1:148,15\n44#1:101,2\n52#1:142,2\n73#1:167,2\n50#1:120\n*E\n"})
/* loaded from: classes9.dex */
public final class mn5 extends wo5 {

    /* compiled from: DmpOcrPagesContentProcessor.kt */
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

    /* compiled from: DmpOcrPagesContentProcessor.kt */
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

    /* compiled from: DmpOcrPagesContentProcessor.kt */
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
            kg8.c("DmpOcrPagesContentProcessor", 3, new a(list));
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                String asString = ((ContentValues) ((Pair) it.next()).getFirst()).getAsString("c0_data");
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
                    kg8.c("DmpOcrPagesContentProcessor", 3, new DmpTableChangeProcessor$onTableChange$1(hashSet, 4));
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
            kg8.c("DmpOcrPagesContentProcessor", 3, new b(list));
            HashSet hashSet = new HashSet();
            Iterator<T> it = list.iterator();
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                Pair pair = (Pair) it.next();
                String asString = ((ContentValues) pair.getFirst()).getAsString("c0_data");
                Integer asInteger = ((ContentValues) pair.getFirst()).getAsInteger("c1invalid");
                String asString2 = ((ContentValues) pair.getFirst()).getAsString("c3content");
                if (asInteger != null && asInteger.intValue() == 0) {
                    if (asString2 == null || asString2.length() == 0) {
                        z = true;
                    }
                    if (!z) {
                        hashSet.add(asString);
                    }
                }
            }
            if (!hashSet.isEmpty()) {
                ArrayList arrayList = this.f11796a;
                if (!arrayList.isEmpty()) {
                    kg8.c("DmpOcrPagesContentProcessor", 3, new DmpTableChangeProcessor$onTableChange$1(hashSet, 4));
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
            kg8.c("DmpOcrPagesContentProcessor", 3, new c(list));
            HashSet hashSet = new HashSet();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String asString = ((ContentValues) pair.getFirst()).getAsString("c0_data");
                ContentValues contentValues = (ContentValues) pair.getSecond();
                String str2 = null;
                if (contentValues != null) {
                    str = contentValues.getAsString("c0_data");
                } else {
                    str = null;
                }
                String asString2 = ((ContentValues) pair.getFirst()).getAsString("c3content");
                ContentValues contentValues2 = (ContentValues) pair.getSecond();
                if (contentValues2 != null) {
                    str2 = contentValues2.getAsString("c3content");
                }
                if (str != null && !Intrinsics.areEqual(asString2, str2)) {
                    hashSet.add(asString);
                }
            }
            if (!hashSet.isEmpty()) {
                ArrayList arrayList = this.f11796a;
                if (!arrayList.isEmpty()) {
                    kg8.c("DmpOcrPagesContentProcessor", 3, new DmpTableChangeProcessor$onTableChange$1(hashSet, 4));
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
