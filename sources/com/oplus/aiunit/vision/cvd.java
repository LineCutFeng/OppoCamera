package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yjj;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrSemanticRequestBuilder.kt */
/* loaded from: classes7.dex */
public final class cvd implements zja<bbi, bvd> {
    public final List<bvd> a(bbi bbi) {
        Intrinsics.checkNotNullParameter(bbi, "queryData");
        String str = bbi.f2293a;
        Intrinsics.checkNotNullExpressionValue(str, "mRawQuery");
        bvd bvd = new bvd();
        bvd.f3427a = str;
        bvd.c = str;
        bvd.d = str;
        bvd.b = 983040;
        List<bvd> listOf = CollectionsKt.listOf(bvd);
        yzb.a("OcrSemanticRequestBuilder", "[buildRequest] ocrSemanticRequests: " + listOf);
        Lazy<yjj> lazy = yjj.b;
        yjj a2 = yjj.b.a();
        kvi kvi = kvi.c;
        d9l d9l = d9l.c;
        q8l q8l = q8l.c;
        a2.b(kvi, d9l, q8l, -1, "[buildRequest] ocrSemanticRequests: " + listOf);
        return listOf;
    }
}
