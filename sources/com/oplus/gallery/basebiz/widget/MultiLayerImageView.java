package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MultiLayerImageView.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/MultiLayerImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/graphics/drawable/Drawable;", "getLayerIcon", "getLayerMask", "", "isVisible", "", "setIconLayerVisible", "setLayerMaskVisible", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMultiLayerImageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiLayerImageView.kt\ncom/oplus/gallery/basebiz/widget/MultiLayerImageView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,144:1\n260#2:145\n*S KotlinDebug\n*F\n+ 1 MultiLayerImageView.kt\ncom/oplus/gallery/basebiz/widget/MultiLayerImageView\n*L\n111#1:145\n*E\n"})
/* loaded from: classes8.dex */
public final class MultiLayerImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f13516a = 0;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultiLayerImageView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void c(boolean z) {
        boolean z2;
        if (getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            setLayerMaskVisible(z);
        }
    }

    public final Drawable getLayerIcon() {
        LayerDrawable layerDrawable;
        Drawable findDrawableByLayerId;
        Drawable drawable = getDrawable();
        if (drawable instanceof LayerDrawable) {
            layerDrawable = (LayerDrawable) drawable;
        } else {
            layerDrawable = null;
        }
        if (layerDrawable == null || (findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R$id.layer_icon)) == null) {
            return getDrawable();
        }
        return findDrawableByLayerId;
    }

    public final Drawable getLayerMask() {
        if (!(getDrawable() instanceof LayerDrawable)) {
            return null;
        }
        Drawable drawable = getDrawable();
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        return ((LayerDrawable) drawable).findDrawableByLayerId(R$id.layer_mask);
    }

    public final void setIconLayerVisible(boolean z) {
        int i;
        Drawable layerIcon = getLayerIcon();
        if (layerIcon != null) {
            if (z) {
                i = 255;
            } else {
                i = 0;
            }
            layerIcon.setAlpha(i);
        }
    }

    public final void setLayerMaskVisible(boolean z) {
        int i;
        Drawable layerMask = getLayerMask();
        if (layerMask != null) {
            if (z) {
                i = 255;
            } else {
                i = 0;
            }
            layerMask.setAlpha(i);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultiLayerImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MultiLayerImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultiLayerImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R$styleable.MultiLayerImageView);
        setIconLayerVisible(obtainStyledAttributes.getBoolean(R$styleable.MultiLayerImageView_iconVisible, true));
        setLayerMaskVisible(obtainStyledAttributes.getBoolean(R$styleable.MultiLayerImageView_maskVisible, false));
        obtainStyledAttributes.recycle();
    }
}
