package com.oplus.gallery.basebiz.transition.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.kg8;
import com.oplus.animation.OplusAsyncAnimatorUtils;
import com.oplus.gallery.basebiz.transition.TransitionAnimStrategy;
import com.oplus.gallery.foundation.ui.widget.BaseClipBoundTransitionView;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoClipBoundTransitionView.kt */
@Keep
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001;B'\b\u0007\u0012\u0006\u00104\u001a\u000203\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u00107\u001a\u00020\t¢\u0006\u0004\b8\u00109J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0003J0\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0003J(\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0003J\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0006J0\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0014J\u0006\u0010\u001b\u001a\u00020\u0006J\b\u0010\u001c\u001a\u00020\u0006H\u0007J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0014J\b\u0010 \u001a\u00020\u0006H\u0014J\b\u0010!\u001a\u00020\u0006H\u0015J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\tH\u0014J\b\u0010$\u001a\u00020\u0006H\u0014J\b\u0010%\u001a\u00020\u0006H\u0014J\b\u0010&\u001a\u00020\u0006H\u0014R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00101¨\u0006<"}, d2 = {"Lcom/oplus/gallery/basebiz/transition/widget/PhotoClipBoundTransitionView;", "Lcom/oplus/gallery/foundation/ui/widget/BaseClipBoundTransitionView;", "", "contentSourceLeft", "contentSourceTop", "scaleRatio", "", "setViewTranslateAsync", "contentScale", "", "sourceWidth", "sourceHeight", "destWidth", "destHeight", "setViewScaleAsync", "Landroid/graphics/RectF;", "contentSourceRect", "setViewClipAsync", "resetAnimStrategy", "resetOutlineToNone", "", "changed", "left", GalleryOpenProvider.ALBUM_TAG_TOP, "right", GalleryOpenProvider.ALBUM_TAG_BOTTOM, "onLayout", "resetViewAlpha", "backupPivotXY", "Landroid/graphics/Canvas;", "canvas", "onDraw", "onSourceBoundSet", "onDestinationBoundSet", "alpha", "onImageAlphaSet", "onDestCornerRadiusYSet", "onDestCornerRadiusXSet", "onBoundsTypeSet", "Lcom/oplus/gallery/basebiz/transition/TransitionAnimStrategy;", "animStrategy", "Lcom/oplus/gallery/basebiz/transition/TransitionAnimStrategy;", "getAnimStrategy", "()Lcom/oplus/gallery/basebiz/transition/TransitionAnimStrategy;", "setAnimStrategy", "(Lcom/oplus/gallery/basebiz/transition/TransitionAnimStrategy;)V", "currentAlpha", "I", "storedPivotX", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "storedPivotY", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PhotoClipBoundTransitionView extends BaseClipBoundTransitionView {
    private static final int ALPHA_MAX_VALUE = 255;
    public static final a Companion = new a();
    private static final String TAG = "PhotoClipBoundTransitionView";
    private TransitionAnimStrategy animStrategy;
    private int currentAlpha;
    private float storedPivotX;
    private float storedPivotY;

    /* compiled from: PhotoClipBoundTransitionView.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: PhotoClipBoundTransitionView.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13484a;

        static {
            int[] iArr = new int[TransitionAnimStrategy.values().length];
            try {
                iArr[TransitionAnimStrategy.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransitionAnimStrategy.RENDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13484a = iArr;
        }
    }

    /* compiled from: PhotoClipBoundTransitionView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<onDestinationBoundSet> drawable.size is null, return!";
        }
    }

    /* compiled from: PhotoClipBoundTransitionView.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setViewClipAsync] ClipAsync failed coz clipToOutline false. Sth wrong may occur in anim.";
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoClipBoundTransitionView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @SuppressLint({"WrongThread"})
    @WorkerThread
    private final void setViewClipAsync(RectF rectF, float f, int i, int i2) {
        float f2 = (float) i;
        float f3 = (float) i2;
        float min = Math.min(rectF.width() / f2, rectF.height() / f3);
        Rect rect = new Rect();
        float f4 = rectF.left;
        rect.left = (int) f4;
        float f5 = rectF.top;
        rect.top = (int) f5;
        rect.right = (int) ((f2 * min) + f4);
        rect.bottom = (int) ((min * f3) + f5);
        if (!getClipToOutline()) {
            kg8.H(TAG, 3, d.INSTANCE);
        } else {
            OplusAsyncAnimatorUtils.setOutlineRoundRect(this, rect, getDestinationCornerRadiusX() / f, 0.0f);
        }
    }

    @WorkerThread
    private final float setViewScaleAsync(float f, int i, int i2, int i3, int i4) {
        float max = Math.max(((float) i3) / (((float) i) * f), ((float) i4) / (((float) i2) * f));
        OplusAsyncAnimatorUtils.setScaleX(this, max);
        OplusAsyncAnimatorUtils.setScaleY(this, max);
        return max;
    }

    @WorkerThread
    private final void setViewTranslateAsync(float f, float f2, float f3) {
        int i = getDestinationBound().left;
        int i2 = getDestinationBound().top;
        float f4 = ((float) 1) - f3;
        OplusAsyncAnimatorUtils.setTranslationX(this, ((float) i) - ((this.storedPivotX * f4) + (f * f3)));
        OplusAsyncAnimatorUtils.setTranslationY(this, ((float) i2) - ((f4 * this.storedPivotY) + (f2 * f3)));
    }

    @UiThread
    public final void backupPivotXY() {
        this.storedPivotX = getPivotX();
        this.storedPivotY = getPivotY();
    }

    public final TransitionAnimStrategy getAnimStrategy() {
        return this.animStrategy;
    }

    @Override // com.oplus.gallery.foundation.ui.widget.BaseClipBoundTransitionView
    public void onBoundsTypeSet() {
        if (b.f13484a[this.animStrategy.ordinal()] == 1) {
            super.onBoundsTypeSet();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.widget.BaseClipBoundTransitionView
    public void onDestCornerRadiusXSet() {
        if (b.f13484a[this.animStrategy.ordinal()] == 1) {
            super.onDestCornerRadiusXSet();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.widget.BaseClipBoundTransitionView
    public void onDestCornerRadiusYSet() {
        if (b.f13484a[this.animStrategy.ordinal()] == 1) {
            super.onDestCornerRadiusYSet();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.widget.BaseClipBoundTransitionView
    @SuppressLint({"WrongThread"})
    public void onDestinationBoundSet() {
        int i;
        int i2 = b.f13484a[this.animStrategy.ordinal()];
        if (i2 == 1) {
            super.onDestinationBoundSet();
        } else if (i2 == 2) {
            Drawable drawable = getDrawable();
            int i3 = 0;
            if (drawable != null) {
                i = drawable.getIntrinsicWidth();
            } else {
                i = 0;
            }
            Drawable drawable2 = getDrawable();
            if (drawable2 != null) {
                i3 = drawable2.getIntrinsicHeight();
            }
            if (i <= 0 || i3 <= 0) {
                kg8.H(TAG, 3, c.INSTANCE);
                return;
            }
            int width = getDestinationBound().width();
            int height = getDestinationBound().height();
            int width2 = getSourceBound().width();
            int height2 = getSourceBound().height();
            int width3 = getWidth();
            int height3 = getHeight();
            if (width > 0 && height > 0 && width2 > 0 && height2 > 0 && width3 > 0 && height3 > 0) {
                float f = (float) width3;
                float f2 = (float) i;
                float f3 = (float) height3;
                float f4 = (float) i3;
                float min = Math.min(f / f2, f3 / f4);
                RectF rectF = new RectF(getSourceBound());
                Intrinsics.checkNotNullParameter(rectF, "<this>");
                rectF.top *= min;
                rectF.left *= min;
                rectF.right *= min;
                rectF.bottom *= min;
                rectF.offset((f - (f2 * min)) * 0.5f, (f3 - (f4 * min)) * 0.5f);
                float viewScaleAsync = setViewScaleAsync(min, width2, height2, width, height);
                setViewTranslateAsync(rectF.left, rectF.top, viewScaleAsync);
                setViewClipAsync(rectF, viewScaleAsync, width, height);
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = b.f13484a[this.animStrategy.ordinal()];
        if (i == 1) {
            redrawByClip(canvas);
        } else if (i == 2) {
            redrawNotClip(canvas);
        }
    }

    @Override // com.oplus.gallery.foundation.ui.widget.BaseClipBoundTransitionView
    public void onImageAlphaSet(int i) {
        this.currentAlpha = i;
        int i2 = b.f13484a[this.animStrategy.ordinal()];
        if (i2 == 1) {
            super.onImageAlphaSet(i);
        } else if (i2 == 2) {
            OplusAsyncAnimatorUtils.setAlpha(this, ((float) i) / ((float) 255));
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            backupPivotXY();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.widget.BaseClipBoundTransitionView
    public void onSourceBoundSet() {
        if (b.f13484a[this.animStrategy.ordinal()] == 1) {
            super.onSourceBoundSet();
        }
    }

    public final void resetAnimStrategy() {
        this.animStrategy = TransitionAnimStrategy.NORMAL;
    }

    public final void resetOutlineToNone() {
        setOutlineProvider(null);
        setClipToOutline(false);
    }

    public final void resetViewAlpha() {
        setAlpha(((float) this.currentAlpha) / ((float) 255));
    }

    public final void setAnimStrategy(TransitionAnimStrategy transitionAnimStrategy) {
        Intrinsics.checkNotNullParameter(transitionAnimStrategy, "<set-?>");
        this.animStrategy = transitionAnimStrategy;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoClipBoundTransitionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PhotoClipBoundTransitionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoClipBoundTransitionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.animStrategy = TransitionAnimStrategy.NORMAL;
        this.currentAlpha = 255;
    }
}
