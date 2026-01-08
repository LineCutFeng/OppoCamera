package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.cardwidgethelper.CardWidgetHelper;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment;
import com.oplus.gallery.standard_lib.scheduler.KeepAliveService;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class b73 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2234a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b73(Object obj, int i) {
        this.f2234a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2234a;
        Object obj = this.b;
        switch (i) {
            case 0:
                CardWidgetHelper.a((Class) obj);
                return;
            case 1:
                eh6 eh6 = (eh6) obj;
                eh6.P(true);
                eh6.O(true);
                return;
            case 2:
                at6 at6 = (at6) obj;
                Intrinsics.checkNotNullParameter(at6, "this$0");
                at6.h.V();
                at6.T();
                at6.b.F.h(at6);
                at6.P(true);
                at6.O(true);
                return;
            case 3:
                RecyclerView recyclerView = (RecyclerView) obj;
                int i2 = SharedAlbumSetFragment.d0;
                Intrinsics.checkNotNullParameter(recyclerView, "$rv");
                recyclerView.smoothScrollToPosition(0);
                return;
            default:
                KeepAliveService keepAliveService = (KeepAliveService) obj;
                int i3 = KeepAliveService.b;
                Intrinsics.checkNotNullParameter(keepAliveService, "$this_runCatching");
                kg8.A("KeepAliveService", "onStartCommand, service stopSelf start");
                keepAliveService.stopSelf();
                kg8.A("KeepAliveService", "onStartCommand, service stopSelf end");
                return;
        }
    }
}
