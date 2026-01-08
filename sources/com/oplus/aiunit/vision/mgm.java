package com.oplus.aiunit.vision;

import android.os.Message;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineViewModel.kt */
/* loaded from: classes8.dex */
public final class mgm extends Lambda implements Function4<String, gam, List<? extends String>, eq4, Unit> {
    final /* synthetic */ TimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mgm(TimelineViewModel timelineViewModel) {
        super(4);
        this.this$0 = timelineViewModel;
    }

    public final void invoke(String str, gam gam, List<String> list, eq4 eq4) {
        a aVar;
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(gam, "timeNode");
        gam.g = list;
        gam.h = eq4;
        e eVar = this.this$0.p;
        if (!Intrinsics.areEqual(str, (eVar == null || (aVar = eVar.e) == null) ? null : aVar.f13679a.f12011a)) {
            this.this$0.getAsyncHandler().removeMessages(103);
            Message obtain = Message.obtain();
            obtain.what = 103;
            this.this$0.getAsyncHandler().sendMessageDelayed(obtain, 500);
            return;
        }
        gam.c(false, true);
        this.this$0.d0(str);
        this.this$0.getAsyncHandler().removeMessages(102);
        Message obtain2 = Message.obtain();
        obtain2.what = 102;
        obtain2.obj = str;
        this.this$0.getAsyncHandler().sendMessageDelayed(obtain2, 100);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(String str, gam gam, List<? extends String> list, eq4 eq4) {
        invoke(str, gam, (List<String>) list, eq4);
        return Unit.INSTANCE;
    }
}
