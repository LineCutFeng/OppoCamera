package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import com.oplus.gallery.basebiz.R$styleable;

/* loaded from: classes8.dex */
public class PrivacyPolicyContentScrollView extends ScrollView {

    /* renamed from: a  reason: collision with root package name */
    public final int f13519a;

    public PrivacyPolicyContentScrollView(Context context) {
        super(context);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), this.f13519a), View.MeasureSpec.getMode(i2)));
    }

    public PrivacyPolicyContentScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PrivacyPolicyContentScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BasePrivacyPolicyContentScrollView);
        this.f13519a = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.BasePrivacyPolicyContentScrollView_base_max_height, 0);
        obtainStyledAttributes.recycle();
    }
}
