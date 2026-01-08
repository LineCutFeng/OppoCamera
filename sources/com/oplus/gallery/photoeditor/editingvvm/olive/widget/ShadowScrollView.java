package com.oplus.gallery.photoeditor.editingvvm.olive.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.ScrollView;
import com.oplus.aiunit.vision.lzj;
import com.oplus.gallery.photoeditor.R$dimen;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShadowScrollView.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/ShadowScrollView;", "Landroid/widget/ScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ShadowScrollView extends ScrollView {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f14918a = getResources().getDimensionPixelSize(R$dimen.base_editor_fading_edge_width);
    public boolean b;
    public boolean c;
    public final Paint d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ShadowScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.d = paint;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.b || this.c) {
            canvas.save();
            super.dispatchDraw(canvas);
            boolean z = this.b;
            Paint paint = this.d;
            int i = this.f14918a;
            if (z) {
                float scrollY = (float) getScrollY();
                float width = (float) getWidth();
                float scrollY2 = (float) (getScrollY() + i);
                paint.setShader(new LinearGradient(0.0f, (float) getScrollY(), 0.0f, (float) (getScrollY() + i), 0, -1, Shader.TileMode.CLAMP));
                Unit unit = Unit.INSTANCE;
                canvas.drawRect(0.0f, scrollY, width, scrollY2, paint);
            }
            if (this.c) {
                float height = (float) ((getHeight() + getScrollY()) - i);
                float width2 = (float) getWidth();
                float height2 = (float) (getHeight() + getScrollY());
                paint.setShader(new LinearGradient(0.0f, (float) ((getHeight() + getScrollY()) - i), 0.0f, (float) (getHeight() + getScrollY()), -1, 0, Shader.TileMode.CLAMP));
                Unit unit2 = Unit.INSTANCE;
                canvas.drawRect(0.0f, height, width2, height2, paint);
            }
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new lzj(this, 10));
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.b = canScrollVertically(-1);
        this.c = canScrollVertically(1);
        postInvalidate();
    }
}
