package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.result.ocr.OCRItem;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import java.util.Arrays;

/* compiled from: AiUnitOCRResult.kt */
/* loaded from: classes8.dex */
public final class n90 {

    /* renamed from: a  reason: collision with root package name */
    public final int f7494a;
    public final OCRItem[] b;

    public n90(int i, OCRItem[] oCRItemArr) {
        this.f7494a = i;
        this.b = oCRItemArr;
    }

    public final OCRResult a() {
        OCRResult oCRResult = new OCRResult();
        oCRResult.angle = this.f7494a;
        oCRResult.items = this.b;
        return oCRResult;
    }

    public final boolean equals(Object obj) {
        n90 n90;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n90) || this.f7494a != (n90 = (n90) obj).f7494a) {
            return false;
        }
        OCRItem[] oCRItemArr = this.b;
        if (oCRItemArr != null) {
            OCRItem[] oCRItemArr2 = n90.b;
            if (oCRItemArr2 == null || !Arrays.equals(oCRItemArr, oCRItemArr2)) {
                return false;
            }
        } else if (n90.b != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2 = this.f7494a * 31;
        OCRItem[] oCRItemArr = this.b;
        if (oCRItemArr != null) {
            i = Arrays.hashCode(oCRItemArr);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public final String toString() {
        return "AiUnitOCRResult(degree=" + this.f7494a + ", items=" + Arrays.toString(this.b) + ')';
    }
}
