package com.coui.appcompat.chip;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.log.COUILog;
import com.oplus.aiunit.vision.ak2;
import com.oplus.aiunit.vision.yj2;
import com.oplus.aiunit.vision.zj2;
import com.support.chip.R$attr;
import com.support.chip.R$dimen;
import com.support.chip.R$drawable;
import com.support.chip.R$id;
import com.support.chip.R$style;
import com.support.chip.R$styleable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes5.dex */
public class COUIChipGroup extends ViewGroup {
    private static final boolean DEBUG;
    private static final float DEFAULT_CHIP_GROUP_HEIGHT_CHANG_ANIMATION_BOUNCE = 0.0f;
    private static final float DEFAULT_CHIP_GROUP_HEIGHT_CHANG_ANIMATION_RESPONSE = 0.35f;
    private static final int DEFAULT_MINIMUM_COLLAPSED_MAX_ROWS = 3;
    private static final int DEF_STYLE_RES;
    private static final int INVALID_COLOR = Integer.MAX_VALUE;
    private static final int INVALID_TINT = Integer.MAX_VALUE;
    private static final String TAG = "COUIChipGroup";
    private int mAnimatingHeight;
    private int mAnimatingWidth;
    private final COUICheckableGroup<COUIChip> mCheckableGroup;
    private ChipGroupLayoutAnimationCallback mChipGroupLayoutAnimationCallback;
    private int mChipSpacingHorizontal;
    private int mChipSpacingVertical;
    private final ArrayList<COUIChip> mChips;
    private final ArrayList<COUIChip> mChipsPendingToHide;
    private final ArrayList<COUIChip> mChipsPendingToShow;
    private int mCollapsableButtonBackgroundColor;
    private int mCollapsableButtonIconTint;
    private final int mCollapsableButtonSize;
    private COUIChip mCollapseChip;
    private int mCollapsedMaxRows;
    private int mDefaultCheckedId;
    private final int[] mDrawableSize;
    private COUIEditText mEdittext;
    private int mEdittextHeight;
    private boolean mEdittextNewLine;
    private COUIChip mExpandChip;
    private int mFinalHeight;
    private int mFinalItemIndexWhenCollapsed;
    private int mFinalWidth;
    private COUISpringAnimation mGroupHeightChangeAnimation;
    private COUISpringAnimation mGroupWidthChangeAnimation;
    private final HashSet<COUIChip> mHiddenChips;
    private boolean mIsCollapsable;
    private boolean mIsCollapseChipAttached;
    private boolean mIsCollapsed;
    private boolean mIsExpandChipAttached;
    @Nullable
    private OnCheckedStateChangeListener mOnCheckedStateChangeListener;
    private OnChipGroupCollapsableButtonClickListener mOnChipGroupCollapsableButtonClickListener;
    @NonNull
    private final PassThroughHierarchyChangeListener mPassThroughListener;
    private int mRowCount;
    private boolean mShowEdittext;
    private boolean mSingleLine;
    private boolean mSuppressHeightChange;
    private boolean mSuppressWidthChange;
    private ArrayList<View> mTransitioningViews;

    /* loaded from: classes5.dex */
    public interface IChipGroupAnimator {
        public static final float DEFAULT_CHIP_ALPHA_SPRING_ANIMATION_RESPONSE = 0.2f;
        public static final float DEFAULT_CHIP_SCALE_START = 0.8f;
        public static final float DEFAULT_CHIP_SPRING_ANIMATION_BOUNCE = 0.0f;
        public static final float DEFAULT_CHIP_SPRING_ANIMATION_RANGE = 10000.0f;
        public static final float DEFAULT_CHIP_SPRING_ANIMATION_RESPONSE = 0.3f;

        void bindController(COUIChipGroup cOUIChipGroup);

        void forceFinishAllAnimation();

        void getDrawingBounds(RectF rectF);

        boolean isChipAnimationRunning();

        void resetChipGroupAnimations();

        void unbindController();

        void updateAttachState(boolean z, boolean z2);

        void updateChipRealBounds(int i, int i2, int i3, int i4);
    }

    /* loaded from: classes5.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    /* loaded from: classes5.dex */
    public interface OnCheckedStateChangeListener {
        void onCheckedChanged(@NonNull COUIChipGroup cOUIChipGroup, @NonNull List<Integer> list);
    }

    /* loaded from: classes5.dex */
    public class PassThroughHierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {
        private ViewGroup.OnHierarchyChangeListener mOnHierarchyChangeListener;

        private PassThroughHierarchyChangeListener() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            COUIChipGroup cOUIChipGroup = COUIChipGroup.this;
            if (view == cOUIChipGroup && (view2 instanceof COUIChip) && view2 != cOUIChipGroup.mCollapseChip && view2 != COUIChipGroup.this.mExpandChip) {
                if (view2.getId() == -1) {
                    view2.setId(ViewCompat.generateViewId());
                }
                COUIChipGroup.this.mCheckableGroup.addCheckable((COUIChip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.mOnHierarchyChangeListener;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            COUIChipGroup cOUIChipGroup = COUIChipGroup.this;
            if (view == cOUIChipGroup && (view2 instanceof COUIChip) && view2 != cOUIChipGroup.mCollapseChip && view2 != COUIChipGroup.this.mExpandChip) {
                COUIChipGroup.this.mCheckableGroup.removeCheckable((COUIChip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.mOnHierarchyChangeListener;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        DEBUG = z;
        DEF_STYLE_RES = R$style.Widget_COUI_COUIChipGroup;
    }

    public COUIChipGroup(Context context) {
        this(context, null);
    }

    private void collapse() {
        String str;
        boolean z = this.mIsCollapsable;
        if (!z || this.mIsCollapsed) {
            if (z) {
                str = "Already collapse!";
            } else {
                str = "Not collapsable!";
            }
            COUILog.w(TAG, "ChipGroup can not collapse: ".concat(str));
            return;
        }
        performCollapseButtonClick();
    }

    private COUIChip createCollapsableChip(boolean z) {
        int i;
        int i2;
        View.OnClickListener onClickListener;
        int i3;
        COUIChip cOUIChip = new COUIChip(getContext(), null, R$attr.couiChipStyle, R$style.Widget_COUI_Chip_Suggestion_Collapsable);
        if (z) {
            i = R$id.coui_chip_group_collapse_button;
        } else {
            i = R$id.coui_chip_group_expand_button;
        }
        cOUIChip.setId(i);
        Resources resources = getResources();
        if (z) {
            i2 = R$drawable.ic_chip_collapse;
        } else {
            i2 = R$drawable.ic_chip_expand;
        }
        Drawable drawable = ResourcesCompat.getDrawable(resources, i2, getContext().getTheme());
        if (!(drawable == null || (i3 = this.mCollapsableButtonIconTint) == Integer.MAX_VALUE)) {
            drawable.setColorFilter(i3, PorterDuff.Mode.SRC_IN);
        }
        int i4 = this.mCollapsableButtonBackgroundColor;
        if (i4 != Integer.MAX_VALUE) {
            cOUIChip.setUncheckedBackgroundColor(i4);
        }
        cOUIChip.setChipIcon(drawable);
        cOUIChip.setChipIconVisible(true);
        cOUIChip.bindController(this);
        if (z) {
            onClickListener = new zj2(this, 0);
        } else {
            onClickListener = new ak2(this, 0);
        }
        cOUIChip.setOnClickListener(onClickListener);
        return cOUIChip;
    }

    private void endChipTransition(COUIChip cOUIChip) {
        if (this.mTransitioningViews == null) {
            this.mTransitioningViews = new ArrayList<>();
        }
        this.mTransitioningViews.remove(cOUIChip);
        endViewTransition(cOUIChip);
    }

    private void expand() {
        String str;
        boolean z = this.mIsCollapsable;
        if (!z || !this.mIsCollapsed) {
            if (z) {
                str = "Already expanded!";
            } else {
                str = "Not collapsable!";
            }
            COUILog.w(TAG, "ChipGroup can not expand: ".concat(str));
            return;
        }
        performExpandButtonClick();
    }

    /* access modifiers changed from: private */
    public float getAnimatingHeight() {
        return (float) this.mAnimatingHeight;
    }

    /* access modifiers changed from: private */
    public float getAnimatingWidth() {
        return (float) this.mAnimatingWidth;
    }

    private int getChildMeasuredWidth(View view) {
        if (!(view instanceof COUIChip)) {
            return view.getMeasuredWidth();
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.width >= 0) {
            return view.getMeasuredWidth();
        }
        COUIChipDrawable chipDrawable = ((COUIChip) view).getChipDrawable();
        if (chipDrawable != null) {
            chipDrawable.getDeterminateChipSize(this.mDrawableSize);
        }
        return this.mDrawableSize[0];
    }

    private static int getMeasuredDimension(int i, int i2, int i3) {
        if (i2 == Integer.MIN_VALUE) {
            return Math.min(i3, i);
        }
        if (i2 != 1073741824) {
            return i3;
        }
        return i;
    }

    private int getRtlCoefficient() {
        if (isRtl()) {
            return -1;
        }
        return 1;
    }

    private boolean hideChip(COUIChip cOUIChip) {
        if ((cOUIChip != this.mCollapseChip || !this.mIsCollapseChipAttached) && ((cOUIChip != this.mExpandChip || !this.mIsExpandChipAttached) && !this.mHiddenChips.add(cOUIChip))) {
            return false;
        }
        startChipTransition(cOUIChip);
        removeViewInLayout(cOUIChip);
        return true;
    }

    private int indexInChildren(int i) {
        if (!this.mIsCollapsable || !this.mIsCollapsed || this.mHiddenChips.isEmpty()) {
            return i;
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < getChildCount()) {
            while (i3 < this.mChips.size() && this.mChips.get(i3) != getChildAt(i2)) {
                i3++;
            }
            if (i3 == this.mChips.size()) {
                return i3;
            }
            if (i3 >= i) {
                break;
            }
            i2++;
        }
        if (i3 != i) {
            COUILog.w(TAG, "addView index changed from " + i + " to " + i3);
        }
        return i3;
    }

    private void initAnimation() {
        AnonymousClass1 r0 = new FloatPropertyCompat<COUIChipGroup>("ChipGroupAnimatorImpl") { // from class: com.coui.appcompat.chip.COUIChipGroup.1
            public float getValue(COUIChipGroup cOUIChipGroup) {
                return cOUIChipGroup.getAnimatingHeight();
            }

            public void setValue(COUIChipGroup cOUIChipGroup, float f) {
                cOUIChipGroup.setAnimatingHeight(f);
            }
        };
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setResponse(0.35f);
        cOUISpringForce.setBounce(0.0f);
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this, r0);
        this.mGroupHeightChangeAnimation = cOUISpringAnimation;
        cOUISpringAnimation.setSpring(cOUISpringForce);
        this.mGroupHeightChangeAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.bk2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                COUIChipGroup.this.lambda$initAnimation$1(cOUIDynamicAnimation, z, f, f2);
            }
        });
        AnonymousClass2 r02 = new FloatPropertyCompat<COUIChipGroup>("ChipGroupAnimatorImpl") { // from class: com.coui.appcompat.chip.COUIChipGroup.2
            public float getValue(COUIChipGroup cOUIChipGroup) {
                return cOUIChipGroup.getAnimatingWidth();
            }

            public void setValue(COUIChipGroup cOUIChipGroup, float f) {
                cOUIChipGroup.setAnimatingWidth(f);
            }
        };
        COUISpringForce cOUISpringForce2 = new COUISpringForce();
        cOUISpringForce2.setResponse(0.35f);
        cOUISpringForce2.setBounce(0.0f);
        COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(this, r02);
        this.mGroupWidthChangeAnimation = cOUISpringAnimation2;
        cOUISpringAnimation2.setSpring(cOUISpringForce2);
        this.mGroupWidthChangeAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.ck2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                COUIChipGroup.this.lambda$initAnimation$2(cOUIDynamicAnimation, z, f, f2);
            }
        });
    }

    private boolean isChipExceedCurrentLine(int i, int i2, int i3, View view, View view2) {
        if (view == view2) {
            if (i + getChildMeasuredWidth(view) <= i3) {
                return true;
            }
            return false;
        } else if (i + getChildMeasuredWidth(view) + i2 + this.mChipSpacingHorizontal + this.mCollapsableButtonSize <= i3) {
            return true;
        } else {
            return false;
        }
    }

    private boolean isRtl() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$createCollapsableChip$3(View view) {
        performCollapseButtonClick();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$createCollapsableChip$4(View view) {
        performExpandButtonClick();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initAnimation$1(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (getAnimatingHeight() != ((float) getHeight())) {
            this.mSuppressHeightChange = true;
            ChipGroupLayoutAnimationCallback chipGroupLayoutAnimationCallback = this.mChipGroupLayoutAnimationCallback;
            if (chipGroupLayoutAnimationCallback != null) {
                chipGroupLayoutAnimationCallback.onAnimatingHeightUpdate(this.mAnimatingHeight, this.mFinalHeight, 0);
            }
            requestLayout();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initAnimation$2(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (getAnimatingWidth() != ((float) getWidth())) {
            this.mSuppressWidthChange = true;
            ChipGroupLayoutAnimationCallback chipGroupLayoutAnimationCallback = this.mChipGroupLayoutAnimationCallback;
            if (chipGroupLayoutAnimationCallback != null) {
                chipGroupLayoutAnimationCallback.onAnimatingWidthUpdate(this.mAnimatingWidth, this.mFinalWidth, 0);
            }
            requestLayout();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Set set) {
        OnCheckedStateChangeListener onCheckedStateChangeListener = this.mOnCheckedStateChangeListener;
        if (onCheckedStateChangeListener != null) {
            onCheckedStateChangeListener.onCheckedChanged(this, this.mCheckableGroup.getCheckedIdsSortedByChildOrder(this));
        }
    }

    private void loadFromAttributes(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.COUIChipGroup, i, i2);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChipGroup_chipSpacing, 0);
        setChipSpacingVertical(obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChipGroup_chipSpacingVertical, dimensionPixelSize));
        setChipSpacingHorizontal(obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChipGroup_chipSpacingHorizontal, dimensionPixelSize));
        setSingleLine(obtainStyledAttributes.getBoolean(R$styleable.COUIChipGroup_singleLine, false));
        setSingleSelection(obtainStyledAttributes.getBoolean(R$styleable.COUIChipGroup_singleSelection, false));
        setSelectionRequired(obtainStyledAttributes.getBoolean(R$styleable.COUIChipGroup_selectionRequired, false));
        this.mDefaultCheckedId = obtainStyledAttributes.getResourceId(R$styleable.COUIChipGroup_checkedChip, -1);
        setIsCollapsable(obtainStyledAttributes.getBoolean(R$styleable.COUIChipGroup_isCollapsable, false));
        setIsCollapsed(obtainStyledAttributes.getBoolean(R$styleable.COUIChipGroup_isCollapsed, false));
        setCollapsedMaxRows(obtainStyledAttributes.getInteger(R$styleable.COUIChipGroup_collapsedMaxRows, 3));
        obtainStyledAttributes.recycle();
    }

    private void performCollapseButtonClick() {
        this.mIsCollapsed = true;
        OnChipGroupCollapsableButtonClickListener onChipGroupCollapsableButtonClickListener = this.mOnChipGroupCollapsableButtonClickListener;
        if (onChipGroupCollapsableButtonClickListener != null) {
            onChipGroupCollapsableButtonClickListener.onCollapseButtonClicked();
        }
        requestLayout();
    }

    private void performExpandButtonClick() {
        this.mIsCollapsed = false;
        OnChipGroupCollapsableButtonClickListener onChipGroupCollapsableButtonClickListener = this.mOnChipGroupCollapsableButtonClickListener;
        if (onChipGroupCollapsableButtonClickListener != null) {
            onChipGroupCollapsableButtonClickListener.onExpandButtonClicked();
        }
        requestLayout();
    }

    private void removeChipInternal(COUIChip cOUIChip, boolean z) {
        if (cOUIChip != null) {
            this.mChips.remove(cOUIChip);
            if (this.mHiddenChips.contains(cOUIChip)) {
                this.mHiddenChips.remove(cOUIChip);
                return;
            }
            if (z) {
                startChipTransition(cOUIChip);
            }
            cOUIChip.updateAttachState(false, z);
            removeView(cOUIChip);
        }
    }

    /* access modifiers changed from: private */
    public void setAnimatingHeight(float f) {
        int i = (int) f;
        this.mAnimatingHeight = i;
        ChipGroupLayoutAnimationCallback chipGroupLayoutAnimationCallback = this.mChipGroupLayoutAnimationCallback;
        if (chipGroupLayoutAnimationCallback != null) {
            chipGroupLayoutAnimationCallback.onAnimatingHeightUpdate(i, this.mFinalHeight, i - Math.max(i, getHeight()));
        }
        invalidate();
    }

    /* access modifiers changed from: private */
    public void setAnimatingWidth(float f) {
        int i = (int) f;
        this.mAnimatingWidth = i;
        ChipGroupLayoutAnimationCallback chipGroupLayoutAnimationCallback = this.mChipGroupLayoutAnimationCallback;
        if (chipGroupLayoutAnimationCallback != null) {
            int i2 = this.mFinalWidth;
            int rtlCoefficient = getRtlCoefficient();
            int i3 = this.mAnimatingWidth;
            chipGroupLayoutAnimationCallback.onAnimatingWidthUpdate(i, i2, (i3 - Math.max(i3, getWidth())) * rtlCoefficient);
        }
        invalidate();
    }

    private boolean showChip(COUIChip cOUIChip, int i, ViewGroup.LayoutParams layoutParams) {
        if ((cOUIChip != this.mCollapseChip || this.mIsCollapseChipAttached) && ((cOUIChip != this.mExpandChip || this.mIsExpandChipAttached) && !this.mHiddenChips.remove(cOUIChip))) {
            return false;
        }
        endChipTransition(cOUIChip);
        addViewInLayout(cOUIChip, i, layoutParams, true);
        return true;
    }

    private void startChipTransition(COUIChip cOUIChip) {
        if (this.mTransitioningViews == null) {
            this.mTransitioningViews = new ArrayList<>();
        }
        if (!this.mTransitioningViews.contains(cOUIChip)) {
            this.mTransitioningViews.add(cOUIChip);
            startViewTransition(cOUIChip);
        }
    }

    private void updateBounds(COUIChip cOUIChip) {
        if (cOUIChip != null) {
            cOUIChip.updateChipRealBounds(cOUIChip.getLeft(), cOUIChip.getTop(), cOUIChip.getRight(), cOUIChip.getBottom());
        }
    }

    public void addChip(COUIChip cOUIChip) {
        addChip(cOUIChip, true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        COUIEditText cOUIEditText;
        if (this.mShowEdittext && view == (cOUIEditText = this.mEdittext)) {
            super.addView(cOUIEditText, i, layoutParams);
        }
        if (!(view instanceof COUIChip)) {
            COUILog.e(TAG, "Child must be a COUIChip!");
        } else if (this.mChips.contains(view)) {
            COUILog.e(TAG, "addView: chip already exists!");
        } else {
            if (i > this.mChips.size() || i < 0) {
                i = this.mChips.size();
            }
            COUIChip cOUIChip = (COUIChip) view;
            this.mChips.add(i, cOUIChip);
            cOUIChip.bindController(this);
            if (this.mHiddenChips.contains(view)) {
                i = indexInChildren(i);
            }
            int i2 = this.mFinalItemIndexWhenCollapsed;
            if (i2 == -1 || i <= i2) {
                super.addView(view, i, layoutParams);
                if (this.mShowEdittext) {
                    bringChildToFront(this.mEdittext);
                    return;
                }
                return;
            }
            this.mHiddenChips.add(cOUIChip);
            view.setLayoutParams(layoutParams);
        }
    }

    public void check(@IdRes int i) {
        this.mCheckableGroup.check(i);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!super.checkLayoutParams(layoutParams) || !(layoutParams instanceof LayoutParams)) {
            return false;
        }
        return true;
    }

    public void clearCheck() {
        this.mCheckableGroup.clearCheck();
    }

    public ViewGroup.LayoutParams generateCollapsableChipLayoutParams() {
        int i = this.mCollapsableButtonSize;
        return new LayoutParams(i, i);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.mCheckableGroup.getSingleCheckedId();
    }

    @NonNull
    public List<Integer> getCheckedChipIds() {
        return this.mCheckableGroup.getCheckedIdsSortedByChildOrder(this);
    }

    public COUIChip getChipAt(int i) {
        return this.mChips.get(i);
    }

    public int getChipCount() {
        return this.mChips.size();
    }

    public int getChipSpacingHorizontal() {
        return this.mChipSpacingHorizontal;
    }

    public int getChipSpacingVertical() {
        return this.mChipSpacingVertical;
    }

    public int getCollapsedMaxRows() {
        return this.mCollapsedMaxRows;
    }

    @Nullable
    public EditText getEdittext() {
        return this.mEdittext;
    }

    public int getRowCount() {
        return this.mRowCount;
    }

    public int getRowIndex(@NonNull View view) {
        Object tag = view.getTag(R$id.row_index_key);
        if (!(tag instanceof Integer)) {
            return -1;
        }
        return ((Integer) tag).intValue();
    }

    public int indexOfChips(COUIChip cOUIChip) {
        return this.mChips.indexOf(cOUIChip);
    }

    public boolean isChipHidden(COUIChip cOUIChip) {
        if (!this.mChips.contains(cOUIChip)) {
            return false;
        }
        return this.mHiddenChips.contains(cOUIChip);
    }

    public boolean isCollapsable() {
        return this.mIsCollapsable;
    }

    public boolean isCollapsed() {
        if (!this.mIsCollapsable || !this.mIsCollapsed) {
            return false;
        }
        return true;
    }

    public boolean isSelectionRequired() {
        return this.mCheckableGroup.isSelectionRequired();
    }

    public boolean isSingleLine() {
        return this.mSingleLine;
    }

    public boolean isSingleSelection() {
        return this.mCheckableGroup.isSingleSelection();
    }

    public void onChipHideAnimationEnd(IChipGroupAnimator iChipGroupAnimator) {
        if (iChipGroupAnimator instanceof COUIChip) {
            endChipTransition((COUIChip) iChipGroupAnimator);
            iChipGroupAnimator.forceFinishAllAnimation();
            if (!this.mChips.contains(iChipGroupAnimator)) {
                iChipGroupAnimator.unbindController();
            }
        }
    }

    public void onChipShowAnimationEnd(IChipGroupAnimator iChipGroupAnimator) {
        if (!iChipGroupAnimator.isChipAnimationRunning() && (iChipGroupAnimator instanceof COUIChip)) {
            endChipTransition((COUIChip) iChipGroupAnimator);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i = this.mDefaultCheckedId;
        if (i != -1) {
            this.mCheckableGroup.check(i);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        int i2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat wrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
        if (isSingleLine()) {
            i = getChipCount();
        } else {
            i = -1;
        }
        int rowCount = getRowCount();
        if (isSingleSelection()) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        wrap.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(rowCount, i, false, i2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        this.mSuppressHeightChange = false;
        this.mSuppressWidthChange = false;
        if (getChildCount() == 0) {
            this.mRowCount = 0;
        } else {
            this.mRowCount = 1;
        }
        if (ViewCompat.getLayoutDirection(this) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList<COUIChip> arrayList = this.mChipsPendingToShow;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<COUIChip> it = this.mChipsPendingToShow.iterator();
            while (it.hasNext()) {
                COUIChip next = it.next();
                if (!showChip(next, indexOfChips(next), next.getLayoutParams())) {
                    it.remove();
                }
            }
        }
        ArrayList<COUIChip> arrayList2 = this.mChipsPendingToHide;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<COUIChip> it2 = this.mChipsPendingToHide.iterator();
            while (it2.hasNext()) {
                COUIChip next2 = it2.next();
                if (z2) {
                    next2.layout(next2.getRight() - getChildMeasuredWidth(next2), next2.getTop(), next2.getRight(), next2.getBottom());
                } else {
                    next2.layout(next2.getLeft(), next2.getTop(), next2.getLeft() + getChildMeasuredWidth(next2), next2.getBottom());
                }
                if (!hideChip(next2)) {
                    it2.remove();
                }
            }
        }
        if (z2) {
            i5 = getPaddingRight();
        } else {
            i5 = getPaddingLeft();
        }
        if (z2) {
            i6 = getPaddingLeft();
        } else {
            i6 = getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int i10 = (i3 - i) - i6;
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = i5;
        int i13 = paddingTop;
        while (i11 < childCount) {
            View childAt = getChildAt(i11);
            if (childAt != this.mEdittext) {
                if (childAt.getVisibility() == 8) {
                    childAt.setTag(R$id.row_index_key, -1);
                } else {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof LayoutParams) {
                        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                        i7 = MarginLayoutParamsCompat.getMarginStart(layoutParams2);
                        i8 = MarginLayoutParamsCompat.getMarginEnd(layoutParams2);
                    } else {
                        i8 = i9;
                        i7 = i8;
                    }
                    int childMeasuredWidth = i12 + i7 + getChildMeasuredWidth(childAt);
                    if (!isSingleLine() && childMeasuredWidth > i10) {
                        paddingTop = this.mChipSpacingVertical + i13;
                        this.mRowCount++;
                        i12 = i5;
                    }
                    childAt.setTag(R$id.row_index_key, Integer.valueOf(this.mRowCount - 1));
                    int i14 = i12 + i7;
                    int measuredWidth = childAt.getMeasuredWidth() + i14;
                    int measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                    if (z2) {
                        childAt.layout(i10 - measuredWidth, paddingTop, (i10 - i12) - i7, measuredHeight);
                    } else {
                        childAt.layout(i14, paddingTop, measuredWidth, measuredHeight);
                    }
                    if (childAt instanceof COUIChip) {
                        updateBounds((COUIChip) childAt);
                    }
                    i12 += i7 + i8 + getChildMeasuredWidth(childAt) + this.mChipSpacingHorizontal;
                    i13 = measuredHeight;
                }
            }
            i11++;
            i9 = 0;
        }
        if (this.mIsCollapsable && this.mCollapsableButtonSize + i12 > i10) {
            this.mRowCount++;
        }
        if (this.mShowEdittext) {
            if (!z2) {
                if (this.mEdittextNewLine) {
                    COUIEditText cOUIEditText = this.mEdittext;
                    cOUIEditText.layout(i5, this.mChipSpacingVertical + i13, cOUIEditText.getMeasuredWidth() + i5, this.mEdittext.getMeasuredHeight() + i13 + this.mChipSpacingVertical);
                } else {
                    COUIEditText cOUIEditText2 = this.mEdittext;
                    cOUIEditText2.layout(i12, paddingTop, cOUIEditText2.getMeasuredWidth() + i12, this.mEdittext.getMeasuredHeight() + paddingTop);
                }
                COUIEditText cOUIEditText3 = this.mEdittext;
                ((COUIChipGroupEditText) cOUIEditText3).updateChipRealBounds(cOUIEditText3.getLeft(), this.mEdittext.getTop(), this.mEdittext.getRight(), this.mEdittext.getBottom());
            } else if (this.mEdittextNewLine) {
                COUIEditText cOUIEditText4 = this.mEdittext;
                cOUIEditText4.layout(i6, i13 + this.mChipSpacingVertical, i6 - cOUIEditText4.getMeasuredWidth(), this.mEdittext.getMeasuredHeight() + paddingTop);
            } else {
                COUIEditText cOUIEditText5 = this.mEdittext;
                int i15 = i10 - i12;
                cOUIEditText5.layout(i15, paddingTop, cOUIEditText5.getMeasuredWidth() + i15, this.mEdittext.getMeasuredHeight() + paddingTop);
            }
        }
        ArrayList<COUIChip> arrayList3 = this.mChipsPendingToShow;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator<COUIChip> it3 = this.mChipsPendingToShow.iterator();
            while (it3.hasNext()) {
                it3.next().updateAttachState(true, true);
            }
            this.mChipsPendingToShow.clear();
        }
        ArrayList<COUIChip> arrayList4 = this.mChipsPendingToHide;
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            Iterator<COUIChip> it4 = this.mChipsPendingToHide.iterator();
            while (it4.hasNext()) {
                it4.next().updateAttachState(false, true);
            }
            this.mChipsPendingToHide.clear();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:144:0x0379  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x037b  */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r29, int r30) {
        /*
        // Method dump skipped, instructions count: 1094
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.chip.COUIChipGroup.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view == this.mCollapseChip) {
            this.mIsCollapseChipAttached = true;
        }
        if (view == this.mExpandChip) {
            this.mIsExpandChipAttached = true;
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((view instanceof COUIChip) && !this.mHiddenChips.contains(view)) {
            this.mChips.remove(view);
        }
        if (view == this.mCollapseChip) {
            this.mIsCollapseChipAttached = false;
        }
        if (view == this.mExpandChip) {
            this.mIsExpandChipAttached = false;
        }
    }

    public void removeAllChips() {
        removeAllChips(true);
    }

    public void removeChip(COUIChip cOUIChip) {
        removeChip(cOUIChip, true);
    }

    public void setChipGroupLayoutAnimationCallback(ChipGroupLayoutAnimationCallback chipGroupLayoutAnimationCallback) {
        this.mChipGroupLayoutAnimationCallback = chipGroupLayoutAnimationCallback;
    }

    public void setChipSpacing(@Dimension int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingHorizontal(@Dimension int i) {
        if (this.mChipSpacingHorizontal != i) {
            this.mChipSpacingHorizontal = i;
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(@DimenRes int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingResource(@DimenRes int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingVertical(@Dimension int i) {
        if (this.mChipSpacingVertical != i) {
            this.mChipSpacingVertical = i;
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(@DimenRes int i) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i));
    }

    public void setCollapsableButtonBackgroundColor(@ColorInt int i) {
        this.mCollapsableButtonBackgroundColor = i;
        COUIChip cOUIChip = this.mExpandChip;
        if (cOUIChip != null) {
            cOUIChip.setUncheckedBackgroundColor(i);
        }
        COUIChip cOUIChip2 = this.mCollapseChip;
        if (cOUIChip2 != null) {
            cOUIChip2.setUncheckedBackgroundColor(this.mCollapsableButtonBackgroundColor);
        }
    }

    public void setCollapsableButtonIconTint(@ColorInt int i) {
        this.mCollapsableButtonIconTint = i;
        COUIChip cOUIChip = this.mExpandChip;
        if (!(cOUIChip == null || cOUIChip.getChipIcon() == null)) {
            this.mExpandChip.getChipIcon().setColorFilter(this.mCollapsableButtonIconTint, PorterDuff.Mode.SRC_IN);
        }
        COUIChip cOUIChip2 = this.mCollapseChip;
        if (cOUIChip2 != null && cOUIChip2.getChipIcon() != null) {
            this.mCollapseChip.getChipIcon().setColorFilter(this.mCollapsableButtonIconTint, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setCollapsedMaxRows(@IntRange(from = 1) int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("collapsedMaxRows must be greater than 0");
        } else if (this.mCollapsedMaxRows != i) {
            this.mCollapsedMaxRows = i;
            if (this.mIsCollapsable) {
                requestLayout();
            }
        }
    }

    public void setIsCollapsable(boolean z) {
        if (isSingleLine()) {
            COUILog.e(TAG, "Single line mode! Cannot set collapsable mode!");
        } else if (this.mIsCollapsable != z) {
            this.mIsCollapsable = z;
            if (z) {
                if (this.mExpandChip == null) {
                    this.mExpandChip = createCollapsableChip(false);
                }
                if (this.mCollapseChip == null) {
                    this.mCollapseChip = createCollapsableChip(true);
                }
            }
            requestLayout();
        }
    }

    public void setIsCollapsed(boolean z) {
        String str;
        boolean z2 = this.mIsCollapsed;
        if (z == z2) {
            if (z2) {
                str = "collapsed!";
            } else {
                str = "expanded";
            }
            COUILog.w(TAG, "ChipGroup already ".concat(str));
        } else if (z) {
            collapse();
        } else {
            expand();
        }
    }

    public void setOnCheckedStateChangeListener(@Nullable OnCheckedStateChangeListener onCheckedStateChangeListener) {
        this.mOnCheckedStateChangeListener = onCheckedStateChangeListener;
    }

    public void setOnChipGroupCollapsableButtonClickListener(OnChipGroupCollapsableButtonClickListener onChipGroupCollapsableButtonClickListener) {
        this.mOnChipGroupCollapsableButtonClickListener = onChipGroupCollapsableButtonClickListener;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.mPassThroughListener.mOnHierarchyChangeListener = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.mCheckableGroup.setSelectionRequired(z);
    }

    public void setSingleLine(boolean z) {
        if (isCollapsable()) {
            COUILog.e(TAG, "collapsable mode!");
        } else if (this.mSingleLine != z) {
            this.mSingleLine = z;
            requestLayout();
        }
    }

    public void setSingleSelection(boolean z) {
        this.mCheckableGroup.setSingleSelection(z);
    }

    public COUIChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiChipGroupStyle);
    }

    public void addChip(COUIChip cOUIChip, boolean z) {
        addChip(cOUIChip, -1, z);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void removeAllChips(boolean z) {
        Iterator<COUIChip> it = this.mChips.iterator();
        while (it.hasNext()) {
            COUIChip next = it.next();
            if (this.mHiddenChips.contains(next)) {
                this.mHiddenChips.remove(next);
            } else {
                if (z) {
                    startChipTransition(next);
                }
                next.updateAttachState(false, z);
            }
        }
        if (this.mIsCollapseChipAttached || this.mIsExpandChipAttached) {
            removeViews(0, getChildCount() - 1);
        } else {
            removeAllViews();
        }
        this.mChips.clear();
    }

    public void removeChip(int i) {
        removeChip(i, true);
    }

    public COUIChipGroup(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, DEF_STYLE_RES);
    }

    public void addChip(COUIChip cOUIChip, int i, boolean z) {
        cOUIChip.bindController(this);
        cOUIChip.updateAttachState(true, z);
        addView(cOUIChip, i);
    }

    public void removeChip(int i, boolean z) {
        if (i >= 0 && i <= this.mChips.size()) {
            removeChipInternal(this.mChips.get(i), z);
        }
    }

    public COUIChipGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        PassThroughHierarchyChangeListener passThroughHierarchyChangeListener = new PassThroughHierarchyChangeListener();
        this.mPassThroughListener = passThroughHierarchyChangeListener;
        this.mDrawableSize = new int[2];
        this.mChips = new ArrayList<>();
        this.mHiddenChips = new HashSet<>();
        this.mChipsPendingToHide = new ArrayList<>();
        this.mChipsPendingToShow = new ArrayList<>();
        COUICheckableGroup<COUIChip> cOUICheckableGroup = new COUICheckableGroup<>();
        this.mCheckableGroup = cOUICheckableGroup;
        this.mAnimatingHeight = -1;
        this.mAnimatingWidth = -1;
        this.mFinalItemIndexWhenCollapsed = -1;
        this.mEdittextHeight = 0;
        this.mCollapsableButtonIconTint = Integer.MAX_VALUE;
        this.mCollapsableButtonBackgroundColor = Integer.MAX_VALUE;
        this.mSuppressWidthChange = false;
        this.mSuppressHeightChange = false;
        this.mIsCollapseChipAttached = false;
        this.mIsExpandChipAttached = false;
        this.mEdittextNewLine = false;
        this.mShowEdittext = false;
        this.mEdittext = null;
        loadFromAttributes(context, attributeSet, i, i2);
        initAnimation();
        this.mCollapsableButtonSize = getResources().getDimensionPixelSize(R$dimen.coui_chip_group_collapsable_button_size);
        cOUICheckableGroup.setOnCheckedStateChangeListener(new yj2(this));
        super.setOnHierarchyChangeListener(passThroughHierarchyChangeListener);
        ViewCompat.setImportantForAccessibility(this, 1);
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        if (this.mShowEdittext) {
            this.mEdittext = new COUIChipGroupEditText(context);
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_chip_suggest_style_height);
            this.mEdittextHeight = dimensionPixelOffset;
            this.mEdittext.setMinHeight(dimensionPixelOffset);
            addView(this.mEdittext);
        }
    }

    public void removeChip(COUIChip cOUIChip, boolean z) {
        removeChipInternal(cOUIChip, z);
    }

    /* loaded from: classes5.dex */
    public interface OnChipGroupCollapsableButtonClickListener {
        default void onCollapseButtonClicked() {
        }

        default void onExpandButtonClicked() {
        }
    }

    /* loaded from: classes5.dex */
    public interface ChipGroupLayoutAnimationCallback {
        default void onAnimatingHeightUpdate(int i, int i2, int i3) {
        }

        default void onAnimatingWidthUpdate(int i, int i2, int i3) {
        }
    }
}
