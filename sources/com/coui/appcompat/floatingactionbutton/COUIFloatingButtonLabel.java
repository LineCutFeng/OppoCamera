package com.coui.appcompat.floatingactionbutton;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.GravityCompat;
import com.coui.appcompat.animation.COUIAnimationListenerAdapter;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.floatingactionbutton.COUIFloatingButton;
import com.coui.appcompat.floatingactionbutton.COUIFloatingButtonItem;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.statelistutil.COUIStateListUtil;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.floatingactionbutton.R$color;
import com.support.floatingactionbutton.R$id;
import com.support.floatingactionbutton.R$layout;
import com.support.floatingactionbutton.R$styleable;

/* loaded from: classes5.dex */
public class COUIFloatingButtonLabel extends LinearLayout {
    private static final int DEFAULT_ELEVATION_FLOATING_BUTTON = 24;
    private static final float DEFAULT_PRESS_GUARANTEED_ANIMATION_VALUE = 0.98f;
    private static final String TAG = "COUIFloatingButtonLabel";
    private ShapeableImageView mChildFloatingButton;
    @Nullable
    private COUIFloatingButtonItem mFloatingButtonItem;
    private int mFloatingButtonPixel;
    private boolean mIsLabelEnabled;
    private CardView mLabelBackground;
    private float mLabelCardViewElevation;
    private TextView mLabelTextView;
    @Nullable
    private COUIFloatingButton.OnActionSelectedListener mOnActionSelectedListener;
    private ValueAnimator mPressAnimationRecorder;
    private float mPressValue;
    private final COUIFloatingButtonSeamlessImpl mSeamlessImpl = new COUIFloatingButtonSeamlessImpl();
    private boolean mIsNeedVibrate = true;
    private int mButtonSize = 0;
    private int mShadowColor = -1;

    public COUIFloatingButtonLabel(Context context) {
        super(context);
        init(context, null);
    }

    /* access modifiers changed from: private */
    public void animateNormal() {
        clearAnimation();
        cancelRecorder();
        ShapeableImageView shapeableImageView = this.mChildFloatingButton;
        shapeableImageView.startAnimation(COUIFABPressFeedbackUtil.generateResumeAnimation(shapeableImageView, this.mPressValue));
    }

    /* access modifiers changed from: private */
    public void animatePress() {
        performHapticFeedback();
        clearAnimation();
        cancelRecorder();
        COUIFloatingButtonTouchAnimation generatePressAnimation = COUIFABPressFeedbackUtil.generatePressAnimation(this.mChildFloatingButton);
        ValueAnimator generatePressAnimationRecord = COUIFABPressFeedbackUtil.generatePressAnimationRecord();
        this.mPressAnimationRecorder = generatePressAnimationRecord;
        generatePressAnimationRecord.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButtonLabel.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUIFloatingButtonLabel.this.mPressValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUIFloatingButtonLabel.this.mPressValue >= COUIFloatingButtonLabel.DEFAULT_PRESS_GUARANTEED_ANIMATION_VALUE) {
                    COUIFloatingButtonLabel.this.mPressValue = COUIFloatingButtonLabel.DEFAULT_PRESS_GUARANTEED_ANIMATION_VALUE;
                }
            }
        });
        generatePressAnimation.setAnimationListener(new COUIAnimationListenerAdapter() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButtonLabel.7
            @Override // com.coui.appcompat.animation.COUIAnimationListenerAdapter, android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                COUIFloatingButtonLabel.this.mPressAnimationRecorder.start();
            }
        });
        this.mChildFloatingButton.startAnimation(generatePressAnimation);
    }

    private void cancelRecorder() {
        ValueAnimator valueAnimator = this.mPressAnimationRecorder;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mPressAnimationRecorder.cancel();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void childFloatingButtonTouch() {
        this.mChildFloatingButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButtonLabel.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    COUIFloatingButtonLabel.this.mSeamlessImpl.setSeamlessBundle(COUIFloatingButtonLabel.this.mChildFloatingButton);
                    COUIFloatingButtonLabel.this.animatePress();
                    return false;
                } else if (action != 1 && action != 3) {
                    return false;
                } else {
                    COUIFloatingButtonLabel.this.animateNormal();
                    return false;
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void handleOnClickFloatingButton() {
        COUIFloatingButtonItem floatingButtonItem = getFloatingButtonItem();
        COUIFloatingButton.OnActionSelectedListener onActionSelectedListener = this.mOnActionSelectedListener;
        if (onActionSelectedListener != null && floatingButtonItem != null) {
            onActionSelectedListener.onActionSelected(floatingButtonItem);
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0000 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: android.content.Context */
    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: android.content.res.TypedArray */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.content.res.TypedArray] */
    private void init(Context context, @Nullable AttributeSet attributeSet) {
        try {
            View inflate = View.inflate(context, R$layout.coui_floating_button_item_label, this);
            this.mChildFloatingButton = (ShapeableImageView) inflate.findViewById(R$id.coui_floating_button_child_fab);
            this.mLabelTextView = (TextView) inflate.findViewById(R$id.coui_floating_button_label);
            this.mLabelBackground = (CardView) inflate.findViewById(R$id.coui_floating_button_label_container);
            ShapeableImageView shapeableImageView = this.mChildFloatingButton;
            Resources resources = getResources();
            int i = R$dimen.support_shadow_size_level_three;
            int dimensionPixelOffset = resources.getDimensionPixelOffset(i);
            Resources resources2 = getResources();
            int i2 = R$color.coui_floating_button_elevation_color;
            ShadowUtils.setElevationToFloatingActionButton(shapeableImageView, dimensionPixelOffset, resources2.getColor(i2), this.mShadowColor);
            this.mChildFloatingButton.setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButtonLabel.3
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setOval(0, 0, view.getWidth(), view.getHeight());
                }
            });
            this.mChildFloatingButton.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCornerSizes(ShapeAppearanceModel.PILL).build());
            ShadowUtils.setElevationToFloatingActionButton(this.mLabelBackground, getResources().getDimensionPixelOffset(i), getResources().getColor(i2), this.mShadowColor);
            this.mLabelBackground.setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButtonLabel.4
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (float) COUIContextUtil.getAttrDimens(COUIFloatingButtonLabel.this.getContext(), R$attr.couiRoundCornerXS));
                }
            });
            setOrientation(0);
            setClipChildren(false);
            setClipToPadding(false);
            context = context.obtainStyledAttributes(attributeSet, R$styleable.COUIFloatingButtonLabel, 0, 0);
            try {
                this.mIsNeedVibrate = context.getBoolean(R$styleable.COUIFloatingButtonLabel_fabLabelNeedVibrate, true);
                int resourceId = context.getResourceId(R$styleable.COUIFloatingButtonLabel_srcCompat, Integer.MIN_VALUE);
                if (resourceId == Integer.MIN_VALUE) {
                    resourceId = context.getResourceId(R$styleable.COUIFloatingButtonLabel_android_src, Integer.MIN_VALUE);
                }
                COUIFloatingButtonItem.Builder builder = new COUIFloatingButtonItem.Builder(getId(), resourceId);
                builder.setLabel(context.getString(R$styleable.COUIFloatingButtonLabel_fabLabel));
                builder.setFabBackgroundColor(ColorStateList.valueOf(context.getColor(R$styleable.COUIFloatingButtonLabel_fabBackgroundColor, COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPrimary, 0))));
                builder.setLabelColor(ColorStateList.valueOf(context.getColor(R$styleable.COUIFloatingButtonLabel_fabLabelColor, Integer.MIN_VALUE)));
                builder.setLabelBackgroundColor(ColorStateList.valueOf(context.getColor(R$styleable.COUIFloatingButtonLabel_fabLabelBackgroundColor, Integer.MIN_VALUE)));
                setFloatingButtonItem(builder.create());
            } catch (Exception e) {
                String str = TAG;
                Log.e(str, "Failure setting FabWithLabelView icon" + e.getMessage());
            }
            context.recycle();
            setClipChildren(false);
            this.mChildFloatingButton.setImportantForAccessibility(2);
            this.mLabelTextView.setImportantForAccessibility(2);
            this.mLabelBackground.setImportantForAccessibility(2);
            setFocusable(true);
            setImportantForAccessibility(1);
        } catch (Throwable th) {
            context.recycle();
            throw th;
        }
    }

    private void performHapticFeedback() {
        if (this.mIsNeedVibrate) {
            performHapticFeedback(302);
        }
    }

    private void setChildFloatingButtonSize() {
        LinearLayout.LayoutParams layoutParams;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(com.support.floatingactionbutton.R$dimen.coui_floating_button_fab_normal_size);
        getContext().getResources().getDimensionPixelSize(com.support.floatingactionbutton.R$dimen.coui_floating_button_fab_side_margin);
        getContext().getResources().getDimensionPixelSize(com.support.floatingactionbutton.R$dimen.coui_floating_button_item_normal_bottom_margin);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mChildFloatingButton.getLayoutParams();
        if (getOrientation() == 0) {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = GravityCompat.END;
        } else {
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dimensionPixelSize, -2);
            layoutParams3.gravity = 16;
            layoutParams2.setMargins(0, 0, 0, 0);
            layoutParams = layoutParams3;
        }
        setLayoutParams(layoutParams);
        this.mChildFloatingButton.setLayoutParams(layoutParams2);
    }

    private void setFabBackgroundColor(ColorStateList colorStateList) {
        this.mChildFloatingButton.setBackgroundTintList(colorStateList);
    }

    private void setFabIcon(@Nullable Drawable drawable) {
        this.mChildFloatingButton.setImageDrawable(drawable);
    }

    private void setLabel(@Nullable CharSequence charSequence) {
        boolean z = false;
        if (!TextUtils.isEmpty(charSequence)) {
            this.mLabelTextView.setText(charSequence);
            if (getOrientation() == 0) {
                z = true;
            }
            setLabelEnabled(z);
            return;
        }
        setLabelEnabled(false);
    }

    private void setLabelBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList == ColorStateList.valueOf(Integer.MIN_VALUE)) {
            this.mLabelBackground.setCardBackgroundColor(0);
            this.mLabelCardViewElevation = this.mLabelBackground.getElevation();
            this.mLabelBackground.setElevation(0.0f);
            return;
        }
        this.mLabelBackground.setCardBackgroundColor(colorStateList);
        float f = this.mLabelCardViewElevation;
        if (f != 0.0f) {
            this.mLabelBackground.setElevation(f);
            this.mLabelCardViewElevation = 0.0f;
        }
    }

    private void setLabelEnabled(boolean z) {
        int i;
        this.mIsLabelEnabled = z;
        CardView cardView = this.mLabelBackground;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        cardView.setVisibility(i);
    }

    private void setLabelTextColor(ColorStateList colorStateList) {
        this.mLabelTextView.setTextColor(colorStateList);
    }

    private void setShadowColor(int i) {
        this.mShadowColor = i;
        ShapeableImageView shapeableImageView = this.mChildFloatingButton;
        Resources resources = getResources();
        int i2 = R$dimen.support_shadow_size_level_three;
        int dimensionPixelOffset = resources.getDimensionPixelOffset(i2);
        Resources resources2 = getResources();
        int i3 = R$color.coui_floating_button_elevation_color;
        ShadowUtils.setElevationToFloatingActionButton(shapeableImageView, dimensionPixelOffset, resources2.getColor(i3), this.mShadowColor);
        ShadowUtils.setElevationToFloatingActionButton(this.mLabelBackground, getResources().getDimensionPixelOffset(i2), getResources().getColor(i3), this.mShadowColor);
    }

    public ImageView getChildFloatingButton() {
        return this.mChildFloatingButton;
    }

    public PorterDuffColorFilter getDrawableFilter(@ColorInt int i) {
        return new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP);
    }

    public COUIFloatingButtonItem getFloatingButtonItem() {
        COUIFloatingButtonItem cOUIFloatingButtonItem = this.mFloatingButtonItem;
        if (cOUIFloatingButtonItem != null) {
            return cOUIFloatingButtonItem;
        }
        throw new IllegalStateException("SpeedDialActionItem not set yet!");
    }

    public COUIFloatingButtonItem.Builder getFloatingButtonItemBuilder() {
        return new COUIFloatingButtonItem.Builder(getFloatingButtonItem());
    }

    public CardView getFloatingButtonLabelBackground() {
        return this.mLabelBackground;
    }

    public TextView getFloatingButtonLabelText() {
        return this.mLabelTextView;
    }

    public Bundle getSeamlessViewBundle() {
        return this.mSeamlessImpl.getSeamlessViewBundle();
    }

    public boolean isLabelEnabled() {
        return this.mIsLabelEnabled;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mButtonSize <= 0) {
            Context createConfigurationContext = getContext().createConfigurationContext(configuration);
            if (COUIResponsiveUtils.isSmallScreenDp(configuration.screenWidthDp)) {
                this.mFloatingButtonPixel = createConfigurationContext.getResources().getDimensionPixelOffset(com.support.floatingactionbutton.R$dimen.coui_floating_button_normal_size);
            } else {
                this.mFloatingButtonPixel = createConfigurationContext.getResources().getDimensionPixelOffset(com.support.floatingactionbutton.R$dimen.coui_floating_button_large_size);
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mChildFloatingButton.getLayoutParams();
            int i = this.mFloatingButtonPixel;
            layoutParams.width = i;
            layoutParams.height = i;
            this.mChildFloatingButton.setLayoutParams(layoutParams);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        String charSequence = this.mLabelTextView.getText().toString();
        CharSequence contentDescription = this.mChildFloatingButton.getContentDescription();
        if (TextUtils.isEmpty(charSequence)) {
            if (!TextUtils.isEmpty(contentDescription)) {
                charSequence = contentDescription.toString();
            } else {
                charSequence = null;
            }
        }
        accessibilityNodeInfo.setContentDescription(charSequence);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, @Nullable Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(i, bundle);
        }
        handleOnClickFloatingButton();
        return true;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.mLabelTextView.setEnabled(z);
        this.mChildFloatingButton.setEnabled(z);
        this.mLabelBackground.setEnabled(z);
    }

    public void setFloatingButtonItem(COUIFloatingButtonItem cOUIFloatingButtonItem) {
        this.mFloatingButtonItem = cOUIFloatingButtonItem;
        setId(cOUIFloatingButtonItem.getFloatingButtonItemLocation());
        setLabel(cOUIFloatingButtonItem.getLabel(getContext()));
        setFabIcon(cOUIFloatingButtonItem.getFabImageDrawable(getContext()));
        ColorStateList fabBackgroundColor = cOUIFloatingButtonItem.getFabBackgroundColor();
        int color = getContext().getResources().getColor(com.support.appcompat.R$color.couiGreenTintControlNormal);
        int attrColor = COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPrimary, color);
        if (fabBackgroundColor == ColorStateList.valueOf(Integer.MIN_VALUE)) {
            fabBackgroundColor = COUIStateListUtil.createColorStateList(attrColor, color);
        } else {
            setShadowColor(fabBackgroundColor.getDefaultColor());
        }
        setFabBackgroundColor(fabBackgroundColor);
        ColorStateList labelColor = cOUIFloatingButtonItem.getLabelColor();
        if (labelColor == ColorStateList.valueOf(Integer.MIN_VALUE)) {
            labelColor = ResourcesCompat.getColorStateList(getResources(), R$color.coui_floating_button_label_text_color, getContext().getTheme());
        }
        setLabelTextColor(labelColor);
        ColorStateList labelBackgroundColor = cOUIFloatingButtonItem.getLabelBackgroundColor();
        if (labelBackgroundColor == ColorStateList.valueOf(Integer.MIN_VALUE)) {
            labelBackgroundColor = COUIStateListUtil.createColorStateList(attrColor, color);
        }
        setLabelBackgroundColor(labelBackgroundColor);
        if (cOUIFloatingButtonItem.isCOUIFloatingButtonExpandEnable()) {
            childFloatingButtonTouch();
        }
        getChildFloatingButton().setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButtonLabel.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                COUIFloatingButtonLabel.this.handleOnClickFloatingButton();
            }
        });
    }

    public void setMainButtonSize(int i) {
        this.mButtonSize = i;
        if (i > 0) {
            this.mFloatingButtonPixel = i;
        } else {
            this.mFloatingButtonPixel = getResources().getDimensionPixelSize(com.support.floatingactionbutton.R$dimen.coui_floating_button_size);
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mChildFloatingButton.getLayoutParams();
        int i2 = this.mFloatingButtonPixel;
        layoutParams.width = i2;
        layoutParams.height = i2;
        this.mChildFloatingButton.setLayoutParams(layoutParams);
    }

    public void setOnActionSelectedListener(@Nullable COUIFloatingButton.OnActionSelectedListener onActionSelectedListener) {
        this.mOnActionSelectedListener = onActionSelectedListener;
        if (onActionSelectedListener != null) {
            getFloatingButtonLabelBackground().setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButtonLabel.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    COUIFloatingButtonItem floatingButtonItem = COUIFloatingButtonLabel.this.getFloatingButtonItem();
                    if (COUIFloatingButtonLabel.this.mOnActionSelectedListener != null && floatingButtonItem != null) {
                        COUIFloatingButtonLabel.this.mOnActionSelectedListener.onActionSelected(floatingButtonItem);
                    }
                }
            });
            return;
        }
        getChildFloatingButton().setOnClickListener(null);
        getFloatingButtonLabelBackground().setOnClickListener(null);
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        super.setOrientation(i);
        setChildFloatingButtonSize();
        if (i == 1) {
            setLabelEnabled(false);
        } else {
            setLabel(this.mLabelTextView.getText().toString());
        }
    }

    @Override // android.view.View
    @SuppressLint({"RestrictedApi"})
    public void setVisibility(int i) {
        super.setVisibility(i);
        getChildFloatingButton().setVisibility(i);
        if (isLabelEnabled()) {
            getFloatingButtonLabelBackground().setVisibility(i);
        }
    }

    public COUIFloatingButtonLabel(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public COUIFloatingButtonLabel(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }
}
