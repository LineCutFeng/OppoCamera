package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import com.oplus.gallery.framework.abilities.graphiceditor.R$drawable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NormalDeviceDrawImpl.kt */
@SourceDebugExtension({"SMAP\nNormalDeviceDrawImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalDeviceDrawImpl.kt\ncom/oplus/gallery/framework/abilities/watermark/processor/normal/normaldevice/NormalDeviceDrawImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
/* loaded from: classes9.dex */
public final class gld implements y8a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4630a;
    public final float b;
    public final so1 c;
    public final w5f d;
    public Canvas e;
    public final Drawable f;

    public gld(Context context, float f, so1 so1, w5f w5f) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(so1, "normalDeviceDrawConfig");
        Intrinsics.checkNotNullParameter(w5f, "phoneInfo");
        this.f4630a = context;
        this.b = f;
        this.c = so1;
        this.d = w5f;
        this.f = context.getResources().getDrawable(R$drawable.ic_watermark_no_hasselblad_logo, null);
    }

    @Override // com.oplus.aiunit.vision.y8a
    public final void drawContent(Canvas canvas) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Canvas canvas2;
        Canvas canvas3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.e = canvas;
        so1 so1 = this.c;
        boolean z5 = true;
        if (so1.k().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.d.a()) {
            int i = R$dimen.graphiceditorability_logo_width;
            Context context = this.f4630a;
            float f = context.getResources().getFloat(i);
            float f2 = this.b;
            float f3 = f * f2;
            float f4 = context.getResources().getFloat(R$dimen.graphiceditorability_logo_height) * f2;
            int g = (int) so1.g();
            int h = (int) so1.h();
            Drawable drawable = this.f;
            if (drawable != null) {
                drawable.setBounds(g, h, (int) (((float) g) + f3), (int) (((float) h) + f4));
            }
            if (drawable != null) {
                Canvas canvas4 = this.e;
                if (canvas4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("canvas");
                    canvas4 = null;
                }
                drawable.draw(canvas4);
            }
        }
        String k = so1.k();
        if (k.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            k = null;
        }
        if (k != null) {
            TextPaint l = so1.l();
            Canvas canvas5 = this.e;
            if (canvas5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas5 = null;
            }
            canvas5.drawText(k, so1.n(), so1.o(), l);
        }
        TextPaint textPaint = so1.l;
        String str = so1.j;
        if (str.length() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            str = null;
        }
        if (str != null) {
            Canvas canvas6 = this.e;
            if (canvas6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas6 = null;
            }
            canvas6.drawText(str, so1.b(), so1.c(), textPaint);
        }
        String str2 = so1.h;
        if (str2.length() > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4) {
            str2 = null;
        }
        if (str2 != null) {
            Canvas canvas7 = this.e;
            if (canvas7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas7 = null;
            }
            canvas7.drawText(so1.h, so1.i(), so1.c(), textPaint);
        }
        String str3 = so1.i;
        if (str3.length() <= 0) {
            z5 = false;
        }
        if (!z5) {
            str3 = null;
        }
        if (str3 != null) {
            Canvas canvas8 = this.e;
            if (canvas8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas8 = null;
            }
            canvas8.drawText(str3, so1.u(), so1.c(), textPaint);
        }
        if (so1.z >= 2) {
            Canvas canvas9 = this.e;
            if (canvas9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("canvas");
                canvas2 = null;
            } else {
                canvas2 = canvas9;
            }
            float q = so1.q();
            float s = so1.s();
            float s2 = so1.s();
            int i2 = R$dimen.graphiceditorability_watermark_normal_split_height;
            canvas2.drawLine(q, s, q, so1.f(i2) + s2, (Paint) so1.m.getValue());
            if (so1.z == 3) {
                Canvas canvas10 = this.e;
                if (canvas10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("canvas");
                    canvas3 = null;
                } else {
                    canvas3 = canvas10;
                }
                float r = so1.r();
                canvas3.drawLine(r, so1.s(), r, so1.f(i2) + so1.s(), (Paint) so1.m.getValue());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.y8a
    public final RectF getDisplayRectF() {
        return this.c.A;
    }
}
