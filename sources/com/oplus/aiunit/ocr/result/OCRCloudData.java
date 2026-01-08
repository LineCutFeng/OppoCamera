package com.oplus.aiunit.ocr.result;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OCRCloudData.kt */
/* loaded from: classes7.dex */
public final class OCRCloudData {
    private final Integer angle;
    private final Integer height;
    private final List<OCRCloudItem> items;
    private final Integer width;

    public OCRCloudData(Integer num, Integer num2, Integer num3, List<OCRCloudItem> list) {
        this.angle = num;
        this.width = num2;
        this.height = num3;
        this.items = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.ocr.result.OCRCloudData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OCRCloudData copy$default(OCRCloudData oCRCloudData, Integer num, Integer num2, Integer num3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = oCRCloudData.angle;
        }
        if ((i & 2) != 0) {
            num2 = oCRCloudData.width;
        }
        if ((i & 4) != 0) {
            num3 = oCRCloudData.height;
        }
        if ((i & 8) != 0) {
            list = oCRCloudData.items;
        }
        return oCRCloudData.copy(num, num2, num3, list);
    }

    public final Integer component1() {
        return this.angle;
    }

    public final Integer component2() {
        return this.width;
    }

    public final Integer component3() {
        return this.height;
    }

    public final List<OCRCloudItem> component4() {
        return this.items;
    }

    public final OCRCloudData copy(Integer num, Integer num2, Integer num3, List<OCRCloudItem> list) {
        return new OCRCloudData(num, num2, num3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OCRCloudData)) {
            return false;
        }
        OCRCloudData oCRCloudData = (OCRCloudData) obj;
        if (Intrinsics.areEqual(this.angle, oCRCloudData.angle) && Intrinsics.areEqual(this.width, oCRCloudData.width) && Intrinsics.areEqual(this.height, oCRCloudData.height) && Intrinsics.areEqual(this.items, oCRCloudData.items)) {
            return true;
        }
        return false;
    }

    public final Integer getAngle() {
        return this.angle;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final List<OCRCloudItem> getItems() {
        return this.items;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        Integer num = this.angle;
        int i4 = 0;
        if (num == null) {
            i = 0;
        } else {
            i = num.hashCode();
        }
        int i5 = i * 31;
        Integer num2 = this.width;
        if (num2 == null) {
            i2 = 0;
        } else {
            i2 = num2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        Integer num3 = this.height;
        if (num3 == null) {
            i3 = 0;
        } else {
            i3 = num3.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        List<OCRCloudItem> list = this.items;
        if (list != null) {
            i4 = list.hashCode();
        }
        return i7 + i4;
    }

    public String toString() {
        Integer num = this.angle;
        Integer num2 = this.width;
        Integer num3 = this.height;
        List<OCRCloudItem> list = this.items;
        return "OCRCloudData(angle=" + num + ", width=" + num2 + ", height=" + num3 + ", items=" + list + ")";
    }
}
