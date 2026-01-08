package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.result.ocr.OCRItem;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RotateOperation.kt */
/* loaded from: classes8.dex */
public final class c6j extends Lambda implements Function1<o90, Unit> {
    final /* synthetic */ int $degrees;
    final /* synthetic */ Pair<Float, Float> $picCenterPoint;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c6j(int i, Pair<Float, Float> pair) {
        super(1);
        this.$degrees = i;
        this.$picCenterPoint = pair;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(o90 o90) {
        invoke(o90);
        return Unit.INSTANCE;
    }

    public final void invoke(o90 o90) {
        OCRItem[] oCRItemArr;
        Unit unit;
        if (o90 != null) {
            int i = this.$degrees;
            Pair<Float, Float> pair = this.$picCenterPoint;
            Intrinsics.checkNotNullParameter(o90, "<this>");
            Intrinsics.checkNotNullParameter(pair, "basicPoint");
            int floorMod = Math.floorMod(i, 360);
            Pair pair2 = new Pair(Float.valueOf(0.0f), Float.valueOf(0.0f));
            if (floorMod != 180) {
                pair2 = new Pair(Float.valueOf(pair.getSecond().floatValue() - pair.getFirst().floatValue()), Float.valueOf(pair.getFirst().floatValue() - pair.getSecond().floatValue()));
            }
            n90 n90 = o90.b;
            if (!(n90 == null || (oCRItemArr = n90.b) == null)) {
                for (OCRItem oCRItem : oCRItemArr) {
                    if (oCRItem != null) {
                        float f = (float) floorMod;
                        oCRItem.rect = eil.a(oCRItem.rect, pair, f, pair2);
                        double[][] dArr = oCRItem.charBoxesRect;
                        Intrinsics.checkNotNullExpressionValue(dArr, "charBoxesRect");
                        double[][] dArr2 = new double[dArr.length];
                        int length = dArr.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            dArr2[i2] = eil.a(dArr[i2], pair, f, pair2);
                        }
                        oCRItem.charBoxesRect = dArr2;
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.o("SuperTextExt", "ocrItem is null", null);
                    }
                }
            }
        }
    }
}
