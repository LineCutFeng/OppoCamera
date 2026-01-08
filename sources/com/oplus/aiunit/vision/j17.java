package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EliminateMaskFilter.kt */
@SourceDebugExtension({"SMAP\nEliminateMaskFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateMaskFilter.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/EliminateMaskFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,174:1\n1549#2:175\n1620#2,3:176\n1855#2,2:179\n1549#2:181\n1620#2,3:182\n1855#2,2:185\n*S KotlinDebug\n*F\n+ 1 EliminateMaskFilter.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/EliminateMaskFilter\n*L\n72#1:175\n72#1:176,3\n106#1:179,2\n117#1:181\n117#1:182,3\n150#1:185,2\n*E\n"})
/* loaded from: classes10.dex */
public final class j17 {
    public static List a(Bitmap bitmap, sqj sqj) {
        Intrinsics.checkNotNullParameter(sqj, "segmentResult");
        Intrinsics.checkNotNullParameter(bitmap, "mask");
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        Bitmap copy = sqj.f10041a.copy(Bitmap.Config.ARGB_8888, false);
        Intrinsics.checkNotNull(copy);
        int width = copy.getWidth();
        int height = copy.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap f = w42.f(width, height, config);
        if (f == null) {
            f = Bitmap.createBitmap(width, height, config);
            Intrinsics.checkNotNullExpressionValue(f, "createBitmap(...)");
        }
        Canvas canvas = new Canvas(f);
        Paint paint = new Paint();
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(copy, 0.0f, 0.0f, paint);
        Bitmap copy2 = f.copy(Bitmap.Config.ALPHA_8, true);
        w42.g(f);
        Intrinsics.checkNotNullExpressionValue(copy2, "also(...)");
        w42.g(copy);
        long currentTimeMillis2 = System.currentTimeMillis();
        byte[] t = a42.t(copy2);
        zqj zqj = sqj.c;
        boolean isEmpty = zqj.f13104a.isEmpty();
        List<yqj> list = zqj.f13104a;
        if (!isEmpty) {
            List<yqj> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (yqj yqj : list2) {
                arrayList.add(Integer.valueOf(yqj.b));
            }
            i = ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) arrayList)).intValue() + 1;
        }
        int[] d = k17.d(t, i);
        List<yqj> list3 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (yqj yqj2 : list3) {
            int i2 = d[yqj2.b];
            arrayList2.add(new qne(yqj2, i2, ((float) i2) / ((float) yqj2.f12674a)));
        }
        List list4 = CollectionsKt.toList(arrayList2);
        kg8.i("EliminateMaskFilter", new i17(currentTimeMillis2), 2);
        kg8.i("EliminateMaskFilter", new h17(list4, currentTimeMillis), 2);
        return list4;
    }

    public static Bitmap b(byte[] bArr, int i, int i2, List list, boolean z) {
        byte b;
        Intrinsics.checkNotNullParameter(bArr, "maskArray");
        Intrinsics.checkNotNullParameter(list, "selectedLayers");
        if (list.isEmpty()) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        List<Number> list2 = list;
        int intValue = ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) list2)).intValue() + 1;
        byte[] bArr2 = new byte[intValue];
        for (int i3 = 0; i3 < intValue; i3++) {
            bArr2[i3] = 0;
        }
        for (Number number : list2) {
            int intValue2 = number.intValue();
            if (z) {
                b = -1;
            } else {
                b = (byte) intValue2;
            }
            bArr2[intValue2] = b;
        }
        byte[] bArr3 = new byte[bArr.length];
        int length = bArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            byte b2 = bArr[i4];
            if (b2 < intValue) {
                bArr3[i4] = bArr2[b2];
            }
        }
        Bitmap.Config config = Bitmap.Config.ALPHA_8;
        Bitmap f = w42.f(i, i2, config);
        if (f == null) {
            f = Bitmap.createBitmap(i, i2, config);
            Intrinsics.checkNotNullExpressionValue(f, "createBitmap(...)");
        }
        a42.e(f, bArr3);
        StringBuilder sb = new StringBuilder("[filterAlpha8Layer]  cost time:");
        kg8 kg8 = kg8.f6299a;
        wy5.a(currentTimeMillis, sb, "ms", "EliminateMaskFilter", null);
        return f;
    }
}
