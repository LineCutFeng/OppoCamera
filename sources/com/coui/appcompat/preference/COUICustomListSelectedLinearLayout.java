package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.uiutil.UIUtil;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$styleable;

/* loaded from: classes5.dex */
public class COUICustomListSelectedLinearLayout extends COUICardListSelectedItemLayout {
    public static final int REMAINING_TOTAL_LINE = 2;
    private boolean mIconMarginDependOnImageView;
    private int mMarginBetweenLine;
    private int mTextContentPaddingTop;
    private boolean mWithDividerItem;

    public COUICustomListSelectedLinearLayout(Context context) {
        this(context, null);
    }

    private int checkFirstTwoLineCenter(TextView textView, int i, int i2, float[] fArr) {
        if (i2 == 0 || textView == null || textView.getVisibility() != 0 || TextUtils.isEmpty(textView.getText())) {
            return i2;
        }
        Layout layout = textView.getLayout();
        int lineCount = layout.getLineCount();
        if (i2 == 2) {
            fArr[0] = Float.valueOf((float) (layout.getLineTop(0) + i)).floatValue();
            i2--;
            if (lineCount < 2) {
                return i2;
            }
            fArr[1] = Float.valueOf((float) (layout.getLineBottom(1) + i)).floatValue();
        } else if (i2 != 1) {
            return i2;
        } else {
            fArr[1] = Float.valueOf((float) (layout.getLineBottom(0) + i)).floatValue();
        }
        return i2 - 1;
    }

    private void init(Context context, AttributeSet attributeSet) {
        setOrientation(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICustomListSelectedLinearLayout);
        this.mWithDividerItem = obtainStyledAttributes.getBoolean(R$styleable.COUICustomListSelectedLinearLayout_couiPreferenceWithDividerItem, false);
        obtainStyledAttributes.recycle();
        this.mTextContentPaddingTop = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_text_content_padding_top);
        this.mMarginBetweenLine = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_margin_between_line);
    }

    private boolean operateMultilineIconPosition() {
        AppCompatImageView appCompatImageView;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        View findViewById = findViewById(R$id.img_layout);
        int i7 = 0;
        if (findViewById == null || findViewById.getVisibility() != 0 || (appCompatImageView = (AppCompatImageView) findViewById(16908294)) == null) {
            return false;
        }
        if (findViewById(R$id.messageLayout) != null) {
            z = true;
        } else {
            z = false;
        }
        TextView textView = (TextView) findViewById(16908310);
        TextView textView2 = (TextView) findViewById(16908304);
        if (textView == null || textView.getVisibility() != 0) {
            i2 = 0;
            i = 0;
        } else {
            i = textView.getLineCount();
            i2 = textView.getMeasuredHeight() + this.mMarginBetweenLine;
        }
        if (textView2 == null || textView2.getVisibility() != 0) {
            i4 = 0;
            i3 = 0;
        } else {
            i3 = textView2.getLineCount();
            i4 = textView2.getMeasuredHeight() + this.mMarginBetweenLine;
        }
        TextView textView3 = (TextView) findViewById(R$id.assignment);
        if (z || textView3 == null || textView3.getVisibility() != 0) {
            i5 = 0;
        } else {
            i5 = textView3.getLineCount();
        }
        if (this.mIconMarginDependOnImageView) {
            i6 = UIUtil.px2dip(getContext(), appCompatImageView.getMeasuredHeight());
        } else {
            Context context = getContext();
            if (appCompatImageView.getDrawable() != null) {
                i7 = appCompatImageView.getDrawable().getIntrinsicHeight();
            }
            i6 = UIUtil.px2dip(context, i7);
        }
        int i8 = i + i3 + i5;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) findViewById.getLayoutParams();
        if (i8 > 2) {
            setIconTopInParent(layoutParams, i2, i4, findViewById);
        } else {
            setIconCenterInParent(layoutParams, i6, i8);
        }
        findViewById.setLayoutParams(layoutParams);
        return true;
    }

    private void setIconCenterInParent(LinearLayout.LayoutParams layoutParams, int i, int i2) {
        layoutParams.gravity = 16;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_icon_margin_top);
        if (i != 24) {
            if (i != 32) {
                if (i != 36) {
                    if (i == 50) {
                        dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_50icon_margin_vertical_default);
                    }
                } else if (i2 <= 1) {
                    dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_36icon_margin_vertical_default);
                } else {
                    dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_36icon_margin_top_multiline);
                }
            } else if (i2 <= 1) {
                dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_32icon_margin_vertical_default);
            } else {
                dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_32icon_margin_top_multiline);
            }
        } else if (i2 <= 1) {
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_24icon_margin_vertical_default);
        } else {
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_24icon_margin_top_multiline);
        }
        if (layoutParams.topMargin != dimensionPixelSize || layoutParams.bottomMargin != dimensionPixelSize) {
            layoutParams.topMargin = dimensionPixelSize;
            layoutParams.bottomMargin = dimensionPixelSize;
        }
    }

    private void setIconTopInParent(LinearLayout.LayoutParams layoutParams, int i, int i2, View view) {
        layoutParams.gravity = 48;
        float[] fArr = new float[2];
        int i3 = this.mTextContentPaddingTop;
        TextView textView = (TextView) findViewById(R$id.assignment);
        checkFirstTwoLineCenter(textView, i + i3 + i2, checkFirstTwoLineCenter((TextView) findViewById(16908304), i3 + i, checkFirstTwoLineCenter((TextView) findViewById(16908310), i3, 2, fArr), fArr), fArr);
        int max = Math.max((int) (((fArr[0] + fArr[1]) / 2.0f) - (((float) view.getMeasuredHeight()) / 2.0f)), getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_50icon_margin_vertical_default));
        if (layoutParams.topMargin != max) {
            layoutParams.topMargin = max;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (operateMultilineIconPosition()) {
            super.onMeasure(i, i2);
        }
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mWithDividerItem) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setIconMarginDependOnImageView(boolean z) {
        this.mIconMarginDependOnImageView = z;
    }

    public COUICustomListSelectedLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mWithDividerItem = false;
        init(context, attributeSet);
    }
}
