package com.coui.appcompat.tablayout;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.TintTypedArray;
import com.support.tablayout.R$styleable;

/* loaded from: classes5.dex */
public final class COUITabItem extends View {
    final int mCustomLayout;
    final Drawable mIcon;
    final CharSequence mText;

    public COUITabItem(Context context) {
        this(context, null);
    }

    public COUITabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, R$styleable.COUITabItem);
        this.mText = obtainStyledAttributes.getText(R$styleable.COUITabItem_android_text);
        this.mIcon = obtainStyledAttributes.getDrawable(R$styleable.COUITabItem_android_icon);
        this.mCustomLayout = obtainStyledAttributes.getResourceId(R$styleable.COUITabItem_android_layout, 0);
        obtainStyledAttributes.recycle();
    }
}
