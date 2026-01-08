package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.gallerypaging.bean.LoadRequestState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class pmd implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xah f8568a;
    public final /* synthetic */ xmd b;
    public final /* synthetic */ m55 c;
    public final /* synthetic */ List d;

    public /* synthetic */ pmd(xah xah, xmd xmd, m55 m55, List list) {
        this.f8568a = xah;
        this.b = xmd;
        this.c = m55;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xah xah = this.f8568a;
        Intrinsics.checkNotNullParameter(xah, "$context");
        xmd xmd = this.b;
        Intrinsics.checkNotNullParameter(xmd, "this$0");
        List<bbe> list = this.d;
        Intrinsics.checkNotNullParameter(list, "$listeners");
        zsb<KEY, DATA> zsb = xah.f12033a;
        LoadRequestState.a aVar = LoadRequestState.a.c;
        zsb.getClass();
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        zsb.d = aVar;
        xmd.getClass();
        if (list.isEmpty()) {
            roe.b.a("Paging.NotifyingStage", null, smd.INSTANCE);
        } else {
            for (bbe bbe : list) {
                bbe.a(this.c);
            }
        }
        roe.b.b("Paging.NotifyingStage", null, new wmd(xah));
    }
}
