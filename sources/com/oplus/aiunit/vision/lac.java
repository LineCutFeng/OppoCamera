package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.msi;
import com.oplus.aiunit.vision.tii;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MaskIdGeneratorImpl.kt */
/* loaded from: classes8.dex */
public final class lac implements msi.a {

    /* renamed from: a  reason: collision with root package name */
    public final tii f6681a = tii.b.b();
    public final String[] b = new String[256];
    public final tii[] c = new tii[256];
    public final LinkedHashMap d = new LinkedHashMap();
    public final sqa e = new sqa(1);

    public lac() {
        LinkedList linkedList = tii.d;
    }

    @Override // com.oplus.aiunit.vision.msi.a
    public final int a(String str, tii tii) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(tii, "region");
        LinkedHashMap linkedHashMap = this.d;
        Integer num = (Integer) linkedHashMap.get(str);
        float[] fArr = tii.f8797a;
        tii[] tiiArr = this.c;
        tii tii2 = this.f6681a;
        if (num != null) {
            int intValue = num.intValue();
            tiiArr[intValue] = tii.k();
            tii2.O3(Math.min(tii2.f8797a[0], fArr[0]));
            float[] fArr2 = tii2.f8797a;
            tii2.L4(Math.min(fArr2[1], fArr[1]));
            tii2.V3(Math.max(fArr2[2], fArr[2]));
            tii2.M3(Math.max(fArr2[3], fArr[3]));
            return intValue;
        }
        int andIncrement = (int) this.e.f10039a.getAndIncrement();
        String[] strArr = this.b;
        if (andIncrement < strArr.length) {
            linkedHashMap.put(str, Integer.valueOf(andIncrement));
            strArr[andIncrement] = str;
            tiiArr[andIncrement] = tii.k();
            tii2.O3(Math.min(tii2.f8797a[0], fArr[0]));
            float[] fArr3 = tii2.f8797a;
            tii2.L4(Math.min(fArr3[1], fArr[1]));
            tii2.V3(Math.max(fArr3[2], fArr[2]));
            tii2.M3(Math.max(fArr3[3], fArr[3]));
            return andIncrement;
        }
        throw new IndexOutOfBoundsException(onb.a("mask id exceed bound(", strArr.length, ")"));
    }
}
