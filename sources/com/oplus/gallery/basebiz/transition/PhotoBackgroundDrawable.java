package com.oplus.gallery.basebiz.transition;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.Keep;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.c21;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.s6o;
import com.oplus.animation.OplusAsyncAnimatorUtils;
import com.oplus.gallery.basebiz.R$styleable;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: PhotoBackgroundDrawable.kt */
@Keep
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0002<=B\t\b\u0016¢\u0006\u0004\b8\u00109B\u001d\b\u0016\u0012\b\b\u0001\u0010(\u001a\u00020\u0011\u0012\b\b\u0003\u0010*\u001a\u00020\u000e¢\u0006\u0004\b8\u0010:J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J.\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0018\u00010\u000bR\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0013\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\u0011J(\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\n\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006>"}, d2 = {"Lcom/oplus/gallery/basebiz/transition/PhotoBackgroundDrawable;", "Landroid/graphics/drawable/ColorDrawable;", "", "drawBackgroundColorIntoRenderNode", "setForegroundColorToDrawable", "Landroid/content/res/Resources;", "res", "Lorg/xmlpull/v1/XmlPullParser;", "parser", "Landroid/util/AttributeSet;", "attrs", "Landroid/content/res/Resources$Theme;", "theme", "inflate", "", "alpha", "setForegroundAlpha", "", "color", "setForegroundColor", "getForegroundColor", "left", GalleryOpenProvider.ALBUM_TAG_TOP, "right", GalleryOpenProvider.ALBUM_TAG_BOTTOM, "setBounds", "Landroid/graphics/Rect;", "bounds", "Landroid/graphics/Canvas;", "canvas", "draw", "Landroid/graphics/drawable/Drawable$ConstantState;", "getConstantState", "Lcom/oplus/gallery/basebiz/transition/TransitionAnimStrategy;", "animStrategy", "Lcom/oplus/gallery/basebiz/transition/TransitionAnimStrategy;", "getAnimStrategy", "()Lcom/oplus/gallery/basebiz/transition/TransitionAnimStrategy;", "setAnimStrategy", "(Lcom/oplus/gallery/basebiz/transition/TransitionAnimStrategy;)V", "foregroundColor", "I", "foregroundInitAlpha", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "Landroid/graphics/RenderNode;", "foregroundRenderNode", "Landroid/graphics/RenderNode;", "", "isHardwareAccelerateEnabled", "Z", "", "mutex", "Ljava/lang/Object;", "Lcom/oplus/gallery/basebiz/transition/PhotoBackgroundDrawable$b;", "constState", "Lcom/oplus/gallery/basebiz/transition/PhotoBackgroundDrawable$b;", "<init>", "()V", "(IF)V", "Companion", com.baidu.mapauto.auth.net.a.b, "b", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PhotoBackgroundDrawable extends ColorDrawable {
    public static final a Companion = new a();
    private static final String RENDER_NODE_NAME = "PHOTO_PAGE_BH_RENDER_NODE";
    private static final String TAG = "PhotoBackgroundDrawable";
    private TransitionAnimStrategy animStrategy;
    private b constState;
    @ColorInt
    private int foregroundColor;
    @FloatRange(from = 0.0d, to = 1.0d)
    private float foregroundInitAlpha;
    private final RenderNode foregroundRenderNode;
    private boolean isHardwareAccelerateEnabled;
    private final Object mutex;

    /* compiled from: PhotoBackgroundDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: PhotoBackgroundDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        public final int f13476a;
        public final float b;

        public b(@ColorInt int i, @FloatRange(from = 0.0d, to = 1.0d) float f) {
            this.f13476a = i;
            this.b = f;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new PhotoBackgroundDrawable(this.f13476a, this.b);
        }
    }

    /* compiled from: PhotoBackgroundDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isHardwareAccelerated;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z) {
            super(0);
            this.$isHardwareAccelerated = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c21.b(new StringBuilder("[draw] isHardwareAccelerated="), this.$isHardwareAccelerated, ", update state.");
        }
    }

    public PhotoBackgroundDrawable() {
        super(0);
        this.animStrategy = TransitionAnimStrategy.NORMAL;
        RenderNode renderNode = new RenderNode(RENDER_NODE_NAME);
        renderNode.setAlpha(this.foregroundInitAlpha);
        this.foregroundRenderNode = renderNode;
        this.isHardwareAccelerateEnabled = true;
        this.mutex = new Object();
        this.constState = new b(this.foregroundColor, this.foregroundInitAlpha);
    }

    private final void drawBackgroundColorIntoRenderNode() {
        RecordingCanvas beginRecording = this.foregroundRenderNode.beginRecording();
        Intrinsics.checkNotNullExpressionValue(beginRecording, "beginRecording(...)");
        try {
            beginRecording.drawColor(this.foregroundColor);
        } finally {
            this.foregroundRenderNode.endRecording();
        }
    }

    private final void setForegroundColorToDrawable() {
        Color valueOf = Color.valueOf(this.foregroundColor);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        Color valueOf2 = Color.valueOf(valueOf.red(), valueOf.green(), valueOf.blue(), this.foregroundRenderNode.getAlpha() * valueOf.alpha());
        Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
        setColor(valueOf2.toArgb());
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        synchronized (this.mutex) {
            super.draw(canvas);
            drawBackgroundColorIntoRenderNode();
            boolean isHardwareAccelerated = canvas.isHardwareAccelerated();
            if (isHardwareAccelerated != this.isHardwareAccelerateEnabled) {
                this.isHardwareAccelerateEnabled = isHardwareAccelerated;
                kg8.H(TAG, 3, new c(isHardwareAccelerated));
            }
            if (this.isHardwareAccelerateEnabled) {
                canvas.drawRenderNode(this.foregroundRenderNode);
            } else {
                setForegroundColorToDrawable();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final TransitionAnimStrategy getAnimStrategy() {
        return this.animStrategy;
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.constState;
    }

    public final int getForegroundColor() {
        return this.foregroundColor;
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Intrinsics.checkNotNullParameter(resources, "res");
        Intrinsics.checkNotNullParameter(xmlPullParser, "parser");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, R$styleable.PhotoBackgroundDrawable);
        this.foregroundColor = obtainAttributes.getColor(R$styleable.PhotoBackgroundDrawable_foregroundColor, ViewCompat.MEASURED_STATE_MASK);
        this.foregroundInitAlpha = obtainAttributes.getFloat(R$styleable.PhotoBackgroundDrawable_foregroundInitAlpha, 0.0f);
        this.constState = new b(this.foregroundColor, this.foregroundInitAlpha);
        obtainAttributes.recycle();
        super.inflate(resources, xmlPullParser, attributeSet, theme);
    }

    public final void setAnimStrategy(TransitionAnimStrategy transitionAnimStrategy) {
        Intrinsics.checkNotNullParameter(transitionAnimStrategy, "<set-?>");
        this.animStrategy = transitionAnimStrategy;
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        synchronized (this.mutex) {
            super.setBounds(i, i2, i3, i4);
            this.foregroundRenderNode.setPosition(i, i2, i3, i4);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setForegroundAlpha(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        synchronized (this.mutex) {
            if (s6o.j()) {
                this.foregroundRenderNode.setAlpha(f);
            } else {
                OplusAsyncAnimatorUtils.setAlpha(this.foregroundRenderNode, f);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setForegroundColor(@ColorInt int i) {
        this.foregroundColor = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "bounds");
        synchronized (this.mutex) {
            super.setBounds(rect);
            this.foregroundRenderNode.setPosition(rect.left, rect.top, rect.right, rect.bottom);
            Unit unit = Unit.INSTANCE;
        }
    }

    public /* synthetic */ PhotoBackgroundDrawable(int i, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? 0.0f : f);
    }

    public PhotoBackgroundDrawable(@ColorInt int i, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        super(0);
        this.animStrategy = TransitionAnimStrategy.NORMAL;
        RenderNode renderNode = new RenderNode(RENDER_NODE_NAME);
        renderNode.setAlpha(this.foregroundInitAlpha);
        this.foregroundRenderNode = renderNode;
        this.isHardwareAccelerateEnabled = true;
        this.mutex = new Object();
        this.foregroundColor = i;
        this.foregroundInitAlpha = f;
        this.constState = new b(i, f);
    }
}
