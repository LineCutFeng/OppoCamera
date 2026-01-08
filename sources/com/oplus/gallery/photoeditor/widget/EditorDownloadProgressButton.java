package com.oplus.gallery.photoeditor.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.coui.appcompat.button.COUILoadingButton;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$styleable;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorDownloadProgressButton.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/EditorDownloadProgressButton;", "Lcom/coui/appcompat/button/COUILoadingButton;", "", "value", "b", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getProgress", "()F", "setProgress", "(F)V", "progress", "Lcom/oplus/gallery/photoeditor/widget/DownloadState;", "c", "Lcom/oplus/gallery/photoeditor/widget/DownloadState;", "getState", "()Lcom/oplus/gallery/photoeditor/widget/DownloadState;", "setState", "(Lcom/oplus/gallery/photoeditor/widget/DownloadState;)V", "state", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditorDownloadProgressButton extends COUILoadingButton {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f15153a;
    public float b;
    public DownloadState c;
    public final int d;
    public final int e;
    public final float f;
    public final int g;
    public final int h;
    public final int i;

    /* compiled from: EditorDownloadProgressButton.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15154a;

        static {
            int[] iArr = new int[DownloadState.values().length];
            try {
                iArr[DownloadState.STATE_DOWNLOAD_WAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadState.STATE_DOWNLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DownloadState.STATE_DOWNLOAD_FINISH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15154a = iArr;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditorDownloadProgressButton(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getProgress() {
        return this.b;
    }

    public final DownloadState getState() {
        return this.c;
    }

    @Override // com.coui.appcompat.button.COUILoadingButton, com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
        float bottom = ((float) (getBottom() - getTop())) / 2.0f;
        int save = canvas.save();
        canvas.translate((float) getScrollX(), (float) getScrollY());
        int i = a.f15154a[this.c.ordinal()];
        Paint paint = this.f15153a;
        if (i == 1) {
            paint.setStyle(Paint.Style.FILL);
            paint.setPathEffect(null);
            paint.setColor(this.g);
            canvas.drawRoundRect(rectF, bottom, bottom, paint);
            paint.setStyle(Paint.Style.STROKE);
            float f = (float) this.d;
            paint.setStrokeWidth(f);
            paint.setColor(this.e);
            float f2 = this.f;
            paint.setPathEffect(new DashPathEffect(new float[]{f2, f2}, 0.0f));
            RectF rectF2 = new RectF();
            float f3 = f / 2.0f;
            rectF2.left = rectF.left + f3;
            rectF2.top = rectF.top + f3;
            rectF2.right = rectF.right - f3;
            rectF2.bottom = rectF.bottom - f3;
            canvas.drawRoundRect(rectF2, bottom, bottom, paint);
        } else if (i == 2) {
            paint.setStyle(Paint.Style.FILL);
            paint.setPathEffect(null);
            paint.setColor(this.h);
            float width = ((float) getWidth()) * this.b;
            if (ResourceUtils.e(getContext())) {
                canvas.clipRect(((float) getWidth()) - width, 0.0f, (float) getWidth(), (float) getHeight());
            } else {
                canvas.clipRect(0.0f, 0.0f, width, (float) getHeight());
            }
            canvas.drawRoundRect(rectF, bottom, bottom, paint);
        } else if (i == 3) {
            paint.setStyle(Paint.Style.FILL);
            paint.setPathEffect(null);
            paint.setColor(this.i);
            canvas.drawRoundRect(rectF, bottom, bottom, paint);
        }
        canvas.restoreToCount(save);
        super.onDraw(canvas);
    }

    public final void setProgress(float f) {
        boolean z;
        if (this.b == f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.b = f;
            postInvalidate();
        }
    }

    public final void setState(DownloadState downloadState) {
        Intrinsics.checkNotNullParameter(downloadState, "value");
        if (this.c != downloadState) {
            this.c = downloadState;
            postInvalidate();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditorDownloadProgressButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ EditorDownloadProgressButton(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditorDownloadProgressButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.f15153a = paint;
        this.c = DownloadState.STATE_DOWNLOAD_WAIT;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.EditorDownloadProgressButton);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.EditorDownloadProgressButton_borderStrokeWidth, 0);
        this.d = dimensionPixelSize;
        this.f = ((float) dimensionPixelSize) * 2.0f;
        this.e = obtainStyledAttributes.getColor(R$styleable.EditorDownloadProgressButton_borderStrokeColor, 0);
        this.g = obtainStyledAttributes.getColor(R$styleable.EditorDownloadProgressButton_defaultBackgroundColor, 0);
        this.h = obtainStyledAttributes.getColor(R$styleable.EditorDownloadProgressButton_progressBackgroundColor, 0);
        this.i = obtainStyledAttributes.getColor(R$styleable.EditorDownloadProgressButton_finishBackgroundColor, 0);
        paint.setAntiAlias(true);
        obtainStyledAttributes.recycle();
    }
}
