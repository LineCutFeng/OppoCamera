package com.oplus.gallery.videoeditorpage.memories.engine.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RoundedCropImageView.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006¨\u0006\u0016"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/memories/engine/ui/RoundedCropImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "", "cropW", "", "setCropWidth", "", "leftTopRadius", "setLeftTopRadius", "rightTopRadius", "setRightTopRadius", "rightBottomRadius", "setRightBottomRadius", "leftBottomRadius", "setLeftBottomRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ViewConstructor"})
/* loaded from: classes11.dex */
public final class RoundedCropImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public final Path f15673a;
    public float b;
    public float c;
    public float d;
    public float e;
    public int f;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedCropImageView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = this.f;
        if (i == 0) {
            i = getWidth();
        }
        canvas.clipRect(0, 0, i, getHeight());
        if (this.b > 0.0f || this.c > 0.0f || this.e > 0.0f || this.d > 0.0f) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) i, (float) getHeight());
            Path path = this.f15673a;
            path.reset();
            float f = this.b;
            float f2 = this.c;
            float f3 = this.d;
            float f4 = this.e;
            path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CW);
            canvas.clipPath(path);
        }
        super.onDraw(canvas);
    }

    public final void setCropWidth(int i) {
        this.f = i;
    }

    public final void setLeftBottomRadius(float f) {
        this.e = f;
    }

    public final void setLeftTopRadius(float f) {
        this.b = f;
    }

    public final void setRightBottomRadius(float f) {
        this.d = f;
    }

    public final void setRightTopRadius(float f) {
        this.c = f;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RoundedCropImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15673a = new Path();
        setLayerType(1, null);
    }
}
