package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Handler;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OrigDownloadTask.kt */
@SourceDebugExtension({"SMAP\nOrigDownloadTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrigDownloadTask.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadTask$networkSwitchObserver$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,515:1\n1#2:516\n*E\n"})
/* loaded from: classes8.dex */
public final class xje extends dn9 {
    public final /* synthetic */ qje b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xje(qje qje, Handler handler) {
        super(handler);
        this.b = qje;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        kg8.e("OrigDownloadTask", "onChange: networkSwitchObserver", null);
        er4 er4 = this.b.r;
        if (er4 != null) {
            er4.b();
        }
        this.b.r = null;
        boolean z2 = false;
        if (4 == fo7.j("debug.gallery.original_download", 0)) {
            z2 = true;
        }
        if (z2 || !NetworkMonitor.d) {
            Activity activity = this.b.o.get();
            if (activity != null) {
                fje.c(activity, this.b.f());
            }
            this.b.a();
            return;
        }
        Activity activity2 = this.b.o.get();
        if (activity2 != null) {
            this.b.d(activity2);
        }
    }
}
