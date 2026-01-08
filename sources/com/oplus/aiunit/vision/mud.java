package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ld5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrPagesDBHelper.kt */
@SourceDebugExtension({"SMAP\nOcrPagesDBHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrPagesDBHelper.kt\ncom/oplus/gallery/business_lib/supertext/OcrPagesDBHelper$bulkDeleteImageTextInfo$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,403:1\n37#2,2:404\n*S KotlinDebug\n*F\n+ 1 OcrPagesDBHelper.kt\ncom/oplus/gallery/business_lib/supertext/OcrPagesDBHelper$bulkDeleteImageTextInfo$1\n*L\n315#1:404,2\n*E\n"})
/* loaded from: classes8.dex */
public final class mud extends mz1<String> {
    public mud(ArrayList arrayList) {
        super(arrayList, 400);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.String>] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<String> b(List<? extends String> list) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "items");
        try {
            Result.Companion companion = Result.Companion;
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 15;
            aVar.e.put("no-notify", "1");
            aVar.f = m65.G(list.size(), "_data");
            aVar.g = (String[]) list.toArray(new String[0]);
            obj = Result.m99constructorimpl(new ld5(aVar).a());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kk.c("bulkDeleteImageTextInfo, delete fail e: ", r4, "OcrPagesDBHelper", null);
        }
        return CollectionsKt.emptyList();
    }
}
