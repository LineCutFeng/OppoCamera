package com.coui.appcompat.uiutil;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import com.coui.appcompat.log.COUILog;

/* loaded from: classes5.dex */
public class FollowHandManager {
    private static final String TAG = "FollowHandManager";
    private static Rect sAnchorRectInWindow;
    private static Rect sDecorViewRectInWindow;
    private static Rect sLimitRectInWindow;
    private static int[] sWindowLocationOnScreen = new int[2];
    private static int[] sTouchPosition = new int[2];
    private static Point sClickLocationInWindow = new Point();
    private static Rect sPaddingRect = new Rect();
    private static Rect sMarginRect = new Rect();
    private static int[] sAnchorLocationInWindow = new int[2];

    public static Point calculatePosition(Context context, int i, int i2, boolean z) {
        int i3;
        int i4;
        int i5;
        if (sAnchorRectInWindow == null) {
            Log.e(TAG, "The AnchorRectInWindow is null");
            return null;
        }
        Point point = new Point();
        int i6 = sClickLocationInWindow.x - (i / 2);
        if (ifSetOffset()) {
            i3 = sClickLocationInWindow.y;
        } else {
            i3 = sAnchorRectInWindow.bottom;
        }
        if (ifSetOffset()) {
            i4 = sClickLocationInWindow.y;
        } else {
            i4 = sAnchorRectInWindow.top;
        }
        int boundaryBottomInWindow = getBoundaryBottomInWindow() - i3;
        Rect rect = sMarginRect;
        int i7 = rect.top;
        int i8 = rect.bottom;
        if (boundaryBottomInWindow < i2 + i7 + i8) {
            i3 = (i4 - i2) - i8;
        } else if (i7 + i3 + i2 < getBoundaryBottomInWindow()) {
            i3 += sMarginRect.top;
        }
        int max = Math.max(getBoundaryLeftInWindow() + sMarginRect.left, Math.min(i6, (getBoundaryRightInWindow() - sMarginRect.right) - i));
        if (z && ifWidthDpIsFullScreen(context) && (i5 = sWindowLocationOnScreen[0]) > 0) {
            max += i5;
        }
        point.set(max, Math.max(getBoundaryTopInWindow() + sMarginRect.top, i3));
        return point;
    }

    public static Rect getAnchorRectInWindow() {
        return sAnchorRectInWindow;
    }

    public static int getBoundaryBottomInWindow() {
        int i;
        Rect rect = sDecorViewRectInWindow;
        if (rect == null) {
            COUILog.e(TAG, "The sDecorViewRectInWindow is null, must calling init() first");
            return 0;
        }
        Rect rect2 = sLimitRectInWindow;
        if (rect2 != null) {
            i = rect2.bottom;
        } else {
            i = rect.bottom;
        }
        return i - sPaddingRect.bottom;
    }

    public static int getBoundaryLeftInWindow() {
        int i;
        Rect rect = sDecorViewRectInWindow;
        if (rect == null) {
            COUILog.e(TAG, "The sDecorViewRectInWindow is null, must calling init() first");
            return 0;
        }
        Rect rect2 = sLimitRectInWindow;
        if (rect2 != null) {
            i = rect2.left;
        } else {
            i = rect.left;
        }
        return i + sPaddingRect.left;
    }

    public static int getBoundaryRightInWindow() {
        int i;
        Rect rect = sDecorViewRectInWindow;
        if (rect == null) {
            COUILog.e(TAG, "The sDecorViewRectInWindow is null, must calling init() first");
            return 0;
        }
        Rect rect2 = sLimitRectInWindow;
        if (rect2 != null) {
            i = rect2.right;
        } else {
            i = rect.right;
        }
        return i - sPaddingRect.right;
    }

    public static int getBoundaryTopInWindow() {
        int i;
        Rect rect = sDecorViewRectInWindow;
        if (rect == null) {
            COUILog.e(TAG, "The sDecorViewRectInWindow is null, must calling init() first");
            return 0;
        }
        Rect rect2 = sLimitRectInWindow;
        if (rect2 != null) {
            i = rect2.top;
        } else {
            i = rect.top;
        }
        return i + sPaddingRect.top;
    }

    public static int getClickPositionXInWindow() {
        if (ifSetOffset()) {
            return sTouchPosition[0] + sAnchorLocationInWindow[0];
        }
        Rect rect = sAnchorRectInWindow;
        if (rect != null) {
            return rect.centerX();
        }
        COUILog.e(TAG, "The AnchorRectInWindow is null, must calling init() first");
        return 0;
    }

    public static int getClickPositionYInWindow() {
        if (ifSetOffset()) {
            return sTouchPosition[1] + sAnchorLocationInWindow[1];
        }
        Rect rect = sAnchorRectInWindow;
        if (rect != null) {
            return rect.centerY();
        }
        COUILog.e(TAG, "The AnchorRectInWindow is null, must calling init() first");
        return 0;
    }

    public static Rect getDecorViewRectInWindow() {
        return sDecorViewRectInWindow;
    }

    public static Rect getLimitRectInWindow() {
        return sLimitRectInWindow;
    }

    public static Rect getMarginRect() {
        return sMarginRect;
    }

    public static Rect getPaddingRect() {
        return sPaddingRect;
    }

    public static int[] getWindowLocationOnScreen() {
        return sWindowLocationOnScreen;
    }

    public static boolean ifSetOffset() {
        int[] iArr = sTouchPosition;
        if (iArr[0] == 0 && iArr[1] == 0) {
            return false;
        }
        return true;
    }

    public static boolean ifWidthDpIsFullScreen(Context context) {
        int i = context.getResources().getConfiguration().screenWidthDp;
        double d = (double) i;
        double screenWidthRealSize = (double) (((float) UIUtil.getScreenWidthRealSize(context)) / context.getResources().getDisplayMetrics().density);
        if (d == Math.floor(screenWidthRealSize) || d == Math.ceil(screenWidthRealSize)) {
            return true;
        }
        return false;
    }

    public static void init(View view) {
        init(view, 0, 0);
    }

    private static void reset() {
        setOffset(0, 0);
        setLimitRectInWindow(null);
        sPaddingRect.set(0, 0, 0, 0);
        sMarginRect.set(0, 0, 0, 0);
    }

    public static void setLimitRectInWindow(Rect rect) {
        sLimitRectInWindow = rect;
    }

    public static void setMargin(Rect rect) {
        sMarginRect = rect;
    }

    public static void setOffset(int i, int i2) {
        int[] iArr = sTouchPosition;
        iArr[0] = i;
        iArr[1] = i2;
    }

    public static void setPadding(Rect rect) {
        sPaddingRect = rect;
    }

    public static void init(View view, int i, int i2) {
        DisplayCutout displayCutout;
        reset();
        if (!(i == 0 && i2 == 0)) {
            setOffset(i, i2);
        }
        int[] iArr = new int[2];
        sDecorViewRectInWindow = new Rect();
        sAnchorRectInWindow = new Rect();
        view.getWindowVisibleDisplayFrame(sDecorViewRectInWindow);
        view.getGlobalVisibleRect(sAnchorRectInWindow);
        Rect rect = new Rect();
        view.getRootView().getGlobalVisibleRect(rect);
        view.getRootView().getLocationOnScreen(iArr);
        rect.offset(iArr[0], iArr[1]);
        Rect rect2 = sDecorViewRectInWindow;
        rect2.left = Math.max(rect2.left, rect.left);
        Rect rect3 = sDecorViewRectInWindow;
        rect3.top = Math.max(rect3.top, rect.top);
        Rect rect4 = sDecorViewRectInWindow;
        rect4.right = Math.min(rect4.right, rect.right);
        Rect rect5 = sDecorViewRectInWindow;
        rect5.bottom = Math.min(rect5.bottom, rect.bottom);
        view.getRootView().getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        view.getRootView().getLocationInWindow(iArr);
        int i5 = iArr[0];
        int i6 = iArr[1];
        int[] iArr2 = sWindowLocationOnScreen;
        int i7 = i3 - i5;
        iArr2[0] = i7;
        int i8 = i4 - i6;
        iArr2[1] = i8;
        sDecorViewRectInWindow.offset(-i7, -i8);
        view.getLocationInWindow(sAnchorLocationInWindow);
        sClickLocationInWindow.x = getClickPositionXInWindow();
        sClickLocationInWindow.y = getClickPositionYInWindow();
        if (!(view.getRootWindowInsets() == null || (displayCutout = view.getRootWindowInsets().getDisplayCutout()) == null)) {
            for (Rect rect6 : displayCutout.getBoundingRects()) {
                int i9 = rect6.top;
                if (i9 == 0) {
                    Rect rect7 = sDecorViewRectInWindow;
                    rect7.top = Math.max(rect7.top, rect6.bottom);
                } else {
                    int i10 = rect6.bottom;
                    Rect rect8 = sDecorViewRectInWindow;
                    int i11 = rect8.bottom;
                    if (i10 == i11) {
                        rect8.bottom = Math.min(i11, i9);
                    } else {
                        int i12 = rect6.left;
                        if (i12 == 0) {
                            rect8.left = Math.max(rect8.left, rect6.right);
                        } else {
                            int i13 = rect6.right;
                            int i14 = rect8.right;
                            if (i13 == i14) {
                                rect8.right = Math.min(i14, i12);
                            }
                        }
                    }
                }
            }
        }
    }
}
