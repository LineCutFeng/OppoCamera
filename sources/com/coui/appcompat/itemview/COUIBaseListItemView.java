package com.coui.appcompat.itemview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.ICOUIBaseListItemView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.preference.COUICustomListSelectedLinearLayout;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$layout;
import com.support.preference.R$styleable;

/* loaded from: classes5.dex */
public class COUIBaseListItemView extends RelativeLayout implements ICOUIBaseListItemView {
    public static final int CIRCLE = 0;
    private static final int DEFAULT_RADIUS = 14;
    private static final int DELAY_TIME = 70;
    public static final int FORCE_CLICKABLE = 1;
    public static final int FORCE_UNCLICKABLE = 2;
    private static final int PER_HEIGHT = 6;
    public static final int ROUND = 1;
    private COUIRoundImageView mAssignIconView;
    private COUIHintRedDot mAssignRedDotView;
    private TextView mAssignView;
    private Context mContext;
    private COUIHintRedDot mEndRedDotView;
    private boolean mHasBorder;
    private COUIHintRedDot mIconRedDotView;
    private int mIconStyle;
    private COUIRoundImageView mIconView;
    private boolean mIsCustom;
    private boolean mItemEnabled;
    private int mRadius;
    private View mRootItemView;
    private TextView mSummaryView;
    private TextView mTitleView;
    private ViewGroup mWidgetFrame;

    public COUIBaseListItemView(Context context) {
        this(context, null);
    }

    private void setEnableState(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                setEnableState(viewGroup.getChildAt(childCount), z);
            }
        }
    }

    private void setIconMarginDependOnImageView(boolean z) {
        View view = this.mRootItemView;
        if (view instanceof COUICustomListSelectedLinearLayout) {
            ((COUICustomListSelectedLinearLayout) view).setIconMarginDependOnImageView(z);
        }
    }

    public ImageView getAssignIconView() {
        return this.mAssignIconView;
    }

    public ImageView getIconView() {
        return this.mIconView;
    }

    @Override // androidx.recyclerview.widget.ICOUIBaseListItemView
    public boolean getItemEnabled() {
        return this.mItemEnabled;
    }

    public final View getRootItemView() {
        return this.mRootItemView;
    }

    public final void setAssignIcon(Drawable drawable) {
        COUIRoundImageView cOUIRoundImageView = this.mAssignIconView;
        if (cOUIRoundImageView == null) {
            return;
        }
        if (drawable != null) {
            cOUIRoundImageView.setImageDrawable(drawable);
            this.mAssignIconView.setVisibility(0);
            return;
        }
        cOUIRoundImageView.setVisibility(8);
    }

    public void setAssignRedDotMode(int i) {
        COUIHintRedDot cOUIHintRedDot = this.mAssignRedDotView;
        if (cOUIHintRedDot == null) {
            return;
        }
        if (i != 0) {
            cOUIHintRedDot.setLaidOut();
            this.mAssignRedDotView.setVisibility(0);
            this.mAssignRedDotView.setPointMode(i);
            this.mAssignRedDotView.invalidate();
            return;
        }
        cOUIHintRedDot.setVisibility(8);
    }

    public final void setAssignment(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.mAssignView.setText(charSequence);
            this.mAssignView.setVisibility(0);
            return;
        }
        this.mAssignView.setVisibility(8);
    }

    public void setAssignmentColor(int i) {
        if (i != 0) {
            this.mAssignView.setTextColor(i);
        }
    }

    public void setClickableStyle(int i) {
        if (i == 1) {
            this.mRootItemView.setClickable(false);
        } else if (i == 2) {
            this.mRootItemView.setClickable(true);
        }
    }

    public void setCustomIconRadius(boolean z) {
        this.mIsCustom = z;
        setIconStyle(this.mRadius, this.mHasBorder, this.mIconStyle, z);
    }

    @Deprecated
    public final void setEnable(boolean z) {
        setEnableState(this, z);
    }

    public void setEndRedDotMode(int i, int i2) {
        if (i != 0) {
            this.mEndRedDotView.setLaidOut();
            this.mEndRedDotView.setVisibility(0);
            this.mEndRedDotView.setPointMode(i);
            this.mEndRedDotView.setPointNumber(i2);
            this.mEndRedDotView.invalidate();
            return;
        }
        this.mEndRedDotView.setVisibility(8);
    }

    public final void setIcon(Drawable drawable) {
        if (drawable != null) {
            this.mIconView.setImageDrawable(drawable);
            this.mIconView.setVisibility(0);
            return;
        }
        this.mIconView.setVisibility(8);
    }

    public void setIconBorderRadius(int i) {
        this.mRadius = i;
        setIconStyle(i, this.mHasBorder, this.mIconStyle, this.mIsCustom);
    }

    public void setIconHasBorder(boolean z) {
        this.mHasBorder = z;
        setIconStyle(this.mRadius, z, this.mIconStyle, this.mIsCustom);
    }

    public void setIconRedDotMode(int i) {
        if (i != 0) {
            this.mIconRedDotView.setLaidOut();
            this.mIconRedDotView.setVisibility(0);
            this.mIconRedDotView.setPointMode(i);
            this.mIconRedDotView.invalidate();
            return;
        }
        this.mIconRedDotView.setVisibility(8);
    }

    public void setIconStyle(int i) {
        if (i == 0 || i == 1) {
            this.mIconStyle = i;
            setIconStyle(this.mRadius, this.mHasBorder, i, this.mIsCustom);
        }
    }

    public final void setItemBackground(Drawable drawable) {
        this.mRootItemView.setBackground(drawable);
    }

    @Override // androidx.recyclerview.widget.ICOUIBaseListItemView
    public void setItemEnabled(boolean z) {
        if (this.mItemEnabled != z) {
            this.mItemEnabled = z;
            setEnableState(this, z);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.mRootItemView.setOnClickListener(onClickListener);
    }

    public void setPaddingEnd(int i) {
        View view = this.mRootItemView;
        view.setPaddingRelative(view.getPaddingStart(), this.mRootItemView.getPaddingTop(), i, this.mRootItemView.getPaddingBottom());
    }

    public void setPaddingStart(int i) {
        View view = this.mRootItemView;
        view.setPaddingRelative(i, view.getPaddingTop(), this.mRootItemView.getPaddingEnd(), this.mRootItemView.getPaddingBottom());
    }

    public void setPaddingStartAndEnd(int i, int i2) {
        View view = this.mRootItemView;
        view.setPaddingRelative(i, view.getPaddingTop(), i2, this.mRootItemView.getPaddingBottom());
    }

    public final void setSummary(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.mSummaryView.setText(charSequence);
            this.mSummaryView.setVisibility(0);
            return;
        }
        this.mSummaryView.setVisibility(8);
    }

    public void setSummaryClickSpan() {
        this.mSummaryView.setHighlightColor(getContext().getResources().getColor(17170445));
        this.mSummaryView.setMovementMethod(LinkMovementMethod.getInstance());
        this.mSummaryView.setOnTouchListener(new View.OnTouchListener() { // from class: com.coui.appcompat.itemview.COUIBaseListItemView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                boolean z;
                int actionMasked = motionEvent.getActionMasked();
                int selectionStart = COUIBaseListItemView.this.mSummaryView.getSelectionStart();
                int selectionEnd = COUIBaseListItemView.this.mSummaryView.getSelectionEnd();
                int offsetForPosition = COUIBaseListItemView.this.mSummaryView.getOffsetForPosition(motionEvent.getX(), motionEvent.getY());
                if (selectionStart == selectionEnd || offsetForPosition <= selectionStart || offsetForPosition >= selectionEnd) {
                    z = true;
                } else {
                    z = false;
                }
                if (actionMasked != 0) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        COUIBaseListItemView.this.mSummaryView.setPressed(false);
                        COUIBaseListItemView.this.mSummaryView.postInvalidateDelayed(70);
                    }
                } else if (z) {
                    return false;
                } else {
                    COUIBaseListItemView.this.mSummaryView.setPressed(true);
                    COUIBaseListItemView.this.mSummaryView.invalidate();
                }
                return false;
            }
        });
    }

    public void setSummaryColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mSummaryView.setTextColor(colorStateList);
        }
    }

    public final void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.mTitleView.setText(charSequence);
            this.mTitleView.setVisibility(0);
            return;
        }
        this.mTitleView.setVisibility(8);
    }

    public void setTitleColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mTitleView.setTextColor(colorStateList);
        }
    }

    public final void setWidgetView(int i) {
        ViewGroup viewGroup = this.mWidgetFrame;
        if (viewGroup == null) {
            return;
        }
        if (i != 0) {
            viewGroup.setVisibility(0);
            this.mWidgetFrame.removeAllViews();
            View.inflate(this.mContext, i, this.mWidgetFrame);
            return;
        }
        viewGroup.setVisibility(8);
    }

    public COUIBaseListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIBaseListItemView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public final void setIconStyle(int i, boolean z, int i2, boolean z2) {
        if (z2) {
            this.mIconView.setHasBorder(z);
            this.mIconView.setBorderRectRadius(0);
            this.mIconView.setType(i2);
            return;
        }
        Drawable drawable = this.mIconView.getDrawable();
        if (drawable != null && i == 14) {
            i = drawable.getIntrinsicHeight() / 6;
            Resources resources = getContext().getResources();
            int i3 = R$dimen.coui_preference_icon_min_radius;
            if (i < resources.getDimensionPixelOffset(i3)) {
                i = getContext().getResources().getDimensionPixelOffset(i3);
            } else {
                Resources resources2 = getContext().getResources();
                int i4 = R$dimen.coui_preference_icon_max_radius;
                if (i > resources2.getDimensionPixelOffset(i4)) {
                    i = getContext().getResources().getDimensionPixelOffset(i4);
                }
            }
        }
        this.mIconView.setHasBorder(z);
        this.mIconView.setBorderRectRadius(i);
        this.mIconView.setType(i2);
    }

    public COUIBaseListItemView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mItemEnabled = true;
        this.mRadius = 14;
        this.mIconStyle = 1;
        this.mContext = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIBaseListItemView, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.COUIBaseListItemView_assignInRightAsMainLayout, true);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.COUIBaseListItemView_iconMarginDependOnImageView, false);
        this.mItemEnabled = obtainStyledAttributes.getBoolean(R$styleable.COUIBaseListItemView_itemEnabled, true);
        CharSequence text = obtainStyledAttributes.getText(R$styleable.COUIBaseListItemView_title);
        CharSequence text2 = obtainStyledAttributes.getText(R$styleable.COUIBaseListItemView_summary);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.COUIBaseListItemView_icon);
        CharSequence text3 = obtainStyledAttributes.getText(R$styleable.COUIBaseListItemView_assignment);
        Drawable drawable2 = obtainStyledAttributes.getDrawable(R$styleable.COUIBaseListItemView_assignmentIcon);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.COUIBaseListItemView_widgetLayout, 0);
        obtainStyledAttributes.recycle();
        View inflate = View.inflate(context, z ? R$layout.coui_preference_assignment_in_right : R$layout.coui_preference, this);
        this.mRootItemView = inflate.findViewById(R$id.coui_preference);
        View findViewById = inflate.findViewById(R$id.img_layout);
        this.mIconView = (COUIRoundImageView) inflate.findViewById(16908294);
        this.mIconRedDotView = (COUIHintRedDot) inflate.findViewById(R$id.img_red_dot);
        this.mTitleView = (TextView) inflate.findViewById(16908310);
        this.mSummaryView = (TextView) inflate.findViewById(16908304);
        this.mEndRedDotView = (COUIHintRedDot) inflate.findViewById(R$id.jump_icon_red_dot);
        this.mAssignRedDotView = (COUIHintRedDot) inflate.findViewById(R$id.assignment_red_dot);
        this.mAssignIconView = (COUIRoundImageView) inflate.findViewById(R$id.assignment_icon);
        this.mAssignView = (TextView) inflate.findViewById(R$id.assignment);
        this.mWidgetFrame = (ViewGroup) inflate.findViewById(16908312);
        this.mRootItemView.setClickable(true);
        setIconMarginDependOnImageView(z2);
        findViewById.setVisibility(0);
        setTitle(text);
        setSummary(text2);
        setIcon(drawable);
        setAssignment(text3);
        setAssignIcon(drawable2);
        setWidgetView(resourceId);
        setIconStyle(this.mRadius, this.mHasBorder, this.mIconStyle, this.mIsCustom);
        setEnableState(this, this.mItemEnabled);
    }

    public void setWidgetView(View view) {
        ViewGroup viewGroup = this.mWidgetFrame;
        if (viewGroup == null) {
            return;
        }
        if (view != null) {
            viewGroup.setVisibility(0);
            this.mWidgetFrame.removeAllViews();
            this.mWidgetFrame.addView(view);
            return;
        }
        viewGroup.setVisibility(8);
    }
}
