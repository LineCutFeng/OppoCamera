package com.coui.appcompat.tooltips;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.coordinatorlayout.widget.ViewGroupUtils;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.support.tips.R$attr;
import com.support.tips.R$dimen;
import com.support.tips.R$id;
import com.support.tips.R$layout;
import com.support.tips.R$style;
import com.support.tips.R$styleable;

/* loaded from: classes5.dex */
public class COUIDefaultBubbleStyleImpl implements COUIIBubbleStyle {
    private CharSequence mContentText;
    private TextView mContentTv;
    private Context mContext;
    private int[] mDefStyleParams;
    private ImageView mDismissIv;
    private int mMode;
    private ScrollView mScrollView;
    private IToolTipsAction mToolTipsAction;

    /* loaded from: classes5.dex */
    public static class Builder {
        private CharSequence mContentText;

        public COUIDefaultBubbleStyleImpl build() {
            return new COUIDefaultBubbleStyleImpl(this);
        }

        public Builder setContentText(CharSequence charSequence) {
            this.mContentText = charSequence;
            return this;
        }
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public TextView getContentView() {
        return this.mContentTv;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public int[] getDefStyleParams() {
        int i;
        int i2;
        if (this.mMode == 0) {
            int[] iArr = this.mDefStyleParams;
            iArr[0] = R$attr.couiToolTipsStyle;
            if (COUIContextUtil.isCOUIDarkTheme(this.mContext)) {
                i2 = R$style.COUIToolTips_Dark;
            } else {
                i2 = R$style.COUIToolTips;
            }
            iArr[1] = i2;
        } else {
            int[] iArr2 = this.mDefStyleParams;
            iArr2[0] = R$attr.couiToolTipsDetailFloatingStyle;
            if (COUIContextUtil.isCOUIDarkTheme(this.mContext)) {
                i = R$style.COUIToolTips_DetailFloating_Dark;
            } else {
                i = R$style.COUIToolTips_DetailFloating;
            }
            iArr2[1] = i;
        }
        return this.mDefStyleParams;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public ImageView getDismissIv() {
        return this.mDismissIv;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public int getLayoutId() {
        return R$layout.coui_tool_tips_layout;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public int getMaxWidth() {
        return this.mContext.getResources().getDimensionPixelSize(R$dimen.tool_tips_max_width);
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public int getRealWidth(int i, ViewGroup viewGroup) {
        return Math.min(viewGroup.getMeasuredWidth(), i);
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void hideDismissView() {
        ImageView imageView = this.mDismissIv;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void initBubbleStyle(final ViewGroup viewGroup) {
        int i;
        Context context = this.mContext;
        int[] iArr = R$styleable.COUIToolTips;
        int[] iArr2 = this.mDefStyleParams;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, iArr, iArr2[0], iArr2[1]);
        int i2 = obtainStyledAttributes.getInt(R$styleable.COUIToolTips_couiToolTipsContainerLayoutGravity, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsContainerLayoutMarginStart, 0);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsContainerLayoutMarginTop, 0);
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsContainerLayoutMarginEnd, 0);
        int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsContainerLayoutMarginBottom, 0);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUIToolTips_couiToolTipsContentTextColor);
        obtainStyledAttributes.recycle();
        TextView textView = (TextView) viewGroup.findViewById(R$id.contentTv);
        this.mContentTv = textView;
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        ScrollView scrollView = (ScrollView) viewGroup.findViewById(R$id.scrollView);
        this.mScrollView = scrollView;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) scrollView.getLayoutParams();
        layoutParams.gravity = i2;
        layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        layoutParams.setMarginStart(dimensionPixelSize);
        layoutParams.setMarginEnd(dimensionPixelSize3);
        this.mScrollView.setLayoutParams(layoutParams);
        float f = this.mContext.getResources().getConfiguration().fontScale;
        Resources resources = this.mContext.getResources();
        if (this.mMode == 0) {
            i = R$dimen.tool_tips_content_text_size;
        } else {
            i = R$dimen.detail_floating_content_text_size;
        }
        this.mContentTv.setTextSize(0, (float) ((int) COUIChangeTextUtil.getSuitableFontSize((float) resources.getDimensionPixelSize(i), f, 4)));
        if (colorStateList != null) {
            this.mContentTv.setTextColor(colorStateList);
        }
        if (!TextUtils.isEmpty(this.mContentText)) {
            this.mContentTv.setText(this.mContentText);
        }
        ImageView imageView = (ImageView) viewGroup.findViewById(R$id.dismissIv);
        this.mDismissIv = imageView;
        if (this.mMode == 0) {
            imageView.setVisibility(0);
            this.mDismissIv.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.tooltips.COUIDefaultBubbleStyleImpl.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    COUIDefaultBubbleStyleImpl.this.mToolTipsAction.onCloseClick();
                }
            });
        } else {
            imageView.setVisibility(8);
        }
        final int dimensionPixelOffset = this.mContext.getResources().getDimensionPixelOffset(R$dimen.couiToolTipsCancelButtonInsects);
        this.mDismissIv.post(new Runnable() { // from class: com.coui.appcompat.tooltips.COUIDefaultBubbleStyleImpl.2
            @Override // java.lang.Runnable
            public void run() {
                Rect rect = new Rect();
                ViewGroupUtils.getDescendantRect(viewGroup, COUIDefaultBubbleStyleImpl.this.mDismissIv, rect);
                int i3 = dimensionPixelOffset;
                rect.inset(-i3, -i3);
                viewGroup.setTouchDelegate(new TouchDelegate(rect, COUIDefaultBubbleStyleImpl.this.mDismissIv));
            }
        });
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void refreshBubbleStyle(ColorStateList colorStateList) {
        TextView textView = this.mContentTv;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void setContentText(CharSequence charSequence) {
        TextView textView = this.mContentTv;
        if (textView != null) {
            textView.setText(charSequence);
        } else {
            this.mContentText = charSequence;
        }
    }

    public void setContentTextColor(@ColorInt int i) {
        setContentTextColor(ColorStateList.valueOf(i));
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void setContentView(View view) {
        ScrollView scrollView = this.mScrollView;
        if (scrollView != null) {
            scrollView.removeAllViews();
            this.mScrollView.addView(view);
        }
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void setToolTipsAction(IToolTipsAction iToolTipsAction, Context context, int i) {
        this.mToolTipsAction = iToolTipsAction;
        this.mContext = context;
        this.mMode = i;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void sizeBubbleStyle(ViewGroup viewGroup, int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mScrollView.getLayoutParams();
        this.mContentTv.setMaxWidth((((i - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight()) - layoutParams.leftMargin) - layoutParams.rightMargin);
    }

    private COUIDefaultBubbleStyleImpl(Builder builder) {
        this.mDefStyleParams = new int[2];
        this.mContentText = builder.mContentText;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void setContentTextColor(ColorStateList colorStateList) {
        TextView textView = this.mContentTv;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void dismissWindow() {
    }
}
