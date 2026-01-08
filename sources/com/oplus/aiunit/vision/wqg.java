package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.Window;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPlaybackSection.kt */
@SourceDebugExtension({"SMAP\nPhotoPlaybackSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection$subscribeLiveDataFromViewModel$19\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1308:1\n1#2:1309\n*E\n"})
/* loaded from: classes9.dex */
public final class wqg extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wqg(PhotoPlaybackSection photoPlaybackSection) {
        super(1);
        this.this$0 = photoPlaybackSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        PhotoItemViewData f = e7j.f(PhotoPlaybackSection.a0(this.this$0).H());
        boolean z = true;
        if (f != null && f.n()) {
            if (num != null && num.intValue() == 0) {
                this.this$0.k0();
            } else if (!this.this$0.i0()) {
                Activity d0 = this.this$0.d0();
                Window window = null;
                if (d0 != null) {
                    if (!d0.isDestroyed() && !d0.isFinishing() && !d0.isRestricted()) {
                        z = false;
                    }
                    if (z) {
                        d0 = null;
                    }
                    if (d0 != null) {
                        window = d0.getWindow();
                    }
                }
                if (window != null) {
                    PhotoPlaybackSection.a0(this.this$0).S().B(window, PhotoPageManagementViewModel.RefreshRateRequest.REQUEST_DEFAULT);
                }
            }
        }
    }
}
