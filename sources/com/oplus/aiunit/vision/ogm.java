package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.bcm;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ogm implements bcm.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimelineViewModel f8045a;
    public final /* synthetic */ String b;
    public final /* synthetic */ gam c;
    public final /* synthetic */ long d;

    public /* synthetic */ ogm(TimelineViewModel timelineViewModel, String str, gam gam, long j) {
        this.f8045a = timelineViewModel;
        this.b = str;
        this.c = gam;
        this.d = j;
    }

    public final void a(List list, eq4 eq4) {
        String str = this.b;
        gam gam = this.c;
        long j = this.d;
        TimelineViewModel timelineViewModel = this.f8045a;
        Intrinsics.checkNotNullParameter(timelineViewModel, "this$0");
        Intrinsics.checkNotNullParameter(str, "$type");
        Intrinsics.checkNotNullParameter(gam, "$this_apply");
        if (rfm.f9454a) {
            kg8.i(timelineViewModel.f13675a, new i(str, j, gam, list), 2);
        }
        mgm mgm = timelineViewModel.S;
        if (mgm != null) {
            mgm.invoke((mgm) str, (String) gam, (gam) list, (List) eq4);
        }
    }
}
