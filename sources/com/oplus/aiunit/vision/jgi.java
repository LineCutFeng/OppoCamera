package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RealmeNormalDeviceDrawImpl.kt */
@SourceDebugExtension({"SMAP\nRealmeNormalDeviceDrawImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealmeNormalDeviceDrawImpl.kt\ncom/oplus/gallery/framework/abilities/watermark/processor/normal/normaldevice/RealmeNormalDeviceDrawImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,114:1\n1#2:115\n*E\n"})
/* loaded from: classes9.dex */
public final class jgi implements y8a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5891a;
    public final float b;
    public final so1 c;
    public Canvas d;

    public jgi(Context context, float f, so1 so1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(so1, "normalDeviceDrawConfig");
        this.f5891a = context;
        this.b = f;
        this.c = so1;
    }

    @Override // com.oplus.aiunit.vision.y8a
    public final void drawContent(Canvas canvas) {
        boolean z;
        boolean z2;
        boolean z3;
        Canvas canvas2;
        Canvas canvas3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.d = canvas;
        so1 so1 = this.c;
        Intrinsics.checkNotNull(so1, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.watermark.processor.normal.normaldevice.RealmeNormalDeviceDrawConfig");
        igi igi = (igi) so1;
        boolean z4 = true;
        if (igi.B.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            igi = null;
        }
        if (igi != null) {
            TextPaint l = igi.l();
            float dimensionPixelSize = ((float) this.f5891a.getResources().getDimensionPixelSize(R$dimen.graphiceditorability_custom_phone_model_size_offset_realme)) * this.b;
            Canvas canvas4 = this.d;
            if (canvas4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas4 = null;
            }
            canvas4.save();
            Canvas canvas5 = this.d;
            if (canvas5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas5 = null;
            }
            canvas5.drawText(igi.B, igi.n(), igi.o() - dimensionPixelSize, l);
            Canvas canvas6 = this.d;
            if (canvas6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas6 = null;
            }
            canvas6.restore();
        }
        TextPaint textPaint = so1.l;
        String str = so1.j;
        if (str.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            str = null;
        }
        if (str != null) {
            Canvas canvas7 = this.d;
            if (canvas7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas7 = null;
            }
            canvas7.drawText(str, so1.b(), so1.c(), textPaint);
        }
        TextPaint textPaint2 = so1.l;
        String str2 = so1.h;
        if (str2.length() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            str2 = null;
        }
        if (str2 != null) {
            Canvas canvas8 = this.d;
            if (canvas8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas8 = null;
            }
            canvas8.drawText(so1.h, so1.i(), so1.c(), textPaint2);
        }
        String str3 = so1.i;
        if (str3.length() <= 0) {
            z4 = false;
        }
        if (!z4) {
            str3 = null;
        }
        if (str3 != null) {
            Canvas canvas9 = this.d;
            if (canvas9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas9 = null;
            }
            canvas9.drawText(str3, so1.u(), so1.c(), textPaint2);
        }
        if (so1.z >= 2) {
            Canvas canvas10 = this.d;
            if (canvas10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas2 = null;
            } else {
                canvas2 = canvas10;
            }
            float q = so1.q();
            float s = so1.s();
            float s2 = so1.s();
            int i = R$dimen.graphiceditorability_watermark_normal_split_height;
            canvas2.drawLine(q, s, q, so1.f(i) + s2, (Paint) so1.m.getValue());
            if (so1.z == 3) {
                Canvas canvas11 = this.d;
                if (canvas11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("canvas");
                    canvas3 = null;
                } else {
                    canvas3 = canvas11;
                }
                float r = so1.r();
                canvas3.drawLine(r, so1.s(), r, so1.f(i) + so1.s(), (Paint) so1.m.getValue());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.y8a
    public final RectF getDisplayRectF() {
        return this.c.A;
    }
}
