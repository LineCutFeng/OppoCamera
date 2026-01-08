package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ListView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateAlbumSelectionSaveStrategyImpl.kt */
/* loaded from: classes8.dex */
public final class tx4 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ListView f10564a;

    /* compiled from: CreateAlbumSelectionSaveStrategyImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(Button.class.getName());
        }
    }

    public tx4(ListView listView) {
        this.f10564a = listView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ListView listView = this.f10564a;
        listView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int childCount = listView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = listView.getChildAt(i);
            if (childAt != null) {
                childAt.setAccessibilityDelegate(new a());
            }
        }
    }
}
