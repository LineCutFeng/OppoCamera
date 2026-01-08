package com.oplus.aiunit.vision;

import java.io.FileDescriptor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MetadataGetterFactory.kt */
@SourceDebugExtension({"SMAP\nMetadataGetterFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetadataGetterFactory.kt\ncom/oplus/gallery/business_lib/model/data/metadata/DefaultMetadataGetter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,139:1\n1855#2:140\n1856#2:150\n526#3:141\n511#3,6:142\n215#4,2:148\n*S KotlinDebug\n*F\n+ 1 MetadataGetterFactory.kt\ncom/oplus/gallery/business_lib/model/data/metadata/DefaultMetadataGetter\n*L\n98#1:140\n98#1:150\n109#1:141\n109#1:142,6\n109#1:148,2\n*E\n"})
/* loaded from: classes8.dex */
public final class kb5 {

    /* compiled from: MetadataGetterFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Map<Integer, Object> $map;
        final /* synthetic */ List<Integer> $pendingMetadataKeyList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<Integer, ? extends Object> map, List<Integer> list) {
            super(0);
            this.$map = map;
            this.$pendingMetadataKeyList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, map=" + this.$map + ", tmpMetadataKeyList=" + this.$pendingMetadataKeyList;
        }
    }

    /* compiled from: MetadataGetterFactory.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, failed! e=";
        }
    }

    public final Map<Integer, Object> a(List<Integer> list, FileDescriptor fileDescriptor, Pair<Long, Long> pair) {
        Object obj;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(list, "metadataKeyList");
        if (fileDescriptor == null || list.isEmpty()) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Result.Companion companion = Result.Companion;
            ArrayList<mzc> arrayListOf = CollectionsKt.arrayListOf(new npl(fileDescriptor, pair), new rke(fileDescriptor, pair), new vke(fileDescriptor, pair));
            List mutableList = CollectionsKt.toMutableList((Collection) list);
            for (mzc mzc : arrayListOf) {
                if (!t65.b(mutableList)) {
                    mzc.getClass();
                    Intrinsics.checkNotNullParameter(mutableList, "metadataKeyList");
                    Map<Integer, Object> b2 = mzc.b(CollectionsKt.toList(CollectionsKt.union(mzc.a(), mutableList)));
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<Integer, Object> entry : b2.entrySet()) {
                        if (entry.getValue() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        int intValue = ((Number) entry2.getKey()).intValue();
                        Object value = entry2.getValue();
                        mutableList.remove(Integer.valueOf(intValue));
                        linkedHashMap.put(Integer.valueOf(intValue), value);
                    }
                    if (bi8.f2380a) {
                        z = ((Boolean) ci8.W1.getValue()).booleanValue();
                    } else {
                        z = false;
                    }
                    if (z) {
                        kg8.c("DefaultMetadataGetter", 3, new a(b2, mutableList));
                    }
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            kg8.m("DefaultMetadataGetter", 3, r10, b.INSTANCE);
        }
        return linkedHashMap;
    }
}
