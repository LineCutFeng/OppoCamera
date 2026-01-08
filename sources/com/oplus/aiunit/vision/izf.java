package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class izf extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public izf(PhotoLnSSection photoLnSSection) {
        super(1);
        this.this$0 = photoLnSSection;
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        PhotoLnSSection photoLnSSection = this.this$0;
        int i = PhotoLnSSection.F;
        photoLnSSection.g0().m(TrackHelper.KEY_CANCEL, this.this$0.d0().a());
        PhotoPagerSection e0 = this.this$0.e0();
        if (e0 != null) {
            e0.B = true;
        }
        this.this$0.D().K().k = null;
        PhotoLnSSection photoLnSSection2 = this.this$0;
        photoLnSSection2.h0("onTouchOutSideCallback reason=" + str);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }
}
