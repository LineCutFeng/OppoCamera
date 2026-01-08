package com.coui.appcompat.snackbar;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.aiunit.vision.ok2;
import com.oplus.aiunit.vision.slk;
import com.oplus.graphics.OplusOutline;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$style;
import com.support.snackbar.R$color;
import com.support.snackbar.R$dimen;
import com.support.snackbar.R$drawable;
import com.support.snackbar.R$id;
import com.support.snackbar.R$layout;
import com.support.snackbar.R$styleable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* loaded from: classes5.dex */
public class COUINotificationSnackBar extends COUISnackBar {
    private static final int MAX_DURATION;
    private static final int MIN_DURATION;
    private static final PathInterpolator MOVE_EASE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final int SLIDING_LIMIT_VALUE;
    private static final float SLIDING_SPEED;
    private static final int SWIPED_INDEX_X;
    private static final int SWIPED_INDEX_Y;
    private static final String TAG;
    private View.OnClickListener mButtonClickListener;
    private COUIButton mButtonTv;
    private Drawable mCloseDrawable;
    private ImageView mCloseIv;
    private View.OnClickListener mCloseIvClickListener;
    private COUISpringAnimation mCouiSpringAnimationX;
    private COUISpringAnimation mCouiSpringAnimationY;
    private int mHorizontalImageHeight;
    private int mHorizontalImageWidth;
    private int mInterceptX;
    private int mInterceptY;
    private boolean mIsSupportSmoothRoundCorner;
    private int mLastX;
    private int mLastY;
    private ImageView mNotificationIcon;
    private int mScreenWidth;
    private int mSquareImageWidth;
    private TextView mSubContentTv;
    private int mSwipedIndex;
    private int mVerticalImageHeight;
    private int mVerticalImageWidth;

    @Target({ElementType.TYPE, ElementType.PARAMETER, ElementType.FIELD})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface ImageType {
        public static final int Horizontal;
        public static final int Square;
        public static final int Vertical;
    }

    public COUINotificationSnackBar(Context context) {
        super(context);
    }

    private boolean checkSwipedFarEnoughByX() {
        if (Math.abs(getTranslationX()) > ((float) (getMeasuredWidth() / 8))) {
            return true;
        }
        return false;
    }

    private boolean checkSwipedFarEnoughByY() {
        float translationY = getTranslationY();
        if (Math.abs(translationY) <= ((float) (getMeasuredWidth() / 8)) || translationY <= 0.0f) {
            return false;
        }
        return true;
    }

    private ObjectAnimator createTranslationAnimation(View view, float f, Property<View, Float> property) {
        return ObjectAnimator.ofFloat(view, property, f);
    }

    private COUISpringAnimation getViewSpringTranslationAnimator(View view, float f, COUIDynamicAnimation.ViewProperty viewProperty) {
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(view, viewProperty, f);
        cOUISpringAnimation.getSpring().setBounce(0.0f);
        cOUISpringAnimation.getSpring().setResponse(0.35f);
        return cOUISpringAnimation;
    }

    private Animator getViewTranslationAnimator(View view, float f, int i, Property<View, Float> property) {
        ObjectAnimator createTranslationAnimation = createTranslationAnimation(view, f, property);
        createTranslationAnimation.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.snackbar.COUINotificationSnackBar.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUINotificationSnackBar.this.dismiss();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        createTranslationAnimation.setDuration((long) i);
        createTranslationAnimation.setInterpolator(MOVE_EASE_INTERPOLATOR);
        return createTranslationAnimation;
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private void initResource() {
        this.mScreenWidth = getContext().getResources().getDisplayMetrics().widthPixels;
        this.mSquareImageWidth = getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_icon_width);
        this.mHorizontalImageWidth = getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_horizontal_icon_width);
        this.mHorizontalImageHeight = getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_horizontal_icon_height);
        this.mVerticalImageWidth = getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_vertical_icon_width);
        this.mVerticalImageHeight = getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_vertical_icon_height);
        Drawable drawable = getContext().getResources().getDrawable(R$drawable.coui_menu_ic_cancel_normal, getContext().getTheme());
        this.mCloseDrawable = drawable;
        drawable.setColorFilter(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorLabelTertiary, 0), PorterDuff.Mode.SRC_IN);
    }

    public /* synthetic */ void lambda$setOnClick$0(View view) {
        View.OnClickListener onClickListener = this.mCloseIvClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(this.mCloseIv);
        }
        dismiss();
    }

    public /* synthetic */ void lambda$setOnClick$1(View view) {
        View.OnClickListener onClickListener = this.mButtonClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(this.mButtonTv);
        }
    }

    @NonNull
    public static COUINotificationSnackBar make(@NonNull View view, @NonNull String str, @NonNull String str2, int i) {
        return make(view.getContext(), view, str, str2, i);
    }

    private void setButtonText(String str) {
        if (this.mButtonTv != null && !TextUtils.isEmpty(str)) {
            this.mButtonTv.setText(str);
            this.mButtonTv.setVisibility(0);
        }
    }

    private void setCloseIcon() {
        ImageView imageView = this.mCloseIv;
        if (imageView != null) {
            imageView.setImageDrawable(this.mCloseDrawable);
            this.mCloseIv.setVisibility(0);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void setOnClick() {
        ImageView imageView = this.mCloseIv;
        if (imageView != null) {
            imageView.setOnClickListener(new ok2(this, 1));
        }
        COUIButton cOUIButton = this.mButtonTv;
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(new slk(this, 1));
        }
    }

    private void startDismissAnimationX() {
        float translationX = getTranslationX();
        int measuredWidth = getMeasuredWidth() + ((this.mScreenWidth - getMeasuredWidth()) / 2);
        float f = (float) measuredWidth;
        int abs = (int) ((f - Math.abs(translationX)) / SLIDING_SPEED);
        if (translationX < 0.0f) {
            f = (float) (-measuredWidth);
        }
        ((ObjectAnimator) getViewTranslationAnimator(this, f, abs, View.TRANSLATION_X)).start();
    }

    private void startDismissAnimationY() {
        float measuredHeight = (float) (getMeasuredHeight() + getBottom());
        ((ObjectAnimator) getViewTranslationAnimator(this, measuredHeight, (int) (measuredHeight / SLIDING_SPEED), View.TRANSLATION_Y)).start();
    }

    private void startOriginalAnimationX() {
        if (this.mCouiSpringAnimationX == null) {
            this.mCouiSpringAnimationX = getViewSpringTranslationAnimator(this, 0.0f, COUIDynamicAnimation.TRANSLATION_X);
        }
        this.mCouiSpringAnimationX.start();
    }

    private void startOriginalAnimationY() {
        if (this.mCouiSpringAnimationY == null) {
            this.mCouiSpringAnimationY = getViewSpringTranslationAnimator(this, 0.0f, COUIDynamicAnimation.TRANSLATION_Y);
        }
        this.mCouiSpringAnimationY.start();
    }

    public COUIButton getNotificationButton() {
        return this.mButtonTv;
    }

    public ViewGroup getSnackBarLayout() {
        return this.mSnackBarLayout;
    }

    public TextView getSubContentView() {
        return this.mSubContentTv;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0000 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: android.util.AttributeSet */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: android.content.res.TypedArray */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.content.res.TypedArray] */
    @Override // com.coui.appcompat.snackbar.COUISnackBar
    @SuppressLint({"LongLogTag"})
    public void initCOUISnackBar(final Context context, AttributeSet attributeSet) {
        try {
            initResource();
            View inflate = View.inflate(context, R$layout.coui_notification_snack_bar_item, this);
            this.mRootView = inflate;
            this.mSnackBarLayout = (ViewGroup) inflate.findViewById(R$id.snack_bar);
            this.mContentView = (TextView) this.mRootView.findViewById(R$id.tv_snack_bar_content);
            this.mActionView = (TextView) this.mRootView.findViewById(R$id.tv_snack_bar_action);
            this.mIconDrawableView = (ImageView) this.mRootView.findViewById(R$id.iv_snack_bar_icon);
            this.mCloseIv = (ImageView) this.mRootView.findViewById(R$id.iv_notification_snack_bar_close);
            this.mButtonTv = (COUIButton) this.mRootView.findViewById(R$id.bt_notification_snack_bar);
            this.mNotificationIcon = (ImageView) this.mRootView.findViewById(R$id.iv_notification_snack_bar_icon);
            this.mSubContentTv = (TextView) this.mRootView.findViewById(R$id.tv_snack_bar_sub_content);
            COUISnackBar.mCOUISnackBarBottomMargin = new ViewGroup.MarginLayoutParams(context, attributeSet).bottomMargin;
            setVisibility(8);
            this.mAutoDismissRunnable = new COUISnackBar.AutoDismissRunnable();
            attributeSet = context.obtainStyledAttributes(attributeSet, R$styleable.COUISnackBar, 0, 0);
            try {
                int i = R$styleable.COUISnackBar_defaultSnackBarContentText;
                if (attributeSet.getString(i) != null) {
                    setContentText(attributeSet.getString(i));
                    setDuration(attributeSet.getInt(R$styleable.COUISnackBar_snackBarDisappearTime, 0));
                }
            } catch (Exception e) {
                Log.e(TAG, "Failure setting COUINotificationSnackBar " + e.getMessage());
            }
            this.mIsSupportSmoothRoundCorner = RoundCornerUtil.isVersionSupport();
            AnonymousClass1 r6 = new ViewOutlineProvider() { // from class: com.coui.appcompat.snackbar.COUINotificationSnackBar.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    if (COUINotificationSnackBar.this.mIsSupportSmoothRoundCorner) {
                        int attrDimens = COUIContextUtil.getAttrDimens(context, R$attr.couiRoundCornerLRadius);
                        new OplusOutline(outline).setSmoothRoundRect(0, 0, view.getWidth(), view.getHeight(), (float) attrDimens, COUIContextUtil.getAttrFloat(context, R$attr.couiRoundCornerLWeight));
                        return;
                    }
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (float) COUIContextUtil.getAttrDimens(context, R$attr.couiRoundCornerL));
                }
            };
            setOnClick();
            this.mSnackBarLayout.setOutlineProvider(r6);
            this.mSnackBarLayout.setClipToOutline(true);
            ShadowUtils.setElevationToView(this.mSnackBarLayout, 2, COUIContextUtil.getAttrDimens(context, R$attr.couiRoundCornerL), context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_four), getContext().getResources().getColor(R$color.coui_snack_bar_background_shadow_color));
        } finally {
            attributeSet.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int rawY = (int) motionEvent.getRawY();
        int rawX = (int) motionEvent.getRawX();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mInterceptX = rawX;
            this.mInterceptY = rawY;
            return false;
        } else if (action != 2) {
            return false;
        } else {
            this.mLastX = rawX;
            this.mLastY = rawY;
            if (Math.abs(rawX - this.mInterceptX) <= 0 && Math.abs(this.mLastY - this.mInterceptY) <= 0) {
                return false;
            }
            this.mSwipedIndex = -1;
            return true;
        }
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar, android.widget.RelativeLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.isAdjustLayout = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r4 != 3) goto L_0x0085;
     */
    @Override // com.coui.appcompat.snackbar.COUISnackBar, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            float r0 = r10.getRawX()
            int r0 = (int) r0
            float r1 = r10.getRawY()
            int r1 = (int) r1
            int r2 = r9.mLastX
            int r2 = r0 - r2
            int r3 = r9.mLastY
            int r3 = r1 - r3
            int r4 = r10.getAction()
            r5 = -1
            if (r4 == 0) goto L_0x0083
            r6 = 1
            if (r4 == r6) goto L_0x0063
            r7 = 2
            if (r4 == r7) goto L_0x0023
            r2 = 3
            if (r4 == r2) goto L_0x0063
            goto L_0x0085
        L_0x0023:
            int r4 = r9.mSwipedIndex
            if (r4 != r5) goto L_0x0038
            if (r2 != 0) goto L_0x002b
            if (r3 == 0) goto L_0x0038
        L_0x002b:
            int r4 = java.lang.Math.abs(r2)
            int r8 = java.lang.Math.abs(r3)
            if (r4 <= r8) goto L_0x0036
            r7 = r6
        L_0x0036:
            r9.mSwipedIndex = r7
        L_0x0038:
            int r4 = r9.mSwipedIndex
            if (r4 == r5) goto L_0x0085
            if (r4 != r6) goto L_0x0048
            float r3 = r9.getTranslationX()
            float r2 = (float) r2
            float r3 = r3 + r2
            r9.setTranslationX(r3)
            goto L_0x0085
        L_0x0048:
            float r2 = r9.getTranslationY()
            float r3 = (float) r3
            float r2 = r2 + r3
            int r3 = r9.getMeasuredWidth()
            int r3 = r3 / 8
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 >= 0) goto L_0x005f
            int r3 = -r3
            float r3 = (float) r3
            float r2 = java.lang.Math.max(r3, r2)
        L_0x005f:
            r9.setTranslationY(r2)
            goto L_0x0085
        L_0x0063:
            int r2 = r9.mSwipedIndex
            if (r2 != r6) goto L_0x0075
            boolean r2 = r9.checkSwipedFarEnoughByX()
            if (r2 == 0) goto L_0x0071
            r9.startDismissAnimationX()
            goto L_0x0085
        L_0x0071:
            r9.startOriginalAnimationX()
            goto L_0x0085
        L_0x0075:
            boolean r2 = r9.checkSwipedFarEnoughByY()
            if (r2 == 0) goto L_0x007f
            r9.startDismissAnimationY()
            goto L_0x0085
        L_0x007f:
            r9.startOriginalAnimationY()
            goto L_0x0085
        L_0x0083:
            r9.mSwipedIndex = r5
        L_0x0085:
            r9.mLastX = r0
            r9.mLastY = r1
            boolean r9 = super.onTouchEvent(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.snackbar.COUINotificationSnackBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setButtonClickListener(View.OnClickListener onClickListener) {
        this.mButtonClickListener = onClickListener;
    }

    public void setCloseButtonClickListener(View.OnClickListener onClickListener) {
        this.mCloseIvClickListener = onClickListener;
    }

    public void setNotificationIcon(Drawable drawable, int i) {
        ImageView imageView = this.mNotificationIcon;
        if (imageView != null && drawable != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (i == 0) {
                int i2 = this.mSquareImageWidth;
                layoutParams.width = i2;
                layoutParams.height = i2;
            } else if (i == 1) {
                layoutParams.width = this.mVerticalImageWidth;
                layoutParams.height = this.mVerticalImageHeight;
            } else if (i == 2) {
                layoutParams.width = this.mHorizontalImageWidth;
                layoutParams.height = this.mHorizontalImageHeight;
            }
            this.mNotificationIcon.setLayoutParams(layoutParams);
            this.mNotificationIcon.setImageDrawable(drawable);
            this.mNotificationIcon.setVisibility(0);
        }
    }

    public void setSubContent(String str) {
        if (this.mSubContentTv != null && !TextUtils.isEmpty(str)) {
            this.mSubContentTv.setText(str);
            this.mSubContentTv.setVisibility(0);
        }
    }

    public COUINotificationSnackBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @NonNull
    public static COUINotificationSnackBar make(Context context, @NonNull View view, @NonNull String str, @NonNull String str2, int i) {
        return make(context, view, str, str2, i, context.getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_margin_bottom));
    }

    @NonNull
    public static COUINotificationSnackBar make(@NonNull View view, @NonNull String str, @NonNull String str2, int i, int i2) {
        return make(view.getContext(), view, str, str2, i, i2);
    }

    @NonNull
    public static COUINotificationSnackBar make(Context context, @NonNull View view, @NonNull String str, @NonNull String str2, int i, int i2) {
        ViewGroup findSuitableParent = COUISnackBar.findSuitableParent(view);
        if (findSuitableParent == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        } else if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("Content text and button text can not be empty");
        } else {
            int min = Math.min(Math.max(i, 4000), 10000);
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R$attr.couiColorSurfaceTop, typedValue, true) || !context.getTheme().resolveAttribute(R$attr.couiColorPrimaryNeutral, typedValue, true)) {
                context = new ContextThemeWrapper(context, R$style.Theme_COUI_Main);
            }
            COUINotificationSnackBar cOUINotificationSnackBar = (COUINotificationSnackBar) LayoutInflater.from(context).inflate(R$layout.coui_notification_snack_bar_show_layout, findSuitableParent, false);
            cOUINotificationSnackBar.setContentText(str);
            cOUINotificationSnackBar.setDuration(min);
            cOUINotificationSnackBar.setParent(findSuitableParent);
            cOUINotificationSnackBar.setButtonText(str2);
            cOUINotificationSnackBar.setCloseIcon();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUINotificationSnackBar.getLayoutParams();
            marginLayoutParams.bottomMargin = i2;
            cOUINotificationSnackBar.setTranslationY((float) (cOUINotificationSnackBar.getHeight() + i2));
            boolean z = false;
            for (int i3 = 0; i3 < findSuitableParent.getChildCount(); i3++) {
                if (findSuitableParent.getChildAt(i3) instanceof COUISnackBar) {
                    z = findSuitableParent.getChildAt(i3).getVisibility() != 8;
                }
            }
            if (!z) {
                findSuitableParent.addView(cOUINotificationSnackBar, marginLayoutParams);
            }
            return cOUINotificationSnackBar;
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void setNotificationIcon(int i, int i2) {
        setNotificationIcon(getResources().getDrawable(i, getContext().getTheme()), i2);
    }
}
