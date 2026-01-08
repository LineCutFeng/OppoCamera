package com.coui.appcompat.scrollbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Interpolator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.state.DrawableStateProxy;
import com.support.scrollbar.R$color;
import com.support.scrollbar.R$dimen;
import java.util.Locale;

/* loaded from: classes5.dex */
public class COUIScrollBar {
    public static final long SCROLLER_FADE_TIMEOUT = 2000;
    private OnCOUIScrollListener mCOUIScrollListener;
    private final COUIScrollable mCOUIScrollable;
    private final float mDensity;
    private float mDownY;
    private boolean mIfShowWhenStateChange;
    private boolean mIsDragging;
    private boolean mIsRTL;
    private final ScrollabilityCache mScrollCache;
    private Drawable mThumbDrawable;
    private boolean mThumbDynamicHeight;
    private int mThumbMinHeight;
    private final Rect mThumbRect;
    private View mView;
    private static final int[] DRAWABLE_STATE_PRESSED = {DrawableStateProxy.STATE_PRESSED};
    private static final int[] DRAWABLE_STATE_DEFAULT = new int[0];

    /* loaded from: classes5.dex */
    public static class Builder {
        private final COUIScrollable couiScrollable;
        private int height;
        private boolean isDynamicHeight = true;
        public int scrollbar_drawable_default_inset;
        public int scrollbar_drawable_pressed_inset;
        public int scroller_margin_bottom;
        public int scroller_margin_top;
        public int scroller_min_height;
        public int scroller_width;
        private Drawable thumbDrawable;
        private int thumbNormalColor;
        private int thumbPressedColor;
        private int width;

        public Builder(COUIScrollable cOUIScrollable) {
            this.couiScrollable = cOUIScrollable;
            this.width = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_wight);
            this.height = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_min_height);
            this.scroller_margin_top = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_top);
            this.scroller_margin_bottom = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_bottom);
            this.scrollbar_drawable_default_inset = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_default_inset);
            this.scrollbar_drawable_pressed_inset = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_pressed_inset);
            Context context = cOUIScrollable.getCOUIScrollableView().getContext();
            int i = R$color.coui_scrollbar_color;
            this.thumbNormalColor = ContextCompat.getColor(context, i);
            this.thumbPressedColor = ContextCompat.getColor(cOUIScrollable.getCOUIScrollableView().getContext(), i);
        }

        private Drawable makeDefaultThumbDrawable() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(this.thumbPressedColor);
            float f = ((float) this.width) / 2.0f;
            gradientDrawable.setCornerRadius(f);
            int[] iArr = COUIScrollBar.DRAWABLE_STATE_PRESSED;
            int i = this.scrollbar_drawable_pressed_inset;
            stateListDrawable.addState(iArr, new InsetDrawable((Drawable) gradientDrawable, i, this.scroller_margin_top, i, this.scroller_margin_bottom));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(this.thumbNormalColor);
            gradientDrawable2.setCornerRadius(f);
            int[] iArr2 = COUIScrollBar.DRAWABLE_STATE_DEFAULT;
            int i2 = this.scrollbar_drawable_default_inset;
            stateListDrawable.addState(iArr2, new InsetDrawable((Drawable) gradientDrawable2, i2, this.scroller_margin_top, i2, this.scroller_margin_bottom));
            return stateListDrawable;
        }

        public COUIScrollBar build() {
            if (this.thumbDrawable == null) {
                this.thumbDrawable = makeDefaultThumbDrawable();
            }
            return new COUIScrollBar(this.couiScrollable, this.width, this.height, this.thumbDrawable, this.isDynamicHeight);
        }

        public Builder dynamicHeight(boolean z) {
            this.isDynamicHeight = z;
            return this;
        }

        public Builder height(int i) {
            this.height = i;
            return this;
        }

        public Builder marginBottom(int i) {
            this.scroller_margin_bottom = i;
            return this;
        }

        public Builder marginTop(int i) {
            this.scroller_margin_top = i;
            return this;
        }

        public Builder thumbDrawable(Drawable drawable) {
            this.thumbDrawable = drawable;
            return this;
        }

        public Builder width(int i) {
            this.width = i;
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public interface COUIScrollable {
        COUIScrollBar getCOUIScrollDelegate();

        View getCOUIScrollableView();

        void setNewCOUIScrollDelegate(COUIScrollBar cOUIScrollBar);

        int superComputeVerticalScrollExtent();

        int superComputeVerticalScrollOffset();

        int superComputeVerticalScrollRange();

        void superOnTouchEvent(MotionEvent motionEvent);
    }

    /* loaded from: classes5.dex */
    public interface OnCOUIScrollListener {
        void onCOUIScrollEnd(View view, COUIScrollBar cOUIScrollBar);

        void onCOUIScrollStart(View view, COUIScrollBar cOUIScrollBar);

        void onCOUIScrolled(View view, COUIScrollBar cOUIScrollBar, int i, int i2, float f);
    }

    /* loaded from: classes5.dex */
    public static class ScrollabilityCache implements Runnable {
        public static final int FADING = 2;
        public static final int OFF = 0;
        public static final int ON = 1;
        private static final float[] OPAQUE = {255.0f};
        private static final float[] TRANSPARENT = {0.0f};
        public long fadeStartTime;
        public View host;
        public float[] interpolatorValues;
        public final int RUNNABLE_RETRY_MIN_TIME = 50;
        public final Interpolator scrollBarInterpolator = new Interpolator(1, 2);
        public int state = 0;
        public final int scrollBarDefaultDelayBeforeFade = ViewConfiguration.getScrollDefaultDelay();
        public final int scrollBarFadeDuration = ViewConfiguration.getScrollBarFadeDuration();

        public ScrollabilityCache(ViewConfiguration viewConfiguration, View view) {
            this.host = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = this.fadeStartTime;
            if (currentAnimationTimeMillis >= j) {
                int i = (int) currentAnimationTimeMillis;
                Interpolator interpolator = this.scrollBarInterpolator;
                interpolator.setKeyFrame(0, i, OPAQUE);
                interpolator.setKeyFrame(1, i + this.scrollBarFadeDuration, TRANSPARENT);
                this.state = 2;
                this.host.invalidate();
            } else if (Math.abs(currentAnimationTimeMillis - j) < 50 && (view = this.host) != null) {
                view.post(this);
            }
        }
    }

    private int dp2px(float f) {
        return (int) ((this.mDensity * f) + 0.5f);
    }

    private void findAndUploadDrawableColor(StateListDrawable stateListDrawable, int i, int i2) {
        Drawable stateDrawable = stateListDrawable.getStateDrawable(i);
        if (stateDrawable instanceof InsetDrawable) {
            Drawable drawable = ((InsetDrawable) stateDrawable).getDrawable();
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setColor(i2);
            }
        }
    }

    private boolean initialAwakenScrollBars() {
        return awakenScrollBars(((long) this.mScrollCache.scrollBarDefaultDelayBeforeFade) * 4);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void onDrawScrollBars(android.graphics.Canvas r9) {
        /*
            r8 = this;
            boolean r0 = r8.mIsDragging
            r1 = 255(0xff, float:3.57E-43)
            r2 = 0
            if (r0 == 0) goto L_0x000d
            android.graphics.drawable.Drawable r0 = r8.mThumbDrawable
            r0.setAlpha(r1)
            goto L_0x0040
        L_0x000d:
            com.coui.appcompat.scrollbar.COUIScrollBar$ScrollabilityCache r0 = r8.mScrollCache
            int r3 = r0.state
            if (r3 != 0) goto L_0x0014
            return
        L_0x0014:
            r4 = 2
            if (r3 != r4) goto L_0x003b
            float[] r1 = r0.interpolatorValues
            r3 = 1
            if (r1 != 0) goto L_0x0020
            float[] r1 = new float[r3]
            r0.interpolatorValues = r1
        L_0x0020:
            float[] r1 = r0.interpolatorValues
            android.graphics.Interpolator r4 = r0.scrollBarInterpolator
            android.graphics.Interpolator$Result r4 = r4.timeToValues(r1)
            android.graphics.Interpolator$Result r5 = android.graphics.Interpolator.Result.FREEZE_END
            if (r4 != r5) goto L_0x002f
            r0.state = r2
            goto L_0x0041
        L_0x002f:
            android.graphics.drawable.Drawable r0 = r8.mThumbDrawable
            r1 = r1[r2]
            int r1 = java.lang.Math.round(r1)
            r0.setAlpha(r1)
            goto L_0x0041
        L_0x003b:
            android.graphics.drawable.Drawable r0 = r8.mThumbDrawable
            r0.setAlpha(r1)
        L_0x0040:
            r3 = r2
        L_0x0041:
            boolean r0 = r8.updateThumbRect(r2)
            if (r0 == 0) goto L_0x006b
            android.view.View r0 = r8.mView
            int r0 = r0.getScrollY()
            android.view.View r1 = r8.mView
            int r1 = r1.getScrollX()
            android.graphics.drawable.Drawable r2 = r8.mThumbDrawable
            android.graphics.Rect r4 = r8.mThumbRect
            int r5 = r4.left
            int r5 = r5 + r1
            int r6 = r4.top
            int r6 = r6 + r0
            int r7 = r4.right
            int r7 = r7 + r1
            int r1 = r4.bottom
            int r1 = r1 + r0
            r2.setBounds(r5, r6, r7, r1)
            android.graphics.drawable.Drawable r0 = r8.mThumbDrawable
            r0.draw(r9)
        L_0x006b:
            if (r3 == 0) goto L_0x0072
            android.view.View r8 = r8.mView
            r8.invalidate()
        L_0x0072:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scrollbar.COUIScrollBar.onDrawScrollBars(android.graphics.Canvas):void");
    }

    private boolean onInterceptTouchEventInternal(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            return onTouchEventInternal(motionEvent);
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0012, code lost:
        if (r0 != 3) goto L_0x008e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean onTouchEventInternal(android.view.MotionEvent r8) {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            float r1 = r8.getY()
            r2 = 3
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L_0x0037
            if (r0 == r3) goto L_0x002a
            r8 = 2
            if (r0 == r8) goto L_0x0016
            if (r0 == r2) goto L_0x002a
            goto L_0x008e
        L_0x0016:
            boolean r8 = r7.mIsDragging
            if (r8 == 0) goto L_0x008e
            float r8 = r7.mDownY
            float r8 = r1 - r8
            int r8 = java.lang.Math.round(r8)
            if (r8 == 0) goto L_0x008e
            r7.updateThumbRect(r8)
            r7.mDownY = r1
            goto L_0x008e
        L_0x002a:
            boolean r8 = r7.mIsDragging
            if (r8 == 0) goto L_0x008e
            r7.setPressedThumb(r4)
            r7.mIsDragging = r4
            r7.awakenScrollBars()
            goto L_0x008e
        L_0x0037:
            com.coui.appcompat.scrollbar.COUIScrollBar$ScrollabilityCache r0 = r7.mScrollCache
            int r0 = r0.state
            if (r0 != 0) goto L_0x0040
            r7.mIsDragging = r4
            return r4
        L_0x0040:
            boolean r0 = r7.mIsDragging
            if (r0 != 0) goto L_0x008e
            r7.updateThumbRect(r4)
            float r0 = r8.getX()
            android.graphics.Rect r5 = r7.mThumbRect
            int r6 = r5.top
            float r6 = (float) r6
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 < 0) goto L_0x008e
            int r6 = r5.bottom
            float r6 = (float) r6
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 > 0) goto L_0x008e
            int r6 = r5.left
            float r6 = (float) r6
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L_0x008e
            int r5 = r5.right
            float r5 = (float) r5
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 > 0) goto L_0x008e
            r7.mIsDragging = r3
            r7.mDownY = r1
            com.coui.appcompat.scrollbar.COUIScrollBar$COUIScrollable r0 = r7.mCOUIScrollable
            r0.superOnTouchEvent(r8)
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r8)
            r8.setAction(r2)
            com.coui.appcompat.scrollbar.COUIScrollBar$COUIScrollable r0 = r7.mCOUIScrollable
            r0.superOnTouchEvent(r8)
            r8.recycle()
            r7.setPressedThumb(r3)
            r7.updateThumbRect(r4, r3)
            android.view.View r8 = r7.mView
            com.coui.appcompat.scrollbar.COUIScrollBar$ScrollabilityCache r0 = r7.mScrollCache
            r8.removeCallbacks(r0)
        L_0x008e:
            boolean r8 = r7.mIsDragging
            if (r8 == 0) goto L_0x00a1
            android.view.View r8 = r7.mView
            r8.invalidate()
            android.view.View r7 = r7.mView
            android.view.ViewParent r7 = r7.getParent()
            r7.requestDisallowInterceptTouchEvent(r3)
            return r3
        L_0x00a1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scrollbar.COUIScrollBar.onTouchEventInternal(android.view.MotionEvent):boolean");
    }

    private void setPressedThumb(boolean z) {
        int[] iArr;
        Drawable drawable = this.mThumbDrawable;
        if (z) {
            iArr = DRAWABLE_STATE_PRESSED;
        } else {
            iArr = DRAWABLE_STATE_DEFAULT;
        }
        drawable.setState(iArr);
        this.mView.invalidate();
        OnCOUIScrollListener onCOUIScrollListener = this.mCOUIScrollListener;
        if (onCOUIScrollListener == null) {
            return;
        }
        if (z) {
            onCOUIScrollListener.onCOUIScrollStart(this.mView, this);
        } else {
            onCOUIScrollListener.onCOUIScrollEnd(this.mView, this);
        }
    }

    private boolean updateThumbRect(int i) {
        return updateThumbRect(i, false);
    }

    public boolean awakenScrollBars() {
        return awakenScrollBars(2000);
    }

    public void dispatchDrawOver(Canvas canvas) {
        onDrawScrollBars(canvas);
    }

    public View getView() {
        return this.mView;
    }

    public void onAttachedToWindow() {
        if (this.mIfShowWhenStateChange) {
            initialAwakenScrollBars();
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onInterceptTouchEventInternal(motionEvent);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return onTouchEventInternal(motionEvent);
    }

    public void onVisibilityChanged(View view, int i) {
        if (this.mIfShowWhenStateChange && i == 0 && ViewCompat.isAttachedToWindow(this.mView)) {
            initialAwakenScrollBars();
        }
    }

    public void onWindowVisibilityChanged(int i) {
        if (this.mIfShowWhenStateChange && i == 0) {
            initialAwakenScrollBars();
        }
    }

    public void refreshScrollBarColor() {
        Drawable drawable = this.mThumbDrawable;
        if (drawable instanceof StateListDrawable) {
            StateListDrawable stateListDrawable = (StateListDrawable) drawable;
            if (stateListDrawable.getStateCount() >= 1) {
                Context context = this.mView.getContext();
                int i = R$color.coui_scrollbar_color;
                findAndUploadDrawableColor(stateListDrawable, 0, ContextCompat.getColor(context, i));
                findAndUploadDrawableColor(stateListDrawable, 1, ContextCompat.getColor(this.mView.getContext(), i));
            }
        }
    }

    public void release() {
        this.mView = null;
    }

    public void setIfShowWhenStateChange(boolean z) {
        this.mIfShowWhenStateChange = z;
    }

    public void setOnCOUIScrollListener(OnCOUIScrollListener onCOUIScrollListener) {
        this.mCOUIScrollListener = onCOUIScrollListener;
    }

    public void setThumbDrawable(Drawable drawable) {
        if (drawable != null) {
            this.mThumbDrawable = drawable;
            updateThumbRect(0);
            return;
        }
        throw new IllegalArgumentException("setThumbDrawable must NOT be NULL");
    }

    public void setThumbDynamicHeight(boolean z) {
        if (this.mThumbDynamicHeight != z) {
            this.mThumbDynamicHeight = z;
            updateThumbRect(0);
        }
    }

    public void setThumbSize(int i) {
        Rect rect = this.mThumbRect;
        rect.left = rect.right - i;
        updateThumbRect(0);
    }

    private COUIScrollBar(COUIScrollable cOUIScrollable, int i, int i2, Drawable drawable, boolean z) {
        this.mIsDragging = false;
        this.mIsRTL = false;
        boolean z2 = true;
        this.mIfShowWhenStateChange = true;
        View cOUIScrollableView = cOUIScrollable.getCOUIScrollableView();
        this.mView = cOUIScrollableView;
        cOUIScrollableView.setVerticalScrollBarEnabled(false);
        COUIDarkModeUtil.setForceDarkAllow(this.mView, false);
        Context context = this.mView.getContext();
        this.mIsRTL = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) != 1 ? false : z2;
        this.mDensity = context.getResources().getDisplayMetrics().density;
        this.mThumbMinHeight = this.mView.getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_min_height);
        this.mThumbRect = new Rect(0, 0, i, i2);
        this.mThumbDrawable = drawable;
        this.mCOUIScrollable = cOUIScrollable;
        this.mScrollCache = new ScrollabilityCache(ViewConfiguration.get(context), this.mView);
        this.mThumbDynamicHeight = z;
    }

    private boolean updateThumbRect(int i, boolean z) {
        OnCOUIScrollListener onCOUIScrollListener;
        int width = this.mThumbRect.width();
        this.mThumbRect.right = this.mIsRTL ? width : this.mView.getWidth();
        Rect rect = this.mThumbRect;
        rect.left = this.mIsRTL ? 0 : rect.right - width;
        int superComputeVerticalScrollRange = this.mCOUIScrollable.superComputeVerticalScrollRange();
        if (superComputeVerticalScrollRange <= 0) {
            return false;
        }
        int superComputeVerticalScrollOffset = this.mCOUIScrollable.superComputeVerticalScrollOffset();
        int superComputeVerticalScrollExtent = this.mCOUIScrollable.superComputeVerticalScrollExtent();
        int i2 = superComputeVerticalScrollRange - superComputeVerticalScrollExtent;
        if (i2 <= 0) {
            return false;
        }
        float f = (float) i2;
        float f2 = (((float) superComputeVerticalScrollOffset) * 1.0f) / f;
        float f3 = (((float) superComputeVerticalScrollExtent) * 1.0f) / ((float) superComputeVerticalScrollRange);
        int height = this.mView.getHeight();
        int max = this.mThumbDynamicHeight ? Math.max(this.mThumbMinHeight, Math.round(f3 * ((float) height))) : this.mThumbMinHeight;
        Rect rect2 = this.mThumbRect;
        rect2.bottom = rect2.top + max;
        int i3 = height - max;
        float f4 = (float) i3;
        int round = Math.round(f4 * f2);
        Rect rect3 = this.mThumbRect;
        rect3.offsetTo(rect3.left, round);
        if (i != 0) {
            int i4 = round + i;
            if (i4 <= i3) {
                i3 = i4 < 0 ? 0 : i4;
            }
            float f5 = (((float) i3) * 1.0f) / f4;
            int round2 = Math.round(f * f5) - superComputeVerticalScrollOffset;
            View view = this.mView;
            if (view instanceof AbsListView) {
                ((AbsListView) view).smoothScrollBy(round2, 0);
            } else {
                view.scrollBy(0, round2);
            }
            OnCOUIScrollListener onCOUIScrollListener2 = this.mCOUIScrollListener;
            if (onCOUIScrollListener2 == null) {
                return true;
            }
            onCOUIScrollListener2.onCOUIScrolled(this.mView, this, i, round2, f5);
            return true;
        } else if (!z || (onCOUIScrollListener = this.mCOUIScrollListener) == null) {
            return true;
        } else {
            onCOUIScrollListener.onCOUIScrolled(this.mView, this, 0, 0, f2);
            return true;
        }
    }

    public boolean awakenScrollBars(long j) {
        ViewCompat.postInvalidateOnAnimation(this.mView);
        if (this.mIsDragging) {
            return false;
        }
        if (this.mScrollCache.state == 0) {
            j = Math.max(750L, j);
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() + j;
        ScrollabilityCache scrollabilityCache = this.mScrollCache;
        scrollabilityCache.fadeStartTime = currentAnimationTimeMillis;
        scrollabilityCache.state = 1;
        this.mView.removeCallbacks(scrollabilityCache);
        this.mView.postDelayed(this.mScrollCache, currentAnimationTimeMillis - AnimationUtils.currentAnimationTimeMillis());
        return false;
    }
}
