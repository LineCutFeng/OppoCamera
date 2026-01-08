package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ebi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SafeBoxDataHelper.kt */
/* loaded from: classes8.dex */
public final class n9j extends Lambda implements Function1<List<? extends Integer>, List<? extends Integer>> {
    final /* synthetic */ ArrayList<String> $list;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n9j(ArrayList<String> arrayList) {
        super(1);
        this.$list = arrayList;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends Integer> invoke(List<? extends Integer> list) {
        return invoke((List<Integer>) list);
    }

    public final List<Integer> invoke(List<Integer> list) {
        Collection<? extends String> collection;
        Intrinsics.checkNotNullParameter(list, "batchIds");
        ArrayList<String> arrayList = this.$list;
        l9j.f6673a.getClass();
        if (list.isEmpty()) {
            collection = CollectionsKt.emptyList();
        } else {
            String[] strArr = {"_data"};
            try {
                Result.Companion companion = Result.Companion;
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = strArr;
                aVar.g = m65.G(list.size(), "_id");
                aVar.h = m65.C(list);
                aVar.m = new vv7();
                collection = (ArrayList) new ebi(aVar).a();
                if (collection == null) {
                    collection = CollectionsKt.emptyList();
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                if (c != null) {
                    v83.f("getBatchFilePathsWithGalleryIds, thr = ", c, "SafeBoxDataHelper", 3, null);
                }
                collection = CollectionsKt.emptyList();
            }
        }
        arrayList.addAll(collection);
        return CollectionsKt.emptyList();
    }
}
