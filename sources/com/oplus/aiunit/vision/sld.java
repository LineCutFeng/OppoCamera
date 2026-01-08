package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NormalWatermarkEngineImpl.kt */
@SourceDebugExtension({"SMAP\nNormalWatermarkEngineImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalWatermarkEngineImpl.kt\ncom/oplus/gallery/framework/abilities/watermark/processor/normal/NormalWatermarkEngineImpl\n+ 2 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,244:1\n30#2,7:245\n30#2,7:252\n30#2,7:259\n*S KotlinDebug\n*F\n+ 1 NormalWatermarkEngineImpl.kt\ncom/oplus/gallery/framework/abilities/watermark/processor/normal/NormalWatermarkEngineImpl\n*L\n87#1:245,7\n110#1:252,7\n114#1:259,7\n*E\n"})
/* loaded from: classes9.dex */
public final class sld implements dqa {

    /* renamed from: a  reason: collision with root package name */
    public final w5f f9978a;
    public Context b;

    public sld(w5f w5f) {
        Intrinsics.checkNotNullParameter(w5f, "phoneInfo");
        this.f9978a = w5f;
    }

    @Override // com.oplus.aiunit.vision.dqa
    public final pqn a(Context context, Bitmap bitmap, int i, SpringFestivalStyle springFestivalStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.b = context;
        return new pqn(true, WatermarkCode.DRAW_BACKGROUND, null, null, bitmap, null, null, 108);
    }

    public final Context b() {
        Context context = this.b;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    @Override // com.oplus.aiunit.vision.dqa
    public final pqn c(Bitmap bitmap, jsn jsn, boolean z) {
        float f;
        boolean z2;
        so1 so1;
        boolean z3;
        y8a y8a;
        Bitmap bitmap2;
        boolean z4;
        boolean z5;
        so1 so12;
        Object[] objArr;
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        pqn pqn = new pqn(false, WatermarkCode.DRAW_CONTENT, null, null, bitmap, null, null, 108);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f2 = (float) width;
        float f3 = (float) height;
        w5f w5f = this.f9978a;
        if (w5f.b) {
            f = Math.min(f2, f3) / ((float) 984);
        } else {
            f = (Math.min(f2, f3) / 1080.0f) * 1.097561f * 3.0f;
        }
        if (w5f.e) {
            f *= 0.8333333f;
        }
        StringBuilder a2 = bl2.a("width:", width, " height:", height, " scale: ");
        a2.append(f);
        kg8.e("NormalWatermarkEngineImpl", a2.toString(), null);
        nwn nwn = jsn.b;
        if (nwn == null) {
            kg8.K("NormalWatermarkEngineImpl", "[addWatermarkContent] params is null.", null);
            pqn.c = "[addWatermarkContent] params is null.";
            return pqn;
        }
        if (nwn.f7819a == WatermarkPattern.PATTERN_PRIVACY) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z6 = w5f.b;
        if (z2) {
            if (z6) {
                so1 = new kgi(b(), jsn, f, f2, f3);
            } else {
                so1 = new w3i(b(), jsn, f, f2, f3);
            }
            z3 = false;
        } else {
            opn opn = jsn.e;
            if (opn == null || !ssn.e(opn, b())) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z4) {
                rpn rpn = jsn.f6031a;
                if (rpn == null || !rpn.f9571a) {
                    objArr = null;
                } else {
                    objArr = 1;
                }
                if (objArr != null) {
                    so1 = new io9(b(), jsn, f, f2, f3);
                    z3 = false;
                } else {
                    z5 = false;
                    so12 = new fld(b(), jsn, f, f2, f3, this.f9978a);
                }
            } else if (z6) {
                z5 = false;
                so12 = new igi(b(), jsn, f, f2, f3, this.f9978a);
            } else {
                z5 = false;
                so12 = new igi(b(), jsn, f / 3.0f, f2, f3, this.f9978a);
            }
            so1 = so12;
            z3 = z5;
        }
        boolean z7 = so1 instanceof io9;
        float f4 = so1.c;
        if (z7) {
            y8a = new jo9(b(), f4, so1);
        } else if (so1 instanceof igi) {
            y8a = new jgi(b(), f4, so1);
        } else if (so1 instanceof fld) {
            y8a = new gld(b(), f4, so1, w5f);
        } else if (so1 instanceof w3i) {
            y8a = new x3i((w3i) so1);
        } else {
            y8a = new gld(b(), f4, so1, w5f);
        }
        RectF displayRectF = y8a.getDisplayRectF();
        StringBuilder a3 = bl2.a("[addWatermarkContent]: bitmap width: ", width, ", bitmap height: ", height, ", captureRect: ");
        a3.append(displayRectF);
        kg8.e("NormalWatermarkEngineImpl", a3.toString(), null);
        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        if (copy == null || copy.getWidth() <= 0 || copy.getHeight() <= 0) {
            pqn.f8620a = z3;
            pqn.c = "[addWatermarkContent] copy bitmap error";
            kg8.o("NormalWatermarkEngineImpl", "[addWatermarkContent] can't add watermark because copyBmp is null or size less than 0", null);
            return pqn;
        }
        Canvas canvas = new Canvas(copy);
        int save = canvas.save();
        try {
            y8a.drawContent(canvas);
            canvas.restoreToCount(save);
            pqn.f8620a = true;
            pqn.d = displayRectF;
            pqn.e = copy;
            if (z) {
                bitmap2 = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                Canvas canvas2 = new Canvas(bitmap2);
                RectF rectF = new RectF(0.0f, 0.0f, (float) bitmap2.getWidth(), (float) bitmap2.getHeight());
                int save2 = canvas2.save();
                try {
                    canvas2.clipRect(rectF);
                    PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
                    int i = z3 ? 1 : 0;
                    int i2 = z3 ? 1 : 0;
                    int i3 = z3 ? 1 : 0;
                    int i4 = z3 ? 1 : 0;
                    canvas2.drawColor(i, mode);
                    canvas2.restoreToCount(save2);
                    int save3 = canvas2.save();
                    try {
                        y8a.drawContent(canvas2);
                    } finally {
                    }
                } finally {
                }
            } else {
                bitmap2 = null;
            }
            pqn.f = bitmap2;
            return pqn;
        } finally {
        }
    }

    @Override // com.oplus.aiunit.vision.dqa
    public final pqn y(Bitmap bitmap, jsn jsn, Bitmap bitmap2) {
        RectF rectF;
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        pqn pqn = new pqn(false, WatermarkCode.REMOVE_WATERMARK, null, null, null, null, null, 124);
        Bitmap j = w52.j(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null) {
            w52.I(j, colorSpace, "create new bitmap");
        }
        Canvas canvas = new Canvas(j);
        canvas.save();
        RectF rectF2 = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight());
        nwn nwn = jsn.b;
        if (nwn != null) {
            rectF = nwn.g;
        } else {
            rectF = null;
        }
        if (bitmap2 == null || rectF == null) {
            kg8.K("NormalWatermarkEngineImpl", "[removeWatermark] data is null.", null);
            canvas.restore();
            pqn.c = "[removeWatermark] data is null.";
            return pqn;
        }
        canvas.drawBitmap(bitmap, (Rect) null, rectF2, (Paint) null);
        canvas.drawBitmap(bitmap2, (Rect) null, rectF, (Paint) null);
        canvas.restore();
        pqn.f8620a = true;
        pqn.d = rectF;
        pqn.e = j;
        return pqn;
    }
}
