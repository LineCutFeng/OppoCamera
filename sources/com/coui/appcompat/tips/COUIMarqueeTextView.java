package com.coui.appcompat.tips;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.hardware.display.DisplayManager;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.Display;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.log.COUILog;
import com.oplus.aiunit.vision.rj2;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.support.tips.R$dimen;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COUIMarqueeTextView.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 G2\u00020\u0001:\u0002GHB'\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010)\u001a\u00020*H\u0002J\u0006\u0010+\u001a\u00020*J\b\u0010,\u001a\u00020\u001cH\u0002J\b\u0010-\u001a\u00020\nH\u0014J\b\u0010.\u001a\u00020\nH\u0014J\b\u0010/\u001a\u00020*H\u0002J\b\u00100\u001a\u00020*H\u0002J\b\u00101\u001a\u00020*H\u0014J\u0010\u00102\u001a\u00020*2\u0006\u00103\u001a\u000204H\u0014J\u0012\u00105\u001a\u00020*2\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u0010\u00108\u001a\u00020*2\u0006\u00109\u001a\u00020:H\u0016J\u0018\u0010;\u001a\u00020*2\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0007H\u0014J\b\u0010>\u001a\u00020*H\u0002J\u001c\u0010?\u001a\u00020*2\b\u0010@\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J\u0010\u0010D\u001a\u00020*2\u0006\u0010E\u001a\u00020\u0007H\u0016J\u0006\u0010F\u001a\u00020*R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u000e¢\u0006\b\n\u0000\"\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000e@BX\u000e¢\u0006\b\n\u0000\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000e@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\n8BX\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0018\u00010&R\u00020\u0000X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/coui/appcompat/tips/COUIMarqueeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "", "fadingEdgeStrength", "setFadingEdgeStrength", "(F)V", "", "isActualMarqueeByMeasured", "setActualMarqueeByMeasured", "(Z)V", "isAllCharactersLtR", "isMarqueeEnable", "()Z", "setMarqueeEnable", "mContentHeight", "getMContentHeight", "()F", "mContinueScrollingEnable", "mCurrentScrollLocation", "mFinalDrawText", "", "mIndividuallyAssembledText", "mIndividuallyAssembledTextWidth", "mInitStringWidth", "mOriginText", "mScrollRepeatCount", "mScroller", "Landroid/animation/ValueAnimator;", "mScrollerSpeed", "mStartScrollRunnable", "Lcom/coui/appcompat/tips/COUIMarqueeTextView$StartScrollRunnable;", "mSuppressAccessibilityEvents", "mTextViewScrollDistance", "checkAllCharactersDirections", "", "continueRoll", "generateTextDistance", "getLeftFadingEdgeStrength", "getRightFadingEdgeStrength", "initSpeed", "initTextViewAttributes", "onDetachedFromWindow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onInitializeAccessibilityEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "onInitializeAccessibilityNodeInfo", "info", "Landroid/view/accessibility/AccessibilityNodeInfo;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setContent", "setText", "text", "", "type", "Landroid/widget/TextView$BufferType;", "setTextColor", "color", "stopRoll", "Companion", "StartScrollRunnable", "coui-support-tips_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUIMarqueeTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIMarqueeTextView.kt\ncom/coui/appcompat/tips/COUIMarqueeTextView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,402:1\n1#2:403\n*E\n"})
/* loaded from: classes5.dex */
public final class COUIMarqueeTextView extends AppCompatTextView {
    public static final Companion Companion = new Companion(null);
    private static final float DEFAULT_DISPLAY_REFRESH;
    private static final long DEFAULT_SCROLL_DELAY_DURATION;
    private static final String TAG;
    private float fadingEdgeStrength;
    private boolean isActualMarqueeByMeasured;
    private boolean isAllCharactersLtR;
    private boolean isMarqueeEnable;
    private boolean mContinueScrollingEnable;
    private float mCurrentScrollLocation;
    private String mFinalDrawText;
    private String mIndividuallyAssembledText;
    private int mIndividuallyAssembledTextWidth;
    private int mInitStringWidth;
    private String mOriginText;
    private int mScrollRepeatCount;
    private ValueAnimator mScroller;
    private float mScrollerSpeed;
    private StartScrollRunnable mStartScrollRunnable;
    private boolean mSuppressAccessibilityEvents;
    private final int mTextViewScrollDistance;

    /* compiled from: COUIMarqueeTextView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/coui/appcompat/tips/COUIMarqueeTextView$Companion;", "", "()V", "DEFAULT_DISPLAY_REFRESH", "", "DEFAULT_SCROLL_DELAY_DURATION", "", "TAG", "", "coui-support-tips_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: COUIMarqueeTextView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/coui/appcompat/tips/COUIMarqueeTextView$StartScrollRunnable;", "Ljava/lang/Runnable;", "(Lcom/coui/appcompat/tips/COUIMarqueeTextView;)V", "run", "", "coui-support-tips_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public final class StartScrollRunnable implements Runnable {
        public StartScrollRunnable() {
            COUIMarqueeTextView.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            COUIMarqueeTextView.this.continueRoll();
        }
    }

    @JvmOverloads
    public COUIMarqueeTextView(Context context) {
        this(context, null, 0, 6, null);
    }

    private final void checkAllCharactersDirections() {
        String str = this.mOriginText;
        StaticLayout build = StaticLayout.Builder.obtain(str, 0, str.length(), getPaint(), getWidth()).build();
        Intrinsics.checkNotNullExpressionValue(build, "if (Build.VERSION.SDK_IN… 1f, 0f, false)\n        }");
        this.isAllCharactersLtR = true;
        int length = this.mOriginText.length();
        for (int i = 0; i < length; i++) {
            if (build.isRtlCharAt(i)) {
                this.isAllCharactersLtR = false;
                return;
            }
        }
    }

    public static final void continueRoll$lambda$2$lambda$1(COUIMarqueeTextView cOUIMarqueeTextView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(cOUIMarqueeTextView, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        cOUIMarqueeTextView.mCurrentScrollLocation -= cOUIMarqueeTextView.mScrollerSpeed;
        cOUIMarqueeTextView.invalidate();
    }

    private final String generateTextDistance() {
        TextPaint paint = getPaint();
        String str = SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        int ceil = (int) ((float) Math.ceil((double) (((float) this.mTextViewScrollDistance) / paint.measureText(str))));
        if (this.mTextViewScrollDistance != 0) {
            str = "";
        }
        if (ceil >= 0) {
            int i = 0;
            while (true) {
                str = str + ' ';
                if (i == ceil) {
                    break;
                }
                i++;
            }
        }
        return str;
    }

    private final float getMContentHeight() {
        return Math.abs(getPaint().getFontMetrics().bottom - getPaint().getFontMetrics().top) / ((float) 2);
    }

    private final void initSpeed() {
        Display display = ((DisplayManager) getContext().getSystemService(DisplayManager.class)).getDisplay(0);
        getResources().getDisplayMetrics();
        this.mScrollerSpeed = ((float) getResources().getDimensionPixelOffset(R$dimen.coui_top_tips_scroll_speed)) / display.getRefreshRate();
        this.mStartScrollRunnable = new StartScrollRunnable();
    }

    private final void initTextViewAttributes() {
        setHorizontalFadingEdgeEnabled(true);
        setFadingEdgeLength(getResources().getDimensionPixelSize(R$dimen.coui_top_tips_fading_edge_size));
        this.mCurrentScrollLocation = (float) getResources().getDimensionPixelOffset(R$dimen.coui_top_tips_scroll_text_start_location);
        getPaint().setColor(getCurrentTextColor());
        setImportantForAccessibility(1);
    }

    private final void setActualMarqueeByMeasured(boolean z) {
        float f;
        if (!z || !this.isMarqueeEnable) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        setFadingEdgeStrength(f);
        this.isActualMarqueeByMeasured = z;
    }

    private final void setContent() {
        this.mIndividuallyAssembledText = this.mOriginText;
        this.mIndividuallyAssembledText += generateTextDistance();
        int i = 0;
        this.mScrollRepeatCount = 0;
        this.mIndividuallyAssembledTextWidth = (int) getPaint().measureText(this.mIndividuallyAssembledText);
        int ceil = (int) Math.ceil(((double) (getMeasuredWidth() / this.mIndividuallyAssembledTextWidth)) + 1.0d);
        this.mFinalDrawText = this.mIndividuallyAssembledText;
        if (ceil >= 0) {
            while (true) {
                this.mFinalDrawText += this.mIndividuallyAssembledText;
                if (i == ceil) {
                    break;
                }
                i++;
            }
        }
        this.mInitStringWidth = (int) getPaint().measureText(this.mFinalDrawText);
        checkAllCharactersDirections();
        super.setText(this.mFinalDrawText, TextView.BufferType.NORMAL);
    }

    private final void setFadingEdgeStrength(float f) {
        this.fadingEdgeStrength = Math.signum(f);
    }

    public final void continueRoll() {
        setMarqueeEnable(true);
        if (getPaint().measureText(getText().toString()) > ((float) getMeasuredWidth()) && !this.mContinueScrollingEnable) {
            ValueAnimator valueAnimator = this.mScroller;
            if (valueAnimator != null) {
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.mScroller = null;
            }
            this.mContinueScrollingEnable = true;
            ValueAnimator ofInt = ValueAnimator.ofInt(Integer.MAX_VALUE);
            this.mScroller = ofInt;
            if (ofInt != null) {
                ofInt.setDuration(2147483647L);
                ofInt.setInterpolator(new COUILinearInterpolator());
                ofInt.setRepeatCount(-1);
                ofInt.setRepeatMode(1);
                ofInt.addUpdateListener(new rj2(this, 1));
                ofInt.start();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public float getLeftFadingEdgeStrength() {
        return this.fadingEdgeStrength;
    }

    @Override // android.widget.TextView, android.view.View
    public float getRightFadingEdgeStrength() {
        return this.fadingEdgeStrength;
    }

    public final boolean isMarqueeEnable() {
        return this.isMarqueeEnable;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.isMarqueeEnable) {
            stopRoll();
            removeCallbacks(this.mStartScrollRunnable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.isMarqueeEnable || !this.isActualMarqueeByMeasured) {
            COUILog.d(TAG, "onDraw: isMarqueeEnable=" + this.isMarqueeEnable + ", isActualMarqueeByMeasured=" + this.isActualMarqueeByMeasured);
            super.onDraw(canvas);
            return;
        }
        float f = this.mCurrentScrollLocation;
        if (f < 0.0f && ((int) Math.abs(f / ((float) this.mIndividuallyAssembledTextWidth))) >= (i = this.mScrollRepeatCount)) {
            this.mScrollRepeatCount = i + 1;
            if (this.mCurrentScrollLocation <= ((float) (-this.mInitStringWidth))) {
                String substring = this.mFinalDrawText.substring(this.mIndividuallyAssembledText.length());
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                this.mFinalDrawText = substring;
                this.mCurrentScrollLocation += (float) this.mIndividuallyAssembledTextWidth;
                this.mScrollRepeatCount--;
            }
            String str = this.mFinalDrawText + this.mIndividuallyAssembledText;
            this.mFinalDrawText = str;
            this.mSuppressAccessibilityEvents = true;
            super.setText(str, TextView.BufferType.NORMAL);
        }
        if (getLayout() == null) {
            super.onDraw(canvas);
        }
        canvas.save();
        float f2 = this.mCurrentScrollLocation;
        if (!this.isAllCharactersLtR) {
            f2 = -f2;
        }
        canvas.translate(f2, 0.0f);
        getLayout().draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        List<CharSequence> text;
        if (this.mSuppressAccessibilityEvents) {
            if (!(accessibilityEvent == null || (text = accessibilityEvent.getText()) == null)) {
                text.clear();
            }
            if (accessibilityEvent != null) {
                accessibilityEvent.setContentDescription(null);
            }
            this.mSuppressAccessibilityEvents = false;
            return;
        }
        super.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.mOriginText);
        accessibilityNodeInfo.setContentDescription(this.mOriginText);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getPaint().measureText(getText().toString()) > ((float) getMeasuredWidth())) {
            setActualMarqueeByMeasured(true);
            if (this.isMarqueeEnable) {
                setContent();
                return;
            }
            return;
        }
        setActualMarqueeByMeasured(false);
    }

    public final void setMarqueeEnable(boolean z) {
        float f;
        if (z) {
            setSingleLine(true);
            setMaxLines(1);
            f = 1.0f;
        } else {
            setSingleLine(false);
            setMaxLines(Integer.MAX_VALUE);
            f = 0.0f;
        }
        setFadingEdgeStrength(f);
        this.isMarqueeEnable = z;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.mOriginText = String.valueOf(charSequence);
        super.setText(charSequence, bufferType);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        getPaint().setColor(getCurrentTextColor());
    }

    public final void stopRoll() {
        this.mContinueScrollingEnable = false;
        this.mCurrentScrollLocation = (float) getResources().getDimensionPixelOffset(R$dimen.coui_top_tips_scroll_text_start_location);
        ValueAnimator valueAnimator = this.mScroller;
        if (!(valueAnimator == null || valueAnimator == null)) {
            valueAnimator.cancel();
        }
        this.mScroller = null;
    }

    @JvmOverloads
    public COUIMarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIMarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNull(context);
        this.mOriginText = "";
        this.mFinalDrawText = "";
        this.mScrollerSpeed = (float) getResources().getDimensionPixelOffset(R$dimen.coui_top_tips_scroll_speed);
        this.mCurrentScrollLocation = (float) getResources().getDimensionPixelOffset(R$dimen.coui_top_tips_scroll_text_start_location);
        this.mIndividuallyAssembledText = "";
        this.mTextViewScrollDistance = getResources().getDimensionPixelOffset(R$dimen.coui_top_tips_scroll_text_interval);
        this.isAllCharactersLtR = true;
        initSpeed();
        initTextViewAttributes();
        if (this.isMarqueeEnable) {
            postDelayed(this.mStartScrollRunnable, 1000);
        }
    }

    public /* synthetic */ COUIMarqueeTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
