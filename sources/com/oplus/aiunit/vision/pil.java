package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuperTextImagePack.kt */
/* loaded from: classes10.dex */
public final class pil extends sua {
    public static final a e = new a();
    public final cjl d;

    /* compiled from: SuperTextImagePack.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pil(cjl cjl) {
        super(cjl.f2823a);
        Intrinsics.checkNotNullParameter(cjl, "mProperties");
        this.d = cjl;
    }

    @JvmStatic
    public static final pil b(String str, Bitmap bitmap, int i, q2g q2g) {
        e.getClass();
        Intrinsics.checkNotNullParameter(str, "filePath");
        cjl cjl = new cjl(0);
        if (bitmap == null) {
            bitmap = w52.C(BitmapFactory.decodeFile(str), i, false);
            Unit unit = Unit.INSTANCE;
        }
        cjl.f2823a = bitmap;
        e65.b(str, 0, 6).d(new zil(cjl));
        Bitmap bitmap2 = cjl.d;
        if (bitmap2 != null) {
            bitmap = w52.C(bitmap2, i, true);
        }
        cjl.d = (Bitmap) q2g.invoke(bitmap);
        float[] fArr = cjl.c;
        Intrinsics.checkNotNullParameter(fArr, "correctVertex");
        Matrix matrix = new Matrix();
        matrix.postRotate((float) i, 0.5f, 0.5f);
        matrix.mapPoints(fArr);
        StringBuilder sb = new StringBuilder("createByPath: isSuperText=");
        sb.append(cjl.b);
        sb.append(", getCorrectVertex=");
        String arrays = Arrays.toString(cjl.c);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        sb.append(", getEffectType=");
        sb.append(cjl.e);
        kg8.e("SuperTextImagePack", sb.toString(), null);
        return new pil(cjl);
    }

    @Override // com.oplus.aiunit.vision.sua
    public final Bitmap a() {
        return this.d.f2823a;
    }

    public final cjl c() {
        return this.d.b();
    }

    public final int[] d() {
        cjl cjl = this.d;
        Bitmap bitmap = cjl.d;
        if (bitmap != null) {
            return dil.b(cjl.c, bitmap.getWidth(), bitmap.getHeight());
        }
        return null;
    }
}
