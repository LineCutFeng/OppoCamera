package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PanoramicSegmentationStack.kt */
@SourceDebugExtension({"SMAP\nPanoramicSegmentationStack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PanoramicSegmentationStack.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/cache/PanoramicSegmentationStack\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
/* loaded from: classes10.dex */
public final class rre extends xl7<qre, e27> {
    public static final a e = new a();
    public final String d = "PanoramicSegmentationStack";

    /* compiled from: PanoramicSegmentationStack.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rre(Context context) {
        super(context, String.valueOf(e.hashCode()));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.op
    public final String h() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.op
    public final Object i(Object obj, Object obj2) {
        int i;
        String str;
        qre qre = (qre) obj;
        e27 e27 = (e27) obj2;
        Intrinsics.checkNotNullParameter(e27, "saveEntry");
        if (qre != null) {
            return qre;
        }
        sqj sqj = null;
        if (!e27.j) {
            kg8.e("PanoramicSegmentationStack", "[saveEntry] saveEntry is invalid, so return null", null);
            return null;
        }
        int i2 = e27.c;
        if (i2 <= 0 || (i = e27.d) <= 0 || (str = e27.f3517a) == null) {
            kg8.e("PanoramicSegmentationStack", "[load] can't not load mask, saveEntry:" + e27, null);
            return new qre(null, e27.e, e27.f, e27.g, e27.h, e27.i);
        }
        char c = pv7.f8702a;
        byte[] t = pv7.t(new tt7(str));
        if (t == null) {
            kg8.o("PanoramicSegmentationStack", "[load] can't not load maskArray", null);
            return new qre(null, e27.e, e27.f, e27.g, e27.h, e27.i);
        }
        Bitmap f = w42.f(i2, i, Bitmap.Config.ALPHA_8);
        if (f == null) {
            f = Bitmap.createBitmap(i2, i, Bitmap.Config.ALPHA_8);
            Intrinsics.checkNotNullExpressionValue(f, "createBitmap(...)");
        }
        a42.e(f, t);
        zqj zqj = e27.b;
        if (zqj != null) {
            sqj = new sqj(f, t, zqj);
        }
        return new qre(sqj, e27.e, e27.f, e27.g, e27.h, e27.i);
    }

    @Override // com.oplus.aiunit.vision.op
    public final Object j(Object obj, Object obj2) {
        String str;
        qre qre = (qre) obj;
        e27 e27 = (e27) obj2;
        if (e27 == null || (str = e27.f3517a) == null) {
            str = ((ex7) this.b.getValue()).d();
            pv7.i(str);
            Intrinsics.checkNotNull(str);
        }
        if (qre == null) {
            kg8.e("PanoramicSegmentationStack", "[save] don't save, because inputData is null", null);
            return new e27(str, null, 0, 0, false, false, true, 0, 0, false);
        }
        sqj sqj = qre.f9136a;
        if (sqj == null) {
            return new e27(str, null, 0, 0, qre.b, qre.c, qre.d, qre.e, qre.f, true);
        }
        pv7.a(str, sqj.b);
        zqj zqj = sqj.c;
        Bitmap bitmap = sqj.f10041a;
        return new e27(str, zqj, bitmap.getWidth(), bitmap.getHeight(), qre.b, qre.c, qre.d, qre.e, qre.f, true);
    }
}
