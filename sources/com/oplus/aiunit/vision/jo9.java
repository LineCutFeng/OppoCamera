package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import com.oplus.gallery.framework.abilities.graphiceditor.R$drawable;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: HasselDeviceDrawImpl.kt */
@SourceDebugExtension({"SMAP\nHasselDeviceDrawImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HasselDeviceDrawImpl.kt\ncom/oplus/gallery/framework/abilities/watermark/processor/normal/hasseldevice/HasselDeviceDrawImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
/* loaded from: classes9.dex */
public final class jo9 implements y8a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5974a;
    public final float b;
    public final so1 c;
    public final Drawable d;

    public jo9(Context context, float f, so1 so1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(so1, "hasselDeviceDrawConfig");
        this.f5974a = context;
        this.b = f;
        this.c = so1;
        this.d = context.getResources().getDrawable(R$drawable.ic_watermark_hasselblad_normal_logo, null);
    }

    @Override // com.oplus.aiunit.vision.y8a
    public final void drawContent(Canvas canvas) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        String str = null;
        kg8.e("HasselDeviceDrawImpl", "[drawContent]", null);
        so1 so1 = this.c;
        boolean z5 = true;
        if (so1.k().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            TextPaint l = so1.l();
            String k = so1.k();
            if (k.length() > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4) {
                k = null;
            }
            if (k != null) {
                canvas.drawText(StringsKt__StringsJVMKt.replace$default(k, BaseDrawConfig.PREMIUM_EDITION_TEXT, "", false, 4, (Object) null), so1.n(), so1.o(), l);
            }
            Paint paint2 = so1.r;
            if (paint2 != null) {
                paint = paint2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("fistLineSplitPaint");
                paint = null;
            }
            float d = so1.d();
            float e = so1.e();
            canvas.drawLine(d, e, d, (this.f5974a.getResources().getFloat(R$dimen.graphiceditorability_hassel_device_first_line_split_height) * this.b) + e, paint);
            float f = so1.u;
            float f2 = so1.v;
            int g = (int) so1.g();
            int h = (int) so1.h();
            Drawable drawable = this.d;
            if (drawable != null) {
                drawable.setBounds(g, h, (int) (((float) g) + f), (int) (((float) h) + f2));
            }
            if (drawable != null) {
                drawable.draw(canvas);
            }
        }
        TextPaint textPaint = so1.l;
        String str2 = so1.j;
        if (str2.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            str2 = null;
        }
        if (str2 != null) {
            canvas.drawText(str2, so1.b(), so1.c(), textPaint);
        }
        String str3 = so1.h;
        if (str3.length() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            str3 = null;
        }
        if (str3 != null) {
            canvas.drawText(so1.h, so1.i(), so1.c(), textPaint);
        }
        String str4 = so1.i;
        if (str4.length() <= 0) {
            z5 = false;
        }
        if (z5) {
            str = str4;
        }
        if (str != null) {
            canvas.drawText(str, so1.u(), so1.c(), textPaint);
        }
        if (so1.z >= 2) {
            float q = so1.q();
            float s = so1.s();
            float s2 = so1.s();
            int i = R$dimen.graphiceditorability_watermark_normal_split_height;
            canvas.drawLine(q, s, q, so1.f(i) + s2, (Paint) so1.m.getValue());
            if (so1.z == 3) {
                float r = so1.r();
                canvas.drawLine(r, so1.s(), r, so1.f(i) + so1.s(), (Paint) so1.m.getValue());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.y8a
    public final RectF getDisplayRectF() {
        return this.c.A;
    }
}
