package com.coui.appcompat.panel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.animation.PathInterpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.dynamicanimation.animation.COUIPanelDragToHiddenAnimation;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.panel.COUIViewDragHelper;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.view.MaterialResource;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.oplus.aiunit.vision.a3h;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.an4;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.g4l;
import com.oplus.aiunit.vision.iu5;
import com.oplus.aiunit.vision.jn1;
import com.oplus.aiunit.vision.n38;
import com.oplus.aiunit.vision.qy0;
import com.oplus.aiunit.vision.uan;
import com.oplus.aiunit.vision.xj2;
import com.oplus.aiunit.vision.yx0;
import com.support.panel.R$dimen;
import com.support.panel.R$id;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class COUIBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> implements yx0, qy0 {
    private static final int BOTTOM_DISPLAY_VIEW_HEIGHT_LONG_TO_SHORT = 1;
    private static final int BOTTOM_DISPLAY_VIEW_HEIGHT_SHORT_TO_LONG = 2;
    private static final int CENTER_DISPLAY_VIEW_HEIGHT_LONG_TO_SHORT = 3;
    private static final int CENTER_DISPLAY_VIEW_HEIGHT_SHORT_TO_LONG = 4;
    private static final int CORNER_ANIMATION_DURATION = 500;
    private static boolean DEBUG = false;
    private static final int DEFAULT_DISPLAY = 0;
    private static final float DEFAULT_PHYSICS_DAMPING_RATIO = 0.6f;
    private static final float DEFAULT_PHYSICS_FREQUENCY = 16.0f;
    private static final float DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION = 333.0f;
    private static final int DEF_STYLE_RES;
    private static final int DRAG_TO_HIDDEN_SPEED_THRESHOLD = 5000;
    private static final float HIDE_FRICTION = 0.1f;
    private static final float HIDE_THRESHOLD = 0.5f;
    public static final int PEEK_HEIGHT_AUTO = -1;
    private static final float PHYSICS_UNSET = Float.MIN_VALUE;
    private static final String PROPERTY_OFFSET_TOP_AND_BOTTOM = "offsetTopAndBottom";
    private static final int PULL_UP_DY_THRESHOLD = -100;
    private static final float PULL_UP_FRICTION = 0.5f;
    private static final int PULL_UP_SPEED_THRESHOLD = 10000;
    public static final int SAVE_ALL = -1;
    public static final int SAVE_FIT_TO_CONTENTS = 2;
    public static final int SAVE_HIDEABLE = 4;
    public static final int SAVE_NONE = 0;
    public static final int SAVE_PEEK_HEIGHT = 1;
    public static final int SAVE_SKIP_COLLAPSED = 8;
    private static final float SETTLE_ANIM_SPRING_BOUNCE = 0.0f;
    private static final float SETTLE_ANIM_SPRING_RESPONSE = 0.4f;
    private static final int SHAKE_HAND_MOVING_BASE_DOWN_VELOCITY = 100;
    private static final int SHAKE_HAND_MOVING_BASE_UP_VELOCITY = -100;
    private static final int SHAKE_HAND_MOVING_DIRECTION_DEFAULT = 0;
    private static final int SHAKE_HAND_MOVING_DIRECTION_DOWN = 2;
    private static final int SHAKE_HAND_MOVING_DIRECTION_UP = 1;
    private static final float SHAKE_HAND_MOVING_FACTOR = 0.4f;
    private static final int SIGNIFICANT_VEL_THRESHOLD = 500;
    public static final int STATE_COLLAPSED = 4;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_EXPANDED = 3;
    public static final int STATE_HALF_EXPANDED = 6;
    public static final int STATE_HIDDEN = 5;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "BottomSheetBehavior";
    private static final int VERTICAL_SLIDING_PARAMETER_THRESHOLD = 2;
    int activePointerId;
    int collapsedOffset;
    float elevation;
    int expandedOffset;
    int fitToContentsOffset;
    private boolean gestureInsetBottomIgnored;
    int halfExpandedOffset;
    boolean hideable;
    private boolean ignoreEvents;
    @Nullable
    private Map<View, Integer> importantForAccessibilityMap;
    private int initialX;
    private int initialY;
    @Nullable
    private ValueAnimator interpolatorAnimator;
    private boolean isShapeExpanded;
    private int lastNestedScrollDy;
    COUIPanelDragListener mCOUIPanelDragListener;
    private boolean mCanHideKeyboard;
    private Context mContext;
    private int mCurTop;
    private int mDialogMaxHeight;
    private iu5 mDragBehavior;
    private float mDragCurrentValue;
    private n38 mDragValueHolder;
    private boolean mIsIgnoreExpandedOffsetChange;
    private int mLastMeasureHeight;
    private int mLayoutBottom;
    private OnNestedScrollingChild mOnNestedScrollingChild;
    private COUISpringAnimation mPanelHeightChangeAnim;
    private OnPanelHeightChangeAnimListener mPanelHeightChangeAnimListener;
    private int mPanelPaddingBottom;
    private a3h mPhysicalAnimator;
    private COUIPanelPullUpListener mPullUpListener;
    private PullUpToDismissPanelListener mPullUpToDismissPanelListener;
    private int mSettleTargetState;
    private boolean mStartHeightChangeAnim;
    private int mStartTopValue;
    private int mWantTop;
    private MaterialShapeDrawable materialShapeDrawable;
    private float maximumVelocity;
    private boolean nestedScrolled;
    @Nullable
    WeakReference<View> nestedScrollingChildRef;
    int parentHeight;
    int parentMarginTop;
    int parentRootViewHeight;
    int parentWidth;
    private int peekHeight;
    private boolean peekHeightAuto;
    private int peekHeightMin;
    private ShapeAppearanceModel shapeAppearanceModelDefault;
    private boolean shapeThemingEnabled;
    private boolean skipCollapsed;
    boolean touchingScrollingChild;
    @Nullable
    private VelocityTracker velocityTracker;
    @Nullable
    COUIViewDragHelper viewDragHelper;
    @Nullable
    WeakReference<V> viewRef;
    private int saveFlags = 0;
    private boolean fitToContents = true;
    private boolean updateImportantForAccessibilityOnSiblings = false;
    float halfExpandedRatio = 0.5f;
    private boolean draggable = true;
    int state = 4;
    int mPressDownState = 4;
    private float mYVelocity = 0.0f;
    private boolean mLayoutAtMaxHeight = true;
    private int mShakeHandMovingDirection = 0;
    private int mViewHeightType = 0;
    private Rect mParentRect = new Rect();
    private Rect mLayoutRect = new Rect();
    boolean mHalfExpandOffsetUseParentRootViewHeight = true;
    @NonNull
    private final ArrayList<COUIBottomSheetCallback> callbacks = new ArrayList<>();
    private int mLastOffsetInFling = 0;
    private float alphaRadio = 0.0f;
    private float mDragFrequency = 16.0f;
    private float mDragDampingRatio = 0.6f;
    private boolean mPhysicsEnable = false;
    private View mDragChild = null;
    private boolean mIsInTinyScreen = false;
    private boolean mIsHandlePanel = false;
    private Rect mBarRect = new Rect();
    private boolean mGlobalDrag = true;
    private boolean mIsNestedScrollingCheckEnabled = false;
    private final COUIViewDragHelper.Callback dragCallback = new COUIViewDragHelper.Callback() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.9
        private boolean releasedLow(@NonNull View view) {
            int top = view.getTop();
            COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
            if (top > (cOUIBottomSheetBehavior.getExpandedOffset() + cOUIBottomSheetBehavior.parentHeight) / 2) {
                return true;
            }
            return false;
        }

        @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
        public int clampViewPositionHorizontal(@NonNull View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
        public int clampViewPositionVertical(@NonNull View view, int i, int i2) {
            int i3;
            if (COUIBottomSheetBehavior.this.mPullUpListener != null) {
                COUIBottomSheetBehavior.this.mPullUpListener.onDraggingPanel();
            }
            COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
            int i4 = 0;
            if (cOUIBottomSheetBehavior.state == 1) {
                if (cOUIBottomSheetBehavior.isPanelHeightChangeAnimRunning()) {
                    COUIBottomSheetBehavior.this.mPanelHeightChangeAnim.cancel();
                }
                if (view.getTop() <= COUIBottomSheetBehavior.this.getExpandedOffset()) {
                    if (COUIBottomSheetBehavior.this.mPhysicsEnable && COUIBottomSheetBehavior.this.mDragBehavior.p) {
                        COUIBottomSheetBehavior.this.mDragBehavior.v();
                        COUIBottomSheetBehavior.this.mDragChild = null;
                    }
                    if (COUIBottomSheetBehavior.this.mPullUpListener != null && COUIBottomSheetBehavior.this.getExpandedOffset() > 0) {
                        COUIBottomSheetBehavior.this.mIsIgnoreExpandedOffsetChange = true;
                        if (i2 < 0) {
                            i2 = Math.max(i2, (view.getMeasuredHeight() - COUIBottomSheetBehavior.this.mPanelPaddingBottom) - COUIBottomSheetBehavior.this.mDialogMaxHeight);
                        }
                        if (i2 != 0) {
                            i4 = COUIBottomSheetBehavior.this.mPullUpListener.onDragging(i2, COUIBottomSheetBehavior.this.getExpandedOffset());
                        }
                    }
                } else {
                    int top = view.getTop();
                    if (COUIBottomSheetBehavior.this.mPhysicsEnable) {
                        COUIBottomSheetBehavior.this.dragToNewTop(view, (float) (top + i2));
                    } else if (COUIBottomSheetBehavior.this.getYVelocity() > 10000.0f) {
                        i = ((int) ((((float) i2) * 0.5f) + 0.5f)) + top;
                    }
                }
            }
            COUIBottomSheetBehavior.this.calculatePanelOutsideAlpha(view);
            int expandedOffset = COUIBottomSheetBehavior.this.getExpandedOffset() - i4;
            COUIBottomSheetBehavior cOUIBottomSheetBehavior2 = COUIBottomSheetBehavior.this;
            if (cOUIBottomSheetBehavior2.hideable) {
                i3 = cOUIBottomSheetBehavior2.parentHeight;
            } else {
                i3 = cOUIBottomSheetBehavior2.collapsedOffset;
            }
            return MathUtils.clamp(i, expandedOffset, i3);
        }

        @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
        public int getViewVerticalDragRange(@NonNull View view) {
            COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
            if (cOUIBottomSheetBehavior.hideable) {
                return cOUIBottomSheetBehavior.parentHeight;
            }
            return cOUIBottomSheetBehavior.collapsedOffset;
        }

        @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            if (i == 1 && COUIBottomSheetBehavior.this.draggable) {
                COUIBottomSheetBehavior.this.setStateInternal(1);
            }
        }

        @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
        public void onViewPositionChanged(@NonNull View view, int i, int i2, int i3, int i4) {
            COUIBottomSheetBehavior.this.dispatchOnSlide(i2);
        }

        @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
        public void onViewReleased(@NonNull View view, float f, float f2) {
            int i;
            int i2;
            int i3;
            float f3;
            if (COUIBottomSheetBehavior.this.mPhysicsEnable && COUIBottomSheetBehavior.this.mDragBehavior.p) {
                COUIBottomSheetBehavior.this.mDragBehavior.v();
                COUIBottomSheetBehavior.this.mDragChild = null;
            }
            boolean z = false;
            COUIBottomSheetBehavior.this.mIsIgnoreExpandedOffsetChange = false;
            if (COUIBottomSheetBehavior.this.mPullUpListener != null) {
                COUIBottomSheetBehavior.this.mPullUpListener.onReleasedDrag();
                if (view instanceof COUIPanelPercentFrameLayout) {
                    f3 = ((COUIPanelPercentFrameLayout) view).getRatio();
                } else {
                    f3 = 1.0f;
                }
                COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
                if (((int) ((((float) (cOUIBottomSheetBehavior.parentHeight - cOUIBottomSheetBehavior.getMarginBottom(view))) / f3) - (((float) (view.getHeight() - COUIBottomSheetBehavior.this.mPanelPaddingBottom)) / f3))) <= COUIBottomSheetBehavior.this.getExpandedOffset() && view.getTop() < COUIBottomSheetBehavior.this.getExpandedOffset()) {
                    COUIBottomSheetBehavior.this.mPullUpListener.onReleased(COUIBottomSheetBehavior.this.getExpandedOffset());
                    return;
                }
            }
            int i4 = 6;
            if (f2 < 0.0f) {
                if (COUIBottomSheetBehavior.this.fitToContents) {
                    i2 = COUIBottomSheetBehavior.this.fitToContentsOffset;
                } else {
                    int top = view.getTop();
                    COUIBottomSheetBehavior cOUIBottomSheetBehavior2 = COUIBottomSheetBehavior.this;
                    i = cOUIBottomSheetBehavior2.halfExpandedOffset;
                    if (top <= i) {
                        i2 = cOUIBottomSheetBehavior2.expandedOffset;
                    }
                    COUIBottomSheetBehavior.this.startSettlingAnimation(view, i4, i, true);
                }
                i4 = 3;
                i = i2;
                COUIBottomSheetBehavior.this.startSettlingAnimation(view, i4, i, true);
            }
            COUIBottomSheetBehavior cOUIBottomSheetBehavior3 = COUIBottomSheetBehavior.this;
            if (cOUIBottomSheetBehavior3.hideable && cOUIBottomSheetBehavior3.shouldHide(view, f2)) {
                COUIPanelDragListener cOUIPanelDragListener = COUIBottomSheetBehavior.this.mCOUIPanelDragListener;
                if (cOUIPanelDragListener != null && cOUIPanelDragListener.onDragWhileEditing()) {
                    COUIBottomSheetBehavior cOUIBottomSheetBehavior4 = COUIBottomSheetBehavior.this;
                    int i5 = cOUIBottomSheetBehavior4.fitToContentsOffset;
                    cOUIBottomSheetBehavior4.mCanHideKeyboard = false;
                    i2 = i5;
                } else if ((Math.abs(f) < Math.abs(f2) && f2 > 500.0f) || releasedLow(view)) {
                    COUIBottomSheetBehavior cOUIBottomSheetBehavior5 = COUIBottomSheetBehavior.this;
                    int i6 = cOUIBottomSheetBehavior5.parentRootViewHeight;
                    cOUIBottomSheetBehavior5.mCanHideKeyboard = true;
                    i = i6;
                    i4 = 5;
                    COUIBottomSheetBehavior.this.startSettlingAnimation(view, i4, i, true);
                } else if (COUIBottomSheetBehavior.this.fitToContents) {
                    i2 = COUIBottomSheetBehavior.this.fitToContentsOffset;
                } else if (Math.abs(view.getTop() - COUIBottomSheetBehavior.this.expandedOffset) < Math.abs(view.getTop() - COUIBottomSheetBehavior.this.halfExpandedOffset)) {
                    i2 = COUIBottomSheetBehavior.this.expandedOffset;
                } else {
                    i = COUIBottomSheetBehavior.this.halfExpandedOffset;
                    COUIBottomSheetBehavior.this.startSettlingAnimation(view, i4, i, true);
                }
                i4 = 3;
                i = i2;
                COUIBottomSheetBehavior.this.startSettlingAnimation(view, i4, i, true);
            } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                int top2 = view.getTop();
                if (!COUIBottomSheetBehavior.this.fitToContents) {
                    COUIBottomSheetBehavior cOUIBottomSheetBehavior6 = COUIBottomSheetBehavior.this;
                    int i7 = cOUIBottomSheetBehavior6.halfExpandedOffset;
                    if (top2 < i7) {
                        if (top2 < Math.abs(top2 - cOUIBottomSheetBehavior6.collapsedOffset)) {
                            i2 = COUIBottomSheetBehavior.this.expandedOffset;
                            i4 = 3;
                            i = i2;
                        } else {
                            i = COUIBottomSheetBehavior.this.halfExpandedOffset;
                        }
                    } else if (Math.abs(top2 - i7) < Math.abs(top2 - COUIBottomSheetBehavior.this.collapsedOffset)) {
                        i = COUIBottomSheetBehavior.this.halfExpandedOffset;
                    } else {
                        i3 = COUIBottomSheetBehavior.this.collapsedOffset;
                        i = i3;
                        i4 = 4;
                    }
                } else if (Math.abs(top2 - COUIBottomSheetBehavior.this.fitToContentsOffset) < Math.abs(top2 - COUIBottomSheetBehavior.this.collapsedOffset)) {
                    i2 = COUIBottomSheetBehavior.this.fitToContentsOffset;
                    i4 = 3;
                    i = i2;
                } else {
                    i3 = COUIBottomSheetBehavior.this.collapsedOffset;
                    i = i3;
                    i4 = 4;
                }
                COUIBottomSheetBehavior.this.startSettlingAnimation(view, i4, i, true);
            } else {
                if (COUIBottomSheetBehavior.this.fitToContents) {
                    COUIBottomSheetBehavior cOUIBottomSheetBehavior7 = COUIBottomSheetBehavior.this;
                    COUIPanelDragListener cOUIPanelDragListener2 = cOUIBottomSheetBehavior7.mCOUIPanelDragListener;
                    if (cOUIPanelDragListener2 == null) {
                        i3 = cOUIBottomSheetBehavior7.collapsedOffset;
                    } else if (cOUIPanelDragListener2.onDragWhileEditing()) {
                        i2 = COUIBottomSheetBehavior.this.fitToContentsOffset;
                        i4 = 3;
                        i = i2;
                        COUIBottomSheetBehavior.this.startSettlingAnimation(view, i4, i, true);
                    } else {
                        i = COUIBottomSheetBehavior.this.parentRootViewHeight;
                        i4 = 5;
                        COUIBottomSheetBehavior.this.startSettlingAnimation(view, i4, i, true);
                    }
                } else {
                    int top3 = view.getTop();
                    COUIBottomSheetBehavior cOUIBottomSheetBehavior8 = COUIBottomSheetBehavior.this;
                    int i8 = cOUIBottomSheetBehavior8.halfExpandedOffset;
                    if (top3 > i8 && top3 < cOUIBottomSheetBehavior8.collapsedOffset) {
                        z = true;
                    }
                    if (cOUIBottomSheetBehavior8.mPressDownState == 6 && z) {
                        i3 = cOUIBottomSheetBehavior8.collapsedOffset;
                    } else if (Math.abs(top3 - i8) < Math.abs(top3 - COUIBottomSheetBehavior.this.collapsedOffset)) {
                        i = COUIBottomSheetBehavior.this.halfExpandedOffset;
                        COUIBottomSheetBehavior.this.startSettlingAnimation(view, i4, i, true);
                    } else {
                        i3 = COUIBottomSheetBehavior.this.collapsedOffset;
                    }
                }
                i = i3;
                i4 = 4;
                COUIBottomSheetBehavior.this.startSettlingAnimation(view, i4, i, true);
            }
        }

        @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
        public boolean tryCaptureView(@NonNull View view, int i) {
            View view2;
            COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
            int i2 = cOUIBottomSheetBehavior.state;
            if (i2 == 1 || cOUIBottomSheetBehavior.touchingScrollingChild) {
                return false;
            }
            if (i2 == 3 && cOUIBottomSheetBehavior.activePointerId == i) {
                WeakReference<View> weakReference = cOUIBottomSheetBehavior.nestedScrollingChildRef;
                if (weakReference != null) {
                    view2 = weakReference.get();
                } else {
                    view2 = null;
                }
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = COUIBottomSheetBehavior.this.viewRef;
            if (weakReference2 == null || weakReference2.get() != view) {
                return false;
            }
            return true;
        }
    };

    /* loaded from: classes5.dex */
    public static abstract class COUIBottomSheetCallback {
        public abstract void onSlide(@NonNull View view, float f);

        public abstract void onStateChanged(@NonNull View view, int i);
    }

    /* loaded from: classes5.dex */
    public interface OnNestedScrollingChild {
        View getNestedScrollingChild();
    }

    /* loaded from: classes5.dex */
    public interface PullUpToDismissPanelListener {
        void onPullUpDismiss();
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes5.dex */
    public @interface SaveFlags {
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.SavedState.1
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @Nullable
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }
        };
        boolean fitToContents;
        boolean hideable;
        int peekHeight;
        boolean skipCollapsed;
        final int state;

        public SavedState(@NonNull Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.state);
            parcel.writeInt(this.peekHeight);
            parcel.writeInt(this.fitToContents ? 1 : 0);
            parcel.writeInt(this.hideable ? 1 : 0);
            parcel.writeInt(this.skipCollapsed ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.state = parcel.readInt();
            this.peekHeight = parcel.readInt();
            boolean z = false;
            this.fitToContents = parcel.readInt() == 1;
            this.hideable = parcel.readInt() == 1;
            this.skipCollapsed = parcel.readInt() == 1 ? true : z;
        }

        public SavedState(Parcelable parcelable, @NonNull COUIBottomSheetBehavior<?> cOUIBottomSheetBehavior) {
            super(parcelable);
            this.state = cOUIBottomSheetBehavior.state;
            this.peekHeight = ((COUIBottomSheetBehavior) cOUIBottomSheetBehavior).peekHeight;
            this.fitToContents = ((COUIBottomSheetBehavior) cOUIBottomSheetBehavior).fitToContents;
            this.hideable = cOUIBottomSheetBehavior.hideable;
            this.skipCollapsed = ((COUIBottomSheetBehavior) cOUIBottomSheetBehavior).skipCollapsed;
        }

        @Deprecated
        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.state = i;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes5.dex */
    public @interface State {
    }

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        DEBUG = z;
        DEF_STYLE_RES = R.style.Widget_Design_BottomSheet_Modal;
    }

    public COUIBottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        int i;
        this.elevation = -1.0f;
        this.mContext = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BottomSheetBehavior_Layout);
        this.shapeThemingEnabled = obtainStyledAttributes.hasValue(R.styleable.BottomSheetBehavior_Layout_shapeAppearance);
        int i2 = R.styleable.BottomSheetBehavior_Layout_backgroundTint;
        boolean hasValue = obtainStyledAttributes.hasValue(i2);
        if (hasValue) {
            createMaterialShapeDrawable(context, attributeSet, hasValue, MaterialResource.getColorStateList(context, obtainStyledAttributes, i2));
        } else {
            createMaterialShapeDrawable(context, attributeSet, hasValue);
        }
        createShapeValueAnimator();
        this.elevation = obtainStyledAttributes.getDimension(R.styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        int i3 = R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i3);
        if (peekValue == null || (i = peekValue.data) != -1) {
            setPanelPeekHeight(obtainStyledAttributes.getDimensionPixelSize(i3, -1));
        } else {
            setPanelPeekHeight(i);
        }
        setHideable(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        setGestureInsetBottomIgnored(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        setFitToContents(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        setPanelSkipCollapsed(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        setDraggable(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        setSaveFlags(obtainStyledAttributes.getInt(R.styleable.BottomSheetBehavior_Layout_behavior_saveFlags, -1));
        setHalfExpandedRatio(obtainStyledAttributes.getFloat(R.styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        int i4 = R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i4);
        if (peekValue2 == null || peekValue2.type != 16) {
            setExpandedOffset(obtainStyledAttributes.getDimensionPixelOffset(i4, 0));
        } else {
            setExpandedOffset(peekValue2.data);
        }
        obtainStyledAttributes.recycle();
        this.maximumVelocity = (float) ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.mCanHideKeyboard = false;
    }

    private void addAccessibilityActionForState(V v, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, final int i) {
        ViewCompat.replaceAccessibilityAction(v, accessibilityActionCompat, null, new AccessibilityViewCommand() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.10
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public boolean perform(@NonNull View view, @Nullable AccessibilityViewCommand.CommandArguments commandArguments) {
                COUIBottomSheetBehavior.this.setPanelState(i);
                return true;
            }
        });
    }

    private void calculateCollapsedOffset() {
        int calculatePeekHeight = calculatePeekHeight();
        if (this.fitToContents) {
            this.collapsedOffset = Math.max(this.parentHeight - calculatePeekHeight, this.fitToContentsOffset);
        } else {
            this.collapsedOffset = this.parentHeight - calculatePeekHeight;
        }
    }

    private void calculateHalfExpandedOffset() {
        this.halfExpandedOffset = (int) ((1.0f - this.halfExpandedRatio) * ((float) this.parentHeight));
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("calculateHalfExpandedOffset: halfExpandedRatio=");
            sb.append(this.halfExpandedRatio);
            sb.append(" halfExpandedOffset=");
            ci5.a(sb, this.halfExpandedOffset, TAG);
        }
        if (this.mHalfExpandOffsetUseParentRootViewHeight && this.mIsHandlePanel && this.halfExpandedRatio == 0.5f) {
            this.halfExpandedOffset = (this.parentRootViewHeight / 2) - this.parentMarginTop;
            if (DEBUG) {
                ci5.a(new StringBuilder("calculateHalfExpandedOffset: modified halfExpandedOffset="), this.halfExpandedOffset, TAG);
            }
        }
        if (this.mIsHandlePanel) {
            this.halfExpandedOffset = Math.max(this.halfExpandedOffset, getExpandedOffset());
        }
    }

    /* access modifiers changed from: private */
    public void calculatePanelOutsideAlpha(View view) {
        float top = 1.0f - (((float) (view.getTop() - getExpandedOffset())) / ((float) this.parentHeight));
        this.alphaRadio = top;
        COUIPanelPullUpListener cOUIPanelPullUpListener = this.mPullUpListener;
        if (cOUIPanelPullUpListener != null) {
            cOUIPanelPullUpListener.onOffsetChanged(top);
        }
    }

    private int calculatePeekHeight() {
        if (this.peekHeightAuto) {
            return Math.max(this.peekHeightMin, this.parentHeight - ((this.parentWidth * 9) / 16));
        }
        return this.peekHeight;
    }

    private void createMaterialShapeDrawable(@NonNull Context context, AttributeSet attributeSet, boolean z) {
        createMaterialShapeDrawable(context, attributeSet, z, null);
    }

    private void createPanelHeightChangeAnim() {
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(xj2.a(0.0f, 0.4f));
        this.mPanelHeightChangeAnim = spring;
        spring.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.1
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                if (COUIBottomSheetBehavior.this.mViewHeightType == 0) {
                    COUIBottomSheetBehavior.this.panelHeightVerticalMoving(f);
                } else {
                    COUIBottomSheetBehavior.this.panelHeightAdaptive(cOUIDynamicAnimation, f, f2);
                }
            }
        });
        this.mPanelHeightChangeAnim.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                if (COUIBottomSheetBehavior.this.mViewHeightType == 0) {
                    COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
                    cOUIBottomSheetBehavior.setStateInternal(cOUIBottomSheetBehavior.mSettleTargetState);
                    COUIBottomSheetBehavior.this.viewDragHelper.setDragState(0);
                    return;
                }
                if (COUIBottomSheetBehavior.this.mPanelHeightChangeAnimListener != null) {
                    COUIBottomSheetBehavior.this.mPanelHeightChangeAnimListener.onAnimationEnd(cOUIDynamicAnimation, z, f2);
                }
                COUIBottomSheetBehavior.this.mViewHeightType = 0;
                COUIBottomSheetBehavior.this.mStartHeightChangeAnim = false;
                WeakReference<V> weakReference = COUIBottomSheetBehavior.this.viewRef;
                if (weakReference != null && weakReference.get() != null) {
                    COUIBottomSheetBehavior.this.setOutlineBottomOffset(0);
                    COUIBottomSheetBehavior.this.viewRef.get().requestLayout();
                }
            }
        });
    }

    private void createShapeValueAnimator() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.interpolatorAnimator = ofFloat;
        ofFloat.setDuration(500L);
        this.interpolatorAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUIBottomSheetBehavior.this.materialShapeDrawable != null) {
                    COUIBottomSheetBehavior.this.materialShapeDrawable.setInterpolation(floatValue);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void dragToNewTop(View view, float f) {
        iu5 iu5 = this.mDragBehavior;
        if (!iu5.p) {
            this.mDragChild = view;
            float top = (float) view.getTop();
            this.mDragValueHolder.b(top);
            this.mDragBehavior.u(top, top);
            this.mDragCurrentValue = top;
        } else if (iu5.k != null) {
            uan uan = iu5.h.d;
            float w = iu5.w(f / an4.c);
            float x = iu5.x(0.0f / an4.c);
            uan.f10727a = w;
            uan.b = x;
            iu5.k.a(iu5.h.d);
            g4l g4l = iu5.o;
            if (g4l != null) {
                g4l.a(iu5.h.d);
            }
        }
    }

    @NonNull
    public static <V extends View> COUIBottomSheetBehavior<V> from(@NonNull V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof COUIBottomSheetBehavior) {
                return (COUIBottomSheetBehavior) behavior;
            }
            throw new IllegalArgumentException("The view is not associated with COUIBottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    private Rect getLayoutRect(CoordinatorLayout coordinatorLayout, View view, int i) {
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
        this.mParentRect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, coordinatorLayout.getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (coordinatorLayout.getHeight() - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(view)) {
            Rect rect = this.mParentRect;
            rect.left = lastWindowInsets.getSystemWindowInsetLeft() + rect.left;
            Rect rect2 = this.mParentRect;
            rect2.top = lastWindowInsets.getSystemWindowInsetTop() + rect2.top;
            this.mParentRect.right -= lastWindowInsets.getSystemWindowInsetRight();
            this.mParentRect.bottom -= lastWindowInsets.getSystemWindowInsetBottom();
        }
        GravityCompat.apply(resolveGravity(layoutParams.gravity), view.getMeasuredWidth(), view.getMeasuredHeight(), this.mParentRect, this.mLayoutRect, i);
        return this.mLayoutRect;
    }

    /* access modifiers changed from: private */
    public int getMarginBottom(View view) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            }
        }
        return 0;
    }

    private int getWantTop(@NonNull V v, int i) {
        float f;
        boolean z;
        if (v instanceof COUIPanelPercentFrameLayout) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = (COUIPanelPercentFrameLayout) v;
            f = cOUIPanelPercentFrameLayout.getRatio();
            z = cOUIPanelPercentFrameLayout.getHasAnchor();
        } else {
            f = 1.0f;
            z = false;
        }
        if (!this.mIsIgnoreExpandedOffsetChange) {
            int marginBottom = getMarginBottom(v);
            if (z) {
                this.fitToContentsOffset = 0;
            } else {
                this.fitToContentsOffset = (int) Math.max(0.0f, (((float) (this.parentHeight - marginBottom)) / f) - (((float) (i - this.mPanelPaddingBottom)) / f));
            }
            if (this.mIsHandlePanel) {
                this.expandedOffset = this.fitToContentsOffset;
            }
        }
        return getExpandedOffset();
    }

    /* access modifiers changed from: private */
    public float getYVelocity() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.maximumVelocity);
        return this.velocityTracker.getYVelocity(this.activePointerId);
    }

    private boolean isClickedOnBar(View view, int i, int i2) {
        View findViewById;
        if (!(view instanceof COUIPanelPercentFrameLayout) || (findViewById = view.findViewById(R$id.panel_drag_bar)) == null) {
            return false;
        }
        findViewById.getHitRect(this.mBarRect);
        return this.mBarRect.contains(i, i2);
    }

    private boolean isPanelCenterDisplay() {
        if (COUIPanelMultiWindowUtils.isSmallScreen(this.mContext, null) || this.mIsHandlePanel) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void panelHeightAdaptive(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference != null && weakReference.get() != null) {
            int i2 = this.mCurTop;
            int i3 = this.mWantTop;
            if (i2 - i3 == 0) {
                i = 1;
            } else {
                i = Math.abs(i2 - i3);
            }
            float abs = Math.abs((f - ((float) this.mCurTop)) / ((float) i));
            OnPanelHeightChangeAnimListener onPanelHeightChangeAnimListener = this.mPanelHeightChangeAnimListener;
            if (onPanelHeightChangeAnimListener != null) {
                onPanelHeightChangeAnimListener.onAnimationUpdate(cOUIDynamicAnimation, abs, f2);
            }
            int i4 = (int) f;
            int top = i4 - this.viewRef.get().getTop();
            if (top != 0) {
                ViewCompat.offsetTopAndBottom(this.viewRef.get(), top);
                if (isPanelCenterDisplay()) {
                    int i5 = this.mViewHeightType;
                    if (i5 == 3) {
                        setOutlineBottomOffset(Math.abs(this.mCurTop - i4) * -2);
                        this.viewRef.get().invalidateOutline();
                    } else if (i5 == 4) {
                        setOutlineBottomOffset((Math.abs(this.mCurTop - i4) * 2) - (Math.abs(this.mWantTop - this.mCurTop) * 2));
                        this.viewRef.get().invalidateOutline();
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0032, code lost:
        if (r6.mStartTopValue < r0) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x003f, code lost:
        if (r6.mStartTopValue < r0) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0041, code lost:
        r7 = (int) ((((float) (r7 - r0)) * 0.4f) + ((float) r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void panelHeightVerticalMoving(float r7) {
        /*
            r6 = this;
            com.coui.appcompat.panel.COUIViewDragHelper r0 = r6.viewDragHelper
            if (r0 == 0) goto L_0x0096
            android.view.View r0 = r0.getCapturedView()
            if (r0 == 0) goto L_0x0096
            int r7 = (int) r7
            int r0 = r6.mSettleTargetState
            r1 = 3
            r2 = 1
            r3 = 1053609165(0x3ecccccd, float:0.4)
            if (r0 == r1) goto L_0x0048
            r1 = 4
            r4 = 2
            if (r0 == r1) goto L_0x0035
            r1 = 6
            if (r0 == r1) goto L_0x001c
            goto L_0x0068
        L_0x001c:
            int r0 = r6.mShakeHandMovingDirection
            if (r0 != r2) goto L_0x002a
            int r1 = r6.halfExpandedOffset
            if (r7 >= r1) goto L_0x002a
            int r2 = r6.mStartTopValue
            if (r2 <= r1) goto L_0x002a
            float r0 = (float) r1
            goto L_0x0063
        L_0x002a:
            if (r0 != r4) goto L_0x0068
            int r0 = r6.halfExpandedOffset
            if (r7 <= r0) goto L_0x0068
            int r1 = r6.mStartTopValue
            if (r1 >= r0) goto L_0x0068
            goto L_0x0041
        L_0x0035:
            int r0 = r6.mShakeHandMovingDirection
            if (r0 != r4) goto L_0x0068
            int r0 = r6.collapsedOffset
            if (r7 <= r0) goto L_0x0068
            int r1 = r6.mStartTopValue
            if (r1 >= r0) goto L_0x0068
        L_0x0041:
            float r1 = (float) r0
            int r7 = r7 - r0
            float r7 = (float) r7
            float r7 = r7 * r3
            float r7 = r7 + r1
            int r7 = (int) r7
            goto L_0x0068
        L_0x0048:
            int r0 = r6.mShakeHandMovingDirection
            if (r0 != r2) goto L_0x0068
            int r0 = r6.getExpandedOffset()
            if (r7 >= r0) goto L_0x0068
            int r0 = r6.mStartTopValue
            int r1 = r6.getExpandedOffset()
            if (r0 <= r1) goto L_0x0068
            int r0 = r6.getExpandedOffset()
            float r0 = (float) r0
            int r1 = r6.getExpandedOffset()
        L_0x0063:
            int r1 = r1 - r7
            float r7 = (float) r1
            float r7 = r7 * r3
            float r0 = r0 - r7
            int r7 = (int) r0
        L_0x0068:
            r3 = r7
            com.coui.appcompat.panel.COUIViewDragHelper r7 = r6.viewDragHelper
            android.view.View r7 = r7.getCapturedView()
            r6.calculatePanelOutsideAlpha(r7)
            com.coui.appcompat.panel.COUIViewDragHelper r7 = r6.viewDragHelper
            android.view.View r7 = r7.getCapturedView()
            int r7 = r7.getTop()
            int r5 = r3 - r7
            if (r5 == 0) goto L_0x0096
            com.coui.appcompat.panel.COUIViewDragHelper r7 = r6.viewDragHelper
            android.view.View r7 = r7.getCapturedView()
            androidx.core.view.ViewCompat.offsetTopAndBottom(r7, r5)
            com.coui.appcompat.panel.COUIViewDragHelper$Callback r0 = r6.dragCallback
            com.coui.appcompat.panel.COUIViewDragHelper r6 = r6.viewDragHelper
            android.view.View r1 = r6.getCapturedView()
            r2 = 0
            r4 = 0
            r0.onViewPositionChanged(r1, r2, r3, r4, r5)
        L_0x0096:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.panel.COUIBottomSheetBehavior.panelHeightVerticalMoving(float):void");
    }

    private void reset() {
        this.activePointerId = -1;
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    private int resolveGravity(int i) {
        if ((i & 7) == 0) {
            i |= GravityCompat.START;
        }
        if ((i & 112) == 0) {
            return i | 48;
        }
        return i;
    }

    private void restoreOptionalState(@NonNull SavedState savedState) {
        int i = this.saveFlags;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.peekHeight = savedState.peekHeight;
            }
            if (i == -1 || (i & 2) == 2) {
                this.fitToContents = savedState.fitToContents;
            }
            if (i == -1 || (i & 4) == 4) {
                this.hideable = savedState.hideable;
            }
            if (i == -1 || (i & 8) == 8) {
                this.skipCollapsed = savedState.skipCollapsed;
            }
        }
    }

    /* access modifiers changed from: private */
    public void setOutlineBottomOffset(int i) {
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference != null && (weakReference.get() instanceof COUIPanelPercentFrameLayout)) {
            ((COUIPanelPercentFrameLayout) this.viewRef.get()).setOutlineBottomOffset(i);
        }
    }

    private void setShakeHandMovingDirection(float f) {
        if (f > 100.0f) {
            this.mShakeHandMovingDirection = 2;
        } else if (f < -100.0f) {
            this.mShakeHandMovingDirection = 1;
        } else {
            this.mShakeHandMovingDirection = 0;
        }
    }

    private void setSystemGestureInsets(@NonNull CoordinatorLayout coordinatorLayout) {
        WindowInsets rootWindowInsets;
        if (!isGestureInsetBottomIgnored() && (rootWindowInsets = coordinatorLayout.getRootWindowInsets()) != null) {
            this.peekHeight += rootWindowInsets.getSystemGestureInsets().bottom;
        }
    }

    private void settleToStatePendingLayout(final int i) {
        final V v = this.viewRef.get();
        if (v != null) {
            ViewParent parent = v.getParent();
            if (parent == null || !parent.isLayoutRequested() || !ViewCompat.isAttachedToWindow(v)) {
                settleToState(v, i);
            } else {
                v.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.3
                    @Override // java.lang.Runnable
                    public void run() {
                        COUIBottomSheetBehavior.this.settleToState(v, i);
                    }
                });
            }
        }
    }

    private void startDragToHiddenAnimation(final View view) {
        AnonymousClass7 r0 = new FloatPropertyCompat(PROPERTY_OFFSET_TOP_AND_BOTTOM) { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.7
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public float getValue(Object obj) {
                COUIBottomSheetBehavior.this.mLastOffsetInFling = 0;
                return (float) COUIBottomSheetBehavior.this.mLastOffsetInFling;
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public void setValue(Object obj, float f) {
                int i = (int) f;
                ((View) obj).offsetTopAndBottom(i - COUIBottomSheetBehavior.this.mLastOffsetInFling);
                COUIBottomSheetBehavior.this.dispatchOnSlide(view.getTop());
                COUIBottomSheetBehavior.this.mLastOffsetInFling = i;
            }
        };
        if (DEBUG) {
            COUILog.d(TAG, "startDragToHiddenAnimation parentRootViewHeight:" + this.parentRootViewHeight + ",child.getTop():" + view.getTop());
        }
        new COUIPanelDragToHiddenAnimation(view, r0).setStartVelocity(getYVelocity()).setEndVelocity(5000.0f).setMinValue(0.0f).setMaxValue((float) Math.max(this.parentRootViewHeight - view.getTop(), 0)).addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.8
            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                COUIBottomSheetBehavior.this.setStateInternal(5);
            }
        }).start();
    }

    private void startPanelTranslateAnimation(final View view, int i, int i2, float f, PathInterpolator pathInterpolator) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat((float) i, (float) i2);
        ofFloat.setDuration((long) f);
        ofFloat.setInterpolator(pathInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int floatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                view.offsetTopAndBottom(floatValue - COUIBottomSheetBehavior.this.mLastOffsetInFling);
                COUIBottomSheetBehavior.this.dispatchOnSlide(view.getTop());
                COUIBottomSheetBehavior.this.mLastOffsetInFling = floatValue;
                if (COUIBottomSheetBehavior.this.mPullUpListener != null) {
                    COUIBottomSheetBehavior.this.calculatePanelOutsideAlpha(view);
                }
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                COUIBottomSheetBehavior.this.setStateInternal(5);
            }
        });
        this.mLastOffsetInFling = view.getTop();
        view.offsetTopAndBottom(view.getTop());
        ofFloat.start();
    }

    private void updateAccessibilityActions() {
        V v;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference != null && (v = weakReference.get()) != null) {
            ViewCompat.removeAccessibilityAction(v, 524288);
            ViewCompat.removeAccessibilityAction(v, 262144);
            ViewCompat.removeAccessibilityAction(v, 1048576);
            if (this.hideable && this.state != 5) {
                addAccessibilityActionForState((COUIBottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS, 5);
            }
            int i = this.state;
            int i2 = 6;
            if (i == 3) {
                if (this.fitToContents) {
                    i2 = 4;
                }
                addAccessibilityActionForState((COUIBottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, i2);
            } else if (i == 4) {
                if (this.fitToContents) {
                    i2 = 3;
                }
                addAccessibilityActionForState((COUIBottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, i2);
            } else if (i == 6) {
                addAccessibilityActionForState((COUIBottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, 4);
                addAccessibilityActionForState((COUIBottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, 3);
            }
        }
    }

    private void updateDrawableForTargetState(int i) {
        boolean z;
        ValueAnimator valueAnimator;
        float f;
        if (i != 2) {
            if (i == 3) {
                z = true;
            } else {
                z = false;
            }
            if (this.isShapeExpanded != z) {
                this.isShapeExpanded = z;
                if (this.materialShapeDrawable != null && (valueAnimator = this.interpolatorAnimator) != null) {
                    if (valueAnimator.isRunning()) {
                        this.interpolatorAnimator.reverse();
                        return;
                    }
                    if (z) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    this.interpolatorAnimator.setFloatValues(1.0f - f, f);
                    this.interpolatorAnimator.start();
                }
            }
        }
    }

    private void updateImportantForAccessibility(boolean z) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference != null) {
            ViewParent parent = weakReference.get().getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (z) {
                    if (this.importantForAccessibilityMap == null) {
                        this.importantForAccessibilityMap = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    if (childAt != this.viewRef.get()) {
                        if (z) {
                            this.importantForAccessibilityMap.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            if (this.updateImportantForAccessibilityOnSiblings) {
                                ViewCompat.setImportantForAccessibility(childAt, 4);
                            }
                        } else if (this.updateImportantForAccessibilityOnSiblings && (map = this.importantForAccessibilityMap) != null && map.containsKey(childAt)) {
                            ViewCompat.setImportantForAccessibility(childAt, this.importantForAccessibilityMap.get(childAt).intValue());
                        }
                    }
                }
                if (!z) {
                    this.importantForAccessibilityMap = null;
                }
            }
        }
    }

    public void addBottomSheetCallback(@NonNull COUIBottomSheetCallback cOUIBottomSheetCallback) {
        if (!this.callbacks.contains(cOUIBottomSheetCallback)) {
            this.callbacks.add(cOUIBottomSheetCallback);
        }
    }

    public void applyPhysics(float f, float f2) {
        if (f == Float.MIN_VALUE || f2 == Float.MIN_VALUE) {
            this.mPhysicsEnable = false;
            return;
        }
        this.mPhysicsEnable = true;
        this.mDragFrequency = f;
        this.mDragDampingRatio = f2;
        this.mPhysicalAnimator = new a3h(this.mContext);
        this.mDragValueHolder = new n38();
        iu5 iu5 = new iu5();
        iu5.t(this.mDragValueHolder);
        iu5.y(this.mDragFrequency, this.mDragDampingRatio);
        iu5.l = null;
        iu5.s();
        this.mDragBehavior = iu5;
        this.mPhysicalAnimator.c(iu5);
        this.mPhysicalAnimator.a(this.mDragBehavior, this);
        this.mPhysicalAnimator.b(this.mDragBehavior, this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    public void disableShapeAnimations() {
        this.interpolatorAnimator = null;
    }

    public void dispatchOnSlide(int i) {
        float f;
        float f2;
        V v = this.viewRef.get();
        if (!(v == null || this.callbacks.isEmpty())) {
            int i2 = this.collapsedOffset;
            if (i > i2 || i2 == getExpandedOffset()) {
                int i3 = this.collapsedOffset;
                f = (float) (i3 - i);
                f2 = (float) (this.parentHeight - i3);
            } else {
                int i4 = this.collapsedOffset;
                f = (float) (i4 - i);
                f2 = (float) (i4 - getExpandedOffset());
            }
            float f3 = f / f2;
            for (int i5 = 0; i5 < this.callbacks.size(); i5++) {
                this.callbacks.get(i5).onSlide(v, f3);
            }
        }
    }

    @Nullable
    @VisibleForTesting
    public View findScrollingChild(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view) && view.getVisibility() == 0) {
            return view;
        }
        if (!(view instanceof ViewGroup) || view.getVisibility() != 0) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View findScrollingChild = findScrollingChild(viewGroup.getChildAt(i));
            if (findScrollingChild != null) {
                return findScrollingChild;
            }
        }
        return null;
    }

    public COUIPanelDragListener getCOUIPanelDragListener() {
        return this.mCOUIPanelDragListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public int getExpandedOffset() {
        if (this.fitToContents) {
            return this.fitToContentsOffset;
        }
        return this.expandedOffset;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    @FloatRange(from = 0.0d, to = 1.0d)
    public float getHalfExpandedRatio() {
        return this.halfExpandedRatio;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public int getPeekHeight() {
        if (this.peekHeightAuto) {
            return -1;
        }
        return this.peekHeight;
    }

    @VisibleForTesting
    public int getPeekHeightMin() {
        return this.peekHeightMin;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public int getSaveFlags() {
        return this.saveFlags;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean getSkipCollapsed() {
        return this.skipCollapsed;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    @SuppressLint({"WrongConstant"})
    public int getState() {
        return this.state;
    }

    public boolean isCanHideKeyboard() {
        return this.mCanHideKeyboard;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean isDraggable() {
        return this.draggable;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean isFitToContents() {
        return this.fitToContents;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean isGestureInsetBottomIgnored() {
        return this.gestureInsetBottomIgnored;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean isHideable() {
        return this.hideable;
    }

    public boolean isPanelHeightChangeAnimRunning() {
        COUISpringAnimation cOUISpringAnimation = this.mPanelHeightChangeAnim;
        if (cOUISpringAnimation != null) {
            return cOUISpringAnimation.isRunning();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qy0
    public void onAnimationUpdate(jn1 jn1) {
        if (jn1.h() != null) {
            this.mDragCurrentValue = jn1.h().floatValue();
        }
        View view = this.mDragChild;
        if (view != null) {
            ViewCompat.offsetTopAndBottom(this.mDragChild, -((int) (((float) view.getTop()) - this.mDragCurrentValue)));
            dispatchOnSlide(this.mDragChild.getTop());
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onAttachedToLayoutParams(@NonNull CoordinatorLayout.LayoutParams layoutParams) {
        super.onAttachedToLayoutParams(layoutParams);
        this.viewRef = null;
        this.viewDragHelper = null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.viewRef = null;
        this.viewDragHelper = null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        COUIViewDragHelper cOUIViewDragHelper;
        boolean z;
        View view;
        int i;
        if (!v.isShown() || !this.draggable) {
            this.ignoreEvents = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            COUISpringAnimation cOUISpringAnimation = this.mPanelHeightChangeAnim;
            if (cOUISpringAnimation == null || !cOUISpringAnimation.isRunning()) {
                i = getState();
            } else {
                i = this.mSettleTargetState;
            }
            this.mPressDownState = i;
            reset();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        View view2 = null;
        if (actionMasked == 0) {
            this.initialX = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.initialY = y;
            if (this.mGlobalDrag || isClickedOnBar(v, this.initialX, y)) {
                this.ignoreEvents = false;
                if (this.state != 2) {
                    OnNestedScrollingChild onNestedScrollingChild = this.mOnNestedScrollingChild;
                    if (onNestedScrollingChild != null && (this.nestedScrollingChildRef == null || onNestedScrollingChild.getNestedScrollingChild() != this.nestedScrollingChildRef.get())) {
                        this.nestedScrollingChildRef = new WeakReference<>(this.mOnNestedScrollingChild.getNestedScrollingChild());
                    }
                    WeakReference<View> weakReference = this.nestedScrollingChildRef;
                    if (weakReference != null) {
                        view = weakReference.get();
                    } else {
                        view = null;
                    }
                    if (view != null && coordinatorLayout.isPointInChildBounds(view, this.initialX, this.initialY)) {
                        this.activePointerId = motionEvent.getPointerId(UIUtil.getAdjustmentPointerIndex(motionEvent, motionEvent.getActionIndex()));
                        this.touchingScrollingChild = true;
                    }
                }
                if (this.activePointerId != -1 || coordinatorLayout.isPointInChildBounds(v, this.initialX, this.initialY)) {
                    z = false;
                } else {
                    z = true;
                }
                this.ignoreEvents = z;
            } else {
                this.ignoreEvents = true;
                return false;
            }
        } else if (actionMasked == 1) {
            COUIPanelPullUpListener cOUIPanelPullUpListener = this.mPullUpListener;
            if (cOUIPanelPullUpListener != null) {
                cOUIPanelPullUpListener.onCancel();
            }
        } else if (actionMasked == 3) {
            this.touchingScrollingChild = false;
            this.activePointerId = -1;
            if (this.ignoreEvents) {
                this.ignoreEvents = false;
                return false;
            }
        }
        if (!this.ignoreEvents && (cOUIViewDragHelper = this.viewDragHelper) != null && cOUIViewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.nestedScrollingChildRef;
        if (weakReference2 != null) {
            view2 = weakReference2.get();
        }
        if (view2 != null) {
            if (actionMasked != 2 || this.ignoreEvents || this.state == 1 || coordinatorLayout.isPointInChildBounds(view2, this.initialX, this.initialY) || this.viewDragHelper == null || Math.abs(((float) this.initialY) - motionEvent.getY()) <= ((float) this.viewDragHelper.getTouchSlop())) {
                return false;
            }
            return true;
        } else if (actionMasked != 2 || this.ignoreEvents || this.state == 1 || this.viewDragHelper == null || Math.abs(((float) this.initialY) - motionEvent.getY()) <= ((float) this.viewDragHelper.getTouchSlop())) {
            return false;
        } else {
            return true;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        boolean z;
        boolean z2;
        float f;
        MaterialShapeDrawable materialShapeDrawable;
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        float f2 = 1.0f;
        if (this.viewRef == null) {
            this.peekHeightMin = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            this.mDialogMaxHeight = this.mContext.getResources().getDimensionPixelOffset(R$dimen.coui_panel_max_height);
            setSystemGestureInsets(coordinatorLayout);
            this.viewRef = new WeakReference<>(v);
            if (this.shapeThemingEnabled && (materialShapeDrawable = this.materialShapeDrawable) != null) {
                ViewCompat.setBackground(v, materialShapeDrawable);
            }
            MaterialShapeDrawable materialShapeDrawable2 = this.materialShapeDrawable;
            if (materialShapeDrawable2 != null) {
                float f3 = this.elevation;
                if (f3 == -1.0f) {
                    f3 = ViewCompat.getElevation(v);
                }
                materialShapeDrawable2.setElevation(f3);
                if (this.state == 3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.isShapeExpanded = z2;
                MaterialShapeDrawable materialShapeDrawable3 = this.materialShapeDrawable;
                if (z2) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                materialShapeDrawable3.setInterpolation(f);
            }
            updateAccessibilityActions();
            if (ViewCompat.getImportantForAccessibility(v) == 0) {
                ViewCompat.setImportantForAccessibility(v, 1);
            }
        }
        if (this.viewDragHelper == null) {
            this.viewDragHelper = COUIViewDragHelper.create(coordinatorLayout, this.dragCallback);
        }
        int top = v.getTop();
        int i2 = this.mViewHeightType;
        if (i2 == 1 || i2 == 3) {
            getLayoutRect(coordinatorLayout, v, i);
            Rect rect = this.mLayoutRect;
            v.layout(rect.left, rect.top, rect.right, this.mLayoutBottom);
        } else {
            coordinatorLayout.onLayoutChild(v, i);
        }
        this.parentWidth = coordinatorLayout.getWidth();
        this.parentHeight = coordinatorLayout.getHeight();
        this.parentRootViewHeight = coordinatorLayout.getRootView().getHeight();
        this.parentMarginTop = COUIViewMarginUtil.getMargin(coordinatorLayout, 1);
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("onLayoutChild: parentHeight=");
            sb.append(this.parentHeight);
            sb.append(" parentRootViewHeight=");
            sb.append(this.parentRootViewHeight);
            sb.append(" marginTop=");
            ci5.a(sb, this.parentMarginTop, TAG);
        }
        if (v instanceof COUIPanelPercentFrameLayout) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = (COUIPanelPercentFrameLayout) v;
            f2 = cOUIPanelPercentFrameLayout.getRatio();
            z = cOUIPanelPercentFrameLayout.getHasAnchor();
        } else {
            z = false;
        }
        if (!this.mIsIgnoreExpandedOffsetChange) {
            int marginBottom = getMarginBottom(v);
            if (z) {
                this.fitToContentsOffset = 0;
            } else {
                this.fitToContentsOffset = (int) Math.max(0.0f, (((float) (this.parentHeight - marginBottom)) / f2) - (((float) (v.getHeight() - this.mPanelPaddingBottom)) / f2));
            }
            if (this.mIsHandlePanel) {
                this.expandedOffset = this.fitToContentsOffset;
            }
        }
        if (DEBUG) {
            StringBuilder sb2 = new StringBuilder("updateFollowHandPanelLocation fitToContentsOffset:");
            sb2.append(this.fitToContentsOffset);
            sb2.append(" expandOffset=");
            sb2.append(this.expandedOffset);
            sb2.append(" mIsHandlePanel=");
            al2.a(sb2, this.mIsHandlePanel, TAG);
        }
        this.mIsIgnoreExpandedOffsetChange = false;
        calculateHalfExpandedOffset();
        calculateCollapsedOffset();
        int i3 = this.state;
        if (i3 == 3) {
            int i4 = this.mViewHeightType;
            if (i4 == 2) {
                ViewCompat.offsetTopAndBottom(v, this.mCurTop);
            } else if (i4 != 4) {
                ViewCompat.offsetTopAndBottom(v, getExpandedOffset());
            } else {
                ViewCompat.offsetTopAndBottom(v, this.mCurTop);
                setOutlineBottomOffset(Math.abs(this.mWantTop - this.mCurTop) * -2);
                v.invalidateOutline();
            }
        } else if (i3 == 6) {
            ViewCompat.offsetTopAndBottom(v, this.halfExpandedOffset);
        } else if (this.hideable && i3 == 5) {
            ViewCompat.offsetTopAndBottom(v, this.parentHeight);
        } else if (i3 == 4) {
            ViewCompat.offsetTopAndBottom(v, this.collapsedOffset);
        } else if (i3 == 1 || i3 == 2) {
            ViewCompat.offsetTopAndBottom(v, top - v.getTop());
        }
        if (DEBUG) {
            Log.e(TAG, "behavior parentHeight: " + this.parentHeight + " marginBottom: " + getMarginBottom(v) + "\n mDesignBottomSheetFrameLayout.getRatio()" + f2 + " fitToContentsOffset: " + this.fitToContentsOffset + " H: " + v.getMeasuredHeight() + "\n Y: " + v.getY() + " getExpandedOffset" + getExpandedOffset());
        }
        this.nestedScrollingChildRef = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onMeasureChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i, int i2, int i3, int i4) {
        boolean onMeasureChild = super.onMeasureChild(coordinatorLayout, v, i, i2, View.MeasureSpec.makeMeasureSpec(v.getPaddingBottom() + View.MeasureSpec.getSize(i3), View.MeasureSpec.getMode(i3)), i4);
        int measuredHeight = v.getMeasuredHeight();
        if (!this.mStartHeightChangeAnim || getState() != 3 || this.mLayoutAtMaxHeight || measuredHeight == this.mLastMeasureHeight) {
            this.mViewHeightType = 0;
            this.mStartHeightChangeAnim = false;
        } else {
            if (this.mPanelHeightChangeAnim == null) {
                createPanelHeightChangeAnim();
            }
            setOutlineBottomOffset(0);
            this.mCurTop = v.getTop();
            this.mWantTop = getWantTop(v, measuredHeight);
            int i5 = this.mLastMeasureHeight;
            if (measuredHeight < i5) {
                this.mLayoutBottom = i5;
                if (!isPanelCenterDisplay()) {
                    this.mViewHeightType = 1;
                } else {
                    this.mViewHeightType = 3;
                }
                this.mPanelHeightChangeAnim.setStartValue((float) this.mCurTop);
                this.mPanelHeightChangeAnim.animateToFinalPosition((float) this.mWantTop);
            } else if (measuredHeight > i5) {
                if (!isPanelCenterDisplay()) {
                    this.mViewHeightType = 2;
                } else {
                    this.mViewHeightType = 4;
                }
                this.mPanelHeightChangeAnim.setStartValue((float) this.mCurTop);
                this.mPanelHeightChangeAnim.animateToFinalPosition((float) this.mWantTop);
            }
        }
        this.mLastMeasureHeight = measuredHeight;
        return onMeasureChild;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2) {
        WeakReference<View> weakReference;
        this.mYVelocity = -f2;
        if (this.mIsNestedScrollingCheckEnabled || (weakReference = this.nestedScrollingChildRef) == null || view != weakReference.get()) {
            return false;
        }
        if (this.state != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        View view2;
        if (i3 != 1 && !this.mIsNestedScrollingCheckEnabled) {
            WeakReference<View> weakReference = this.nestedScrollingChildRef;
            if (weakReference != null) {
                view2 = weakReference.get();
            } else {
                view2 = null;
            }
            if (view == view2) {
                int top = v.getTop();
                int i4 = top - i2;
                if (i2 > 0) {
                    if (i4 < getExpandedOffset()) {
                        iArr[1] = top - getExpandedOffset();
                        calculatePanelOutsideAlpha(v);
                        if (this.mPhysicsEnable) {
                            dragToNewTop(v, (float) getExpandedOffset());
                        } else {
                            ViewCompat.offsetTopAndBottom(v, -iArr[1]);
                        }
                        setStateInternal(3);
                    } else if (this.draggable) {
                        calculatePanelOutsideAlpha(v);
                        iArr[1] = i2;
                        if (this.mPhysicsEnable) {
                            dragToNewTop(v, (float) i4);
                        } else {
                            ViewCompat.offsetTopAndBottom(v, -i2);
                        }
                        setStateInternal(1);
                    } else {
                        return;
                    }
                } else if (i2 < 0 && !view.canScrollVertically(-1)) {
                    if (i4 > this.collapsedOffset && !this.hideable) {
                        calculatePanelOutsideAlpha(v);
                        int i5 = this.collapsedOffset;
                        int i6 = top - i5;
                        iArr[1] = i6;
                        if (this.mPhysicsEnable) {
                            dragToNewTop(v, (float) i5);
                        } else {
                            ViewCompat.offsetTopAndBottom(v, -i6);
                        }
                        setStateInternal(4);
                    } else if (this.draggable) {
                        iArr[1] = i2;
                        if (i2 < -100) {
                            i2 = (int) (((float) i2) * 0.5f);
                        }
                        calculatePanelOutsideAlpha(v);
                        if (this.mPhysicsEnable) {
                            dragToNewTop(v, (float) i4);
                        } else {
                            ViewCompat.offsetTopAndBottom(v, -i2);
                        }
                        setStateInternal(1);
                    } else {
                        return;
                    }
                }
                if (!this.mPhysicsEnable) {
                    dispatchOnSlide(v.getTop());
                }
                this.lastNestedScrollDy = i2;
                this.nestedScrolled = true;
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onRestoreInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        restoreOptionalState(savedState);
        int i = savedState.state;
        if (i == 1 || i == 2) {
            this.state = 4;
        } else {
            this.state = i;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @NonNull
    public Parcelable onSaveInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), (COUIBottomSheetBehavior<?>) this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
        this.lastNestedScrollDy = 0;
        this.nestedScrolled = false;
        if ((i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i) {
        int i2;
        if (this.mPhysicsEnable) {
            iu5 iu5 = this.mDragBehavior;
            if (iu5.p) {
                iu5.v();
                this.mDragChild = null;
            }
        }
        int i3 = 3;
        if (v.getTop() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        if (weakReference != null && view == weakReference.get() && this.nestedScrolled) {
            if (this.lastNestedScrollDy <= 0) {
                boolean z = true;
                if (this.hideable && shouldHide(v, getYVelocity())) {
                    COUIPanelDragListener cOUIPanelDragListener = this.mCOUIPanelDragListener;
                    if (cOUIPanelDragListener == null || !cOUIPanelDragListener.onDragWhileEditing()) {
                        i2 = this.parentRootViewHeight;
                        this.mCanHideKeyboard = true;
                        i3 = 5;
                    } else {
                        i2 = this.fitToContentsOffset;
                        this.mCanHideKeyboard = false;
                    }
                } else if (this.lastNestedScrollDy == 0) {
                    int top = v.getTop();
                    if (!this.fitToContents) {
                        int i4 = this.halfExpandedOffset;
                        if (top < i4) {
                            if (top < Math.abs(top - this.collapsedOffset)) {
                                i2 = this.expandedOffset;
                            } else {
                                i2 = this.halfExpandedOffset;
                            }
                        } else if (Math.abs(top - i4) < Math.abs(top - this.collapsedOffset)) {
                            i2 = this.halfExpandedOffset;
                        } else {
                            i2 = this.collapsedOffset;
                            i3 = 4;
                        }
                        i3 = 6;
                    } else if (Math.abs(top - this.fitToContentsOffset) < Math.abs(top - this.collapsedOffset)) {
                        i2 = this.fitToContentsOffset;
                    } else {
                        i2 = this.collapsedOffset;
                        i3 = 4;
                    }
                } else {
                    if (this.fitToContents) {
                        COUIPanelDragListener cOUIPanelDragListener2 = this.mCOUIPanelDragListener;
                        if (cOUIPanelDragListener2 == null) {
                            i2 = this.collapsedOffset;
                        } else if (cOUIPanelDragListener2.onDragWhileEditing()) {
                            i2 = this.fitToContentsOffset;
                        } else {
                            i2 = this.parentRootViewHeight;
                            i3 = 5;
                        }
                    } else {
                        int top2 = v.getTop();
                        int i5 = this.halfExpandedOffset;
                        if (top2 <= i5 || top2 >= this.collapsedOffset) {
                            z = false;
                        }
                        if (this.mPressDownState == 6 && z) {
                            i2 = this.collapsedOffset;
                        } else if (Math.abs(top2 - i5) < Math.abs(top2 - this.collapsedOffset)) {
                            i2 = this.halfExpandedOffset;
                            i3 = 6;
                        } else {
                            i2 = this.collapsedOffset;
                        }
                    }
                    i3 = 4;
                }
            } else if (this.fitToContents) {
                i2 = this.fitToContentsOffset;
            } else {
                int top3 = v.getTop();
                int i6 = this.halfExpandedOffset;
                if (top3 > i6) {
                    i3 = 6;
                    i2 = i6;
                } else {
                    i2 = this.expandedOffset;
                }
            }
            startSettlingAnimation(v, i3, i2, false);
            this.nestedScrolled = false;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.state == 1 && actionMasked == 0) {
            return true;
        }
        COUIViewDragHelper cOUIViewDragHelper = this.viewDragHelper;
        if (cOUIViewDragHelper != null) {
            try {
                cOUIViewDragHelper.processTouchEvent(motionEvent);
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }
        if (actionMasked == 0) {
            reset();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        this.mYVelocity = getYVelocity();
        if (actionMasked == 2 && !this.ignoreEvents && this.viewDragHelper != null && Math.abs(((float) this.initialY) - motionEvent.getY()) > ((float) this.viewDragHelper.getTouchSlop())) {
            this.viewDragHelper.captureChildView(v, motionEvent.getPointerId(UIUtil.getAdjustmentPointerIndex(motionEvent, motionEvent.getActionIndex())));
        }
        return !this.ignoreEvents;
    }

    public void removeBottomSheetCallback(@NonNull COUIBottomSheetCallback cOUIBottomSheetCallback) {
        this.callbacks.remove(cOUIBottomSheetCallback);
    }

    @Deprecated
    public void setBottomSheetCallback(COUIBottomSheetCallback cOUIBottomSheetCallback) {
        if (DEBUG) {
            Log.w(TAG, "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        }
        this.callbacks.clear();
        if (cOUIBottomSheetCallback != null) {
            this.callbacks.add(cOUIBottomSheetCallback);
        }
    }

    public void setCanHideKeyboard(boolean z) {
        this.mCanHideKeyboard = z;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setDraggable(boolean z) {
        this.draggable = z;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setExpandedOffset(int i) {
        if (i >= 0) {
            this.expandedOffset = i;
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setFitToContents(boolean z) {
        int i;
        if (this.fitToContents != z) {
            this.fitToContents = z;
            if (this.viewRef != null) {
                calculateCollapsedOffset();
            }
            if (!this.fitToContents || this.state != 6) {
                i = this.state;
            } else {
                i = 3;
            }
            setStateInternal(i);
            updateAccessibilityActions();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setGestureInsetBottomIgnored(boolean z) {
        this.gestureInsetBottomIgnored = z;
    }

    public void setGlobalDrag(boolean z) {
        this.mGlobalDrag = z;
    }

    public void setHalfExpandOffsetUseParentRootViewHeight(boolean z) {
        this.mHalfExpandOffsetUseParentRootViewHeight = z;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setHalfExpandedRatio(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.halfExpandedRatio = f;
        if (this.viewRef != null) {
            calculateHalfExpandedOffset();
        }
    }

    public void setHeightChangeAnim(boolean z) {
        WeakReference<V> weakReference;
        this.mStartHeightChangeAnim = z;
        if (z && isPanelCenterDisplay() && (weakReference = this.viewRef) != null && (weakReference.get() instanceof COUIPanelPercentFrameLayout)) {
            ((COUIPanelPercentFrameLayout) this.viewRef.get()).prepareForOutlineProvider();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    @SuppressLint({"WrongConstant"})
    public void setHideable(boolean z) {
        if (this.hideable != z) {
            this.hideable = z;
            if (!z && this.state == 5) {
                setPanelState(4);
            }
            updateAccessibilityActions();
        }
    }

    public void setIsHandlePanel(boolean z) {
        this.mIsHandlePanel = z;
    }

    public void setIsInTinyScreen(boolean z) {
        this.mIsInTinyScreen = z;
    }

    public void setIsNestedScrollingCheckEnabled(boolean z) {
        this.mIsNestedScrollingCheckEnabled = z;
    }

    public void setLayoutAtMaxHeight(boolean z) {
        this.mLayoutAtMaxHeight = z;
    }

    public void setOnNestedScrollingChild(OnNestedScrollingChild onNestedScrollingChild) {
        this.mOnNestedScrollingChild = onNestedScrollingChild;
    }

    public void setOnPanelHeightChangeAnimListener(OnPanelHeightChangeAnimListener onPanelHeightChangeAnimListener) {
        this.mPanelHeightChangeAnimListener = onPanelHeightChangeAnimListener;
    }

    public void setPanelDragListener(COUIPanelDragListener cOUIPanelDragListener) {
        this.mCOUIPanelDragListener = cOUIPanelDragListener;
    }

    public void setPanelPaddingBottom(int i) {
        this.mPanelPaddingBottom = i;
    }

    public void setPanelPeekHeight(int i) {
        setPanelPeekHeight(i, false);
    }

    public void setPanelSkipCollapsed(boolean z) {
        this.skipCollapsed = z;
    }

    public void setPanelState(int i) {
        if (i != this.state) {
            if (this.viewRef != null) {
                settleToStatePendingLayout(i);
            } else if (i == 4 || i == 3 || i == 6 || (this.hideable && i == 5)) {
                this.state = i;
            }
        }
    }

    public void setPullUpListener(COUIPanelPullUpListener cOUIPanelPullUpListener) {
        this.mPullUpListener = cOUIPanelPullUpListener;
    }

    public void setPullUpToDismissPanelListener(PullUpToDismissPanelListener pullUpToDismissPanelListener) {
        this.mPullUpToDismissPanelListener = pullUpToDismissPanelListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setSaveFlags(int i) {
        this.saveFlags = i;
    }

    public void setStateInternal(int i) {
        V v;
        if (this.state != i) {
            this.state = i;
            WeakReference<V> weakReference = this.viewRef;
            if (!(weakReference == null || (v = weakReference.get()) == null)) {
                if (i == 3) {
                    updateImportantForAccessibility(true);
                } else if (i == 6 || i == 5 || i == 4) {
                    updateImportantForAccessibility(false);
                }
                updateDrawableForTargetState(i);
                for (int i2 = 0; i2 < this.callbacks.size(); i2++) {
                    this.callbacks.get(i2).onStateChanged(v, i);
                }
                updateAccessibilityActions();
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setUpdateImportantForAccessibilityOnSiblings(boolean z) {
        this.updateImportantForAccessibilityOnSiblings = z;
    }

    public void settleToState(@NonNull View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.collapsedOffset;
        } else if (i == 6) {
            i2 = this.halfExpandedOffset;
            if (this.fitToContents && i2 <= (i3 = this.fitToContentsOffset)) {
                i = 3;
                i2 = i3;
            }
        } else if (i == 3) {
            i2 = getExpandedOffset();
        } else if (!this.hideable || i != 5) {
            throw new IllegalArgumentException(bic.a("Illegal state argument: ", i));
        } else {
            i2 = this.parentRootViewHeight;
        }
        startSettlingAnimation(view, i, i2, false);
    }

    public boolean shouldHide(@NonNull View view, float f) {
        if (this.skipCollapsed) {
            return true;
        }
        if (view.getTop() < this.collapsedOffset) {
            return false;
        }
        if (Math.abs(((f * 0.1f) + ((float) view.getTop())) - ((float) this.collapsedOffset)) / ((float) calculatePeekHeight()) > 0.5f) {
            return true;
        }
        return false;
    }

    public void startSettleRunnable(View view, int i, int i2) {
        if (this.mPanelHeightChangeAnim == null) {
            createPanelHeightChangeAnim();
        }
        if (!this.mPanelHeightChangeAnim.isRunning()) {
            this.mSettleTargetState = i;
            COUIViewDragHelper cOUIViewDragHelper = this.viewDragHelper;
            if (cOUIViewDragHelper == null || cOUIViewDragHelper.getCapturedView() == null || this.viewDragHelper.getViewDragState() != 2) {
                setStateInternal(this.mSettleTargetState);
                return;
            }
            setShakeHandMovingDirection(this.mYVelocity);
            int top = this.viewDragHelper.getCapturedView().getTop();
            this.mStartTopValue = top;
            this.mPanelHeightChangeAnim.setStartValue((float) top);
            this.mPanelHeightChangeAnim.setStartVelocity(this.mYVelocity);
            this.mPanelHeightChangeAnim.animateToFinalPosition((float) i2);
            return;
        }
        this.mSettleTargetState = i;
    }

    public void startSettlingAnimation(View view, int i, int i2, boolean z) {
        boolean z2;
        if (!z || getState() != 1) {
            z2 = this.viewDragHelper.smoothSlideViewTo(view, view.getLeft(), i2);
        } else {
            z2 = this.viewDragHelper.settleCapturedViewAt(view.getLeft(), i2);
        }
        if (z2) {
            setStateInternal(2);
            updateDrawableForTargetState(i);
            float yVelocity = getYVelocity();
            if (this.mIsInTinyScreen) {
                if (i == 5) {
                    startPanelTranslateAnimation(view, 0, this.mContext.getResources().getDimensionPixelOffset(R$dimen.coui_panel_max_height_tiny_screen), DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION, new COUIOutEaseInterpolator());
                } else {
                    startSettleRunnable(view, i, i2);
                }
            } else if (i != 5 || yVelocity <= 10000.0f) {
                startSettleRunnable(view, i, i2);
            } else {
                startDragToHiddenAnimation(view);
            }
        } else {
            setStateInternal(i);
        }
        PullUpToDismissPanelListener pullUpToDismissPanelListener = this.mPullUpToDismissPanelListener;
        if (pullUpToDismissPanelListener != null && i == 5) {
            pullUpToDismissPanelListener.onPullUpDismiss();
        }
    }

    private void createMaterialShapeDrawable(@NonNull Context context, AttributeSet attributeSet, boolean z, @Nullable ColorStateList colorStateList) {
        if (this.shapeThemingEnabled) {
            this.shapeAppearanceModelDefault = ShapeAppearanceModel.builder(context, attributeSet, R.attr.bottomSheetStyle, DEF_STYLE_RES).build();
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.shapeAppearanceModelDefault);
            this.materialShapeDrawable = materialShapeDrawable;
            materialShapeDrawable.initializeElevationOverlay(context);
            if (!z || colorStateList == null) {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.materialShapeDrawable.setTint(typedValue.data);
                return;
            }
            this.materialShapeDrawable.setFillColor(colorStateList);
        }
    }

    private void setPanelPeekHeight(int i, boolean z) {
        V v;
        boolean z2 = true;
        if (i == -1) {
            if (!this.peekHeightAuto) {
                this.peekHeightAuto = true;
            }
            z2 = false;
        } else {
            if (this.peekHeightAuto || this.peekHeight != i) {
                this.peekHeightAuto = false;
                this.peekHeight = Math.max(0, i);
            }
            z2 = false;
        }
        if (z2 && this.viewRef != null) {
            calculateCollapsedOffset();
            if (this.state == 4 && (v = this.viewRef.get()) != null) {
                if (z) {
                    settleToStatePendingLayout(this.state);
                } else {
                    v.requestLayout();
                }
            }
        }
    }

    public void onAnimationCancel(jn1 jn1) {
    }

    @Override // com.oplus.aiunit.vision.yx0
    public void onAnimationEnd(jn1 jn1) {
    }

    @Override // com.oplus.aiunit.vision.yx0
    public void onAnimationStart(jn1 jn1) {
    }

    /* loaded from: classes5.dex */
    public interface OnPanelHeightChangeAnimListener {
        default void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f) {
        }

        default void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr) {
    }
}
