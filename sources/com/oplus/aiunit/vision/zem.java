package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabFragment.kt */
/* loaded from: classes10.dex */
public final class zem extends Lambda implements Function1<Intent, Unit> {
    final /* synthetic */ TimelineTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zem(TimelineTabFragment timelineTabFragment) {
        super(1);
        this.this$0 = timelineTabFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "it");
        kg8.b("TimelineTabFragment", 3, "registerCloudFuncChangeListener: " + intent);
        if (p7b.b("cloud_func_enable", true, intent)) {
            TimelineTabFragment timelineTabFragment = this.this$0;
            int i = TimelineTabFragment.W1;
            boolean f3 = timelineTabFragment.f3();
            if (timelineTabFragment.P4()) {
                kg8.b("TimelineTabFragment", 3, "switchOrder. Picked presentation no need header skip.");
            } else {
                timelineTabFragment.Y4(f3);
                timelineTabFragment.F4();
            }
        } else {
            TimelineFrameLayout timelineFrameLayout = this.this$0.i1;
            if (timelineFrameLayout != null) {
                TimelineFrameLayout.w(timelineFrameLayout, false, false, 6);
            }
            this.this$0.F4();
        }
        TimelineTabFragment timelineTabFragment2 = this.this$0;
        int i2 = TimelineTabFragment.W1;
        timelineTabFragment2.V4();
    }
}
