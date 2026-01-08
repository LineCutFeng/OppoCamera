package com.oplus.aiunit.ocr.result;

import android.graphics.Point;
import android.graphics.PointF;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OCRCloudItem.kt */
/* loaded from: classes7.dex */
public final class OCRCloudItem {
    private final Integer angle;
    private final int[] background_color;
    private final List<List<Point>> charBBox;
    private final Float confidence;
    private final Integer image_id;
    private final Integer paragraphNo;
    private final List<PointF> paragraph_polygon;
    private final List<PointF> polygon;
    private final List<Point> polygon_curve;
    private final String text;
    private final int[] text_color;
    private final List<CharWord> words;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends android.graphics.PointF> */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: java.util.List<? extends java.util.List<? extends android.graphics.Point>> */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: java.util.List<? extends android.graphics.Point> */
    /* JADX DEBUG: Multi-variable search result rejected for r11v0, resolved type: java.util.List<? extends android.graphics.PointF> */
    /* JADX WARN: Multi-variable type inference failed */
    public OCRCloudItem(List<? extends PointF> list, int[] iArr, int[] iArr2, Integer num, String str, Float f, List<? extends List<? extends Point>> list2, List<? extends Point> list3, List<CharWord> list4, Integer num2, List<? extends PointF> list5, Integer num3) {
        this.polygon = list;
        this.background_color = iArr;
        this.text_color = iArr2;
        this.angle = num;
        this.text = str;
        this.confidence = f;
        this.charBBox = list2;
        this.polygon_curve = list3;
        this.words = list4;
        this.paragraphNo = num2;
        this.paragraph_polygon = list5;
        this.image_id = num3;
    }

    public final List<PointF> component1() {
        return this.polygon;
    }

    public final Integer component10() {
        return this.paragraphNo;
    }

    public final List<PointF> component11() {
        return this.paragraph_polygon;
    }

    public final Integer component12() {
        return this.image_id;
    }

    public final int[] component2() {
        return this.background_color;
    }

    public final int[] component3() {
        return this.text_color;
    }

    public final Integer component4() {
        return this.angle;
    }

    public final String component5() {
        return this.text;
    }

    public final Float component6() {
        return this.confidence;
    }

    public final List<List<Point>> component7() {
        return this.charBBox;
    }

    public final List<Point> component8() {
        return this.polygon_curve;
    }

    public final List<CharWord> component9() {
        return this.words;
    }

    public final OCRCloudItem copy(List<? extends PointF> list, int[] iArr, int[] iArr2, Integer num, String str, Float f, List<? extends List<? extends Point>> list2, List<? extends Point> list3, List<CharWord> list4, Integer num2, List<? extends PointF> list5, Integer num3) {
        return new OCRCloudItem(list, iArr, iArr2, num, str, f, list2, list3, list4, num2, list5, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OCRCloudItem)) {
            return false;
        }
        OCRCloudItem oCRCloudItem = (OCRCloudItem) obj;
        if (Intrinsics.areEqual(this.polygon, oCRCloudItem.polygon) && Intrinsics.areEqual(this.background_color, oCRCloudItem.background_color) && Intrinsics.areEqual(this.text_color, oCRCloudItem.text_color) && Intrinsics.areEqual(this.angle, oCRCloudItem.angle) && Intrinsics.areEqual(this.text, oCRCloudItem.text) && Intrinsics.areEqual((Object) this.confidence, (Object) oCRCloudItem.confidence) && Intrinsics.areEqual(this.charBBox, oCRCloudItem.charBBox) && Intrinsics.areEqual(this.polygon_curve, oCRCloudItem.polygon_curve) && Intrinsics.areEqual(this.words, oCRCloudItem.words) && Intrinsics.areEqual(this.paragraphNo, oCRCloudItem.paragraphNo) && Intrinsics.areEqual(this.paragraph_polygon, oCRCloudItem.paragraph_polygon) && Intrinsics.areEqual(this.image_id, oCRCloudItem.image_id)) {
            return true;
        }
        return false;
    }

    public final Integer getAngle() {
        return this.angle;
    }

    public final int[] getBackground_color() {
        return this.background_color;
    }

    public final List<List<Point>> getCharBBox() {
        return this.charBBox;
    }

    public final Float getConfidence() {
        return this.confidence;
    }

    public final Integer getImage_id() {
        return this.image_id;
    }

    public final Integer getParagraphNo() {
        return this.paragraphNo;
    }

    public final List<PointF> getParagraph_polygon() {
        return this.paragraph_polygon;
    }

    public final List<PointF> getPolygon() {
        return this.polygon;
    }

    public final List<Point> getPolygon_curve() {
        return this.polygon_curve;
    }

    public final String getText() {
        return this.text;
    }

    public final int[] getText_color() {
        return this.text_color;
    }

    public final List<CharWord> getWords() {
        return this.words;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        List<PointF> list = this.polygon;
        int i12 = 0;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i13 = i * 31;
        int[] iArr = this.background_color;
        if (iArr == null) {
            i2 = 0;
        } else {
            i2 = Arrays.hashCode(iArr);
        }
        int i14 = (i13 + i2) * 31;
        int[] iArr2 = this.text_color;
        if (iArr2 == null) {
            i3 = 0;
        } else {
            i3 = Arrays.hashCode(iArr2);
        }
        int i15 = (i14 + i3) * 31;
        Integer num = this.angle;
        if (num == null) {
            i4 = 0;
        } else {
            i4 = num.hashCode();
        }
        int i16 = (i15 + i4) * 31;
        String str = this.text;
        if (str == null) {
            i5 = 0;
        } else {
            i5 = str.hashCode();
        }
        int i17 = (i16 + i5) * 31;
        Float f = this.confidence;
        if (f == null) {
            i6 = 0;
        } else {
            i6 = f.hashCode();
        }
        int i18 = (i17 + i6) * 31;
        List<List<Point>> list2 = this.charBBox;
        if (list2 == null) {
            i7 = 0;
        } else {
            i7 = list2.hashCode();
        }
        int i19 = (i18 + i7) * 31;
        List<Point> list3 = this.polygon_curve;
        if (list3 == null) {
            i8 = 0;
        } else {
            i8 = list3.hashCode();
        }
        int i20 = (i19 + i8) * 31;
        List<CharWord> list4 = this.words;
        if (list4 == null) {
            i9 = 0;
        } else {
            i9 = list4.hashCode();
        }
        int i21 = (i20 + i9) * 31;
        Integer num2 = this.paragraphNo;
        if (num2 == null) {
            i10 = 0;
        } else {
            i10 = num2.hashCode();
        }
        int i22 = (i21 + i10) * 31;
        List<PointF> list5 = this.paragraph_polygon;
        if (list5 == null) {
            i11 = 0;
        } else {
            i11 = list5.hashCode();
        }
        int i23 = (i22 + i11) * 31;
        Integer num3 = this.image_id;
        if (num3 != null) {
            i12 = num3.hashCode();
        }
        return i23 + i12;
    }

    public String toString() {
        List<PointF> list = this.polygon;
        String arrays = Arrays.toString(this.background_color);
        String arrays2 = Arrays.toString(this.text_color);
        Integer num = this.angle;
        String str = this.text;
        Float f = this.confidence;
        List<List<Point>> list2 = this.charBBox;
        List<Point> list3 = this.polygon_curve;
        List<CharWord> list4 = this.words;
        Integer num2 = this.paragraphNo;
        List<PointF> list5 = this.paragraph_polygon;
        Integer num3 = this.image_id;
        return "OCRCloudItem(polygon=" + list + ", background_color=" + arrays + ", text_color=" + arrays2 + ", angle=" + num + ", text=" + str + ", confidence=" + f + ", charBBox=" + list2 + ", polygon_curve=" + list3 + ", words=" + list4 + ", paragraphNo=" + num2 + ", paragraph_polygon=" + list5 + ", image_id=" + num3 + ")";
    }
}
