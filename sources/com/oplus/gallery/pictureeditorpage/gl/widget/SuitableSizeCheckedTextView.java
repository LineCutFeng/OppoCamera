package com.oplus.gallery.pictureeditorpage.gl.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import com.oplus.gallery.basebiz.R$styleable;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;

/* loaded from: classes10.dex */
public class SuitableSizeCheckedTextView extends AppCompatCheckedTextView {
    public SuitableSizeCheckedTextView(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(0, f);
    }

    public SuitableSizeCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SuitableSizeCheckedTextView(BaseActivity baseActivity) {
        super(baseActivity);
    }

    public SuitableSizeCheckedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SuitableTextSize, i, 0);
        obtainStyledAttributes.getInt(R$styleable.SuitableTextSize_textSizeLevel, 5);
        obtainStyledAttributes.recycle();
    }
}
