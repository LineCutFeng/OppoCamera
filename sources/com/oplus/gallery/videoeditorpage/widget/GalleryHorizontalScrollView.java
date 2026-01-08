package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.annotation.NonNull;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import com.coui.appcompat.animation.COUIPhysicalAnimationUtil;
import com.coui.appcompat.scroll.SpringOverScroller;
import com.coui.appcompat.view.ViewNative;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.gb5;
import com.oplus.aiunit.vision.prc;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.b;

/* loaded from: classes11.dex */
public class GalleryHorizontalScrollView extends HorizontalScrollView {
    public boolean A;
    public boolean B;
    public final boolean C;
    public a D;
    public int E;

    /* renamed from: a  reason: collision with root package name */
    public final Rect f15882a;
    public int b;
    public long c;
    public SpringOverScroller d;
    public SpringOverScroller e;
    public int f;
    public boolean g;
    public View h;
    public boolean i;
    public VelocityTracker j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public float r;
    public int s;
    public long t;
    public int u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public float z;

    /* loaded from: classes11.dex */
    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new a();
        public int scrollOffsetFromStart;

        /* loaded from: classes11.dex */
        public class a implements Parcelable.Creator<COUISavedState> {
            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final COUISavedState createFromParcel(Parcel parcel) {
                return new COUISavedState(parcel, COUISavedState.class.getClassLoader());
            }

            /* Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final COUISavedState[] newArray(int i) {
                return new COUISavedState[i];
            }
        }

        public COUISavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // java.lang.Object
        public String toString() {
            StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            return cic.a(sb, this.scrollOffsetFromStart, "}");
        }

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.scrollOffsetFromStart);
        }

        public COUISavedState(Parcel parcel) {
            super(parcel);
            this.scrollOffsetFromStart = parcel.readInt();
        }

        public COUISavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.scrollOffsetFromStart = parcel.readInt();
        }
    }

    /* loaded from: classes11.dex */
    public static abstract class a {
    }

    public GalleryHorizontalScrollView(Context context) {
        this(context, null);
    }

    private int getScrollRange() {
        if (getChildCount() > 0) {
            return Math.max(0, getChildAt(0).getWidth() - ((getWidth() - getPaddingLeft()) - getPaddingRight()));
        }
        return 0;
    }

    private void setScrollState(int i) {
        b.a aVar;
        if (i != this.E) {
            if (i != 2) {
                this.A = false;
                if (!this.d.isCOUIFinished()) {
                    this.d.abortAnimation();
                }
            }
            this.E = i;
            a aVar2 = this.D;
            if (aVar2 != null && (aVar = prc.a.this.b) != null) {
                aVar.a(i);
            }
        }
    }

    public final void a(int i) {
        if (i == 0) {
            return;
        }
        if (this.l) {
            g(i);
        } else {
            scrollBy(i, 0);
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean arrowScroll(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !d(findNextFocus, maxScrollAmount)) {
            if (i == 17 && getScrollX() < maxScrollAmount) {
                maxScrollAmount = getScrollX();
            } else if (i == 66 && getChildCount() > 0) {
                int right = getChildAt(0).getRight() - (getWidth() + getScrollX());
                if (right < maxScrollAmount) {
                    maxScrollAmount = right;
                }
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 66) {
                maxScrollAmount = -maxScrollAmount;
            }
            a(maxScrollAmount);
        } else {
            Rect rect = this.f15882a;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            a(computeScrollDeltaToGetChildRectOnScreen(rect));
            findNextFocus.requestFocus(i);
        }
        if (findFocus != null && findFocus.isFocused() && (!d(findFocus, 0))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004c, code lost:
        if (r7 != false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005e, code lost:
        if (r5.getLeft() < r1.getLeft()) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006a, code lost:
        if (r5.getRight() > r1.getRight()) goto L_0x006c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0070 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View b(boolean r11, int r12, int r13) {
        /*
            r10 = this;
            r0 = 2
            java.util.ArrayList r10 = r10.getFocusables(r0)
            int r0 = r10.size()
            r1 = 0
            r2 = 0
            r3 = r2
            r4 = r3
        L_0x000d:
            if (r3 >= r0) goto L_0x0073
            java.lang.Object r5 = r10.get(r3)
            android.view.View r5 = (android.view.View) r5
            int r6 = r5.getLeft()
            int r7 = r5.getRight()
            if (r12 >= r7) goto L_0x0070
            if (r6 < r13) goto L_0x0022
            goto L_0x0070
        L_0x0022:
            r8 = 1
            if (r12 >= r6) goto L_0x0029
            if (r7 >= r13) goto L_0x0029
            r6 = r8
            goto L_0x002a
        L_0x0029:
            r6 = r2
        L_0x002a:
            if (r1 != 0) goto L_0x002d
            goto L_0x006e
        L_0x002d:
            if (r4 == 0) goto L_0x0051
            if (r6 == 0) goto L_0x004f
            if (r11 == 0) goto L_0x003d
            int r7 = r5.getLeft()
            int r9 = r1.getLeft()
            if (r7 < r9) goto L_0x0049
        L_0x003d:
            if (r11 != 0) goto L_0x004b
            int r7 = r5.getRight()
            int r9 = r1.getRight()
            if (r7 <= r9) goto L_0x004b
        L_0x0049:
            r7 = r8
            goto L_0x004c
        L_0x004b:
            r7 = r2
        L_0x004c:
            if (r7 == 0) goto L_0x004f
            goto L_0x006c
        L_0x004f:
            r8 = r2
            goto L_0x006c
        L_0x0051:
            if (r6 == 0) goto L_0x0054
            goto L_0x006c
        L_0x0054:
            if (r11 == 0) goto L_0x0060
            int r7 = r5.getLeft()
            int r9 = r1.getLeft()
            if (r7 < r9) goto L_0x006c
        L_0x0060:
            if (r11 != 0) goto L_0x004f
            int r7 = r5.getRight()
            int r9 = r1.getRight()
            if (r7 <= r9) goto L_0x004f
        L_0x006c:
            if (r8 == 0) goto L_0x0070
        L_0x006e:
            r1 = r5
            r4 = r6
        L_0x0070:
            int r3 = r3 + 1
            goto L_0x000d
        L_0x0073:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.GalleryHorizontalScrollView.b(boolean, int, int):android.view.View");
    }

    public final boolean c() {
        if (getScrollX() < 0 || getScrollX() > getScrollRange()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void computeScroll() {
        if (this.d.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int cOUICurrX = this.d.getCOUICurrX();
            int cOUICurrY = this.d.getCOUICurrY();
            if (!(scrollX == cOUICurrX && scrollY == cOUICurrY)) {
                overScrollBy(cOUICurrX - scrollX, cOUICurrY - scrollY, scrollX, scrollY, getScrollRange(), 0, this.q, 0, false);
                onScrollChanged(getScrollX(), getScrollY(), scrollX, scrollY);
            }
            if (this.d.isCOUIFinished()) {
                setScrollState(0);
            } else {
                setScrollState(2);
            }
            if (!awakenScrollBars()) {
                postInvalidateOnAnimation();
            }
        } else if (this.A) {
            setScrollState(0);
            this.A = false;
        }
    }

    public final boolean d(View view, int i) {
        Rect rect = this.f15882a;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        if (rect.right + i >= getScrollX()) {
            if (rect.left - i <= getWidth() + getScrollX()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View, android.view.ViewGroup
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public final void e(MotionEvent motionEvent) {
        int i;
        int action = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        if (motionEvent.getPointerId(action) == this.s) {
            if (action == 0) {
                i = 1;
            } else {
                i = 0;
            }
            int x = (int) motionEvent.getX(i);
            this.f = x;
            this.u = x;
            this.s = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.j;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0049  */
    @Override // android.widget.HorizontalScrollView
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean executeKeyEvent(android.view.KeyEvent r6) {
        /*
            r5 = this;
            android.graphics.Rect r0 = r5.f15882a
            r0.setEmpty()
            r0 = 0
            android.view.View r1 = r5.getChildAt(r0)
            r2 = 1
            if (r1 == 0) goto L_0x0023
            int r1 = r1.getWidth()
            int r3 = r5.getWidth()
            int r4 = r5.getPaddingLeft()
            int r4 = r4 + r1
            int r1 = r5.getPaddingRight()
            int r1 = r1 + r4
            if (r3 >= r1) goto L_0x0023
            r1 = r2
            goto L_0x0024
        L_0x0023:
            r1 = r0
        L_0x0024:
            r3 = 66
            if (r1 != 0) goto L_0x0049
            boolean r6 = r5.isFocused()
            if (r6 == 0) goto L_0x0048
            android.view.View r6 = r5.findFocus()
            if (r6 != r5) goto L_0x0035
            r6 = 0
        L_0x0035:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r6 = r1.findNextFocus(r5, r6, r3)
            if (r6 == 0) goto L_0x0048
            if (r6 == r5) goto L_0x0048
            boolean r5 = r6.requestFocus(r3)
            if (r5 == 0) goto L_0x0048
            r0 = r2
        L_0x0048:
            return r0
        L_0x0049:
            int r1 = r6.getAction()
            if (r1 != 0) goto L_0x008c
            int r1 = r6.getKeyCode()
            r2 = 21
            r4 = 17
            if (r1 == r2) goto L_0x007d
            r2 = 22
            if (r1 == r2) goto L_0x006d
            r2 = 62
            if (r1 == r2) goto L_0x0062
            goto L_0x008c
        L_0x0062:
            boolean r6 = r6.isShiftPressed()
            if (r6 == 0) goto L_0x0069
            r3 = r4
        L_0x0069:
            r5.pageScroll(r3)
            goto L_0x008c
        L_0x006d:
            boolean r6 = r6.isAltPressed()
            if (r6 != 0) goto L_0x0078
            boolean r0 = r5.arrowScroll(r3)
            goto L_0x008c
        L_0x0078:
            boolean r0 = r5.fullScroll(r3)
            goto L_0x008c
        L_0x007d:
            boolean r6 = r6.isAltPressed()
            if (r6 != 0) goto L_0x0088
            boolean r0 = r5.arrowScroll(r4)
            goto L_0x008c
        L_0x0088:
            boolean r0 = r5.fullScroll(r4)
        L_0x008c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.GalleryHorizontalScrollView.executeKeyEvent(android.view.KeyEvent):boolean");
    }

    public final boolean f(int i, int i2, int i3) {
        boolean z;
        int i4;
        int width = getWidth();
        int scrollX = getScrollX();
        int i5 = width + scrollX;
        boolean z2 = false;
        if (i == 17) {
            z = true;
        } else {
            z = false;
        }
        View b = b(z, i2, i3);
        if (b == null) {
            b = this;
        }
        if (i2 < scrollX || i3 > i5) {
            if (z) {
                i4 = i2 - scrollX;
            } else {
                i4 = i3 - i5;
            }
            a(i4);
            z2 = true;
        }
        if (b != findFocus()) {
            b.requestFocus(i);
        }
        return z2;
    }

    @Override // android.widget.HorizontalScrollView
    public final void fling(int i) {
        View view;
        int i2;
        this.z = (float) i;
        if (getChildCount() > 0) {
            int width = (getWidth() - getPaddingRight()) - getPaddingLeft();
            boolean z = false;
            int max = Math.max(0, (getChildAt(0).getRight() - getPaddingLeft()) - width);
            setScrollState(2);
            this.d.fling(getScrollX(), getScrollY(), i, 0, 0, max, 0, 0, width / 2, 0);
            if (!this.A) {
                this.A = true;
            }
            if (i > 0) {
                z = true;
            }
            View findFocus = findFocus();
            int cOUIFinalX = this.d.getCOUIFinalX();
            int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength() / 2;
            int i3 = cOUIFinalX + horizontalFadingEdgeLength;
            int width2 = (getWidth() + cOUIFinalX) - horizontalFadingEdgeLength;
            if (findFocus == null || findFocus.getLeft() >= width2 || findFocus.getRight() <= i3) {
                view = b(z, i3, width2);
            } else {
                view = findFocus;
            }
            if (view == null) {
                view = this;
            }
            if (view != findFocus) {
                if (z) {
                    i2 = 66;
                } else {
                    i2 = 17;
                }
                view.requestFocus(i2);
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean fullScroll(int i) {
        boolean z;
        if (i == 66) {
            z = true;
        } else {
            z = false;
        }
        int width = getWidth();
        Rect rect = this.f15882a;
        rect.left = 0;
        rect.right = width;
        if (z && getChildCount() > 0) {
            rect.right = getChildAt(0).getRight();
            rect.left = rect.right - width;
        }
        return f(i, rect.left, rect.right);
    }

    public final void g(int i) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.c > 250) {
                int max = Math.max(0, getChildAt(0).getWidth() - ((getWidth() - getPaddingRight()) - getPaddingLeft()));
                int scrollX = getScrollX();
                setScrollState(2);
                this.d.startScroll(scrollX, getScrollY(), Math.max(0, Math.min(i + scrollX, max)) - scrollX, 0);
                postInvalidateOnAnimation();
            } else {
                if (!this.d.isCOUIFinished()) {
                    this.d.abortAnimation();
                    setScrollState(0);
                    if (this.A) {
                        this.A = false;
                    }
                }
                scrollBy(i, 0);
            }
            this.c = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    public int getScrollState() {
        return this.E;
    }

    public int getScrollableRange() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final void h() {
        if (!this.d.isCOUIFinished()) {
            this.d.abortAnimation();
        }
        setScrollState(0);
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean isFillViewport() {
        return this.k;
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean isSmoothScrollingEnabled() {
        return this.l;
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.A) {
            this.A = false;
        }
        this.e.cancelCallback();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        if (motionEvent.getAction() == 8 && !this.i) {
            if (motionEvent.isFromSource(2)) {
                if ((motionEvent.getMetaState() & 1) != 0) {
                    f = -motionEvent.getAxisValue(9);
                } else {
                    f = motionEvent.getAxisValue(10);
                }
            } else if (motionEvent.isFromSource(4194304)) {
                f = motionEvent.getAxisValue(26);
            } else {
                f = 0.0f;
            }
            int round = Math.round(f * this.r);
            if (round != 0) {
                int scrollRange = getScrollRange();
                int scrollX = getScrollX();
                int i = round + scrollX;
                if (i < 0) {
                    scrollRange = 0;
                } else if (i <= scrollRange) {
                    scrollRange = i;
                }
                if (scrollRange != scrollX) {
                    super.scrollTo(scrollRange, getScrollY());
                    return true;
                }
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    /* JADX WARNING: Removed duplicated region for block: B:73:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0159  */
    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
        // Method dump skipped, instructions count: 399
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.GalleryHorizontalScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        super.onMeasure(i, i2);
        if (this.k && View.MeasureSpec.getMode(i) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (getContext().getApplicationInfo().targetSdkVersion >= 23) {
                i4 = getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin;
                i3 = getPaddingBottom() + getPaddingTop() + layoutParams.topMargin;
                i5 = layoutParams.bottomMargin;
            } else {
                i4 = getPaddingRight() + getPaddingLeft();
                i5 = getPaddingTop();
                i3 = getPaddingBottom();
            }
            int i6 = i3 + i5;
            int measuredWidth = getMeasuredWidth() - i4;
            if (childAt.getMeasuredWidth() < measuredWidth) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), ViewGroup.getChildMeasureSpec(i2, i6, layoutParams.height));
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        int i3;
        if (getScrollY() != i2 || getScrollX() != i) {
            if (c() && this.A) {
                if (i >= getScrollRange()) {
                    i3 = getScrollRange();
                } else {
                    i3 = 0;
                }
                i = COUIPhysicalAnimationUtil.calcOverFlingDecelerateDist(i3, i - i3, this.b);
            }
            if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getWidth() <= getScrollableRange())) {
                i = Math.min(Math.max(i, 0), getScrollRange());
            }
            int scrollX = getScrollX();
            boolean z3 = this.C;
            if (scrollX >= 0 && i < 0 && this.A) {
                if (z3) {
                    performHapticFeedback(307);
                }
                this.e.notifyHorizontalEdgeReached(i, 0, this.q);
            }
            if (getScrollX() <= getScrollRange() && i > getScrollRange() && this.A) {
                if (z3) {
                    performHapticFeedback(307);
                }
                this.e.notifyHorizontalEdgeReached(i, getScrollRange(), this.q);
            }
            ViewNative.setScrollX(this, i);
            ViewNative.setScrollY(this, i2);
            if (isHardwareAccelerated() && (getParent() instanceof View)) {
                ((View) getParent()).invalidate();
            }
            awakenScrollBars();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        View view;
        if (i == 2) {
            i = 66;
        } else if (i == 1) {
            i = 17;
        }
        if (rect == null) {
            view = FocusFinder.getInstance().findNextFocus(this, null, i);
        } else {
            view = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        }
        if (view != null && !(!d(view, 0))) {
            return view.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = getContext().getResources().getDisplayMetrics().widthPixels;
        this.p = i5;
        this.q = i5;
        this.b = i5;
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && d(findFocus, getRight() - getLeft())) {
            Rect rect = this.f15882a;
            findFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findFocus, rect);
            a(computeScrollDeltaToGetChildRectOnScreen(rect));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        boolean z;
        boolean z2;
        boolean z3;
        if (this.j == null) {
            this.j = VelocityTracker.obtain();
        }
        this.j.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                boolean c = c();
                if (!this.x || !this.v) {
                    z = false;
                } else {
                    z = true;
                }
                if (!this.y || !this.w || !c) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z || z2) {
                    int x = (int) (motionEvent.getX() - ((float) this.u));
                    int sqrt = (int) Math.sqrt((double) (x * x));
                    if (System.currentTimeMillis() - this.t >= 100 || sqrt >= 10) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        Rect rect = new Rect();
                        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                            View childAt = getChildAt(childCount);
                            if (childAt.getVisibility() == 0 || childAt.getAnimation() != null) {
                                childAt.getHitRect(rect);
                                boolean contains = rect.contains(getScrollX() + ((int) motionEvent.getX()), getScrollY() + ((int) motionEvent.getY()));
                                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                                obtain.offsetLocation((float) (getScrollX() - childAt.getLeft()), (float) (getScrollY() - childAt.getTop()));
                                if (contains) {
                                    int[] iArr = {0, 1};
                                    for (int i = 0; i < 2; i++) {
                                        obtain.setAction(iArr[i]);
                                        childAt.dispatchTouchEvent(obtain);
                                    }
                                }
                            }
                        }
                    }
                }
                if (this.i) {
                    if (this.j == null) {
                        this.j = VelocityTracker.obtain();
                    }
                    VelocityTracker velocityTracker = this.j;
                    velocityTracker.computeCurrentVelocity(1000, (float) this.o);
                    int xVelocity = (int) velocityTracker.getXVelocity(this.s);
                    if (Math.abs(xVelocity) > this.n) {
                        int i2 = -xVelocity;
                        this.d.setCurrVelocityX((float) i2);
                        if (getScrollX() < 0) {
                            if (xVelocity <= -1500) {
                                fling(i2);
                            } else if (this.d.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                                postInvalidateOnAnimation();
                            }
                        } else if (getScrollX() <= getScrollRange()) {
                            fling(i2);
                        } else if (xVelocity >= 1500) {
                            fling(i2);
                        } else if (this.d.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                            postInvalidateOnAnimation();
                        }
                    } else if (this.d.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                        postInvalidateOnAnimation();
                    } else {
                        setScrollState(0);
                    }
                    if ((getScrollX() < 0 || getScrollX() > getScrollRange()) && this.C) {
                        performHapticFeedback(307);
                    }
                    this.s = -1;
                    this.i = false;
                    VelocityTracker velocityTracker2 = this.j;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.j = null;
                    }
                } else {
                    if (this.d.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                        postInvalidateOnAnimation();
                    } else {
                        setScrollState(0);
                    }
                    this.s = -1;
                    this.i = false;
                    VelocityTracker velocityTracker3 = this.j;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.j = null;
                    }
                }
                return true;
            } else if (action == 2) {
                SpringOverScroller springOverScroller = this.d;
                if ((springOverScroller instanceof SpringOverScroller) && this.B) {
                    springOverScroller.triggerCallback();
                }
                int findPointerIndex = motionEvent.findPointerIndex(this.s);
                if (findPointerIndex == -1) {
                    gb5.a(new StringBuilder("Invalid pointerId="), this.s, " in onTouchEvent", "GalleryHorizontalScrollView");
                } else {
                    int x2 = (int) motionEvent.getX(findPointerIndex);
                    int i3 = this.f - x2;
                    if (!this.i && Math.abs(i3) > this.m) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.i = true;
                    }
                    if (this.i) {
                        if (this.E != 1) {
                            setScrollState(1);
                        }
                        this.f = x2;
                        int scrollRange = getScrollRange();
                        if (getScrollX() < 0) {
                            i3 = COUIPhysicalAnimationUtil.calcRealOverScrollDist(i3, getScrollX(), this.p);
                        } else if (getScrollX() > getScrollRange()) {
                            i3 = COUIPhysicalAnimationUtil.calcRealOverScrollDist(i3, getScrollX() - getScrollRange(), this.p);
                        }
                        if (overScrollBy(i3, 0, getScrollX(), 0, scrollRange, 0, this.p, 0, true) && !hasNestedScrollingParent()) {
                            this.j.clear();
                        }
                    }
                }
                return true;
            } else if (action != 3) {
                if (action == 6) {
                    e(motionEvent);
                }
                return true;
            } else {
                if (this.i && getChildCount() > 0) {
                    if (this.d.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                        postInvalidateOnAnimation();
                    } else {
                        setScrollState(0);
                    }
                    this.s = -1;
                    this.i = false;
                    VelocityTracker velocityTracker4 = this.j;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                        this.j = null;
                    }
                }
                return true;
            }
        } else if (getChildCount() == 0) {
            return false;
        } else {
            if (!this.d.isCOUIFinished() && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.d.isCOUIFinished()) {
                this.d.abortAnimation();
                if (this.A) {
                    this.A = false;
                }
            }
            this.u = (int) motionEvent.getX();
            this.f = (int) motionEvent.getX();
            this.s = motionEvent.getPointerId(0);
            return true;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            this.e.abortAnimation();
            this.e.cancelCallback();
        }
    }

    @Override // android.view.View
    public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        onOverScrolled(i3 + i, i4 + i2, false, false);
        return false;
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean pageScroll(int i) {
        boolean z;
        if (i == 66) {
            z = true;
        } else {
            z = false;
        }
        int width = getWidth();
        Rect rect = this.f15882a;
        if (z) {
            rect.left = getScrollX() + width;
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (rect.left + width > childAt.getRight()) {
                    rect.left = childAt.getRight() - width;
                }
            }
        } else {
            rect.left = getScrollX() - width;
            if (rect.left < 0) {
                rect.left = 0;
            }
        }
        int i2 = rect.left;
        int i3 = width + i2;
        rect.right = i3;
        return f(i, i2, i3);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewParent, android.view.ViewGroup
    public final void requestChildFocus(View view, View view2) {
        if (view2 != null && view2.getRevealOnFocusHint()) {
            if (!this.g) {
                Rect rect = this.f15882a;
                view2.getDrawingRect(rect);
                offsetDescendantRectToMyCoords(view2, rect);
                int computeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
                if (computeScrollDeltaToGetChildRectOnScreen != 0) {
                    scrollBy(computeScrollDeltaToGetChildRectOnScreen, 0);
                }
            } else {
                this.h = view2;
            }
        }
        if (view2 != null) {
            super.requestChildFocus(view, view2);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewParent, android.view.ViewGroup
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        boolean z2;
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int computeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        if (computeScrollDeltaToGetChildRectOnScreen != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (z) {
                scrollBy(computeScrollDeltaToGetChildRectOnScreen, 0);
            } else {
                g(computeScrollDeltaToGetChildRectOnScreen);
            }
        }
        return z2;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewParent, android.view.ViewGroup
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.j) != null) {
            velocityTracker.recycle();
            this.j = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewParent, android.view.View
    public final void requestLayout() {
        this.g = true;
        super.requestLayout();
    }

    public void setEnableFlingSpeedIncrease(boolean z) {
        SpringOverScroller springOverScroller = this.e;
        if (springOverScroller != null) {
            springOverScroller.setEnableFlingSpeedIncrease(z);
        }
    }

    @Override // android.widget.HorizontalScrollView
    public void setFillViewport(boolean z) {
        if (z != this.k) {
            this.k = z;
            requestLayout();
        }
    }

    public void setIsUseOptimizedScroll(boolean z) {
        this.B = z;
    }

    public void setItemClickableWhileOverScrolling(boolean z) {
        this.y = z;
    }

    public void setItemClickableWhileSlowScrolling(boolean z) {
        this.x = z;
    }

    public void setOnScrollStateChangeListener(a aVar) {
        this.D = aVar;
    }

    @Override // android.widget.HorizontalScrollView
    public void setSmoothScrollingEnabled(boolean z) {
        this.l = z;
    }

    public void setSpringOverScrollerDebug(boolean z) {
        this.e.setDebug(z);
    }

    public GalleryHorizontalScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GalleryHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15882a = new Rect();
        this.b = 0;
        this.d = null;
        this.e = null;
        this.g = true;
        this.i = false;
        this.l = true;
        this.s = -1;
        this.x = true;
        this.y = true;
        this.A = false;
        this.B = true;
        this.C = true;
        this.E = 0;
        SpringOverScroller springOverScroller = new SpringOverScroller(context);
        this.e = springOverScroller;
        springOverScroller.setSpringBackTensionMultiple(3.2f);
        this.e.setIsScrollView(true);
        this.d = this.e;
        setEnableFlingSpeedIncrease(true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.m = viewConfiguration.getScaledTouchSlop();
        this.n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.o = viewConfiguration.getScaledMaximumFlingVelocity();
        int i2 = displayMetrics.widthPixels;
        this.p = i2;
        this.q = i2;
        this.b = i2;
        this.r = ViewConfigurationCompat.getScaledHorizontalScrollFactor(viewConfiguration, context);
        setOverScrollMode(0);
    }
}
