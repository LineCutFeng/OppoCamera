package com.oplus.gallery.standard_lib.ui.prompt;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.foundation.ui.R$layout;
import com.oplus.gallery.foundation.ui.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TopTipView.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u0002J\u0010\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nR\"\u0010\u0013\u001a\u00020\f8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/prompt/TopTipView;", "Landroid/widget/FrameLayout;", "", "stringRes", "", "setContentText", "", "contentText", "drawableRes", "setIconDrawable", "Landroid/graphics/drawable/Drawable;", "iconDrawable", "", a.b, "Z", "getLayoutSetEnable", "()Z", "setLayoutSetEnable", "(Z)V", "layoutSetEnable", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class TopTipView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15562a;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopTipView(Context context) {
        this(context, null, 0, 30);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getLayoutSetEnable() {
        return this.f15562a;
    }

    public final void setContentText(@StringRes int i) {
        setContentText(getResources().getString(i));
    }

    public final void setIconDrawable(@DrawableRes int i) {
        setIconDrawable(getResources().getDrawable(i, getContext().getTheme()));
    }

    public final void setLayoutSetEnable(boolean z) {
        this.f15562a = z;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopTipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 28);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setContentText(String str) {
        TextView textView = (TextView) findViewById(R$id.tv_top_tip_content);
        if (textView != null) {
            if (TextUtils.isEmpty(str)) {
                textView.setVisibility(8);
            } else {
                textView.setText(str);
            }
        }
        this.f15562a = true;
        invalidate();
    }

    public final void setIconDrawable(Drawable drawable) {
        ImageView imageView = (ImageView) findViewById(R$id.iv_top_tip_icon);
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                imageView.setImageDrawable(drawable);
            }
        }
        this.f15562a = true;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopTipView(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 24);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TopTipView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0, (i2 & 16) != 0 ? R$layout.common_top_tips : 0);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0000 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: android.content.Context */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: android.content.res.TypedArray */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, android.content.res.TypedArray] */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopTipView(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2, int i3) {
        super(context, attributeSet, i, i2);
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f15562a = true;
            View.inflate(context, i3, this);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.common_top_tip_content_single_line_vertical_padding);
            setPadding(getPaddingLeft(), dimensionPixelSize, getPaddingRight(), dimensionPixelSize);
            context = context.obtainStyledAttributes(attributeSet, R$styleable.TopTip, 0, 0);
            Intrinsics.checkNotNullExpressionValue(context, "obtainStyledAttributes(...)");
            try {
                String string = context.getString(R$styleable.TopTip_topTipContentText);
                if (string != null) {
                    setContentText(string);
                }
                setIconDrawable(context.getDrawable(R$styleable.TopTip_topTipIcon));
            } catch (Exception e) {
                kg8.l("TopTipView", 3, "init error ", e);
            }
        } finally {
            context.recycle();
        }
    }
}
