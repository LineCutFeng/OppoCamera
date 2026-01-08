package com.coui.appcompat.tips.def;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.ColorInt;

/* loaded from: classes5.dex */
public interface IDefaultTopTips {
    void setCloseBtnListener(View.OnClickListener onClickListener);

    void setCloseDrawable(Drawable drawable);

    void setNegativeButton(CharSequence charSequence);

    void setNegativeButtonColor(@ColorInt int i);

    void setNegativeButtonListener(View.OnClickListener onClickListener);

    void setPositiveButton(CharSequence charSequence);

    void setPositiveButtonColor(@ColorInt int i);

    void setPositiveButtonListener(View.OnClickListener onClickListener);

    void setStartIcon(Drawable drawable);

    void setTipsText(CharSequence charSequence);

    void setTipsTextColor(@ColorInt int i);
}
