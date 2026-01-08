package com.coui.appcompat.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.icu.text.DecimalFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.math.COUIMathUtils;
import com.coui.appcompat.soundloadutil.COUISoundLoadUtil;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.df1;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.zr2;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.oplus.wrapper.os.SystemProperties;
import com.support.picker.R$attr;
import com.support.picker.R$dimen;
import com.support.picker.R$raw;
import com.support.picker.R$string;
import com.support.picker.R$style;
import com.support.picker.R$styleable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* loaded from: classes5.dex */
public class COUINumberPicker extends LinearLayout {
    public static final int ALIGN_LEFT = 1;
    public static final int ALIGN_MIDDLE = 0;
    public static final int ALIGN_RIGHT = 2;
    private static final float BASE_RATIO = 0.6f;
    private static final int CALCULATE_MAX_COUNT = 100;
    private static final long DEFAULT_LONG_PRESS_UPDATE_INTERVAL = 300;
    private static final int LOW_VELOCITY_THRESHOLD = 1000;
    private static final int MAX_VELOCITY = 5000;
    private static final int MID_VELOCITY_THRESHOLD = 2000;
    private static final int MILLISECOND_VELOCITY_UNIT = 1000;
    private static final int MINIMUM_FLING_VELOCITY = 750;
    private static final int MIN_BACKGROUND_DIVIDER_HEIGHT = 1;
    private static final int MSG_PLAY_SOUND = 0;
    private static final int MSG_PLAY_VIBRATE = 2;
    private static final int MSG_TALKBACK_VALUE_CHANGE = 1;
    private static final float NEXT_VALUE_ERROR = 0.05f;
    private static final int ONE_SECOND_MILLIS = 1000;
    private static final int PLAY_VIBRATE_DELAY_DURATION = 40;
    private static final float POINT_ZERO_ONE = 0.01f;
    private static final int SELECTOR_ADJUSTMENT_DURATION_MILLIS = 300;
    public static final int SELECTOR_INDEX_IGNORE = Integer.MIN_VALUE;
    private static final int SELECTOR_ITEM_DRAW_OUTSIDE_CACHE_NUMBER = 1;
    private static final int SELECTOR_MAX_FLING_VELOCITY_ADJUSTMENT = 8;
    private static final int SELECTOR_WHEEL_ITEM_COUNT_DEFAULT = 5;
    private static final int SIZE_UNSPECIFIED = -1;
    private static final int SNAP_SCROLL_DURATION = 300;
    private static final int STACK_DEPTH = 30;
    private static final String TAG = "COUINumberPicker";
    private static final float TOP_AND_BOTTOM_FADING_EDGE_STRENGTH = 0.9f;
    private static final float VALUE_SIXTY = 60.0f;
    private static final float VELOCITY_SPEED_UP_RATIO = 1.8f;
    public static final int VIBRATE_LEVEL_CRISP = 0;
    public static final int VIBRATE_LEVEL_SOFT = 1;
    private final int MAX_SCROLL_OFFSET;
    private AccessibilityManager mAccessibilityManager;
    private AccessibilityNodeProviderImpl mAccessibilityNodeProvider;
    private final Scroller mAdjustScroller;
    private int mAlignPosition;
    private int mAlphaEnd;
    private int mAlphaStart;
    private int mBackgroundColor;
    private int mBackgroundDividerHeight;
    private int mBackgroundLeft;
    private Paint mBackgroundPaint;
    private int mBackgroundRadius;
    private int mBlueEnd;
    private int mBlueStart;
    private int mBottomSelectionDividerBottom;
    private int mCalculateCount;
    private ChangeCurrentByOneFromLongPressCommand mChangeCurrentByOneFromLongPressCommand;
    private int mClickSoundId;
    private boolean mCurrentLanguageTooLong;
    private int mCurrentScrollOffset;
    private int mDebugY;
    private boolean mDecrementVirtualButtonPressed;
    private int mDeltaMoveY;
    private float mDiffusion;
    private String[] mDisplayedValues;
    private int mDrawItemOffsetY;
    private boolean mEnableAdaptiveVibrator;
    private final float mFlingFriction;
    private final Scroller mFlingScroller;
    int mFocusTextColor;
    private int mFocusTextSize;
    private Formatter mFormatter;
    private int mGradientPositionBottom;
    private int mGradientPositionTop;
    private int mGreenEnd;
    private int mGreenStart;
    private Handler mHandler;
    private boolean mHasBackground;
    private boolean mHasMotorVibrator;
    private boolean mIgnorable;
    private float mIgnoreBarHeight;
    private float mIgnoreBarSpacing;
    private float mIgnoreBarWidth;
    private boolean mIncrementVirtualButtonPressed;
    private int mInitTextMargin;
    private long mLastDownEventTime;
    private float mLastDownEventY;
    private float mLastDownOrMoveEventY;
    private int mLastHandledDownDpadKeyCode;
    private int mLastHoveredChildVirtualViewId;
    private Object mLinearMotorVibrator;
    private long mLongPressUpdateInterval;
    private final int mMaxHeight;
    private int mMaxValue;
    private int mMaxViewWidth;
    private int mMaxWidth;
    private int mMaximumFlingVelocity;
    private final Paint mMeasureTextSelectorPaint;
    private final int mMinHeight;
    private int mMinValue;
    private final int mMinWidth;
    private int mMinimumFlingVelocity;
    private float mNormalTextBottom;
    int mNormalTextColor;
    private int mNormalTextSize;
    private float mNormalTextTop;
    private int mNumberPickerPaddingLeft;
    private int mNumberPickerPaddingRight;
    private OnScrollListener mOnScrollListener;
    private OnScrollingStopListener mOnScrollingStopListener;
    private OnValueChangeListener mOnValueChangeListener;
    private boolean mPerformClickOnTap;
    private final float mPhysicalCoeff;
    private int mPickerOffset;
    private final float mPpi;
    private final PressedStateHelper mPressedStateHelper;
    private int mPreviousScrollerY;
    private int mPreviousTime;
    private int mRedEnd;
    private int mRedStart;
    int mRefreshStyle;
    private int mScrollState;
    private int mScrollerVelocity;
    private int mSelectedValueWidth;
    private int mSelectorElementHeight;
    private final SparseArray<String> mSelectorIndexToStringCache;
    private int[] mSelectorIndices;
    private int mSelectorItemCount;
    private int mSelectorMiddleItemIndex;
    private int mSelectorTextGapHeight;
    private final Paint mSelectorWheelPaint;
    private COUISoundLoadUtil mSoundUtil;
    private long mStartCalculateTime;
    private String mTalkbackSuffix;
    private int mTextMargin;
    private int mTopSelectionDividerTop;
    private int mTouchEffectInterval;
    private NumberPickerHandlerThread mTouchEffectThread;
    private int mTouchSlop;
    private TwoDigitFormatter mTwoDigitFormatter;
    private int mUnitMargin;
    private int mUnitMarginBottom;
    private int mUnitMinWidth;
    private String mUnitText;
    private final Paint mUnitTextPaint;
    private int mUnitTextSize;
    private int mValue;
    private VelocityTracker mVelocityTracker;
    private int mVelocityY;
    private boolean mVerticalFadingEdgeEnable;
    private float mVibrateIntensity;
    private int mVibrateLevel;
    private int mVisualWidth;
    private boolean mWrapSelectorWheel;
    private boolean mWrapSelectorWheelPreferred;
    private static final PathInterpolator FLING_INTERPOLATOR = new PathInterpolator(0.0f, 0.0f, 0.4f, 1.0f);
    private static final PathInterpolator SLOW_FLING_INTERPOLATOR = new PathInterpolator(0.0f, 0.23f, 0.1f, 1.0f);
    private static final float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* loaded from: classes5.dex */
    public class AccessibilityNodeProviderImpl extends AccessibilityNodeProvider {
        private static final int UNDEFINED = Integer.MIN_VALUE;
        private static final int VIRTUAL_VIEW_ID = 0;
        private static final int VIRTUAL_VIEW_ID_DECREMENT = 3;
        private static final int VIRTUAL_VIEW_ID_INCREMENT = 1;
        private static final int VIRTUAL_VIEW_ID_INPUT = 2;
        private final Rect mTempRect = new Rect();
        private final int[] mTempArray = new int[2];
        private int mAccessibilityFocusedView = Integer.MIN_VALUE;

        public AccessibilityNodeProviderImpl() {
        }

        private AccessibilityNodeInfo createAccessibilityNodeInfoForNumberPicker(String str, int i, int i2, int i3, int i4) {
            boolean z;
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setClassName(COUINumberPicker.class.getName());
            obtain.setPackageName(COUINumberPicker.this.getContext().getPackageName());
            obtain.setSource(COUINumberPicker.this);
            if (!TextUtils.isEmpty(COUINumberPicker.this.mTalkbackSuffix)) {
                StringBuilder a2 = wdo.a(str);
                a2.append(COUINumberPicker.this.mTalkbackSuffix);
                str = a2.toString();
            }
            obtain.setText(str);
            obtain.setStateDescription(str);
            obtain.setParent((View) COUINumberPicker.this.getParentForAccessibility());
            obtain.setEnabled(COUINumberPicker.this.isEnabled());
            obtain.setScrollable(true);
            obtain.setFocusable(true);
            if (this.mAccessibilityFocusedView == -1) {
                z = true;
            } else {
                z = false;
            }
            obtain.setAccessibilityFocused(z);
            Rect rect = this.mTempRect;
            rect.set(i, i2, i3, i4);
            obtain.setBoundsInParent(rect);
            obtain.setVisibleToUser(COUINumberPicker.this.isVisibleToUserRef(null));
            int[] iArr = this.mTempArray;
            COUINumberPicker.this.getLocationOnScreen(iArr);
            rect.offset(iArr[0], iArr[1]);
            obtain.setBoundsInScreen(rect);
            if (this.mAccessibilityFocusedView != -1) {
                obtain.addAction(64);
            }
            if (this.mAccessibilityFocusedView == -1) {
                obtain.addAction(128);
            }
            if (COUINumberPicker.this.isEnabled()) {
                obtain.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
                obtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, (float) (COUINumberPicker.this.getMinValue() - 1), (float) (COUINumberPicker.this.getMaxValue() + 1), (float) COUINumberPicker.this.getValue()));
                AccessibilityNodeInfoCompat.wrap(obtain).setRoleDescription(COUINumberPicker.this.getContext().getResources().getString(R$string.time_picker));
                if (COUINumberPicker.this.getWrapSelectorWheel() || COUINumberPicker.this.getValue() < COUINumberPicker.this.getMaxValue()) {
                    obtain.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                    obtain.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN);
                }
                if (COUINumberPicker.this.getWrapSelectorWheel() || COUINumberPicker.this.getValue() > COUINumberPicker.this.getMinValue()) {
                    obtain.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                    obtain.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP);
                }
            }
            return obtain;
        }

        private void findAccessibilityNodeInfosByTextInChild(String str, int i, List<AccessibilityNodeInfo> list) {
            if (i == 1) {
                String virtualText = getVirtualText(COUINumberPicker.this.mValue + 1);
                if (!TextUtils.isEmpty(virtualText) && virtualText.toString().toLowerCase().contains(str)) {
                    list.add(createAccessibilityNodeInfo(1));
                }
            } else if (i == 3) {
                String virtualText2 = getVirtualText(COUINumberPicker.this.mValue - 1);
                if (!TextUtils.isEmpty(virtualText2) && virtualText2.toString().toLowerCase().contains(str)) {
                    list.add(createAccessibilityNodeInfo(3));
                }
            }
        }

        private String getVirtualText(int i) {
            if (COUINumberPicker.this.mWrapSelectorWheel) {
                i = COUINumberPicker.this.getWrappedSelectorIndex(i);
            }
            if (i > COUINumberPicker.this.mMaxValue || i < COUINumberPicker.this.mMinValue) {
                return null;
            }
            if (COUINumberPicker.this.mDisplayedValues == null) {
                return COUINumberPicker.this.formatNumber(i);
            }
            return COUINumberPicker.this.mDisplayedValues[i - COUINumberPicker.this.mMinValue];
        }

        private void sendAccessibilityEventForVirtualText(int i, String str) {
            if (!TextUtils.isEmpty(COUINumberPicker.this.mTalkbackSuffix)) {
                StringBuilder a2 = wdo.a(str);
                a2.append(COUINumberPicker.this.mTalkbackSuffix);
                str = a2.toString();
            }
            if (COUINumberPicker.this.mAccessibilityManager.isEnabled()) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain(i);
                obtain.setPackageName(COUINumberPicker.this.getContext().getPackageName());
                obtain.getText().add(str);
                obtain.setEnabled(COUINumberPicker.this.isEnabled());
                obtain.setSource(COUINumberPicker.this, -1);
                COUINumberPicker cOUINumberPicker = COUINumberPicker.this;
                cOUINumberPicker.requestSendAccessibilityEvent(cOUINumberPicker, obtain);
            }
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            if (i != -1) {
                return super.createAccessibilityNodeInfo(i);
            }
            return createAccessibilityNodeInfoForNumberPicker(getVirtualText(COUINumberPicker.this.mValue), COUINumberPicker.this.getScrollX(), COUINumberPicker.this.getScrollY(), (COUINumberPicker.this.getRight() - COUINumberPicker.this.getLeft()) + COUINumberPicker.this.getScrollX(), (COUINumberPicker.this.getBottom() - COUINumberPicker.this.getTop()) + COUINumberPicker.this.getScrollY());
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            if (TextUtils.isEmpty(str)) {
                return Collections.emptyList();
            }
            String lowerCase = str.toLowerCase();
            ArrayList arrayList = new ArrayList();
            if (i == -1) {
                findAccessibilityNodeInfosByTextInChild(lowerCase, 3, arrayList);
                findAccessibilityNodeInfosByTextInChild(lowerCase, 2, arrayList);
                findAccessibilityNodeInfosByTextInChild(lowerCase, 1, arrayList);
                return arrayList;
            } else if (i != 1 && i != 2 && i != 3) {
                return super.findAccessibilityNodeInfosByText(str, i);
            } else {
                findAccessibilityNodeInfosByTextInChild(lowerCase, i, arrayList);
                return arrayList;
            }
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            if (i == -1) {
                if (i2 != 64) {
                    if (i2 != 128) {
                        if (i2 != 4096) {
                            if (i2 == 8192) {
                                if (!COUINumberPicker.this.isEnabled()) {
                                    return false;
                                }
                                COUINumberPicker.this.onScrollStateChange(2);
                                COUINumberPicker.this.changeValueByOne(false);
                                return true;
                            }
                        } else if (!COUINumberPicker.this.isEnabled()) {
                            return false;
                        } else {
                            COUINumberPicker.this.onScrollStateChange(2);
                            COUINumberPicker.this.changeValueByOne(true);
                            return true;
                        }
                    } else if (this.mAccessibilityFocusedView != i) {
                        return false;
                    } else {
                        this.mAccessibilityFocusedView = Integer.MIN_VALUE;
                        COUINumberPicker.this.sendAccessibilityEvent(65536);
                        return true;
                    }
                } else if (this.mAccessibilityFocusedView == i) {
                    return false;
                } else {
                    this.mAccessibilityFocusedView = i;
                    COUINumberPicker.this.sendAccessibilityEvent(32768);
                    return true;
                }
            }
            return super.performAction(i, i2, bundle);
        }

        public void sendAccessibilityEventForVirtualView(int i, int i2) {
            if (i == -1) {
                sendAccessibilityEventForVirtualText(i2, getVirtualText(COUINumberPicker.this.mValue));
            }
        }
    }

    /* loaded from: classes5.dex */
    public class ChangeCurrentByOneFromLongPressCommand implements Runnable {
        private boolean mIncrement;

        public ChangeCurrentByOneFromLongPressCommand() {
        }

        /* access modifiers changed from: private */
        public void setStep(boolean z) {
            this.mIncrement = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            COUINumberPicker.this.changeValueByOne(this.mIncrement);
            COUINumberPicker cOUINumberPicker = COUINumberPicker.this;
            cOUINumberPicker.postDelayed(this, cOUINumberPicker.mLongPressUpdateInterval);
        }
    }

    /* loaded from: classes5.dex */
    public interface Formatter {
        String format(int i);
    }

    /* loaded from: classes5.dex */
    public interface OnScrollListener {
        public static final int SCROLL_STATE_FLING = 2;
        public static final int SCROLL_STATE_IDLE = 0;
        public static final int SCROLL_STATE_TOUCH_SCROLL = 1;

        void onScrollStateChange(COUINumberPicker cOUINumberPicker, int i);
    }

    /* loaded from: classes5.dex */
    public interface OnScrollingStopListener {
        void onScrollingStop();
    }

    /* loaded from: classes5.dex */
    public interface OnValueChangeListener {
        void onValueChange(COUINumberPicker cOUINumberPicker, int i, int i2);
    }

    /* loaded from: classes5.dex */
    public class PressedStateHelper implements Runnable {
        public static final int BUTTON_DECREMENT = 2;
        public static final int BUTTON_INCREMENT = 1;
        private final int MODE_PRESS = 1;
        private final int MODE_TAPPED = 2;
        private int mManagedButton;
        private int mMode;

        public PressedStateHelper() {
        }

        public void buttonPressDelayed(int i) {
            cancel();
            this.mMode = 1;
            this.mManagedButton = i;
            COUINumberPicker.this.postDelayed(this, (long) ViewConfiguration.getTapTimeout());
        }

        public void buttonTapped(int i) {
            cancel();
            this.mMode = 2;
            this.mManagedButton = i;
            COUINumberPicker.this.post(this);
        }

        public void cancel() {
            this.mMode = 0;
            this.mManagedButton = 0;
            COUINumberPicker.this.removeCallbacks(this);
            if (COUINumberPicker.this.mIncrementVirtualButtonPressed) {
                COUINumberPicker.this.mIncrementVirtualButtonPressed = false;
                COUINumberPicker cOUINumberPicker = COUINumberPicker.this;
                cOUINumberPicker.invalidate(0, cOUINumberPicker.mBottomSelectionDividerBottom, COUINumberPicker.this.getRight(), COUINumberPicker.this.getBottom());
            }
            COUINumberPicker.this.mDecrementVirtualButtonPressed = false;
            if (COUINumberPicker.this.mDecrementVirtualButtonPressed) {
                COUINumberPicker cOUINumberPicker2 = COUINumberPicker.this;
                cOUINumberPicker2.invalidate(0, 0, cOUINumberPicker2.getRight(), COUINumberPicker.this.mTopSelectionDividerTop);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.mMode;
            if (i == 1) {
                int i2 = this.mManagedButton;
                if (i2 == 1) {
                    COUINumberPicker.this.mIncrementVirtualButtonPressed = true;
                    COUINumberPicker cOUINumberPicker = COUINumberPicker.this;
                    cOUINumberPicker.invalidate(0, cOUINumberPicker.mBottomSelectionDividerBottom, COUINumberPicker.this.getRight(), COUINumberPicker.this.getBottom());
                } else if (i2 == 2) {
                    COUINumberPicker.this.mDecrementVirtualButtonPressed = true;
                    COUINumberPicker cOUINumberPicker2 = COUINumberPicker.this;
                    cOUINumberPicker2.invalidate(0, 0, cOUINumberPicker2.getRight(), COUINumberPicker.this.mTopSelectionDividerTop);
                }
            } else if (i == 2) {
                int i3 = this.mManagedButton;
                if (i3 == 1) {
                    if (!COUINumberPicker.this.mIncrementVirtualButtonPressed) {
                        COUINumberPicker.this.postDelayed(this, (long) ViewConfiguration.getPressedStateDuration());
                    }
                    COUINumberPicker.access$180(COUINumberPicker.this, 1);
                    COUINumberPicker cOUINumberPicker3 = COUINumberPicker.this;
                    cOUINumberPicker3.invalidate(0, cOUINumberPicker3.mBottomSelectionDividerBottom, COUINumberPicker.this.getRight(), COUINumberPicker.this.getBottom());
                } else if (i3 == 2) {
                    if (!COUINumberPicker.this.mDecrementVirtualButtonPressed) {
                        COUINumberPicker.this.postDelayed(this, (long) ViewConfiguration.getPressedStateDuration());
                    }
                    COUINumberPicker.access$380(COUINumberPicker.this, 1);
                    COUINumberPicker cOUINumberPicker4 = COUINumberPicker.this;
                    cOUINumberPicker4.invalidate(0, 0, cOUINumberPicker4.getRight(), COUINumberPicker.this.mTopSelectionDividerTop);
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public class TouchEffectHandler extends Handler {
        public TouchEffectHandler(@NonNull Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            if (message.what == 0) {
                COUINumberPicker.this.playSoundEffect();
            }
            super.handleMessage(message);
        }
    }

    /* loaded from: classes5.dex */
    public class TwoDigitFormatter implements Formatter {
        DecimalFormat mDecimalFormat;
        java.util.Formatter mJavaFormatter;
        final StringBuilder mBuilder = new StringBuilder();
        final Object[] mArgs = new Object[1];

        public TwoDigitFormatter() {
            init(Locale.getDefault());
        }

        private void init(Locale locale) {
            this.mJavaFormatter = new java.util.Formatter(this.mBuilder, locale);
            this.mDecimalFormat = new DecimalFormat("00");
        }

        @Override // com.coui.appcompat.picker.COUINumberPicker.Formatter
        public String format(int i) {
            this.mArgs[0] = Integer.valueOf(i);
            StringBuilder sb = this.mBuilder;
            sb.delete(0, sb.length());
            return this.mDecimalFormat.format((long) i);
        }
    }

    public COUINumberPicker(Context context) {
        this(context, null);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [byte, boolean] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ boolean access$180(com.coui.appcompat.picker.COUINumberPicker r1, int r2) {
        /*
            boolean r0 = r1.mIncrementVirtualButtonPressed
            r2 = r2 ^ r0
            byte r2 = (byte) r2
            r1.mIncrementVirtualButtonPressed = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.picker.COUINumberPicker.access$180(com.coui.appcompat.picker.COUINumberPicker, int):boolean");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [byte, boolean] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ boolean access$380(com.coui.appcompat.picker.COUINumberPicker r1, int r2) {
        /*
            boolean r0 = r1.mDecrementVirtualButtonPressed
            r2 = r2 ^ r0
            byte r2 = (byte) r2
            r1.mDecrementVirtualButtonPressed = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.picker.COUINumberPicker.access$380(com.coui.appcompat.picker.COUINumberPicker, int):boolean");
    }

    /* access modifiers changed from: private */
    public void changeValueByOne(boolean z) {
        if (!moveToFinalScrollerPosition(this.mFlingScroller)) {
            moveToFinalScrollerPosition(this.mAdjustScroller);
        }
        this.mPreviousScrollerY = 0;
        if (z) {
            this.mFlingScroller.startScroll(0, 0, 0, (int) (((float) (-this.mSelectorElementHeight)) - this.mDiffusion), 300);
        } else {
            this.mFlingScroller.startScroll(0, 0, 0, (int) (((float) this.mSelectorElementHeight) + this.mDiffusion), 300);
        }
        invalidate();
    }

    private float computeDeceleration(float f) {
        return this.mPpi * 386.0878f * f;
    }

    private void decrementSelectorIndices(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = getWrappedSelectorIndex(iArr[i], -1);
        }
        ensureCachedScrollSelectorValue(iArr[0]);
    }

    private void ensureCachedScrollSelectorValue(int i) {
        String str;
        SparseArray<String> sparseArray = this.mSelectorIndexToStringCache;
        if (sparseArray.get(i) == null) {
            int i2 = this.mMinValue;
            if (i < i2 || i > this.mMaxValue) {
                str = "";
            } else {
                String[] strArr = this.mDisplayedValues;
                if (strArr != null) {
                    str = strArr[i - i2];
                } else {
                    str = formatNumber(i);
                }
            }
            sparseArray.put(i, str);
        }
    }

    private boolean ensureScrollWheelAdjusted() {
        float f;
        int i = -this.mCurrentScrollOffset;
        if (i == 0) {
            return false;
        }
        this.mPreviousScrollerY = 0;
        getSplineFlingDistance((float) this.mVelocityY);
        Math.signum((float) this.mVelocityY);
        getSplineFlingDuration((float) this.mVelocityY);
        int i2 = this.mSelectorElementHeight;
        float f2 = this.mDiffusion;
        if (((float) Math.abs(i)) > (((float) i2) + f2) / 2.0f) {
            float f3 = (float) i;
            if (i > 0) {
                f = ((float) (-i2)) - f2;
            } else {
                f = ((float) i2) + f2;
            }
            i = (int) (f3 + f);
        }
        this.mAdjustScroller.startScroll(0, 0, 0, i, 300);
        invalidate();
        return true;
    }

    private void fling(int i) {
        double d;
        double d2;
        this.mVelocityY = i;
        this.mPreviousScrollerY = 0;
        float f = (float) i;
        double splineFlingDistance = getSplineFlingDistance(f);
        int i2 = this.mSelectorElementHeight;
        float f2 = this.mDiffusion;
        if (splineFlingDistance > ((double) (((float) i2) + f2))) {
            d = splineFlingDistance - (splineFlingDistance % ((double) (((float) i2) + f2)));
        } else {
            d = splineFlingDistance % ((double) (((float) i2) + f2));
        }
        int i3 = this.mDeltaMoveY;
        double d3 = d + ((double) i3);
        if (i < 0) {
            d2 = -(d3 + ((double) (((float) (this.mCurrentScrollOffset - i3)) % (((float) i2) + f2))));
        } else {
            d2 = d3 - ((double) (((float) (this.mCurrentScrollOffset + i3)) % (((float) i2) + f2)));
        }
        this.mFlingScroller.startScroll(0, 0, 0, (int) d2, (int) (((float) getSplineFlingDuration(f)) * 1.5f));
        invalidate();
    }

    /* access modifiers changed from: private */
    public String formatNumber(int i) {
        Formatter formatter = this.mFormatter;
        if (formatter != null) {
            return formatter.format(i);
        }
        return formatNumberWithLocale(i);
    }

    private static String formatNumberWithLocale(int i) {
        return String.format(Locale.getDefault(), TimeModel.NUMBER_FORMAT, Integer.valueOf(i));
    }

    private String getCaller(StackTraceElement[] stackTraceElementArr, int i) {
        int i2 = i + 4;
        if (i2 >= stackTraceElementArr.length) {
            return "<bottom of call stack>";
        }
        StackTraceElement stackTraceElement = stackTraceElementArr[i2];
        return stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + EventType.EventAssociationExtra.JOINT + stackTraceElement.getLineNumber();
    }

    private String getCallers(int i) {
        boolean z;
        try {
            z = SystemProperties.getBoolean("persist.sys.assert.panic", false);
        } catch (Error | Exception unused) {
            z = false;
        }
        if (!z) {
            return "";
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append(getCaller(stackTrace, i2));
            stringBuffer.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        }
        return stringBuffer.toString();
    }

    private float getDampRatio() {
        return Math.min((float) VELOCITY_SPEED_UP_RATIO, 1.6f);
    }

    private int getGradientCoeff(int i) {
        return Math.abs(i - (this.mSelectorMiddleItemIndex * this.mSelectorElementHeight)) / this.mSelectorElementHeight;
    }

    private double getSplineDeceleration(float f) {
        return Math.log((double) ((Math.abs(f) * 0.35f) / (this.mFlingFriction * this.mPhysicalCoeff)));
    }

    private double getSplineFlingDistance(float f) {
        double splineDeceleration = getSplineDeceleration(f);
        float f2 = DECELERATION_RATE;
        return Math.exp((((double) f2) / (((double) f2) - 1.0d)) * splineDeceleration) * ((double) (this.mFlingFriction * this.mPhysicalCoeff));
    }

    private int getSplineFlingDuration(float f) {
        return (int) (Math.exp(getSplineDeceleration(f) / (((double) DECELERATION_RATE) - 1.0d)) * 1000.0d);
    }

    /* access modifiers changed from: private */
    public int getWrappedSelectorIndex(int i) {
        return getWrappedSelectorIndex(i, 0);
    }

    private int gradualChange(int i, int i2, float f) {
        return i2 - ((int) (((float) ((i2 - i) * 2)) * f));
    }

    private float gradualChangeTextSize(int i, int i2, int i3, int i4, int i5) {
        float f;
        float f2;
        float f3;
        int i6 = this.mSelectorElementHeight;
        int i7 = (this.mSelectorMiddleItemIndex - 1) * i6;
        int length = (this.mSelectorIndices.length - 3) * i6;
        double d = (double) i5;
        double d2 = (double) i7;
        if (d > d2 - (((double) i6) * 0.5d) && d < (((double) i6) * 0.5d) + d2) {
            return ((float) i2) - (((((float) (i2 - i)) * 2.0f) * ((float) Math.abs(i5 - i7))) / ((float) this.mSelectorElementHeight));
        }
        if (i5 <= i7 - i6) {
            f = (float) i3;
            f2 = ((float) (i4 - i3)) * 1.0f;
            f3 = (float) (i5 + 0);
        } else if (i5 < i7 + i6) {
            return (float) i4;
        } else {
            f = (float) i3;
            f2 = ((float) (i4 - i3)) * 1.0f;
            f3 = (float) (length - i5);
        }
        return (((f2 * f3) / ((float) i6)) / 2.0f) + f;
    }

    private void incrementSelectorIndices(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = getWrappedSelectorIndex(iArr[i], 1);
        }
        ensureCachedScrollSelectorValue(iArr[iArr.length - 1]);
    }

    private void initColorGradientRes() {
        int i = this.mSelectorElementHeight;
        int i2 = this.mSelectorMiddleItemIndex;
        this.mGradientPositionTop = (int) ((((double) i2) - 0.5d) * ((double) i));
        this.mGradientPositionBottom = (int) ((((double) i2) + 0.5d) * ((double) i));
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    private void initializeFadingEdges() {
        setVerticalFadingEdgeEnabled(this.mVerticalFadingEdgeEnable);
        setFadingEdgeLength(((getBottom() - getTop()) - this.mNormalTextSize) / 2);
    }

    private void initializeSelectorWheel() {
        initializeSelectorWheelIndices();
        int[] iArr = this.mSelectorIndices;
        int max = (int) ((((float) Math.max(0, ((getBottom() - getTop()) - ((iArr.length - 2) * this.mNormalTextSize)) - this.mPickerOffset)) / ((float) (iArr.length - 2))) + 0.5f);
        this.mSelectorTextGapHeight = max;
        this.mSelectorElementHeight = this.mNormalTextSize + max;
        this.mCurrentScrollOffset = 0;
        this.mTopSelectionDividerTop = (getHeight() / 2) - (this.mSelectorElementHeight / 2);
        this.mBottomSelectionDividerBottom = (this.mSelectorElementHeight / 2) + (getHeight() / 2);
    }

    private void initializeSelectorWheelIndices() {
        int i;
        this.mSelectorIndexToStringCache.clear();
        int[] iArr = this.mSelectorIndices;
        int value = getValue();
        for (int i2 = 0; i2 < this.mSelectorIndices.length; i2++) {
            int i3 = i2 - this.mSelectorMiddleItemIndex;
            if (this.mIgnorable) {
                i = getWrappedSelectorIndex(value, i3);
            } else {
                i = i3 + value;
            }
            if (this.mWrapSelectorWheel) {
                i = getWrappedSelectorIndex(i);
            }
            iArr[i2] = i;
            ensureCachedScrollSelectorValue(i);
        }
    }

    /* access modifiers changed from: private */
    public boolean isVisibleToUserRef(Rect rect) {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("isVisibleToUser", Rect.class);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(this, rect)).booleanValue();
        } catch (Exception e) {
            df1.a(e, new StringBuilder("isUserVisible: error="), TAG);
            return false;
        }
    }

    private int makeMeasureSpec(int i, int i2) {
        if (i2 == -1) {
            return i;
        }
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            String str = this.mUnitText;
            if (str != null) {
                float measureText = this.mUnitTextPaint.measureText(str);
                int i3 = this.mUnitMinWidth;
                if (measureText > ((float) i3)) {
                    i3 = (int) this.mUnitTextPaint.measureText(this.mUnitText);
                }
                int i4 = this.mInitTextMargin;
                size = i3 + (i4 - this.mUnitMinWidth) + i4 + this.mSelectedValueWidth;
            }
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i2), 1073741824);
        } else if (mode == 0) {
            return View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        } else {
            if (mode == 1073741824) {
                return i;
            }
            throw new IllegalArgumentException(bic.a("Unknown measure mode: ", mode));
        }
    }

    private boolean moveToFinalScrollerPosition(Scroller scroller) {
        scroller.forceFinished(true);
        int finalY = scroller.getFinalY() - scroller.getCurrY();
        int i = -((this.mCurrentScrollOffset + finalY) % this.mSelectorElementHeight);
        if (i == 0) {
            return false;
        }
        int abs = Math.abs(i);
        int i2 = this.mSelectorElementHeight;
        if (abs > i2 / 2) {
            if (i > 0) {
                i -= i2;
            } else {
                i += i2;
            }
        }
        scrollBy(0, finalY + i);
        return true;
    }

    private void notifyChange(int i, int i2) {
        OnValueChangeListener onValueChangeListener = this.mOnValueChangeListener;
        if (onValueChangeListener != null) {
            onValueChangeListener.onValueChange(this, i, this.mValue);
        }
    }

    /* access modifiers changed from: private */
    public void onScrollStateChange(int i) {
        if (this.mScrollState != i) {
            this.mScrollState = i;
            OnScrollListener onScrollListener = this.mOnScrollListener;
            if (onScrollListener != null) {
                onScrollListener.onScrollStateChange(this, i);
            }
            if (this.mScrollState == 0) {
                String str = this.mSelectorIndexToStringCache.get(getValue());
                if (!TextUtils.isEmpty(this.mTalkbackSuffix)) {
                    StringBuilder a2 = wdo.a(str);
                    a2.append(this.mTalkbackSuffix);
                    str = a2.toString();
                }
                announceForAccessibility(str);
                OnScrollingStopListener onScrollingStopListener = this.mOnScrollingStopListener;
                if (onScrollingStopListener != null) {
                    onScrollingStopListener.onScrollingStop();
                }
            }
        }
    }

    private void onScrollerFinished(Scroller scroller) {
        if (scroller == this.mFlingScroller) {
            ensureScrollWheelAdjusted();
            onScrollStateChange(0);
        }
    }

    private boolean performAdaptiveFeedback() {
        int i;
        int i2;
        boolean z;
        if (this.mLinearMotorVibrator == null) {
            LinearmotorVibrator linearMotorVibrator = VibrateUtils.getLinearMotorVibrator(getContext());
            this.mLinearMotorVibrator = linearMotorVibrator;
            if (linearMotorVibrator != null) {
                z = true;
            } else {
                z = false;
            }
            this.mHasMotorVibrator = z;
        }
        if (this.mLinearMotorVibrator == null) {
            return false;
        }
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, (float) this.mMaximumFlingVelocity);
            i = (int) Math.abs(this.mVelocityTracker.getYVelocity());
        } else {
            i = Math.abs(this.mScrollerVelocity);
        }
        if (i > 2000) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        VibrateUtils.setLinearMotorVibratorStrength((LinearmotorVibrator) this.mLinearMotorVibrator, i2, i, this.mMaximumFlingVelocity, 1200, VibrateUtils.STRENGTH_MAX_GRANULAR, this.mVibrateLevel, this.mVibrateIntensity);
        return true;
    }

    private void performFeedback() {
        if ((!this.mHasMotorVibrator || !this.mEnableAdaptiveVibrator || !performAdaptiveFeedback()) && !performHapticFeedback(308)) {
            performHapticFeedback(302);
        }
    }

    /* access modifiers changed from: private */
    public void playSoundEffect() {
        this.mSoundUtil.play(getContext(), this.mClickSoundId, 1.0f, 1.0f, 1, 0, 1.0f);
    }

    private void postChangeCurrentByOneFromLongPress(boolean z, long j) {
        ChangeCurrentByOneFromLongPressCommand changeCurrentByOneFromLongPressCommand = this.mChangeCurrentByOneFromLongPressCommand;
        if (changeCurrentByOneFromLongPressCommand == null) {
            this.mChangeCurrentByOneFromLongPressCommand = new ChangeCurrentByOneFromLongPressCommand();
        } else {
            removeCallbacks(changeCurrentByOneFromLongPressCommand);
        }
        this.mChangeCurrentByOneFromLongPressCommand.setStep(z);
        postDelayed(this.mChangeCurrentByOneFromLongPressCommand, j);
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void removeAllCallbacks() {
        ChangeCurrentByOneFromLongPressCommand changeCurrentByOneFromLongPressCommand = this.mChangeCurrentByOneFromLongPressCommand;
        if (changeCurrentByOneFromLongPressCommand != null) {
            removeCallbacks(changeCurrentByOneFromLongPressCommand);
        }
        this.mPressedStateHelper.cancel();
    }

    private void removeChangeCurrentByOneFromLongPress() {
        ChangeCurrentByOneFromLongPressCommand changeCurrentByOneFromLongPressCommand = this.mChangeCurrentByOneFromLongPressCommand;
        if (changeCurrentByOneFromLongPressCommand != null) {
            removeCallbacks(changeCurrentByOneFromLongPressCommand);
        }
    }

    private int resolveSizeAndStateRespectingMinSize(int i, int i2, int i3) {
        if (i != -1) {
            return View.resolveSizeAndState(Math.max(i, i2), i3, 0);
        }
        return i2;
    }

    private void setValueInternal(int i, boolean z) {
        int i2;
        if (this.mStartCalculateTime == -1) {
            this.mStartCalculateTime = System.currentTimeMillis();
            this.mCalculateCount = 0;
        } else if (System.currentTimeMillis() - this.mStartCalculateTime < 1000) {
            int i3 = this.mCalculateCount + 1;
            this.mCalculateCount = i3;
            if (i3 >= 100) {
                this.mCalculateCount = 0;
                StringBuilder sb = new StringBuilder();
                sb.append(getCallers(30));
                sb.append("\nmCurrentScrollOffset = ");
                sb.append(this.mCurrentScrollOffset);
                sb.append(" ,mSelectorTextGapHeight = ");
                sb.append(this.mSelectorTextGapHeight);
                sb.append(" ,mSelectorElementHeight = ");
                sb.append(this.mSelectorElementHeight);
                sb.append(" ,mSelectorMiddleItemIndex = ");
                sb.append(this.mSelectorMiddleItemIndex);
                sb.append(" ,mWrapSelectorWheel = ");
                sb.append(this.mWrapSelectorWheel);
                sb.append(" ,mDebugY = ");
                sb.append(this.mDebugY);
                sb.append(" ,mMinValue = ");
                ci5.a(sb, this.mMinValue, TAG);
            }
        } else {
            this.mStartCalculateTime = -1;
        }
        zr2.c("setValueInternal current = ", i, TAG);
        if (this.mValue == i) {
            initializeSelectorWheelIndices();
            return;
        }
        if (this.mWrapSelectorWheel) {
            i2 = getWrappedSelectorIndex(i);
        } else {
            i2 = Math.min(Math.max(i, this.mMinValue), this.mMaxValue);
        }
        int i4 = this.mValue;
        this.mValue = i2;
        if (z) {
            notifyChange(i4, i2);
            performFeedback();
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeMessages(0);
                this.mHandler.sendEmptyMessage(0);
            } else {
                Log.d(TAG, " mHandler not init yet , To prevent ANR, do not wait when initializing the handler. ");
            }
        }
        initializeSelectorWheelIndices();
        invalidate();
    }

    private void updateWrapSelectorWheel() {
        boolean z;
        boolean z2 = true;
        if (this.mMaxValue - this.mMinValue >= this.mSelectorIndices.length - 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !this.mWrapSelectorWheelPreferred) {
            z2 = false;
        }
        this.mWrapSelectorWheel = z2;
    }

    public void addTalkbackSuffix(String str) {
        this.mTalkbackSuffix = str;
    }

    public void clearNumberPickerPadding() {
        this.mNumberPickerPaddingLeft = 0;
        this.mNumberPickerPaddingRight = 0;
        requestLayout();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.mFlingScroller.isFinished()) {
            this.mFlingScroller.computeScrollOffset();
            int currY = this.mFlingScroller.getCurrY();
            if (this.mPreviousScrollerY == 0) {
                this.mPreviousScrollerY = this.mFlingScroller.getStartY();
            }
            int uptimeMillis = (int) (SystemClock.uptimeMillis() - ((long) this.mPreviousTime));
            int abs = Math.abs(currY - this.mPreviousScrollerY);
            if (uptimeMillis != 0) {
                this.mScrollerVelocity = Math.min(this.mMaximumFlingVelocity, (int) (((((float) abs) * 1.0f) / ((float) uptimeMillis)) * 1000.0f));
            }
            scrollBy(0, currY - this.mPreviousScrollerY);
            this.mPreviousScrollerY = currY;
            this.mPreviousTime = (int) SystemClock.uptimeMillis();
            if (this.mFlingScroller.isFinished()) {
                onScrollerFinished(this.mFlingScroller);
            } else {
                invalidate();
            }
        } else if (this.mAdjustScroller.isFinished()) {
            this.mScrollerVelocity = 0;
        } else {
            this.mAdjustScroller.computeScrollOffset();
            int currY2 = this.mAdjustScroller.getCurrY();
            if (this.mPreviousScrollerY == 0) {
                this.mPreviousScrollerY = this.mAdjustScroller.getStartY();
            }
            scrollBy(0, currY2 - this.mPreviousScrollerY);
            this.mPreviousScrollerY = currY2;
            if (this.mAdjustScroller.isFinished()) {
                onScrollStateChange(0);
            } else {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return getHeight();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return this.mCurrentScrollOffset;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        return ((this.mMaxValue - this.mMinValue) + 1) * this.mSelectorElementHeight;
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!this.mAccessibilityManager.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        AccessibilityNodeProviderImpl accessibilityNodeProviderImpl = (AccessibilityNodeProviderImpl) getAccessibilityNodeProvider();
        if (actionMasked == 7) {
            int i = this.mLastHoveredChildVirtualViewId;
            if (i == -1 || i == -1) {
                return false;
            }
            accessibilityNodeProviderImpl.sendAccessibilityEventForVirtualView(i, 256);
            accessibilityNodeProviderImpl.sendAccessibilityEventForVirtualView(-1, 128);
            this.mLastHoveredChildVirtualViewId = -1;
            accessibilityNodeProviderImpl.performAction(-1, 64, null);
            return false;
        } else if (actionMasked == 9) {
            sendAccessibilityEvent(128);
            this.mLastHoveredChildVirtualViewId = -1;
            return false;
        } else if (actionMasked != 10) {
            return false;
        } else {
            accessibilityNodeProviderImpl.sendAccessibilityEventForVirtualView(-1, 256);
            this.mLastHoveredChildVirtualViewId = -1;
            return false;
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19 || keyCode == 20) {
            int action = keyEvent.getAction();
            if (action == 0) {
                if (!this.mWrapSelectorWheel) {
                    if (keyCode == 20) {
                    }
                }
                requestFocus();
                this.mLastHandledDownDpadKeyCode = keyCode;
                removeAllCallbacks();
                if (this.mFlingScroller.isFinished()) {
                    if (keyCode == 20) {
                        z = true;
                    } else {
                        z = false;
                    }
                    changeValueByOne(z);
                }
                return true;
            } else if (action == 1 && this.mLastHandledDownDpadKeyCode == keyCode) {
                this.mLastHandledDownDpadKeyCode = -1;
                return true;
            }
        } else if (keyCode == 23 || keyCode == 66) {
            removeAllCallbacks();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Log.d(TAG, "dispatchTouchEvent event = " + motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            removeAllCallbacks();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            removeAllCallbacks();
        }
        return super.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        if (this.mAccessibilityNodeProvider == null) {
            this.mAccessibilityNodeProvider = new AccessibilityNodeProviderImpl();
        }
        return this.mAccessibilityNodeProvider;
    }

    public int getBackgroundColor() {
        return this.mBackgroundColor;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return 0.9f;
    }

    public String getCurrentText() {
        return this.mSelectorIndexToStringCache.get(getValue());
    }

    public String[] getDisplayedValues() {
        return this.mDisplayedValues;
    }

    public int getMaxValue() {
        return this.mMaxValue;
    }

    public int getMinValue() {
        return this.mMinValue;
    }

    public int getNumberPickerPaddingLeft() {
        return this.mNumberPickerPaddingLeft;
    }

    public int getNumberPickerPaddingRight() {
        return this.mNumberPickerPaddingRight;
    }

    public Paint getSelectorTextPaint() {
        return this.mSelectorWheelPaint;
    }

    @FloatRange(from = 0.0d, fromInclusive = false)
    public float getTextSize() {
        return this.mSelectorWheelPaint.getTextSize();
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return 0.9f;
    }

    public int getTouchEffectInterval() {
        return this.mTouchEffectInterval;
    }

    public int getValue() {
        return this.mValue;
    }

    public boolean getWrapSelectorWheel() {
        return this.mWrapSelectorWheel;
    }

    public boolean isAccessibilityEnable() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return false;
        }
        return true;
    }

    public boolean isIgnorable() {
        return this.mIgnorable;
    }

    public boolean isLayoutRtl() {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        NumberPickerHandlerThread numberPickerHandlerThread = new NumberPickerHandlerThread("touchEffect", -16);
        this.mTouchEffectThread = numberPickerHandlerThread;
        numberPickerHandlerThread.start();
        if (this.mTouchEffectThread.getLooper() != null) {
            this.mHandler = new TouchEffectHandler(this.mTouchEffectThread.getLooper());
        }
        VibrateUtils.registerHapticObserver(getContext());
        initOrResetVelocityTracker();
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllCallbacks();
        NumberPickerHandlerThread numberPickerHandlerThread = this.mTouchEffectThread;
        if (numberPickerHandlerThread != null) {
            numberPickerHandlerThread.quit();
            this.mTouchEffectThread = null;
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        VibrateUtils.unRegisterHapticObserver();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        String str;
        if (this.mHasBackground) {
            int height = (int) (((((float) getHeight()) / 2.0f) - ((float) this.mBackgroundRadius)) - this.mDiffusion);
            canvas.drawRect((float) this.mBackgroundLeft, (float) height, (float) (getWidth() - this.mBackgroundLeft), (float) (height + this.mBackgroundDividerHeight), this.mBackgroundPaint);
            int height2 = (int) ((((float) getHeight()) / 2.0f) + ((float) this.mBackgroundRadius) + this.mDiffusion);
            canvas.drawRect((float) this.mBackgroundLeft, (float) height2, (float) (getWidth() - this.mBackgroundLeft), (float) (height2 + this.mBackgroundDividerHeight), this.mBackgroundPaint);
        }
        float right = ((float) (((getRight() - getLeft()) - this.mNumberPickerPaddingLeft) - this.mNumberPickerPaddingRight)) / 2.0f;
        if (this.mUnitText != null) {
            right = ((float) this.mTextMargin) + (((float) this.mSelectedValueWidth) / 2.0f);
            if (isLayoutRtl()) {
                right = ((((float) getMeasuredWidth()) - right) - ((float) this.mNumberPickerPaddingRight)) - ((float) this.mNumberPickerPaddingLeft);
            }
        }
        int i = this.mCurrentScrollOffset;
        int i2 = this.mVisualWidth;
        boolean z = true;
        if (i2 != -1 && i2 < getRight() - getLeft()) {
            int i3 = this.mAlignPosition;
            if (i3 == 1) {
                right = (float) (this.mVisualWidth / 2);
            } else if (i3 == 2) {
                int right2 = getRight() - getLeft();
                int i4 = this.mVisualWidth;
                right = (float) ((i4 / 2) + (right2 - i4));
            }
        }
        int i5 = this.mNumberPickerPaddingLeft;
        if (i5 != 0) {
            right += (float) i5;
        }
        int[] iArr = this.mSelectorIndices;
        boolean z2 = false;
        int i6 = i - this.mSelectorElementHeight;
        float f2 = right;
        int i7 = 0;
        float f3 = 0.0f;
        while (i7 < iArr.length) {
            int i8 = iArr[i7];
            if (i6 > this.mGradientPositionTop && i6 < this.mGradientPositionBottom) {
                float gradientCoeff = (float) getGradientCoeff(i6);
                gradualChange(this.mAlphaStart, this.mAlphaEnd, gradientCoeff);
                gradualChange(this.mRedStart, this.mRedEnd, gradientCoeff);
                gradualChange(this.mGreenStart, this.mGreenEnd, gradientCoeff);
                gradualChange(this.mBlueStart, this.mBlueEnd, gradientCoeff);
            }
            int argb = Color.argb(this.mAlphaStart, this.mRedStart, this.mGreenStart, this.mBlueStart);
            int argb2 = Color.argb(this.mAlphaEnd, this.mRedEnd, this.mGreenEnd, this.mBlueEnd);
            int i9 = this.mNormalTextSize;
            float gradualChangeTextSize = gradualChangeTextSize(i9, this.mFocusTextSize, i9, i9, i6);
            this.mSelectorWheelPaint.setColor(argb);
            String str2 = this.mSelectorIndexToStringCache.get(i8);
            this.mSelectorWheelPaint.setTextSize((float) this.mNormalTextSize);
            if (this.mMeasureTextSelectorPaint.measureText(str2) >= ((float) getMeasuredWidth())) {
                this.mCurrentLanguageTooLong = z;
                this.mSelectorWheelPaint.setTextAlign(Paint.Align.LEFT);
                f = 0.0f;
            } else {
                this.mCurrentLanguageTooLong = z2;
                this.mSelectorWheelPaint.setTextAlign(Paint.Align.CENTER);
                f = right;
            }
            if (i8 != Integer.MIN_VALUE) {
                int round = ((int) ((this.mDiffusion * ((float) (i7 - Math.round((((float) this.mSelectorIndices.length) / 2.0f) - 0.01f)))) + (((((float) ((i6 + i6) + this.mSelectorElementHeight)) - this.mNormalTextTop) - this.mNormalTextBottom) / 2.0f) + ((float) (this.mPickerOffset / 2)))) + this.mDrawItemOffsetY;
                this.mUnitTextPaint.setTextSize((float) this.mNormalTextSize);
                Paint.FontMetrics fontMetrics = this.mUnitTextPaint.getFontMetrics();
                int i10 = this.mSelectorElementHeight;
                float f4 = (float) ((int) ((((((float) i10) - fontMetrics.top) - fontMetrics.bottom) / 2.0f) + ((float) (this.mPickerOffset / 2)) + ((float) i10)));
                int save = canvas.save();
                canvas.clipOutRect(0.0f, ((((float) getHeight()) / 2.0f) - ((float) this.mBackgroundRadius)) - this.mDiffusion, (float) getWidth(), (((float) getHeight()) / 2.0f) + ((float) this.mBackgroundRadius) + this.mDiffusion);
                if (str2 != null) {
                    str = str2;
                } else {
                    str = "";
                }
                float f5 = (float) round;
                canvas.drawText(str, f, f5, this.mSelectorWheelPaint);
                canvas.restoreToCount(save);
                int save2 = canvas.save();
                canvas.clipRect(0.0f, ((((float) getHeight()) / 2.0f) - ((float) this.mBackgroundRadius)) - this.mDiffusion, (float) getWidth(), (((float) getHeight()) / 2.0f) + ((float) this.mBackgroundRadius) + this.mDiffusion);
                this.mSelectorWheelPaint.setColor(argb2);
                this.mSelectorWheelPaint.setTextSize((float) this.mFocusTextSize);
                if (str2 == null) {
                    str2 = "";
                }
                canvas.drawText(str2, f, f5, this.mSelectorWheelPaint);
                canvas.restoreToCount(save2);
                f3 = f4;
            } else {
                float f6 = gradualChangeTextSize / ((float) this.mFocusTextSize);
                for (float f7 = -0.5f; f7 < 1.0f; f7 += 1.0f) {
                    float f8 = this.mIgnoreBarWidth;
                    float f9 = ((this.mIgnoreBarSpacing + f8) * f7 * f6) + f;
                    float f10 = (f8 * f6) / 2.0f;
                    float f11 = (float) i6;
                    int i11 = this.mSelectorElementHeight;
                    float f12 = (this.mIgnoreBarHeight * f6) / 2.0f;
                    canvas.drawRect(f9 - f10, (((((float) i11) / 2.0f) + f11) - f12) + 33.75f, f9 + f10, (((float) i11) / 2.0f) + f11 + f12 + 33.75f, this.mSelectorWheelPaint);
                }
            }
            i6 += this.mSelectorElementHeight;
            i7++;
            f2 = f;
            z = true;
            z2 = false;
        }
        if (this.mUnitText != null) {
            if (isLayoutRtl()) {
                f2 = (f2 + ((float) this.mNumberPickerPaddingRight)) - ((float) this.mNumberPickerPaddingLeft);
            }
            float f13 = f2 + ((float) (this.mSelectedValueWidth / 2)) + ((float) this.mUnitMargin);
            if (isLayoutRtl()) {
                f13 = (((float) getMeasuredWidth()) - f13) - this.mUnitTextPaint.measureText(this.mUnitText);
            }
            this.mUnitTextPaint.setTextSize((float) this.mUnitTextSize);
            canvas.drawText(this.mUnitText, f13, f3 - ((float) this.mUnitMarginBottom), this.mUnitTextPaint);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || motionEvent.getActionMasked() != 0) {
            return false;
        }
        removeAllCallbacks();
        float y = motionEvent.getY();
        this.mLastDownEventY = y;
        this.mLastDownOrMoveEventY = y;
        this.mLastDownEventTime = motionEvent.getEventTime();
        this.mPerformClickOnTap = false;
        float f = this.mLastDownEventY;
        if (f < ((float) this.mTopSelectionDividerTop)) {
            if (this.mScrollState == 0) {
                this.mPressedStateHelper.buttonPressDelayed(2);
            }
        } else if (f > ((float) this.mBottomSelectionDividerBottom) && this.mScrollState == 0) {
            this.mPressedStateHelper.buttonPressDelayed(1);
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        if (!this.mFlingScroller.isFinished()) {
            this.mFlingScroller.abortAnimation();
            this.mAdjustScroller.forceFinished(true);
            onScrollStateChange(0);
        } else if (!this.mAdjustScroller.isFinished()) {
            this.mFlingScroller.abortAnimation();
            this.mAdjustScroller.forceFinished(true);
        } else {
            float f2 = this.mLastDownEventY;
            if (f2 < ((float) this.mTopSelectionDividerTop)) {
                postChangeCurrentByOneFromLongPress(false, (long) ViewConfiguration.getLongPressTimeout());
            } else if (f2 > ((float) this.mBottomSelectionDividerBottom)) {
                postChangeCurrentByOneFromLongPress(true, (long) ViewConfiguration.getLongPressTimeout());
            } else {
                this.mPerformClickOnTap = true;
            }
        }
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            initializeSelectorWheel();
            initializeFadingEdges();
        }
        initColorGradientRes();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int makeMeasureSpec = makeMeasureSpec(i, this.mMaxWidth);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec(i2, this.mMaxHeight));
        if (View.MeasureSpec.getMode(makeMeasureSpec) != Integer.MIN_VALUE) {
            this.mTextMargin = (getMeasuredWidth() - this.mSelectedValueWidth) / 2;
        }
        int resolveSizeAndStateRespectingMinSize = this.mNumberPickerPaddingRight + this.mNumberPickerPaddingLeft + resolveSizeAndStateRespectingMinSize(this.mMinWidth, getMeasuredWidth(), i);
        int i3 = this.mMaxViewWidth;
        if (i3 > 0 && resolveSizeAndStateRespectingMinSize > i3) {
            resolveSizeAndStateRespectingMinSize = i3;
        }
        setMeasuredDimension(resolveSizeAndStateRespectingMinSize, resolveSizeAndStateRespectingMinSize(this.mMinHeight, getMeasuredHeight(), i2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            initOrResetVelocityTracker();
            this.mVelocityTracker.addMovement(motionEvent);
        } else if (actionMasked == 1) {
            removeChangeCurrentByOneFromLongPress();
            this.mPressedStateHelper.cancel();
            int y = (int) motionEvent.getY();
            int abs = (int) Math.abs(((float) y) - this.mLastDownEventY);
            this.mVelocityTracker.computeCurrentVelocity(1000, (float) this.mMaximumFlingVelocity);
            int yVelocity = (int) this.mVelocityTracker.getYVelocity();
            if (Math.abs(yVelocity) > this.mMinimumFlingVelocity) {
                fling((int) (((float) yVelocity) * getDampRatio()));
                onScrollStateChange(2);
            } else {
                long eventTime = motionEvent.getEventTime() - this.mLastDownEventTime;
                if (abs > this.mTouchSlop || eventTime >= ((long) ViewConfiguration.getLongPressTimeout())) {
                    ensureScrollWheelAdjusted();
                } else if (this.mPerformClickOnTap) {
                    this.mPerformClickOnTap = false;
                    performClick();
                } else {
                    int i = ((y / this.mSelectorElementHeight) - this.mSelectorMiddleItemIndex) + 1;
                    if (i > 0) {
                        changeValueByOne(true);
                        this.mPressedStateHelper.buttonTapped(1);
                    } else if (i < 0) {
                        changeValueByOne(false);
                        this.mPressedStateHelper.buttonTapped(2);
                    }
                    ensureScrollWheelAdjusted();
                }
            }
            recycleVelocityTracker();
        } else if (actionMasked == 2) {
            initVelocityTrackerIfNotExists();
            this.mVelocityTracker.addMovement(motionEvent);
            float y2 = motionEvent.getY();
            if (this.mScrollState == 1) {
                int i2 = (int) (y2 - this.mLastDownOrMoveEventY);
                this.mDeltaMoveY = i2;
                scrollBy(0, i2);
                invalidate();
            } else if (((int) Math.abs(y2 - this.mLastDownEventY)) > this.mTouchSlop) {
                removeAllCallbacks();
                onScrollStateChange(1);
            }
            this.mLastDownOrMoveEventY = y2;
        } else if (actionMasked == 3) {
            ensureScrollWheelAdjusted();
            recycleVelocityTracker();
        }
        return true;
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mRefreshStyle);
        TypedArray typedArray = null;
        if (TextUtils.equals(resourceTypeName, "attr")) {
            typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUINumberPicker, this.mRefreshStyle, 0);
        } else if (TextUtils.equals(resourceTypeName, TtmlNode.TAG_STYLE)) {
            typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUINumberPicker, 0, this.mRefreshStyle);
        }
        if (typedArray != null) {
            this.mNormalTextColor = typedArray.getColor(R$styleable.COUINumberPicker_couiNormalTextColor, -1);
            this.mFocusTextColor = typedArray.getColor(R$styleable.COUINumberPicker_couiFocusTextColor, -1);
            this.mBackgroundColor = typedArray.getColor(R$styleable.COUINumberPicker_couiPickerBackgroundColor, -1);
            setSelectorTextColor(this.mNormalTextColor, this.mFocusTextColor);
            typedArray.recycle();
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        int i3;
        int[] iArr = this.mSelectorIndices;
        int i4 = this.mCurrentScrollOffset;
        boolean z = this.mWrapSelectorWheel;
        if (!z && i2 > 0 && iArr[this.mSelectorMiddleItemIndex] <= this.mMinValue && i4 + i2 >= 0) {
            this.mCurrentScrollOffset = 0;
        } else if (!z && i2 < 0 && iArr[this.mSelectorMiddleItemIndex] >= this.mMaxValue && i4 + i2 <= 0) {
            this.mCurrentScrollOffset = 0;
        } else if (i2 > 65535) {
            this.mDebugY = i2;
        } else {
            this.mCurrentScrollOffset = i2 + i4;
            while (true) {
                int i5 = this.mCurrentScrollOffset;
                int i6 = this.mSelectorElementHeight;
                float f = (((float) this.mPickerOffset) / 2.0f) + (((float) i6) * 0.95f);
                float f2 = this.mDiffusion;
                if (((float) i5) > f + f2) {
                    this.mCurrentScrollOffset = (int) (((float) i5) - (((float) i6) + f2));
                    decrementSelectorIndices(iArr);
                    setValueInternal(iArr[this.mSelectorMiddleItemIndex], true);
                    if (!this.mWrapSelectorWheel && iArr[this.mSelectorMiddleItemIndex] < this.mMinValue) {
                        this.mCurrentScrollOffset = 0;
                    }
                }
            }
            while (true) {
                i3 = this.mCurrentScrollOffset;
                int i7 = this.mSelectorElementHeight;
                float f3 = (((float) (-i7)) * 0.95f) - (((float) this.mPickerOffset) / 2.0f);
                float f4 = this.mDiffusion;
                if (((float) i3) >= f3 - f4) {
                    break;
                }
                this.mCurrentScrollOffset = (int) (((float) i7) + f4 + ((float) i3));
                incrementSelectorIndices(iArr);
                setValueInternal(iArr[this.mSelectorMiddleItemIndex], true);
                if (!this.mWrapSelectorWheel && iArr[this.mSelectorMiddleItemIndex] > this.mMaxValue) {
                    this.mCurrentScrollOffset = 0;
                }
            }
            if (i4 != i3) {
                onScrollChanged(0, i3, 0, i4);
            }
        }
    }

    public void scrollForceFinished() {
        if (!this.mFlingScroller.isFinished()) {
            moveToFinalScrollerPosition(this.mFlingScroller);
        }
        if (!this.mAdjustScroller.isFinished()) {
            moveToFinalScrollerPosition(this.mAdjustScroller);
        }
    }

    public void setAlignPosition(int i) {
        this.mAlignPosition = i;
    }

    public void setBackgroundRadius(int i) {
        this.mBackgroundRadius = i;
        invalidate();
    }

    public void setDiffusion(int i) {
        this.mDiffusion = (float) i;
        invalidate();
    }

    public void setDisplayedValues(String[] strArr) {
        if (this.mDisplayedValues != strArr) {
            this.mDisplayedValues = strArr;
            initializeSelectorWheelIndices();
        }
    }

    public void setDrawItemVerticalOffset(int i) {
        this.mDrawItemOffsetY = i;
        invalidate();
    }

    public void setEnableAdaptiveVibrator(boolean z) {
        this.mEnableAdaptiveVibrator = z;
    }

    public void setFocusTextSize(int i) {
        this.mFocusTextSize = i;
        invalidate();
    }

    public void setFormatter(Formatter formatter) {
        if (formatter != this.mFormatter) {
            this.mFormatter = formatter;
            initializeSelectorWheelIndices();
        }
    }

    public void setGradientColor(@ColorInt int i, @ColorInt int i2) {
        this.mAlphaStart = Color.alpha(i);
        this.mAlphaEnd = Color.alpha(i2);
        this.mRedStart = Color.red(i);
        this.mRedEnd = Color.red(i2);
        this.mGreenStart = Color.green(i);
        this.mGreenEnd = Color.green(i2);
        this.mBlueStart = Color.blue(i);
        this.mBlueEnd = Color.blue(i2);
    }

    public void setHasBackground(boolean z) {
        this.mHasBackground = z;
    }

    public void setIgnorable(boolean z) {
        if (this.mIgnorable != z) {
            this.mIgnorable = z;
            initializeSelectorWheelIndices();
            invalidate();
        }
    }

    public void setMaxValue(int i) {
        if (this.mMaxValue != i) {
            if (i >= 0) {
                this.mMaxValue = i;
                if (i < this.mValue) {
                    this.mValue = i;
                }
                initializeSelectorWheelIndices();
                invalidate();
                return;
            }
            throw new IllegalArgumentException("maxValue must be >= 0");
        }
    }

    public void setMinValue(int i) {
        if (this.mMinValue != i) {
            if (i >= 0) {
                this.mMinValue = i;
                if (i > this.mValue) {
                    this.mValue = i;
                }
                initializeSelectorWheelIndices();
                invalidate();
                return;
            }
            throw new IllegalArgumentException("minValue must be >= 0");
        }
    }

    public void setNormalTextColor(int i) {
        if (this.mNormalTextColor != i) {
            this.mNormalTextColor = i;
            setSelectorTextColor(i, this.mFocusTextColor);
        }
    }

    public void setNormalTextSize(int i) {
        this.mNormalTextSize = i;
        invalidate();
    }

    public void setNumberPickerPaddingLeft(int i) {
        this.mNumberPickerPaddingLeft = i;
        requestLayout();
    }

    public void setNumberPickerPaddingRight(int i) {
        this.mNumberPickerPaddingRight = i;
        requestLayout();
    }

    public void setOnLongPressUpdateInterval(long j) {
        this.mLongPressUpdateInterval = j;
    }

    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.mOnScrollListener = onScrollListener;
    }

    public void setOnScrollingStopListener(OnScrollingStopListener onScrollingStopListener) {
        this.mOnScrollingStopListener = onScrollingStopListener;
    }

    public void setOnValueChangedListener(OnValueChangeListener onValueChangeListener) {
        this.mOnValueChangeListener = onValueChangeListener;
    }

    public void setPickerFocusColor(int i) {
        this.mAlphaEnd = Color.alpha(i);
        this.mRedEnd = Color.red(i);
        this.mGreenEnd = Color.green(i);
        this.mBlueEnd = Color.green(i);
    }

    public void setPickerNormalColor(int i) {
        this.mAlphaStart = Color.alpha(i);
        this.mRedStart = Color.red(i);
        this.mGreenStart = Color.green(i);
        this.mBlueStart = Color.green(i);
    }

    public void setPickerOffset(int i) {
        this.mPickerOffset = i;
        invalidate();
    }

    public void setPickerRowNumber(int i) {
        if (i <= 0 || i > 2147483645) {
            COUILog.e(TAG, "Illegal picker row number: " + i);
            return;
        }
        int i2 = i + 2;
        this.mSelectorItemCount = i2;
        this.mSelectorMiddleItemIndex = i2 / 2;
        this.mSelectorIndices = new int[i2];
    }

    public void setSelectedValueWidth(int i) {
        this.mSelectedValueWidth = i;
    }

    public void setSelectorTextColor(@ColorInt int i, @ColorInt int i2) {
        setGradientColor(i, i2);
        invalidate();
    }

    public void setTouchEffectInterval(int i) {
        this.mTouchEffectInterval = i;
    }

    public void setTwoDigitFormatter() {
        if (this.mTwoDigitFormatter == null) {
            this.mTwoDigitFormatter = new TwoDigitFormatter();
        }
        this.mFormatter = this.mTwoDigitFormatter;
    }

    public void setUnitText(String str) {
        this.mUnitText = str;
    }

    public void setValue(int i) {
        setValueInternal(i, false);
    }

    public void setVerticalFadingEdgeEnable(boolean z) {
        this.mVerticalFadingEdgeEnable = z;
        requestLayout();
    }

    public void setVibrateIntensity(float f) {
        this.mVibrateIntensity = f;
    }

    public void setVibrateLevel(int i) {
        this.mVibrateLevel = i;
    }

    public void setWrapSelectorWheel(boolean z) {
        this.mWrapSelectorWheelPreferred = z;
        updateWrapSelectorWheel();
    }

    public COUINumberPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiNumberPickerStyle);
    }

    private int getWrappedSelectorIndex(int i, int i2) {
        int i3 = this.mMaxValue;
        int i4 = this.mMinValue;
        if (i3 - i4 <= 0) {
            return -1;
        }
        if (i == Integer.MIN_VALUE) {
            i = i4 - 1;
        }
        int floorMod = COUIMathUtils.floorMod((i - i4) + i2, (i3 - i4) + 1 + (this.mIgnorable ? 1 : 0));
        int i5 = this.mMaxValue;
        int i6 = this.mMinValue;
        if (floorMod < (i5 - i6) + 1) {
            return i6 + floorMod;
        }
        return Integer.MIN_VALUE;
    }

    public COUINumberPicker(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, COUIContextUtil.isCOUIDarkTheme(context) ? R$style.COUINumberPicker_Dark : R$style.COUINumberPicker);
    }

    public COUINumberPicker(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mFlingFriction = ViewConfiguration.getScrollFriction();
        this.MAX_SCROLL_OFFSET = 65535;
        this.mSelectorIndexToStringCache = new SparseArray<>();
        this.mWrapSelectorWheelPreferred = true;
        this.mLongPressUpdateInterval = DEFAULT_LONG_PRESS_UPDATE_INTERVAL;
        this.mScrollState = 0;
        this.mLastHandledDownDpadKeyCode = -1;
        this.mDrawItemOffsetY = 0;
        this.mVerticalFadingEdgeEnable = false;
        this.mHasBackground = false;
        this.mEnableAdaptiveVibrator = true;
        this.mHasMotorVibrator = true;
        this.mLinearMotorVibrator = null;
        this.mStartCalculateTime = -1;
        this.mVibrateIntensity = 1.0f;
        this.mPreviousTime = 0;
        this.mScrollerVelocity = 0;
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        COUISoundLoadUtil instance = COUISoundLoadUtil.getInstance();
        this.mSoundUtil = instance;
        this.mClickSoundId = instance.loadSoundFile(context, R$raw.coui_numberpicker_click);
        if (attributeSet != null) {
            this.mRefreshStyle = attributeSet.getStyleAttribute();
        }
        if (this.mRefreshStyle == 0) {
            this.mRefreshStyle = i;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUINumberPicker, i, i2);
        int integer = obtainStyledAttributes.getInteger(R$styleable.COUINumberPicker_couiPickerRowNumber, 5) + 2;
        this.mSelectorItemCount = integer;
        this.mSelectorMiddleItemIndex = integer / 2;
        this.mSelectorIndices = new int[integer];
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUINumberPicker_internalMinHeight, -1);
        this.mMinHeight = dimensionPixelSize;
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUINumberPicker_internalMaxHeight, -1);
        this.mMaxHeight = dimensionPixelSize2;
        if (dimensionPixelSize == -1 || dimensionPixelSize2 == -1 || dimensionPixelSize <= dimensionPixelSize2) {
            int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUINumberPicker_internalMinWidth, -1);
            this.mMinWidth = dimensionPixelSize3;
            int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUINumberPicker_internalMaxWidth, -1);
            this.mMaxWidth = dimensionPixelSize4;
            if (dimensionPixelSize3 == -1 || dimensionPixelSize4 == -1 || dimensionPixelSize3 <= dimensionPixelSize4) {
                this.mAlignPosition = obtainStyledAttributes.getInteger(R$styleable.COUINumberPicker_couiPickerAlignPosition, -1);
                this.mFocusTextSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUINumberPicker_focusTextSize, -1);
                this.mNormalTextSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUINumberPicker_startTextSize, -1);
                this.mVisualWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUINumberPicker_couiPickerVisualWidth, -1);
                this.mNumberPickerPaddingLeft = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUINumberPicker_couiNOPickerPaddingLeft, 0);
                this.mNumberPickerPaddingRight = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUINumberPicker_couiNOPickerPaddingRight, 0);
                this.mNormalTextColor = obtainStyledAttributes.getColor(R$styleable.COUINumberPicker_couiNormalTextColor, -1);
                this.mFocusTextColor = obtainStyledAttributes.getColor(R$styleable.COUINumberPicker_couiFocusTextColor, -1);
                this.mBackgroundColor = obtainStyledAttributes.getColor(R$styleable.COUINumberPicker_couiPickerBackgroundColor, -1);
                this.mTouchEffectInterval = obtainStyledAttributes.getInt(R$styleable.COUINumberPicker_couiPickerTouchEffectInterval, 100);
                setGradientColor(this.mNormalTextColor, this.mFocusTextColor);
                this.mEnableAdaptiveVibrator = obtainStyledAttributes.getBoolean(R$styleable.COUINumberPicker_couiPickerAdaptiveVibrator, true);
                this.mVibrateLevel = obtainStyledAttributes.getInteger(R$styleable.COUINumberPicker_couiVibrateLevel, 0);
                this.mHasMotorVibrator = VibrateUtils.isLinearMotorVersion(context);
                this.mVerticalFadingEdgeEnable = obtainStyledAttributes.getBoolean(R$styleable.COUINumberPicker_couiPickerVerticalFading, false);
                this.mDiffusion = (float) obtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUINumberPicker_couiPickerDiffusion, 0);
                obtainStyledAttributes.recycle();
                TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPickersCommonAttrs, i, 0);
                this.mMaxViewWidth = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.COUIPickersCommonAttrs_couiPickersMaxWidth, 0);
                obtainStyledAttributes2.recycle();
                this.mIgnoreBarWidth = getResources().getDimension(R$dimen.coui_numberpicker_ignore_bar_width);
                this.mIgnoreBarHeight = getResources().getDimension(R$dimen.coui_numberpicker_ignore_bar_height);
                this.mIgnoreBarSpacing = getResources().getDimension(R$dimen.coui_numberpicker_ignore_bar_spacing);
                this.mUnitMinWidth = getResources().getDimensionPixelOffset(R$dimen.coui_number_picker_unit_min_width);
                this.mUnitTextSize = getResources().getDimensionPixelSize(R$dimen.coui_numberpicker_unit_textSize);
                this.mUnitMarginBottom = getResources().getDimensionPixelSize(R$dimen.coui_numberpicker_unit_margin_bottom);
                this.mSelectedValueWidth = getResources().getDimensionPixelOffset(R$dimen.coui_number_picker_text_width);
                this.mUnitMargin = getResources().getDimensionPixelOffset(R$dimen.coui_number_picker_text_margin_start);
                this.mBackgroundDividerHeight = Math.max(getResources().getDimensionPixelSize(R$dimen.coui_number_picker_background_divider_height), 1);
                this.mPpi = getContext().getResources().getDisplayMetrics().density * 160.0f;
                this.mPhysicalCoeff = computeDeceleration(0.84f);
                int i3 = ((dimensionPixelSize3 - this.mSelectedValueWidth) - this.mUnitMinWidth) - (this.mUnitMargin * 2);
                this.mInitTextMargin = i3;
                this.mTextMargin = i3;
                this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
                this.mMinimumFlingVelocity = MINIMUM_FLING_VELOCITY;
                this.mMaximumFlingVelocity = 5000;
                Paint paint = new Paint();
                paint.setTextSize((float) this.mNormalTextSize);
                paint.setAntiAlias(true);
                paint.setTextAlign(Paint.Align.CENTER);
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                paint.setTypeface(Typeface.create(COUIChangeTextUtil.MEDIUM_FONT, 0));
                this.mNormalTextTop = fontMetrics.top;
                this.mNormalTextBottom = fontMetrics.bottom;
                this.mSelectorWheelPaint = paint;
                this.mMeasureTextSelectorPaint = paint;
                paint.setTextSize((float) getResources().getDimensionPixelSize(R$dimen.coui_numberpicker_textSize_big));
                this.mFlingScroller = new Scroller(getContext(), SLOW_FLING_INTERPOLATOR);
                this.mAdjustScroller = new Scroller(getContext(), FLING_INTERPOLATOR);
                if (getImportantForAccessibility() == 0) {
                    setImportantForAccessibility(1);
                }
                this.mPressedStateHelper = new PressedStateHelper();
                setWillNotDraw(false);
                setVerticalScrollBarEnabled(false);
                Paint paint2 = new Paint();
                this.mUnitTextPaint = paint2;
                paint2.setAntiAlias(true);
                paint2.setTextSize((float) this.mUnitTextSize);
                paint2.setColor(this.mFocusTextColor);
                paint2.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
                this.mBackgroundRadius = context.getResources().getDimensionPixelOffset(R$dimen.coui_selected_background_radius);
                this.mBackgroundLeft = context.getResources().getDimensionPixelOffset(R$dimen.coui_selected_background_horizontal_padding);
                this.mPickerOffset = 0;
                Paint paint3 = new Paint(1);
                this.mBackgroundPaint = paint3;
                paint3.setColor(this.mBackgroundColor);
                return;
            }
            throw new IllegalArgumentException("minWidth > maxWidth");
        }
        throw new IllegalArgumentException("minHeight > maxHeight");
    }
}
