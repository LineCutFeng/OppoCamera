package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.FrameLayout;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class lem implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimelineTabFragment f6733a;
    public final /* synthetic */ View b;
    public final /* synthetic */ FrameLayout.LayoutParams c;

    public /* synthetic */ lem(TimelineTabFragment timelineTabFragment, FloatingTipsView floatingTipsView, FrameLayout.LayoutParams layoutParams) {
        this.f6733a = timelineTabFragment;
        this.b = floatingTipsView;
        this.c = layoutParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TimelineTabFragment timelineTabFragment = this.f6733a;
        Intrinsics.checkNotNullParameter(timelineTabFragment, "this$0");
        View view = this.b;
        Intrinsics.checkNotNullParameter(view, "$view");
        FrameLayout.LayoutParams layoutParams = this.c;
        Intrinsics.checkNotNullParameter(layoutParams, "$layoutParams");
        TimelineFrameLayout timelineFrameLayout = timelineTabFragment.i1;
        if (timelineFrameLayout != null) {
            int childCount = timelineFrameLayout.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    i = -1;
                    break;
                } else if (timelineFrameLayout.getChildAt(i) instanceof FastScrollerButtonView) {
                    break;
                } else {
                    i++;
                }
            }
            timelineFrameLayout.addView(view, i, layoutParams);
        }
    }
}
