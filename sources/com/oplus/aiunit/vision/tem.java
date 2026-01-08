package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabFragment.kt */
/* loaded from: classes10.dex */
public final class tem extends Lambda implements Function0<a<qlc>> {
    final /* synthetic */ TimelineTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tem(TimelineTabFragment timelineTabFragment) {
        super(0);
        this.this$0 = timelineTabFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a<qlc> invoke() {
        a L3 = BaseTimeNodeFragment.L3(this.this$0, "/Picked/YearMonthAlbum", 2);
        Intrinsics.checkNotNull(L3, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.timeline.BaseTimelineModel");
        return (ux1) L3;
    }
}
