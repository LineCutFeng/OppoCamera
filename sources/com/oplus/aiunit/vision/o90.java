package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.result.ocr.OCRItem;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiUnitOcrResultWrap.kt */
@SourceDebugExtension({"SMAP\nAiUnitOcrResultWrap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiUnitOcrResultWrap.kt\ncom/oplus/gallery/business_lib/supertext/data/AiUnitOcrResultWrap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1#2:83\n1855#3,2:84\n*S KotlinDebug\n*F\n+ 1 AiUnitOcrResultWrap.kt\ncom/oplus/gallery/business_lib/supertext/data/AiUnitOcrResultWrap\n*L\n63#1:84,2\n*E\n"})
/* loaded from: classes8.dex */
public final class o90 {

    /* renamed from: a  reason: collision with root package name */
    public final String f7944a;
    public final n90 b;
    public Boolean c;

    public o90(xud xud) {
        n90 n90;
        Intrinsics.checkNotNullParameter(xud, "ocrResultWrap");
        this.f7944a = xud.b;
        OCRResult oCRResult = xud.f12276a;
        if (oCRResult != null) {
            n90 = new n90(oCRResult.angle, oCRResult.items);
        } else {
            n90 = null;
        }
        this.b = n90;
        this.c = Boolean.TRUE;
    }

    public final void a(int i) {
        OCRItem[] oCRItemArr;
        List<OCRItem> filterNotNull;
        double d = ((double) i) * 0.075d;
        n90 n90 = this.b;
        if (!(n90 == null || (oCRItemArr = n90.a().items) == null || (filterNotNull = ArraysKt.filterNotNull(oCRItemArr)) == null)) {
            double d2 = 0.0d;
            for (OCRItem oCRItem : filterNotNull) {
                double[] dArr = oCRItem.rect;
                Intrinsics.checkNotNullExpressionValue(dArr, "rect");
                Intrinsics.checkNotNullParameter(dArr, "rect");
                Pair pair = new Pair(Double.valueOf(dArr[0]), Double.valueOf(dArr[1]));
                Pair pair2 = new Pair(Double.valueOf(dArr[2]), Double.valueOf(dArr[3]));
                Pair pair3 = new Pair(Double.valueOf(dArr[4]), Double.valueOf(dArr[5]));
                d2 += Math.sqrt(Math.pow(((Number) pair3.getSecond()).doubleValue() - ((Number) pair2.getSecond()).doubleValue(), 2.0d) + Math.pow(((Number) pair3.getFirst()).doubleValue() - ((Number) pair2.getFirst()).doubleValue(), 2.0d)) * Math.sqrt(Math.pow(((Number) pair.getSecond()).doubleValue() - ((Number) pair2.getSecond()).doubleValue(), 2.0d) + Math.pow(((Number) pair.getFirst()).doubleValue() - ((Number) pair2.getFirst()).doubleValue(), 2.0d));
                if (Double.compare(d2, d) >= 0) {
                    this.c = Boolean.TRUE;
                    return;
                }
            }
        }
        kg8.e("AiUnitOcrResultWrap", "checkIfEditable, not support edit", null);
        this.c = Boolean.FALSE;
    }

    public final boolean b() {
        if (this.f7944a.length() > 0) {
            return true;
        }
        return false;
    }
}
