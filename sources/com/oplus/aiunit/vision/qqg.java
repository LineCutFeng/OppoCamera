package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.etk;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class qqg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $shouldReload;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Boolean bool) {
            super(0);
            this.$shouldReload = bool;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldReloadCurrentPlayingResources] notifySlotInvalidate for slot:" + this.$shouldReload;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qqg(PhotoPlaybackSection photoPlaybackSection) {
        super(1);
        this.this$0 = photoPlaybackSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        PhotoPagerSection f0;
        if (bool.booleanValue()) {
            PhotoItemViewData f = e7j.f(PhotoPlaybackSection.a0(this.this$0).H());
            int g = e7j.g(PhotoPlaybackSection.a0(this.this$0).H());
            if (f != null && (f0 = this.this$0.f0()) != null) {
                PhotoPlaybackSection photoPlaybackSection = this.this$0;
                qig qig = null;
                kg8.P("PhotoPlaybackSection", null, new a(bool), 2);
                long currentPosition = PhotoPlaybackSection.a0(photoPlaybackSection).U().D.e.getCurrentPosition();
                if (currentPosition > 0) {
                    photoPlaybackSection.D().U().z(Long.valueOf(currentPosition));
                }
                photoPlaybackSection.D().E().q(f, new etk.a());
                kg8.i("PhotoPagerSection", new sog(g), 2);
                qig qig2 = f0.e;
                if (qig2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPageAdapter");
                } else {
                    qig = qig2;
                }
                qig.e(g);
            }
        }
    }
}
