package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.h6n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrPagesDBHelper.kt */
@SourceDebugExtension({"SMAP\nOcrPagesDBHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrPagesDBHelper.kt\ncom/oplus/gallery/business_lib/supertext/OcrPagesDBHelper$updateImageListInvalid$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,403:1\n1477#2:404\n1502#2,3:405\n1505#2,3:415\n1549#2:418\n1620#2,3:419\n1549#2:424\n1620#2,3:425\n372#3,7:408\n37#4,2:422\n37#4,2:428\n*S KotlinDebug\n*F\n+ 1 OcrPagesDBHelper.kt\ncom/oplus/gallery/business_lib/supertext/OcrPagesDBHelper$updateImageListInvalid$1\n*L\n342#1:404\n342#1:405,3\n342#1:415,3\n351#1:418\n351#1:419,3\n368#1:424\n368#1:425,3\n342#1:408,7\n351#1:422,2\n368#1:428,2\n*E\n"})
/* loaded from: classes8.dex */
public final class rud extends mz1<cq1> {
    public rud(List<? extends cq1> list) {
        super(list, 400);
    }

    @Override // com.oplus.aiunit.vision.mz1
    public final List<cq1> b(List<? extends cq1> list) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(list, "items");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj3 : list) {
            Boolean valueOf = Boolean.valueOf(((cq1) obj3).g);
            Object obj4 = linkedHashMap.get(valueOf);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap.put(valueOf, obj4);
            }
            ((List) obj4).add(obj3);
        }
        List list2 = (List) linkedHashMap.get(Boolean.TRUE);
        List list3 = (List) linkedHashMap.get(Boolean.FALSE);
        if (list2 != null) {
            try {
                Result.Companion companion = Result.Companion;
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 15;
                aVar.e.put("no-notify", "1");
                aVar.g = m65.G(list2.size(), "_data");
                List<cq1> list4 = list2;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                for (cq1 cq1 : list4) {
                    arrayList.add(cq1.f);
                }
                aVar.h = (String[]) arrayList.toArray(new String[0]);
                aVar.f = new qud();
                obj = Result.m99constructorimpl(new h6n(aVar).a());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r6 = Result.m102exceptionOrNullimpl(obj);
            if (r6 != null) {
                kk.c("updateImageListInvalid, update ocr_pages table fail! e: ", r6, "OcrPagesDBHelper", null);
            }
            Result.m98boximpl(obj);
        }
        if (list3 != null) {
            try {
                Result.Companion companion3 = Result.Companion;
                h6n.a aVar2 = new h6n.a();
                aVar2.f6623a = 0;
                aVar2.b = 15;
                aVar2.g = m65.G(list3.size(), "_data");
                List<cq1> list5 = list3;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                for (cq1 cq12 : list5) {
                    arrayList2.add(cq12.f);
                }
                aVar2.h = (String[]) arrayList2.toArray(new String[0]);
                aVar2.f = new ym4();
                new h6n(aVar2).a();
                u7n.b(null, 15, 0);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r11 = Result.m102exceptionOrNullimpl(obj2);
            if (r11 != null) {
                kk.c("updateImageListInvalid, update ocr_pages table fail! e: ", r11, "OcrPagesDBHelper", null);
            }
            Result.m98boximpl(obj2);
        }
        return CollectionsKt.emptyList();
    }
}
