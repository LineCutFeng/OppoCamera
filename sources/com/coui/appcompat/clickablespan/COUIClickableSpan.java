package com.coui.appcompat.clickablespan;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import com.support.clickablespan.R$color;

/* loaded from: classes5.dex */
public class COUIClickableSpan extends ClickableSpan {
    SpannableStrClickListener mClickReference;
    private Context mContext;
    private ColorStateList mTextColor;

    /* loaded from: classes5.dex */
    public interface SpannableStrClickListener {
        void onClick();
    }

    public COUIClickableSpan(Context context) {
        this.mContext = context;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        SpannableStrClickListener spannableStrClickListener = this.mClickReference;
        if (spannableStrClickListener != null) {
            spannableStrClickListener.onClick();
        }
    }

    public void setClickTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mTextColor = colorStateList;
        }
    }

    public void setStatusBarClickListener(SpannableStrClickListener spannableStrClickListener) {
        this.mClickReference = spannableStrClickListener;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        ColorStateList colorStateList = AppCompatResources.getColorStateList(this.mContext, R$color.coui_clickable_text_color);
        this.mTextColor = colorStateList;
        textPaint.setColor(colorStateList.getColorForState(textPaint.drawableState, 0));
    }
}
