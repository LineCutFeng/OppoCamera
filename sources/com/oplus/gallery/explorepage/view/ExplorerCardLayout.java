package com.oplus.gallery.explorepage.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.mapauto.auth.net.a;
import com.oplus.gallery.basebiz.R$styleable;
import com.oplus.gallery.explorepage.R$id;
import com.oplus.gallery.explorepage.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExplorerCardLayout.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/explorepage/view/ExplorerCardLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", a.b, "Landroid/widget/TextView;", "getTvLeftTitle", "()Landroid/widget/TextView;", "tvLeftTitle", "b", "getTvRightTitle", "tvRightTitle", "Lcom/oplus/gallery/explorepage/view/SingleLineLayout;", "c", "Lcom/oplus/gallery/explorepage/view/SingleLineLayout;", "getSlSingleLine", "()Lcom/oplus/gallery/explorepage/view/SingleLineLayout;", "slSingleLine", "Landroid/view/ViewGroup;", "d", "Landroid/view/ViewGroup;", "getTitleContainer", "()Landroid/view/ViewGroup;", "titleContainer", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class ExplorerCardLayout extends ConstraintLayout {
    public static final int[] h = {0, 4, 8};

    /* renamed from: a  reason: collision with root package name */
    public final TextView f13942a;
    public final TextView b;
    public final SingleLineLayout c;
    public final ViewGroup d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExplorerCardLayout(Context context) {
        this(context, null, 0, 14, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        SingleLineLayout singleLineLayout = this.c;
        int i = this.f;
        if (i != 0) {
            singleLineLayout.setGap(getResources().getDimensionPixelSize(i));
        }
        int i2 = this.g;
        if (i2 != 0) {
            singleLineLayout.setMaxCount(getResources().getInteger(i2));
        }
        int i3 = this.e;
        if (i3 != 0) {
            singleLineLayout.setOrientation(getResources().getInteger(i3));
        }
    }

    public final SingleLineLayout getSlSingleLine() {
        return this.c;
    }

    public final ViewGroup getTitleContainer() {
        return this.d;
    }

    public final TextView getTvLeftTitle() {
        return this.f13942a;
    }

    public final TextView getTvRightTitle() {
        return this.b;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExplorerCardLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExplorerCardLayout(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ExplorerCardLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExplorerCardLayout(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.explore_card_layout, (ViewGroup) this, true);
        View findViewById = findViewById(R$id.main_single_column_container_title);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.d = (ViewGroup) findViewById;
        View findViewById2 = findViewById(R$id.main_left_title);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        TextView textView = (TextView) findViewById2;
        this.f13942a = textView;
        View findViewById3 = findViewById(R$id.main_right_title);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) findViewById3;
        this.b = textView2;
        View findViewById4 = findViewById(R$id.main_single_line);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        SingleLineLayout singleLineLayout = (SingleLineLayout) findViewById4;
        this.c = singleLineLayout;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ExplorerCardLayout, i, i2);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        CharSequence text = obtainStyledAttributes.getText(R$styleable.ExplorerCardLayout_leftTitle);
        CharSequence text2 = obtainStyledAttributes.getText(R$styleable.ExplorerCardLayout_rightTitle);
        int i3 = obtainStyledAttributes.getInt(R$styleable.ExplorerCardLayout_rightTitleVisibility, 0);
        this.f = obtainStyledAttributes.getResourceId(R$styleable.ExplorerCardLayout_gap, 0);
        this.g = obtainStyledAttributes.getResourceId(R$styleable.ExplorerCardLayout_maxCount, 0);
        int i4 = R$styleable.ExplorerCardLayout_android_orientation;
        int resourceId = obtainStyledAttributes.getResourceId(i4, 0);
        this.e = resourceId;
        if (resourceId == 0) {
            singleLineLayout.setOrientation(obtainStyledAttributes.getInt(i4, 0));
        }
        obtainStyledAttributes.recycle();
        textView.setText(text);
        textView.setContentDescription(text);
        textView2.setText(text2);
        textView2.setVisibility(h[i3]);
        a();
    }
}
