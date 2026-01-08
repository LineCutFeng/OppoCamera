package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoOnlinePlayerViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoOnlinePlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoOnlinePlayerViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/cloudsync/PhotoOnlinePlayerViewModel$subscribeStatesFromViewModel$1$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1#2:302\n*E\n"})
/* loaded from: classes7.dex */
public final class hig extends Lambda implements Function0<Unit> {
    final /* synthetic */ aig this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hig(aig aig) {
        super(0);
        this.this$0 = aig;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoItemViewData photoItemViewData;
        String str;
        aig aig = this.this$0;
        aig.e = false;
        aig.f = false;
        jj5 value = aig.c.H().f.getValue();
        Unit unit = null;
        if (!(value == null || (photoItemViewData = value.b) == null || (str = photoItemViewData.c) == null)) {
            if (!this.this$0.n()) {
                str = null;
            }
            if (str != null) {
                NetworkMonitor.a((NetworkMonitor.b) this.this$0.i.getValue());
                unit = Unit.INSTANCE;
            }
        }
        if (unit == null) {
            NetworkMonitor.f((NetworkMonitor.b) this.this$0.i.getValue());
        }
    }
}
