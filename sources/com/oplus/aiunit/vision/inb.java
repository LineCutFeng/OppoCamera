package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.result.ocr.OCRItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LightweightOcrResult.kt */
@SourceDebugExtension({"SMAP\nLightweightOcrResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightweightOcrResult.kt\ncom/oplus/gallery/business_lib/supertext/data/LightweightOcrResult\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,62:1\n11065#2:63\n11400#2,2:64\n11402#2:67\n11065#2:70\n11400#2,3:71\n1#3:66\n37#4,2:68\n37#4,2:74\n*S KotlinDebug\n*F\n+ 1 LightweightOcrResult.kt\ncom/oplus/gallery/business_lib/supertext/data/LightweightOcrResult\n*L\n38#1:63\n38#1:64,2\n38#1:67\n59#1:70\n59#1:71,3\n40#1:68,2\n59#1:74,2\n*E\n"})
/* loaded from: classes8.dex */
public final class inb {
    @SerializedName("items")

    /* renamed from: a  reason: collision with root package name */
    private hnb[] f5561a;
    @SerializedName("is_editable")
    private Boolean b;

    public inb() {
    }

    public final hnb[] a() {
        return this.f5561a;
    }

    public final Boolean b() {
        return this.b;
    }

    public final n90 c() {
        OCRItem oCRItem;
        hnb[] hnbArr = this.f5561a;
        OCRItem[] oCRItemArr = null;
        if (hnbArr != null) {
            ArrayList arrayList = new ArrayList(hnbArr.length);
            for (hnb hnb : hnbArr) {
                if (hnb != null) {
                    oCRItem = hnb.c();
                } else {
                    oCRItem = null;
                }
                arrayList.add(oCRItem);
            }
            oCRItemArr = (OCRItem[]) arrayList.toArray(new OCRItem[0]);
        }
        return new n90(0, oCRItemArr);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public inb(o90 o90) {
        this();
        OCRItem[] oCRItemArr;
        Intrinsics.checkNotNullParameter(o90, "ocrResultWrap");
        if (o90.b()) {
            hnb[] hnbArr = null;
            n90 n90 = o90.b;
            if (!(n90 == null || (oCRItemArr = n90.b) == null)) {
                ArrayList arrayList = new ArrayList(oCRItemArr.length);
                int length = oCRItemArr.length;
                for (int i = 0; i < length; i++) {
                    OCRItem oCRItem = oCRItemArr[i];
                    arrayList.add(oCRItem != null ? new hnb(oCRItem) : null);
                }
                hnbArr = (hnb[]) arrayList.toArray(new hnb[0]);
            }
            this.f5561a = hnbArr;
            this.b = o90.c;
        }
    }
}
