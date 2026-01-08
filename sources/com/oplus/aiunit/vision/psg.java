package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class psg extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public psg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(1);
        this.this$0 = photoPlaybackViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(a aVar) {
        String str = null;
        if (this.this$0.o()) {
            PhotoPlaybackViewModel photoPlaybackViewModel = this.this$0;
            PhotoItemViewData f = e7j.f(photoPlaybackViewModel.c.H());
            if (f != null) {
                str = f.c;
            }
            photoPlaybackViewModel.v = str;
            return;
        }
        boolean z = this.this$0.w;
        boolean z2 = false;
        if (this.this$0.w) {
            this.this$0.w = false;
            this.this$0.z(null);
        }
        PhotoItemViewData f2 = e7j.f(this.this$0.c.H());
        boolean z3 = this.this$0.v != null && !Intrinsics.areEqual(f2 != null ? f2.c : null, this.this$0.v);
        if (z && this.this$0.B()) {
            z2 = true;
        }
        if (z3) {
            this.this$0.h(null);
        } else if (z2) {
            this.this$0.x(null);
        }
        this.this$0.v = null;
        this.this$0.u();
    }
}
