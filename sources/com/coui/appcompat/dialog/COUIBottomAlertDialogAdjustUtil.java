package com.coui.appcompat.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.uiutil.FollowHandManager;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.support.appcompat.R$dimen;
import com.support.dialog.R$color;
import com.support.dialog.R$drawable;
import com.support.dialog.R$id;
import com.support.dialog.R$style;

/* loaded from: classes5.dex */
public class COUIBottomAlertDialogAdjustUtil {

    /* loaded from: classes5.dex */
    public interface OnFirstLayoutListener {
        void onFirstLayout();
    }

    public static void adjustToFree(@NonNull Window window, @NonNull View view) {
        adjustToFree(window, view, null);
    }

    private static int dpToPx(Context context, float f) {
        return Math.round(TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics()));
    }

    private static int getDimensionPixel(@NonNull Window window, int i, int i2) {
        Resources resources = window.getDecorView().getResources();
        if (resources == null || i == 0) {
            return i2;
        }
        return resources.getDimensionPixelOffset(i);
    }

    private static Drawable getDrawable(@NonNull Window window, int i) {
        Context context = window.getDecorView().getContext();
        if (context == null || i == 0) {
            return null;
        }
        return context.getDrawable(i);
    }

    public static Rect getLocationRectInScreen(@NonNull View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], view.getMeasuredWidth() + i, view.getMeasuredHeight() + iArr[1]);
    }

    private static int lerp(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i, i3));
    }

    private static void offsetWindowTo(@NonNull Window window, int i, int i2) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = i;
        attributes.y = i2;
        window.setAttributes(attributes);
    }

    private static void setFirstLayoutListener(@NonNull final Window window, final OnFirstLayoutListener onFirstLayoutListener) {
        if (onFirstLayoutListener != null) {
            window.getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.coui.appcompat.dialog.COUIBottomAlertDialogAdjustUtil.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    window.getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    onFirstLayoutListener.onFirstLayout();
                }
            });
        }
    }

    private static void setWindowWidth(@NonNull Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = i;
        window.setAttributes(attributes);
    }

    /* access modifiers changed from: private */
    public static void updateParentPanel(@NonNull Window window, boolean z) {
        View findViewById = window.findViewById(R$id.parentPanel);
        if (findViewById instanceof COUIAlertDialogMaxLinearLayout) {
            if (z) {
                int dimensionPixel = getDimensionPixel(window, R$dimen.support_shadow_size_level_four, 0);
                LinearLayout linearLayout = new LinearLayout(window.getContext());
                linearLayout.setLayoutParams(new ViewGroup.LayoutParams(UIUtil.dip2px(window.getContext(), (float) window.getContext().getResources().getConfiguration().screenWidthDp), FollowHandManager.getDecorViewRectInWindow().height()));
                if (FollowHandManager.ifWidthDpIsFullScreen(window.getContext()) && FollowHandManager.getWindowLocationOnScreen()[0] > 0) {
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.copyFrom(window.getAttributes());
                    layoutParams.gravity = 8388659;
                    layoutParams.x = FollowHandManager.getWindowLocationOnScreen()[0];
                    layoutParams.y = FollowHandManager.getWindowLocationOnScreen()[1];
                    window.setAttributes(layoutParams);
                }
                UIUtil.safeForceHasOverlappingRendering(linearLayout, false);
                linearLayout.setClipToOutline(false);
                linearLayout.setClipChildren(false);
                findViewById.setClipToOutline(false);
                ((COUIAlertDialogMaxLinearLayout) findViewById).setClipChildren(false);
                ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
                viewGroup.removeView(findViewById);
                viewGroup.addView(linearLayout);
                linearLayout.addView(findViewById);
                ShadowUtils.setElevationToView(findViewById, 3, dimensionPixel, ContextCompat.getColor(window.getContext(), R$color.coui_dialog_follow_hand_spot_shadow_color));
            } else {
                ((COUIAlertDialogMaxLinearLayout) findViewById).setMaxWidth(getDimensionPixel(window, com.support.dialog.R$dimen.coui_dialog_max_width, 0));
            }
            findViewById.setBackground(getDrawable(window, R$drawable.coui_alert_dialog_builder_background));
            findViewById.requestLayout();
        }
    }

    /* access modifiers changed from: private */
    public static void updateWindowLocation(@NonNull Window window, @NonNull View view, Point point, Point point2) {
        Point point3;
        if (view != null || point == null) {
            int dimensionPixel = getDimensionPixel(window, com.support.dialog.R$dimen.coui_alert_dialog_layout_anchor_view_padding_top, 0);
            View findViewById = window.findViewById(R$id.parentPanel);
            if (point == null) {
                point3 = FollowHandManager.calculatePosition(view.getContext(), findViewById.getMeasuredWidth(), findViewById.getMeasuredHeight() + dimensionPixel, false);
                if (point3.y < FollowHandManager.getClickPositionYInWindow()) {
                    point3.y += dpToPx(view.getContext(), 8.0f);
                }
            } else {
                point3 = FollowHandManager.calculatePosition(view.getContext(), findViewById.getMeasuredWidth(), findViewById.getMeasuredHeight() + dimensionPixel, false);
            }
            int i = point3.y - FollowHandManager.getDecorViewRectInWindow().top;
            point3.y = i;
            if (point2 != null) {
                point3.x += point2.x;
                point3.y = i + point2.y;
            }
            if (findViewById instanceof LinearLayout) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) findViewById.getLayoutParams();
                layoutParams.topMargin = point3.y + dimensionPixel;
                Rect rect = new Rect();
                if (FollowHandManager.getWindowLocationOnScreen()[0] == 0) {
                    view.getWindowVisibleDisplayFrame(rect);
                }
                if (ViewCompat.getLayoutDirection(view) == 1) {
                    layoutParams.setMarginStart(((FollowHandManager.getDecorViewRectInWindow().width() - point3.x) - findViewById.getMeasuredWidth()) + rect.left);
                } else {
                    layoutParams.setMarginStart(point3.x - rect.left);
                }
                findViewById.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        offsetWindowTo(window, point.x, point.y);
    }

    public static void adjustToFree(@NonNull Window window, @NonNull View view, Point point) {
        adjustToFree(window, view, point, null);
    }

    public static void adjustToFree(@NonNull final Window window, @NonNull final View view, final Point point, final Point point2) {
        setWindowWidth(window, -2);
        window.clearFlags(2);
        window.setGravity(51);
        window.setWindowAnimations(R$style.Animation_COUI_DialogListWindow);
        setFirstLayoutListener(window, new OnFirstLayoutListener() { // from class: com.coui.appcompat.dialog.COUIBottomAlertDialogAdjustUtil.1
            @Override // com.coui.appcompat.dialog.COUIBottomAlertDialogAdjustUtil.OnFirstLayoutListener
            public void onFirstLayout() {
                final View findViewById = window.findViewById(R$id.parentPanel);
                if (findViewById != null) {
                    Point point3 = point;
                    if (point3 == null) {
                        FollowHandManager.init(view);
                    } else {
                        FollowHandManager.init(view, point3.x, point3.y);
                    }
                    COUIBottomAlertDialogAdjustUtil.updateParentPanel(window, true);
                    findViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.coui.appcompat.dialog.COUIBottomAlertDialogAdjustUtil.1.1
                        @Override // android.view.View.OnLayoutChangeListener
                        public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            AnonymousClass1 r1 = AnonymousClass1.this;
                            COUIBottomAlertDialogAdjustUtil.updateWindowLocation(window, view, point, point2);
                            findViewById.removeOnLayoutChangeListener(new a(this));
                            window.getDecorView().setVisibility(0);
                        }
                    });
                }
            }
        });
    }
}
