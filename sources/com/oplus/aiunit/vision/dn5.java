package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.oplus.gallery.business_lib.timeline.view.TimelineCountTextView;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment;
import com.oplus.gallery.timelinepage.header.TimelineHeaderLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class dn5 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3339a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dn5(Object obj, int i) {
        this.f3339a = i;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        FrameLayout frameLayout;
        int i = this.f3339a;
        Object obj = this.b;
        switch (i) {
            case 0:
                DiySizeContentFragment diySizeContentFragment = (DiySizeContentFragment) obj;
                int i2 = DiySizeContentFragment.y;
                Intrinsics.checkNotNullParameter(diySizeContentFragment, "this$0");
                ScrollView scrollView = diySizeContentFragment.d;
                ScrollView scrollView2 = null;
                if (scrollView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerScrollView");
                    scrollView = null;
                }
                ViewParent parent = scrollView.getParent();
                if (parent instanceof FrameLayout) {
                    frameLayout = (FrameLayout) parent;
                } else {
                    frameLayout = null;
                }
                if (frameLayout != null) {
                    int height = frameLayout.getHeight();
                    ScrollView scrollView3 = diySizeContentFragment.d;
                    if (scrollView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerScrollView");
                        scrollView3 = null;
                    }
                    if (height < scrollView3.getHeight()) {
                        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                        if (layoutParams != null) {
                            ScrollView scrollView4 = diySizeContentFragment.d;
                            if (scrollView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("containerScrollView");
                            } else {
                                scrollView2 = scrollView4;
                            }
                            layoutParams.height = scrollView2.getHeight();
                            frameLayout.setLayoutParams(layoutParams);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    return;
                }
                return;
            default:
                TimelineHeaderLayout timelineHeaderLayout = (TimelineHeaderLayout) obj;
                int i3 = TimelineHeaderLayout.g;
                Intrinsics.checkNotNullParameter(timelineHeaderLayout, "this$0");
                TimelineCountTextView timelineCountTextView = timelineHeaderLayout.b;
                if (timelineCountTextView != null) {
                    timelineHeaderLayout.c = timelineCountTextView.getHeight();
                    return;
                }
                return;
        }
    }
}
