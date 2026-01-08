package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.result.ocr.OCRItem;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrResultWrap.kt */
@SourceDebugExtension({"SMAP\nOcrResultWrap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrResultWrap.kt\ncom/oplus/supertext/core/data/OcrResultWrap\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,54:1\n13309#2,2:55\n*S KotlinDebug\n*F\n+ 1 OcrResultWrap.kt\ncom/oplus/supertext/core/data/OcrResultWrap\n*L\n45#1:55,2\n*E\n"})
/* loaded from: classes5.dex */
public final class xud {

    /* renamed from: a  reason: collision with root package name */
    public final OCRResult f12276a;
    public final String b;

    public xud(OCRResult oCRResult, String str) {
        Intrinsics.checkNotNullParameter(oCRResult, "ocrResult");
        Intrinsics.checkNotNullParameter(str, "text");
        this.b = "";
        this.f12276a = oCRResult;
        this.b = str;
    }

    public xud(OCRResult oCRResult, int i) {
        OCRItem[] oCRItemArr;
        Intrinsics.checkNotNullParameter(oCRResult, "ocrResult");
        String str = "";
        this.b = str;
        this.f12276a = oCRResult;
        StringBuilder sb = new StringBuilder();
        if (!(oCRResult == null || (oCRItemArr = oCRResult.items) == null)) {
            for (OCRItem oCRItem : oCRItemArr) {
                if (Intrinsics.areEqual(oCRItemArr[ArraysKt.getLastIndex(oCRItemArr)], oCRItem)) {
                    sb.append(oCRItem.text);
                } else {
                    sb.append(oCRItem.text + ' ');
                }
            }
            str = sb.toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this.b = str;
    }
}
