package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class eem implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3653a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eem(int i, int i2, Object obj) {
        this.f3653a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        int i2 = this.f3653a;
        Object obj = this.c;
        switch (i2) {
            case 0:
                TimelineTabFragment timelineTabFragment = (TimelineTabFragment) obj;
                int i3 = TimelineTabFragment.W1;
                Intrinsics.checkNotNullParameter(timelineTabFragment, "this$0");
                TimelineView.O(timelineTabFragment.P3(), i, "PICKED_DAY", 0, new i6h(timelineTabFragment.Q3()), 20);
                return;
            case 1:
                ((igm) obj).b.c.f(i);
                return;
            default:
                vhl vhl = (vhl) obj;
                Intrinsics.checkNotNullParameter(vhl, "this$0");
                vhl.b.o(vhl.f.x, i);
                return;
        }
    }
}
