package com.oplus.aiunit.ocr.result;

import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.k73;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrCompatResult.kt */
@SourceDebugExtension({"SMAP\nOcrCompatResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrCompatResult.kt\ncom/oplus/aiunit/ocr/result/OcrCompatResult\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,50:1\n13309#2,2:51\n*S KotlinDebug\n*F\n+ 1 OcrCompatResult.kt\ncom/oplus/aiunit/ocr/result/OcrCompatResult\n*L\n40#1:51,2\n*E\n"})
/* loaded from: classes7.dex */
public final class OcrCompatResult {
    private String allText;
    private OCRResult ocrResult;
    private String source = "cloud";
    private String TAG = "OcrCompatResult";

    public OcrCompatResult(OCRResult oCRResult, String str) {
        Intrinsics.checkNotNullParameter(oCRResult, "ocrResult");
        Intrinsics.checkNotNullParameter(str, "text");
        this.allText = "";
        setOcrResult(oCRResult);
        this.allText = str;
    }

    private final String transAllText() {
        OCRItem[] oCRItemArr;
        StringBuilder sb = new StringBuilder();
        OCRResult ocrResult = getOcrResult();
        if (!(ocrResult == null || (oCRItemArr = ocrResult.items) == null)) {
            for (OCRItem oCRItem : oCRItemArr) {
                sb.append(oCRItem.text);
                AILog.d(this.TAG, "SRW " + oCRItem.text);
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final String getAllText() {
        return this.allText;
    }

    public final OCRResult getOcrResult() {
        return this.ocrResult;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void setAllText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.allText = str;
    }

    public final void setOcrResult(OCRResult oCRResult) {
        this.ocrResult = oCRResult;
    }

    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.source = str;
    }

    public final void setTAG(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.TAG = str;
    }

    public String toString() {
        String str;
        OCRResult ocrResult = getOcrResult();
        if (ocrResult != null) {
            str = ocrResult.toJsonString();
        } else {
            str = null;
        }
        return k73.b("OcrCompatResult[", str, ", ", this.allText, "]");
    }

    public OcrCompatResult(OCRResult oCRResult) {
        Intrinsics.checkNotNullParameter(oCRResult, "ocrResult");
        this.allText = "";
        setOcrResult(oCRResult);
        this.allText = transAllText();
    }
}
