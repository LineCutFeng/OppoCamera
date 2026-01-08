package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: TimelineTabFragment.kt */
/* loaded from: classes10.dex */
public final class bfm extends Lambda implements Function0<Boolean> {
    final /* synthetic */ TimelineTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bfm(TimelineTabFragment timelineTabFragment) {
        super(0);
        this.this$0 = timelineTabFragment;
    }

    public static final void invoke$lambda$0(TimelineTabFragment timelineTabFragment) {
        Intrinsics.checkNotNullParameter(timelineTabFragment, "this$0");
        int i = TimelineTabFragment.W1;
        timelineTabFragment.P3().requestLayout();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        this.this$0.Q3().o0(this.this$0.h4());
        List<jt1<?>> g4 = this.this$0.g4();
        int size = ((ArrayList) g4).size();
        Integer p0 = this.this$0.Q3().p0();
        if (p0 == null || size != p0.intValue()) {
            throw new IllegalStateException("Presentations size should equals to slidingWindows size.");
        }
        TimelineView P3 = this.this$0.P3();
        KProperty<Object>[] kPropertyArr = TimelineView.i0;
        P3.P(g4, false, false);
        return Boolean.valueOf(this.this$0.P3().postDelayed(new fnj(this.this$0, 7), 500));
    }
}
