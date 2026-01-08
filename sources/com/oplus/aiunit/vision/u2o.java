package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.net.Uri;
import com.oplus.aiunit.vision.s2o;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.business_lib.api.IScanDM;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WidgetImageFileLoader.kt */
/* loaded from: classes11.dex */
public final class u2o implements ecb<Uri> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f10628a;
    public final /* synthetic */ s2o.b b;

    public u2o(Context context, s2o.b bVar) {
        this.f10628a = context;
        this.b = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.ecb
    public final Uri e(fcb fcb) {
        Rect rect;
        Bitmap bitmap;
        float f;
        float f2;
        Matrix matrix;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        s2o.f9741a.getClass();
        s2o.b bVar = this.b;
        qlc qlc = bVar.f9742a;
        rxi rxi = new rxi(m6m.b(), 0, 0, null, null, null, 62);
        Context context = this.f10628a;
        Bitmap a2 = new m5m(context, qlc, rxi).e(fcb);
        if (a2 != null) {
            Bitmap C = w52.C(a2, qlc.K(), true);
            kg8.b("WidgetImageFileLoader", 3, "saveImage: rotatedBitmap=" + C.getWidth() + FileHighlighter.PARAMS_DIVIDER + C.getHeight());
            boolean z = bVar.f;
            int i = bVar.b;
            int i2 = bVar.c;
            if (z) {
                IScanDM i3 = e01.i();
                Intrinsics.checkNotNull(C);
                String w = qlc.w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                rect = (Rect) ArraysKt.firstOrNull(i3.x(context, C, w, new float[]{((float) i) / ((float) i2)}));
                kg8.b("WidgetImageFileLoader", 3, "saveImage: cropRect=" + rect);
            } else {
                rect = null;
            }
            if (rect == null || rect.width() <= 0 || rect.height() <= 0) {
                Intrinsics.checkNotNull(C);
                float width = (float) C.getWidth();
                float height = (float) C.getHeight();
                float f3 = (float) i;
                float f4 = (float) i2;
                if (width / height >= f3 / f4) {
                    f = f4 / height;
                } else {
                    f = f3 / width;
                }
                if (f < 1.0f) {
                    bitmap = w52.u(C, null, f, true);
                    Intrinsics.checkNotNull(bitmap);
                } else {
                    bitmap = C;
                }
            } else {
                Intrinsics.checkNotNull(C);
                float width2 = (float) rect.width();
                float height2 = (float) rect.height();
                float f5 = (float) i;
                float f6 = (float) i2;
                if (width2 / height2 >= f5 / f6) {
                    f2 = f6 / height2;
                } else {
                    f2 = f5 / width2;
                }
                if (f2 < 1.0f) {
                    Matrix matrix2 = new Matrix();
                    matrix2.setScale(f2, f2);
                    matrix = matrix2;
                } else {
                    matrix = null;
                }
                bitmap = Bitmap.createBitmap(C, rect.left, rect.top, rect.width(), rect.height(), matrix, false);
                Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
            }
            if (!Intrinsics.areEqual(bitmap, C)) {
                C.recycle();
            }
            r2o r2o = r2o.b;
            r2o.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            String str = bVar.e;
            Intrinsics.checkNotNullParameter(str, "key");
            kg8.e("BaseFileCacheService", "putCache", null);
            r2o.f5983a.put(str, Long.valueOf(System.currentTimeMillis()));
            tt7 b = r2o.b(context);
            if (b.e() && !b.p()) {
                b.d();
            }
            b.x();
            tt7 tt7 = new tt7(b.b, str);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Intrinsics.checkNotNullParameter(bitmap, "data");
            l52.a(bitmap, bitmap.getColorSpace(), tt7, Bitmap.CompressFormat.JPEG, 90);
            Uri c = r2o.c(tt7);
            bitmap.recycle();
            return c;
        }
        kg8.b("WidgetImageFileLoader", 3, "saveImage: failed to load thumb");
        return null;
    }
}
