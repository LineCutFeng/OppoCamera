package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import com.oplus.aiunit.vision.nj1;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BackgroundBlurView.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/BackgroundBlurView;", "Landroid/view/View;", "", "saturation", "", "setSaturation", StoryBoardUtils.VALUE_RADIUS, "setBlurRadius", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class BackgroundBlurView extends View {

    /* renamed from: a  reason: collision with root package name */
    public ColorMatrixColorFilter f13506a;
    public RenderEffect b;

    public BackgroundBlurView(Context context) {
        super(context);
        if (nj1.b()) {
            setBlurRadius(30.0f);
            setSaturation(1.0f);
        }
    }

    private final void setSaturation(float f) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(f);
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        this.f13506a = colorMatrixColorFilter;
        a(colorMatrixColorFilter, this.b);
    }

    public final void a(ColorMatrixColorFilter colorMatrixColorFilter, RenderEffect renderEffect) {
        if (nj1.b() && colorMatrixColorFilter != null && renderEffect != null) {
            RenderEffect createColorFilterEffect = RenderEffect.createColorFilterEffect(colorMatrixColorFilter, renderEffect);
            Intrinsics.checkNotNullExpressionValue(createColorFilterEffect, "createColorFilterEffect(...)");
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(createColorFilterEffect, this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawColor(0);
    }

    public final void setBlurRadius(float f) {
        RenderEffect createBlurEffect = RenderEffect.createBlurEffect(f, f, Shader.TileMode.MIRROR);
        this.b = createBlurEffect;
        a(this.f13506a, createBlurEffect);
    }
}
