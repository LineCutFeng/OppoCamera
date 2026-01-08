package com.oplus.gallery.business_lib.template.editor.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.mz4;
import com.oplus.gallery.basebiz.R$styleable;

/* loaded from: classes8.dex */
public class AlphaAnimRelativeLayout extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public final float f13608a;
    public final float b;
    public final float c;
    public boolean d;

    public AlphaAnimRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void dispatchSetPressed(boolean z) {
        float f;
        super.dispatchSetPressed(z);
        mz4.c(ddo.a("dispatchSetPressed pressed:", z, " mIsInDisableStyle: "), this.d, "AlphaAnimRelativeLayout");
        if (!this.d && isEnabled()) {
            if (z) {
                f = this.f13608a;
            } else {
                f = this.b;
            }
            setAlpha(f);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        float f;
        if (z != isEnabled()) {
            boolean z2 = !z;
            if (this.d || z2) {
                f = this.c;
            } else {
                f = this.b;
            }
            setAlpha(f);
        }
        super.setEnabled(z);
    }

    public void setIsInDisableStyle(boolean z) {
        float f;
        if (this.d != z) {
            this.d = z;
            boolean z2 = !isEnabled();
            if (z || z2) {
                f = this.c;
            } else {
                f = this.b;
            }
            setAlpha(f);
        }
    }

    public AlphaAnimRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlphaAnimRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        float f;
        this.f13608a = 1.0f;
        this.b = 1.0f;
        this.c = 1.0f;
        this.d = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.base_view);
        this.f13608a = obtainStyledAttributes.getFloat(R$styleable.base_view_base_pressedAlpha, 1.0f);
        this.b = obtainStyledAttributes.getFloat(R$styleable.base_view_base_defaultAlpha, 1.0f);
        float f2 = obtainStyledAttributes.getFloat(R$styleable.base_view_base_disabledAlpha, 1.0f);
        this.c = f2;
        obtainStyledAttributes.recycle();
        setAlpha(((isEnabled() ^ true) || this.d) ? f2 : f);
    }
}
