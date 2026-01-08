package com.coui.appcompat.tips.def;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.coui.appcompat.tips.COUIMarqueeTextView;
import com.support.tips.R$dimen;
import com.support.tips.R$id;
import com.support.tips.R$layout;

/* loaded from: classes5.dex */
public class COUIDefaultTopTipsView extends ConstraintLayout implements IDefaultTopTips {
    public static final int ACTION_ID = 3;
    public static final int CLOSE_ID = 4;
    public static final int ICON_ID = 0;
    public static final int IGNORE_ID = 2;
    public static final int IMAGE_BTN_TYPE = 1;
    private static final int TEXT_BTN_ACTION_WRAP = 1;
    private static final int TEXT_BTN_BOTH_WRAP = 3;
    private static final int TEXT_BTN_DIVIDED = 0;
    private static final int TEXT_BTN_IGNORE_WRAP = 2;
    public static final int TEXT_BTN_TYPE = 0;
    public static final int TITLE_ID = 1;
    private final ConstraintSet end;
    private TextView mAction;
    private ImageView mClose;
    private View.OnClickListener mCloseBtnClickListener;
    private int mContentLines;
    private TextView mIgnore;
    private ImageView mImage;
    private boolean mIsChangeText;
    private int mMultiTitleTopMargin;
    private View.OnClickListener mNegativeClickListener;
    private OnLinesChangedListener mOnLinesChangedListener;
    private View.OnClickListener mPositiveClickListener;
    private int mTextBtnRuleFlag;
    private COUIMarqueeTextView mTitle;
    private int mType;

    public COUIDefaultTopTipsView(@NonNull Context context) {
        this(context, null);
    }

    private void changeBtnTypeImpl() {
        int i;
        this.end.clone(this);
        ConstraintSet constraintSet = this.end;
        int i2 = R$id.title;
        int i3 = R$id.close;
        constraintSet.connect(i2, 7, i3, 6);
        this.end.setMargin(i2, 7, getContext().getResources().getDimensionPixelSize(R$dimen.coui_toptips_view_btn_margin_right));
        int i4 = 4;
        this.end.connect(i2, 4, 0, 4);
        ConstraintSet constraintSet2 = this.end;
        int i5 = R$id.ignore;
        constraintSet2.connect(i5, 3, i2, 3);
        this.end.setMargin(i5, 3, 0);
        ConstraintSet constraintSet3 = this.end;
        int i6 = R$id.action;
        constraintSet3.connect(i6, 3, i2, 3);
        this.end.setMargin(i6, 3, 0);
        this.end.setVisibility(i3, 0);
        this.end.setVisibility(i5, 4);
        this.end.setVisibility(i6, 4);
        ConstraintSet constraintSet4 = this.end;
        if (TextUtils.isEmpty(this.mIgnore.getText())) {
            i = 8;
        } else {
            i = 4;
        }
        constraintSet4.setVisibility(i5, i);
        ConstraintSet constraintSet5 = this.end;
        if (TextUtils.isEmpty(this.mAction.getText())) {
            i4 = 8;
        }
        constraintSet5.setVisibility(i6, i4);
        this.end.applyTo(this);
    }

    private void changeTextTypeImpl() {
        int i;
        this.end.clone(this);
        int i2 = 0;
        if (isNeedMultiText()) {
            ConstraintSet constraintSet = this.end;
            int i3 = R$id.title;
            constraintSet.connect(i3, 7, 0, 7);
            if (!TextUtils.isEmpty(this.mAction.getText()) || !TextUtils.isEmpty(this.mIgnore.getText())) {
                this.end.connect(i3, 4, -1, 4);
            } else {
                this.end.connect(i3, 4, 0, 4);
            }
            this.end.setMargin(i3, 7, getContext().getResources().getDimensionPixelSize(R$dimen.coui_toptips_view_title_end_margin));
            ConstraintSet constraintSet2 = this.end;
            int i4 = R$id.ignore;
            constraintSet2.connect(i4, 3, i3, 4);
            this.end.connect(i4, 4, 0, 4);
            ConstraintSet constraintSet3 = this.end;
            Resources resources = getContext().getResources();
            int i5 = R$dimen.coui_toptips_view_btn_top_margin;
            constraintSet3.setMargin(i4, 3, resources.getDimensionPixelSize(i5));
            ConstraintSet constraintSet4 = this.end;
            Resources resources2 = getContext().getResources();
            int i6 = R$dimen.coui_toptips_view_multi_btn_text_bottom_margin;
            constraintSet4.setMargin(i4, 4, resources2.getDimensionPixelSize(i6));
            ConstraintSet constraintSet5 = this.end;
            int i7 = R$id.action;
            constraintSet5.connect(i7, 3, i3, 4);
            this.end.connect(i7, 4, 0, 4);
            this.end.setMargin(i7, 3, getContext().getResources().getDimensionPixelSize(i5));
            this.end.setMargin(i7, 4, getContext().getResources().getDimensionPixelSize(i6));
            ConstraintSet constraintSet6 = this.end;
            int i8 = R$id.image;
            constraintSet6.connect(i8, 4, -1, 4);
            this.end.connect(i8, 3, 0, 3);
            this.end.setMargin(i8, 3, getImageMarginTopMultiText());
        } else {
            ConstraintSet constraintSet7 = this.end;
            int i9 = R$id.title;
            int i10 = R$id.ignore;
            constraintSet7.connect(i9, 7, i10, 6);
            this.end.connect(i9, 4, 0, 4);
            this.end.setMargin(i9, 7, getContext().getResources().getDimensionPixelSize(R$dimen.coui_toptips_view_btn_margin_right));
            this.end.connect(i10, 3, i9, 3);
            this.end.connect(i10, 4, i9, 4);
            this.end.setMargin(i10, 3, 0);
            this.end.setMargin(i10, 4, 0);
            ConstraintSet constraintSet8 = this.end;
            int i11 = R$id.action;
            constraintSet8.connect(i11, 3, i9, 3);
            this.end.connect(i11, 4, i9, 4);
            this.end.setMargin(i11, 3, 0);
            this.end.setMargin(i11, 4, 0);
            ConstraintSet constraintSet9 = this.end;
            int i12 = R$id.image;
            constraintSet9.connect(i12, 3, i9, 3);
            this.end.connect(i12, 4, i9, 4);
            this.end.setMargin(i12, 3, 0);
        }
        if (!(this.mOnLinesChangedListener == null || this.mContentLines == this.mTitle.getLineCount())) {
            int lineCount = this.mTitle.getLineCount();
            this.mContentLines = lineCount;
            this.mOnLinesChangedListener.onLinesChanged(lineCount);
        }
        this.end.setVisibility(R$id.close, 4);
        ConstraintSet constraintSet10 = this.end;
        int i13 = R$id.ignore;
        if (TextUtils.isEmpty(this.mIgnore.getText())) {
            i = 8;
        } else {
            i = 0;
        }
        constraintSet10.setVisibility(i13, i);
        ConstraintSet constraintSet11 = this.end;
        int i14 = R$id.action;
        if (TextUtils.isEmpty(this.mAction.getText())) {
            i2 = 8;
        }
        constraintSet11.setVisibility(i14, i2);
        this.end.applyTo(this);
    }

    private int getImageMarginTopMultiText() {
        float f;
        Layout layout = this.mTitle.getLayout();
        if (layout != null) {
            f = this.mTitle.getY() + ((((float) layout.getLineTop(0)) + ((float) layout.getLineBottom(0))) / 2.0f);
        } else {
            f = 0.0f;
        }
        return Math.max((int) (f - (((float) this.mImage.getMeasuredHeight()) / 2.0f)), this.mMultiTitleTopMargin);
    }

    private boolean isNeedMultiText() {
        TextView textView;
        boolean z;
        int i;
        int i2;
        if (this.mTitle.getLineCount() > 1) {
            return true;
        }
        if (this.mTitle.getMaxLines() == 1) {
            return false;
        }
        float measureText = this.mTitle.getPaint().measureText(this.mTitle.getText().toString());
        if (TextUtils.isEmpty(this.mIgnore.getText())) {
            textView = this.mAction;
        } else {
            textView = this.mIgnore;
        }
        if (!TextUtils.isEmpty(this.mAction.getText()) || !TextUtils.isEmpty(this.mIgnore.getText())) {
            z = true;
        } else {
            z = false;
        }
        if (ViewCompat.getLayoutDirection(this) == 1) {
            int min = (int) Math.min(measureText + ((float) this.mTitle.getRight()), (float) this.mTitle.getLeft());
            if (z) {
                i2 = textView.getRight();
            } else {
                i2 = getLeft();
            }
            if (getContext().getResources().getDimensionPixelSize(R$dimen.coui_toptips_view_btn_margin) + i2 >= min) {
                return true;
            }
            return false;
        }
        int max = (int) Math.max(measureText + ((float) this.mTitle.getLeft()), (float) this.mTitle.getRight());
        if (z) {
            i = textView.getLeft();
        } else {
            i = getRight();
        }
        if (getContext().getResources().getDimensionPixelSize(R$dimen.coui_toptips_view_btn_margin) + max >= i) {
            return true;
        }
        return false;
    }

    private void remeasureTextBtnWidth(TextView textView, int i) {
        textView.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), 0, -2), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(textView.getMeasuredHeight(), Integer.MIN_VALUE), 0, -2));
    }

    private void setBtnColorImpl(int i, int i2) {
        if (i == 2) {
            this.mIgnore.setTextColor(i2);
        } else if (i == 3) {
            this.mAction.setTextColor(i2);
        } else {
            throw new IllegalArgumentException("setBtnColorImpl parameter 'which' is wrong");
        }
    }

    private void setBtnDrawableImpl(int i, Drawable drawable) {
        if (i == 4) {
            this.mClose.setImageDrawable(drawable);
            changeType(1);
            return;
        }
        throw new IllegalArgumentException("setBtnDrawableImpl parameter 'which' is wrong");
    }

    private void setBtnTextImpl(int i, CharSequence charSequence) {
        if (i == 2) {
            this.mIgnore.setText(charSequence);
            changeType(0);
        } else if (i == 3) {
            this.mAction.setText(charSequence);
            changeType(0);
        } else {
            throw new IllegalArgumentException("setBtnTextImpl parameter 'which' is wrong");
        }
    }

    public final void changeType(int i) {
        if (i == 0) {
            changeTextTypeImpl();
        } else {
            changeBtnTypeImpl();
        }
        this.mType = i;
    }

    public TextView getAction() {
        return this.mAction;
    }

    public TextView getIgnore() {
        return this.mIgnore;
    }

    public TextView getTitle() {
        return this.mTitle;
    }

    public void init() {
        LayoutInflater.from(getContext()).inflate(R$layout.coui_default_toptips, this);
        this.mImage = (ImageView) findViewById(R$id.image);
        this.mTitle = (COUIMarqueeTextView) findViewById(R$id.title);
        TextView textView = (TextView) findViewById(R$id.ignore);
        this.mIgnore = textView;
        COUITextViewCompatUtil.setPressRippleDrawable(textView);
        this.mIgnore.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.tips.def.COUIDefaultTopTipsView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (COUIDefaultTopTipsView.this.mNegativeClickListener != null) {
                    COUIDefaultTopTipsView.this.mNegativeClickListener.onClick(view);
                }
            }
        });
        TextView textView2 = (TextView) findViewById(R$id.action);
        this.mAction = textView2;
        COUITextViewCompatUtil.setPressRippleDrawable(textView2);
        this.mAction.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.tips.def.COUIDefaultTopTipsView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (COUIDefaultTopTipsView.this.mPositiveClickListener != null) {
                    COUIDefaultTopTipsView.this.mPositiveClickListener.onClick(view);
                }
            }
        });
        ImageView imageView = (ImageView) findViewById(R$id.close);
        this.mClose = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.tips.def.COUIDefaultTopTipsView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (COUIDefaultTopTipsView.this.mCloseBtnClickListener != null) {
                    COUIDefaultTopTipsView.this.mCloseBtnClickListener.onClick(view);
                }
            }
        });
        this.mMultiTitleTopMargin = getResources().getDimensionPixelSize(R$dimen.coui_toptips_view_multi_title_top_margin);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (ViewCompat.getLayoutDirection(this) == 1) {
            TextView textView = this.mAction;
            textView.layout(textView.getLeft(), this.mAction.getTop(), this.mAction.getMeasuredWidth() + this.mAction.getLeft(), this.mAction.getBottom());
            this.mIgnore.layout(this.mAction.getRight(), this.mIgnore.getTop(), this.mIgnore.getMeasuredWidth() + this.mAction.getRight(), this.mIgnore.getBottom());
        } else {
            TextView textView2 = this.mAction;
            textView2.layout(textView2.getRight() - this.mAction.getMeasuredWidth(), this.mAction.getTop(), this.mAction.getRight(), this.mAction.getBottom());
            this.mIgnore.layout(this.mAction.getLeft() - this.mIgnore.getMeasuredWidth(), this.mIgnore.getTop(), this.mAction.getLeft(), this.mIgnore.getBottom());
        }
        if (this.mType == 0 && this.mIsChangeText) {
            this.mIsChangeText = false;
            changeTextTypeImpl();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth() - (((ConstraintLayout.LayoutParams) this.mImage.getLayoutParams()).getMarginStart() + (this.mImage.getMeasuredWidth() + ((ConstraintLayout.LayoutParams) this.mTitle.getLayoutParams()).getMarginStart()));
        int i3 = measuredWidth >> 1;
        if (this.mAction.getMeasuredWidth() <= i3) {
            this.mTextBtnRuleFlag++;
        }
        if (this.mIgnore.getMeasuredWidth() <= i3) {
            this.mTextBtnRuleFlag += 2;
        }
        int i4 = this.mTextBtnRuleFlag;
        if (i4 == 0) {
            remeasureTextBtnWidth(this.mAction, i3);
            remeasureTextBtnWidth(this.mIgnore, i3);
        } else if (i4 == 1) {
            remeasureTextBtnWidth(this.mIgnore, measuredWidth - this.mAction.getMeasuredWidth());
        } else if (i4 == 2) {
            remeasureTextBtnWidth(this.mAction, measuredWidth - this.mIgnore.getMeasuredWidth());
        }
        this.mTextBtnRuleFlag = 0;
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setCloseBtnListener(View.OnClickListener onClickListener) {
        this.mCloseBtnClickListener = onClickListener;
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setCloseDrawable(Drawable drawable) {
        setBtnDrawableImpl(4, drawable);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setNegativeButton(CharSequence charSequence) {
        setBtnTextImpl(2, charSequence);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setNegativeButtonColor(int i) {
        setBtnColorImpl(2, i);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setNegativeButtonListener(View.OnClickListener onClickListener) {
        this.mNegativeClickListener = onClickListener;
    }

    public void setOnLinesChangedListener(OnLinesChangedListener onLinesChangedListener) {
        this.mOnLinesChangedListener = onLinesChangedListener;
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setPositiveButton(CharSequence charSequence) {
        setBtnTextImpl(3, charSequence);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setPositiveButtonColor(int i) {
        setBtnColorImpl(3, i);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setPositiveButtonListener(View.OnClickListener onClickListener) {
        this.mPositiveClickListener = onClickListener;
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setStartIcon(Drawable drawable) {
        this.mImage.setImageDrawable(drawable);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setTipsText(CharSequence charSequence) {
        this.mIsChangeText = true;
        this.mTitle.setText(charSequence);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setTipsTextColor(int i) {
        this.mTitle.setTextColor(i);
    }

    public void startRoll() {
        this.mTitle.continueRoll();
    }

    public void stopRoll() {
        this.mTitle.stopRoll();
        this.mTitle.setMarqueeEnable(false);
    }

    public COUIDefaultTopTipsView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIDefaultTopTipsView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mType = 0;
        this.mIsChangeText = true;
        this.end = new ConstraintSet();
        this.mContentLines = -1;
        this.mTextBtnRuleFlag = 0;
        init();
    }
}
