package com.coui.appcompat.touchhelper;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import java.util.List;

/* loaded from: classes5.dex */
public class COUIViewExplorerByTouchHelper extends ExploreByTouchHelper {
    private static final String VIEW_LOG_TAG = "COUIViewExplorerByTouchHelper";
    private View mHostView;
    private final Rect mTempRect = new Rect();
    private COUIViewTalkBalkInteraction mCOUIViewTalkBalkInteraction = null;

    /* loaded from: classes5.dex */
    public interface COUIViewTalkBalkInteraction {
        CharSequence getClassName();

        int getCurrentPosition();

        int getDisablePosition();

        void getItemBounds(int i, Rect rect);

        int getItemCounts();

        CharSequence getItemDescription(int i);

        int getVirtualViewAt(float f, float f2);

        void performAction(int i, int i2, boolean z);
    }

    public COUIViewExplorerByTouchHelper(View view) {
        super(view);
        this.mHostView = view;
    }

    private void getItemBounds(int i, Rect rect) {
        if (i >= 0 && i < this.mCOUIViewTalkBalkInteraction.getItemCounts()) {
            this.mCOUIViewTalkBalkInteraction.getItemBounds(i, rect);
        }
    }

    public void clearFocusedVirtualView() {
        int focusedVirtualView = getFocusedVirtualView();
        if (focusedVirtualView != Integer.MIN_VALUE) {
            getAccessibilityNodeProvider(this.mHostView).performAction(focusedVirtualView, 128, null);
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public int getVirtualViewAt(float f, float f2) {
        int virtualViewAt = this.mCOUIViewTalkBalkInteraction.getVirtualViewAt(f, f2);
        if (virtualViewAt >= 0) {
            return virtualViewAt;
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public void getVisibleVirtualViews(List<Integer> list) {
        for (int i = 0; i < this.mCOUIViewTalkBalkInteraction.getItemCounts(); i++) {
            list.add(Integer.valueOf(i));
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
        if (i2 != 16) {
            return false;
        }
        this.mCOUIViewTalkBalkInteraction.performAction(i, 16, false);
        return true;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.setContentDescription(this.mCOUIViewTalkBalkInteraction.getItemDescription(i));
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        getItemBounds(i, this.mTempRect);
        accessibilityNodeInfoCompat.setContentDescription(this.mCOUIViewTalkBalkInteraction.getItemDescription(i));
        accessibilityNodeInfoCompat.setBoundsInParent(this.mTempRect);
        if (this.mCOUIViewTalkBalkInteraction.getClassName() != null) {
            accessibilityNodeInfoCompat.setClassName(this.mCOUIViewTalkBalkInteraction.getClassName());
        }
        accessibilityNodeInfoCompat.addAction(16);
        if (i == this.mCOUIViewTalkBalkInteraction.getCurrentPosition()) {
            accessibilityNodeInfoCompat.setSelected(true);
        }
        if (i == this.mCOUIViewTalkBalkInteraction.getDisablePosition()) {
            accessibilityNodeInfoCompat.setEnabled(false);
        }
    }

    public void setCOUIViewTalkBalkInteraction(COUIViewTalkBalkInteraction cOUIViewTalkBalkInteraction) {
        this.mCOUIViewTalkBalkInteraction = cOUIViewTalkBalkInteraction;
    }

    public void setFocusedVirtualView(int i) {
        getAccessibilityNodeProvider(this.mHostView).performAction(i, 64, null);
    }
}
