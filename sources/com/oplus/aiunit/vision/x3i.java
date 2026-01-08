package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PrivacyWatermarkDrawImpl.kt */
@SourceDebugExtension({"SMAP\nPrivacyWatermarkDrawImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyWatermarkDrawImpl.kt\ncom/oplus/gallery/framework/abilities/watermark/processor/normal/privacywatermark/PrivacyWatermarkDrawImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
/* loaded from: classes9.dex */
public final class x3i implements y8a {

    /* renamed from: a  reason: collision with root package name */
    public final w3i f11955a;

    public x3i(w3i w3i) {
        Intrinsics.checkNotNullParameter(w3i, "privacyWatermarkDrawConfig");
        this.f11955a = w3i;
    }

    @Override // com.oplus.aiunit.vision.y8a
    public final void drawContent(Canvas canvas) {
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        w3i w3i = this.f11955a;
        String str = w3i.E;
        if (str != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                str = null;
            }
            if (str != null) {
                StringBuilder sb = new StringBuilder("drawPrivacyContent(): max line:");
                Intrinsics.checkNotNullParameter(str, "content");
                Intrinsics.checkNotNullParameter(str, "content");
                TextPaint textPaint = w3i.F;
                float f = w3i.C;
                sb.append((int) ((float) Math.ceil((double) (w3i.A() / (((float) Math.ceil((double) Layout.getDesiredWidth(str, textPaint))) + f)))));
                sb.append("; max row:");
                float f2 = w3i.B;
                float f3 = w3i.D;
                d3c.a(sb, (int) ((float) Math.ceil((double) (w3i.A() / (f2 + f3)))), "PrivacyWatermarkDrawImpl", null);
                float f4 = (float) 2;
                canvas.translate(w3i.A.left - ((w3i.A() - w3i.A.width()) / f4), w3i.A.top - ((w3i.A() - w3i.A.height()) / f4));
                canvas.rotate(315.0f, w3i.A() / f4, w3i.A() / f4);
                Intrinsics.checkNotNullParameter(str, "content");
                Intrinsics.checkNotNullParameter(str, "content");
                int ceil = (int) ((float) Math.ceil((double) (w3i.A() / (((float) Math.ceil((double) Layout.getDesiredWidth(str, textPaint))) + f))));
                for (int i = 0; i < ceil; i++) {
                    int ceil2 = (int) ((float) Math.ceil((double) (w3i.A() / (f2 + f3))));
                    for (int i2 = 0; i2 < ceil2; i2++) {
                        Intrinsics.checkNotNullParameter(str, "content");
                        float f5 = (w3i.f(R$dimen.graphiceditorability_privacy_watermark_text_margin_start) * ((float) (i2 % 2))) + ((((float) Math.ceil((double) Layout.getDesiredWidth(str, textPaint))) + f) * ((float) i));
                        float f6 = (f2 + f3) * ((float) i2);
                        canvas.drawText(str, f5, f6, w3i.G);
                        canvas.drawText(str, f5, f6, textPaint);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.y8a
    public final RectF getDisplayRectF() {
        return this.f11955a.A;
    }
}
