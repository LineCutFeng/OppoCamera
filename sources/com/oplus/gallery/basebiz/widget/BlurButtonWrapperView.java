package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import androidx.annotation.RestrictTo;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l72;
import com.oplus.aiunit.vision.m72;
import com.oplus.aiunit.vision.nln;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$styleable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlurButtonWrapperView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0003\u0018\u0001*\u00020\u0002H\b¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\t\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\u0005R\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\u0005\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/BlurButtonWrapperView;", "Landroid/widget/FrameLayout;", "Landroid/view/View;", ExifInterface.GPS_DIRECTION_TRUE, "getButton", "()Landroid/view/View;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getBlurLayerView", "blurLayerView", "b", "Landroid/view/View;", "getButtonView", "setButtonView", "(Landroid/view/View;)V", "buttonView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBlurButtonWrapperView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlurButtonWrapperView.kt\ncom/oplus/gallery/basebiz/widget/BlurButtonWrapperView\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n*L\n1#1,204:1\n59#2,2:205\n*S KotlinDebug\n*F\n+ 1 BlurButtonWrapperView.kt\ncom/oplus/gallery/basebiz/widget/BlurButtonWrapperView\n*L\n68#1:205,2\n*E\n"})
/* loaded from: classes8.dex */
public final class BlurButtonWrapperView extends FrameLayout {
    public static final /* synthetic */ int c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13507a;
    @RestrictTo({RestrictTo.Scope.SUBCLASSES})
    public View b;

    /* compiled from: BlurButtonWrapperView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<View> {
        final /* synthetic */ BlurButtonWrapperView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BlurButtonWrapperView blurButtonWrapperView) {
            super(0);
            this.this$0 = blurButtonWrapperView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.findViewById(R$id.blurBg);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BlurButtonWrapperView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(float f, boolean z) {
        nln.c(this, z, f, 0, 4);
        getButtonView().setAlpha(f);
    }

    public final void b(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        setVisibility(i);
    }

    public final View getBlurLayerView() {
        Object value = this.f13507a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final /* synthetic */ <T extends View> T getButton() {
        View buttonView = getButtonView();
        Intrinsics.reifiedOperationMarker(3, ExifInterface.GPS_DIRECTION_TRUE);
        if (!(buttonView instanceof View)) {
            return null;
        }
        T t = (T) getButtonView();
        Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
        return t;
    }

    public final View getButtonView() {
        View view = this.b;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("buttonView");
        return null;
    }

    public final void setButtonView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.b = view;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BlurButtonWrapperView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BlurButtonWrapperView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BlurButtonWrapperView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13507a = LazyKt.lazy(new a(this));
        View.inflate(context, R$layout.layout_blur_wrapper_view, this);
        int[] iArr = R$styleable.BlurButtonWrapperView;
        Intrinsics.checkNotNullExpressionValue(iArr, "BlurButtonWrapperView");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.BlurButtonWrapperView_blurWrapper_buttonLayout, 0);
        MultiLayerImageView multiLayerImageView = null;
        if (resourceId != 0) {
            view = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) null);
            Intrinsics.checkNotNull(view);
        } else {
            kg8.c("BlurButtonWrapperView", 3, l72.INSTANCE);
            view = new Space(getContext());
        }
        setButtonView(view);
        addView(getButtonView());
        if (obtainStyledAttributes.getBoolean(R$styleable.BlurButtonWrapperView_blurWrapper_hasRoundOutline, true)) {
            float dimension = obtainStyledAttributes.getDimension(R$styleable.BlurButtonWrapperView_blurWrapper_roundOutlineRadius, 0.0f);
            Float valueOf = dimension > 0.0f ? Float.valueOf(dimension) : null;
            nln.f(getButtonView(), valueOf);
            nln.f(getBlurLayerView(), valueOf);
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new m72(this, obtainStyledAttributes.getDimension(R$styleable.BlurButtonWrapperView_blurWrapper_blurLayerWidth, 0.0f), obtainStyledAttributes.getDimension(R$styleable.BlurButtonWrapperView_blurWrapper_blurLayerHeight, 0.0f)));
        int resourceId2 = obtainStyledAttributes.getResourceId(R$styleable.BlurButtonWrapperView_blurWrapper_buttonBg, 0);
        int resourceId3 = obtainStyledAttributes.getResourceId(R$styleable.BlurButtonWrapperView_blurWrapper_buttonSrc, 0);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.BlurButtonWrapperView_blurWrapper_buttonIconVisible, true);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.BlurButtonWrapperView_blurWrapper_butttonMaskVisible, false);
        if (resourceId3 != 0) {
            View buttonView = getButtonView();
            ImageView imageView = buttonView instanceof ImageView ? (ImageView) buttonView : null;
            if (imageView != null) {
                imageView.setImageResource(resourceId3);
            }
        }
        if (resourceId2 != 0) {
            View blurLayerView = getBlurLayerView();
            Drawable drawable = AppCompatResources.getDrawable(getContext(), resourceId2);
            blurLayerView.setBackground(drawable != null ? drawable.mutate() : null);
        }
        View buttonView2 = getButtonView();
        multiLayerImageView = buttonView2 instanceof MultiLayerImageView ? (MultiLayerImageView) buttonView2 : multiLayerImageView;
        if (multiLayerImageView != null) {
            multiLayerImageView.setIconLayerVisible(z);
            multiLayerImageView.setLayerMaskVisible(z2);
        }
        obtainStyledAttributes.recycle();
    }
}
