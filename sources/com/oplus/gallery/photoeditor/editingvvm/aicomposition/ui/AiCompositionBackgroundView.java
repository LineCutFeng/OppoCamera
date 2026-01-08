package com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.aiunit.vision.j6j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiCompositionBackgroundView.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/ui/AiCompositionBackgroundView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AiCompositionBackgroundView extends View {
    public float b;
    public int c;

    /* renamed from: a  reason: collision with root package name */
    public final Paint f14728a = new Paint(5);
    public final RectF d = new RectF();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiCompositionBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float measuredWidth = (float) getMeasuredWidth();
        float measuredHeight = (float) getMeasuredHeight();
        if (measuredWidth > 0.0f && measuredHeight > 0.0f) {
            Paint paint = this.f14728a;
            paint.setColor(this.c);
            RectF rectF = this.d;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            if (this.b > 0.0f) {
                paint.setShader(null);
                canvas.drawPath(j6j.a(rectF, this.b, true, true, true, true), paint);
                return;
            }
            canvas.drawRect(rectF, paint);
        }
    }
}
