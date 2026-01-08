package com.oplus.aiunit.ocr.result;

import android.graphics.Point;
import android.graphics.PointF;
import com.oplus.aiunit.core.utils.AILog;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OCRCloudResult.kt */
/* loaded from: classes7.dex */
public final class OCRCloudResult {
    public static final Companion Companion = new Companion(null);
    private final Integer code;
    private final OCRCloudData data;
    private final String message;

    /* compiled from: OCRCloudResult.kt */
    @SourceDebugExtension({"SMAP\nOCRCloudResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OCRCloudResult.kt\ncom/oplus/aiunit/ocr/result/OCRCloudResult$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1864#2,2:94\n1864#2,3:96\n1864#2,2:99\n1864#2,3:101\n1866#2:104\n1864#2,3:105\n1864#2,3:108\n1866#2:111\n*S KotlinDebug\n*F\n+ 1 OCRCloudResult.kt\ncom/oplus/aiunit/ocr/result/OCRCloudResult$Companion\n*L\n20#1:94,2\n30#1:96,3\n45#1:99,2\n49#1:101,3\n45#1:104\n65#1:105,3\n73#1:108,3\n20#1:111\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OcrCompatResult toOcrCompatResult(OCRCloudResult oCRCloudResult) {
            boolean z;
            Integer num;
            int i;
            int i2;
            Integer angle;
            List<OCRCloudItem> items;
            int i3;
            int i4;
            boolean z2;
            OCRItem[] oCRItemArr;
            OCRResult oCRResult;
            boolean z3;
            int i5;
            boolean z4;
            boolean z5;
            boolean z6;
            double d;
            List<OCRCloudItem> items2;
            Integer code;
            boolean z7 = true;
            if (oCRCloudResult == null || (code = oCRCloudResult.getCode()) == null || code.intValue() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                OCRResult oCRResult2 = new OCRResult();
                OCRCloudData data = oCRCloudResult.getData();
                if (data == null || (items2 = data.getItems()) == null) {
                    i = 0;
                } else {
                    i = items2.size();
                }
                OCRItem[] oCRItemArr2 = new OCRItem[i];
                OCRCloudData data2 = oCRCloudResult.getData();
                if (!(data2 == null || (items = data2.getItems()) == null)) {
                    int i6 = 0;
                    for (Object obj : items) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        OCRCloudItem oCRCloudItem = (OCRCloudItem) obj;
                        OCRItem oCRItem = new OCRItem();
                        Integer angle2 = oCRCloudItem.getAngle();
                        if (angle2 != null) {
                            i3 = angle2.intValue();
                        } else {
                            i3 = 0;
                        }
                        oCRItem.angle = i3;
                        oCRItem.text = oCRCloudItem.getText();
                        Integer image_id = oCRCloudItem.getImage_id();
                        if (image_id != null) {
                            i4 = image_id.intValue();
                        } else {
                            i4 = 0;
                        }
                        oCRItem.itemId = i4;
                        List<PointF> polygon = oCRCloudItem.getPolygon();
                        if (polygon == null || polygon.size() != 4) {
                            z2 = false;
                        } else {
                            z2 = z7;
                        }
                        if (z2) {
                            double[] dArr = new double[8];
                            double[] dArr2 = new double[8];
                            int i8 = 0;
                            for (Object obj2 : oCRCloudItem.getPolygon()) {
                                int i9 = i8 + 1;
                                if (i8 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                PointF pointF = (PointF) obj2;
                                int i10 = i8 * 2;
                                double d2 = (double) pointF.x;
                                dArr[i10] = d2;
                                int i11 = i10 + 1;
                                double d3 = (double) pointF.y;
                                dArr[i11] = d3;
                                dArr2[i10] = d2;
                                dArr2[i11] = d3;
                                i8 = i9;
                                oCRResult2 = oCRResult2;
                                oCRItemArr2 = oCRItemArr2;
                            }
                            oCRResult = oCRResult2;
                            oCRItemArr = oCRItemArr2;
                            oCRItem.polygon = dArr;
                            oCRItem.rect = dArr2;
                        } else {
                            oCRResult = oCRResult2;
                            oCRItemArr = oCRItemArr2;
                        }
                        List<List<Point>> charBBox = oCRCloudItem.getCharBBox();
                        if (charBBox == null || (charBBox.isEmpty() ^ z7) != z7) {
                            z3 = false;
                        } else {
                            z3 = z7;
                        }
                        if (z3) {
                            int size = oCRCloudItem.getCharBBox().size();
                            double[][] dArr3 = new double[size];
                            for (int i12 = 0; i12 < size; i12++) {
                                dArr3[i12] = new double[8];
                            }
                            int i13 = 8;
                            int size2 = oCRCloudItem.getCharBBox().size();
                            double[][] dArr4 = new double[size2];
                            int i14 = 0;
                            while (i14 < size2) {
                                dArr4[i14] = new double[i13];
                                i14++;
                                i13 = 8;
                            }
                            Iterator it = oCRCloudItem.getCharBBox().iterator();
                            int i15 = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i16 = i15 + 1;
                                if (i15 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                List list = (List) next;
                                if (list.size() == 4) {
                                    double[] dArr5 = dArr3[i15];
                                    double[] dArr6 = dArr4[i15];
                                    int i17 = 0;
                                    for (Iterator it2 = list.iterator(); it2.hasNext(); it2 = it2) {
                                        Object next2 = it2.next();
                                        int i18 = i17 + 1;
                                        if (i17 < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        Point point = (Point) next2;
                                        int i19 = i17 * 2;
                                        double d4 = (double) point.x;
                                        dArr5[i19] = d4;
                                        int i20 = i19 + 1;
                                        double d5 = (double) point.y;
                                        dArr5[i20] = d5;
                                        dArr6[i19] = d4;
                                        dArr6[i20] = d5;
                                        i17 = i18;
                                        it = it;
                                        i16 = i16;
                                    }
                                }
                                it = it;
                                i15 = i16;
                            }
                            oCRItem.charBoxes = dArr3;
                            oCRItem.charBoxesRect = dArr4;
                        }
                        Integer paragraphNo = oCRCloudItem.getParagraphNo();
                        if (paragraphNo != null) {
                            i5 = paragraphNo.intValue();
                        } else {
                            i5 = 0;
                        }
                        oCRItem.paragraphNo = i5;
                        List<PointF> paragraph_polygon = oCRCloudItem.getParagraph_polygon();
                        if (paragraph_polygon == null || paragraph_polygon.size() != 4) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            double[] dArr7 = new double[8];
                            int i21 = 0;
                            for (Object obj3 : oCRCloudItem.getParagraph_polygon()) {
                                int i22 = i21 + 1;
                                if (i21 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                PointF pointF2 = (PointF) obj3;
                                int i23 = i21 * 2;
                                dArr7[i23] = (double) pointF2.x;
                                dArr7[i23 + 1] = (double) pointF2.y;
                                i21 = i22;
                            }
                            z5 = true;
                            oCRItem.paragraphPolygon = dArr7;
                        } else {
                            z5 = true;
                        }
                        List<CharWord> words = oCRCloudItem.getWords();
                        if (words == null || words.isEmpty()) {
                            z6 = z5;
                        } else {
                            z6 = false;
                        }
                        if (!z6) {
                            oCRItem.probabilities = new double[oCRCloudItem.getWords().size()];
                            int i24 = 0;
                            for (Object obj4 : oCRCloudItem.getWords()) {
                                int i25 = i24 + 1;
                                if (i24 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                double[] dArr8 = oCRItem.probabilities;
                                Float confidence = ((CharWord) obj4).getConfidence();
                                if (confidence != null) {
                                    d = (double) confidence.floatValue();
                                } else {
                                    d = 0.0d;
                                }
                                dArr8[i24] = d;
                                i24 = i25;
                            }
                        }
                        oCRItemArr[i6] = oCRItem;
                        i6 = i7;
                        z7 = z5;
                        oCRResult2 = oCRResult;
                        oCRItemArr2 = oCRItemArr;
                    }
                }
                oCRResult2.items = oCRItemArr2;
                OCRCloudData data3 = oCRCloudResult.getData();
                if (data3 == null || (angle = data3.getAngle()) == null) {
                    i2 = 0;
                } else {
                    i2 = angle.intValue();
                }
                oCRResult2.angle = i2;
                return new OcrCompatResult(oCRResult2);
            }
            if (oCRCloudResult != null) {
                num = oCRCloudResult.getCode();
            } else {
                num = null;
            }
            AILog.e("OCRCloudResult", "[toOcrCompatResult] request error, cloudResult.code: " + num);
            return null;
        }

        private Companion() {
        }
    }

    public OCRCloudResult(Integer num, String str, OCRCloudData oCRCloudData) {
        this.code = num;
        this.message = str;
        this.data = oCRCloudData;
    }

    public static /* synthetic */ OCRCloudResult copy$default(OCRCloudResult oCRCloudResult, Integer num, String str, OCRCloudData oCRCloudData, int i, Object obj) {
        if ((i & 1) != 0) {
            num = oCRCloudResult.code;
        }
        if ((i & 2) != 0) {
            str = oCRCloudResult.message;
        }
        if ((i & 4) != 0) {
            oCRCloudData = oCRCloudResult.data;
        }
        return oCRCloudResult.copy(num, str, oCRCloudData);
    }

    public final Integer component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final OCRCloudData component3() {
        return this.data;
    }

    public final OCRCloudResult copy(Integer num, String str, OCRCloudData oCRCloudData) {
        return new OCRCloudResult(num, str, oCRCloudData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OCRCloudResult)) {
            return false;
        }
        OCRCloudResult oCRCloudResult = (OCRCloudResult) obj;
        if (Intrinsics.areEqual(this.code, oCRCloudResult.code) && Intrinsics.areEqual(this.message, oCRCloudResult.message) && Intrinsics.areEqual(this.data, oCRCloudResult.data)) {
            return true;
        }
        return false;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final OCRCloudData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int i;
        int i2;
        Integer num = this.code;
        int i3 = 0;
        if (num == null) {
            i = 0;
        } else {
            i = num.hashCode();
        }
        int i4 = i * 31;
        String str = this.message;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        OCRCloudData oCRCloudData = this.data;
        if (oCRCloudData != null) {
            i3 = oCRCloudData.hashCode();
        }
        return i5 + i3;
    }

    public String toString() {
        Integer num = this.code;
        String str = this.message;
        OCRCloudData oCRCloudData = this.data;
        return "OCRCloudResult(code=" + num + ", message=" + str + ", data=" + oCRCloudData + ")";
    }
}
