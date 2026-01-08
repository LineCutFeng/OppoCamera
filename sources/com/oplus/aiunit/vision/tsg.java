package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPlaybackViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoPlaybackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/playbackcontrol/PhotoPlaybackViewModel$subscribeStatesFromViewModel$9$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1774:1\n1#2:1775\n*E\n"})
/* loaded from: classes8.dex */
public final class tsg extends Lambda implements Function0<Unit> {
    final /* synthetic */ jj5 $diffedFocusViewData;
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tsg(jj5 jj5, PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(0);
        this.$diffedFocusViewData = jj5;
        this.this$0 = photoPlaybackViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoItemViewData photoItemViewData;
        String str;
        jj5 jj5 = this.$diffedFocusViewData;
        if (jj5 != null && (photoItemViewData = jj5.b) != null && (str = photoItemViewData.c) != null) {
            if (!this.this$0.c.O().n()) {
                str = null;
            }
            if (str != null) {
                this.this$0.C();
            }
        }
    }
}
