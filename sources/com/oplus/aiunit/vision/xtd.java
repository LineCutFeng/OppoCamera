package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrEmbeddingScanner.kt */
@SourceDebugExtension({"SMAP\nOcrEmbeddingScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrEmbeddingScanner.kt\ncom/oplus/gallery/framework/abilities/scan/ocr/OcrEmbeddingScanner$doScan$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,549:1\n1549#2:550\n1620#2,3:551\n*S KotlinDebug\n*F\n+ 1 OcrEmbeddingScanner.kt\ncom/oplus/gallery/framework/abilities/scan/ocr/OcrEmbeddingScanner$doScan$1\n*L\n339#1:550\n339#1:551,3\n*E\n"})
/* loaded from: classes9.dex */
public final class xtd extends Lambda implements Function0<String> {
    final /* synthetic */ List<jtd> $convertResultList;
    final /* synthetic */ boolean $flushResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xtd(boolean z, List<jtd> list) {
        super(0);
        this.$flushResult = z;
        this.$convertResultList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("doScan, flushResult = ");
        sb.append(this.$flushResult);
        sb.append(", convertResultList = ");
        List<jtd> list = this.$convertResultList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (jtd jtd : list) {
            arrayList.add(Integer.valueOf(jtd.m));
        }
        sb.append(arrayList);
        return sb.toString();
    }
}
