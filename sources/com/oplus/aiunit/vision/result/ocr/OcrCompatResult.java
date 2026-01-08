package com.oplus.aiunit.vision.result.ocr;

import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrCompatResult.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0002R\u001a\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/result/ocr/OcrCompatResult;", "", "ocrResult", "Lcom/oplus/aiunit/vision/result/ocr/OCRResult;", "text", "", "(Lcom/oplus/aiunit/vision/result/ocr/OCRResult;Ljava/lang/String;)V", "(Lcom/oplus/aiunit/vision/result/ocr/OCRResult;)V", "allText", "getAllText", "()Ljava/lang/String;", "setAllText", "(Ljava/lang/String;)V", "getOcrResult", "()Lcom/oplus/aiunit/vision/result/ocr/OCRResult;", "setOcrResult", "toString", "transAllText", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcrCompatResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrCompatResult.kt\ncom/oplus/aiunit/vision/result/ocr/OcrCompatResult\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,41:1\n13309#2,2:42\n*S KotlinDebug\n*F\n+ 1 OcrCompatResult.kt\ncom/oplus/aiunit/vision/result/ocr/OcrCompatResult\n*L\n32#1:42,2\n*E\n"})
/* loaded from: classes7.dex */
public final class OcrCompatResult {

    /* renamed from: a  reason: collision with root package name */
    public OCRResult f9417a;
    public String b;

    public OcrCompatResult(OCRResult oCRResult, String str) {
        Intrinsics.checkNotNullParameter(oCRResult, "ocrResult");
        Intrinsics.checkNotNullParameter(str, "text");
        this.f9417a = oCRResult;
        this.b = str;
    }

    public final String a() {
        OCRItem[] oCRItemArr;
        StringBuilder sb = new StringBuilder();
        OCRResult oCRResult = this.f9417a;
        if (!(oCRResult == null || (oCRItemArr = oCRResult.items) == null)) {
            for (OCRItem oCRItem : oCRItemArr) {
                sb.append(oCRItem.text);
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final String getAllText() {
        return this.b;
    }

    public final OCRResult getOcrResult() {
        return this.f9417a;
    }

    public final void setAllText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void setOcrResult(OCRResult oCRResult) {
        this.f9417a = oCRResult;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("OcrCompatResult[");
        OCRResult oCRResult = this.f9417a;
        if (oCRResult != null) {
            str = oCRResult.toJsonString();
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", ");
        return q15.a(sb, this.b, ']');
    }

    public OcrCompatResult(OCRResult oCRResult) {
        Intrinsics.checkNotNullParameter(oCRResult, "ocrResult");
        this.b = "";
        this.f9417a = oCRResult;
        this.b = a();
    }
}
