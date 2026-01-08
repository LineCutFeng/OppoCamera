package com.coui.appcompat.poplist;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.coui.appcompat.log.COUILog;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.u61;
import com.support.poplist.R$style;

/* loaded from: classes5.dex */
public class COUIIsolatedPopupListWindow extends COUIPopupListWindow {
    private static final boolean COUI_DEBUG;
    private static final String TAG = "COUIIsolatedPopupList";
    private PopupWindow.OnDismissListener mOnDismissListener;

    /* loaded from: classes5.dex */
    public class DummyAnchorView extends View implements PopupMenuConfigRule {
        private boolean mConfigRuleEnabled = true;
        private int mPositionX;
        private int mPositionY;

        public DummyAnchorView(Context context) {
            super(context);
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public int getBarrierDirection() {
            return -1;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        @NonNull
        public Rect getDisplayFrame() {
            int i = this.mPositionX;
            int i2 = this.mPositionY;
            return new Rect(i, i2, i + 1, i2 + 1);
        }

        @Override // android.view.View
        public boolean getGlobalVisibleRect(Rect rect, Point point) {
            int x = (int) getX();
            int y = (int) getY();
            int width = getWidth() + x;
            int height = getHeight() + y;
            rect.set(x, y, width, height);
            if (!COUIIsolatedPopupListWindow.COUI_DEBUG) {
                return true;
            }
            StringBuilder a2 = bl2.a("DummyAnchorView getGlobalVisibleRect x ", x, " y ", y, " right ");
            a2.append(width);
            a2.append(" bottom ");
            a2.append(height);
            Log.d(COUIIsolatedPopupListWindow.TAG, a2.toString());
            return true;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        @NonNull
        public Rect getOutsets() {
            return new Rect(0, 0, 0, 0);
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public boolean getPopupMenuRuleEnabled() {
            return this.mConfigRuleEnabled;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public int getType() {
            return 1;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public void setPopupMenuRuleEnabled(boolean z) {
            this.mConfigRuleEnabled = z;
        }

        public void setPosition(int i, int i2) {
            this.mPositionX = i;
            this.mPositionY = i2;
        }
    }

    /* loaded from: classes5.dex */
    public class DummyRootView extends ViewGroup {
        public DummyRootView(Context context) {
            super(context);
        }

        @Override // android.view.View
        public boolean getGlobalVisibleRect(Rect rect, Point point) {
            int x = (int) getX();
            int y = (int) getY();
            int width = getWidth() + x;
            int height = getHeight() + y;
            rect.set(x, y, width, height);
            if (!COUIIsolatedPopupListWindow.COUI_DEBUG) {
                return true;
            }
            StringBuilder a2 = bl2.a("DummyRootView getGlobalVisibleRect x ", x, " y ", y, " right ");
            a2.append(width);
            a2.append(" bottom ");
            a2.append(height);
            Log.d(COUIIsolatedPopupListWindow.TAG, a2.toString());
            return true;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            if (COUIIsolatedPopupListWindow.COUI_DEBUG) {
                StringBuilder sb = new StringBuilder("onLayout b ");
                sb.append(z);
                sb.append(" left ");
                sb.append(i);
                sb.append(" top ");
                u61.b(sb, i2, " right ", i3, " bottom ");
                ci5.a(sb, i4, COUIIsolatedPopupListWindow.TAG);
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
        COUI_DEBUG = z;
    }

    public COUIIsolatedPopupListWindow(Context context) {
        super(context);
    }

    private View buildDummyAnchor(Context context, int i, int i2) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i3 = point.y;
        int i4 = point.x;
        DummyRootView dummyRootView = new DummyRootView(context);
        DummyAnchorView dummyAnchorView = new DummyAnchorView(context);
        dummyRootView.setRight(i4);
        dummyRootView.setBottom(i3);
        dummyAnchorView.setX((float) i);
        dummyAnchorView.setY((float) i2);
        dummyAnchorView.setRight(1);
        dummyAnchorView.setBottom(1);
        if (COUI_DEBUG) {
            Log.d(TAG, "buildDummyAnchor x " + i + " y " + i2);
        }
        dummyAnchorView.setPosition(i, i2);
        dummyRootView.addView(dummyAnchorView);
        return dummyAnchorView;
    }

    @Override // com.coui.appcompat.poplist.COUIPopupListWindow, android.widget.PopupWindow
    public void dismiss() {
        try {
            ((WindowManager) getContentView().getContext().getSystemService("window")).removeViewImmediate(getContentView());
        } catch (Exception e) {
            COUILog.e(TAG, "Dismiss exception:" + e.getMessage());
        }
        PopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void setIsolatedOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void show(Context context, int i, int i2) {
        prepareShowMainMenu(buildDummyAnchor(context, i, i2), 0, 0, false);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 2038;
        layoutParams.width = getLocateHelper().mApplicationWindow.width();
        layoutParams.height = getLocateHelper().mApplicationWindow.height();
        layoutParams.format = 1;
        layoutParams.gravity = 51;
        layoutParams.windowAnimations = R$style.Animation_COUI_PopupListWindow;
        ((WindowManager) context.getSystemService("window")).addView(getContentView(), layoutParams);
    }

    public void show(Context context, int i, int i2, WindowManager.LayoutParams layoutParams) {
        prepareShowMainMenu(buildDummyAnchor(context, i, i2), 0, 0, false);
        layoutParams.windowAnimations = R$style.Animation_COUI_PopupListWindow;
        ((WindowManager) context.getSystemService("window")).addView(getContentView(), layoutParams);
    }
}
