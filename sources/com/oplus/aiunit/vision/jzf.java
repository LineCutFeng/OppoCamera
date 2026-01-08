package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class jzf extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jzf(PhotoLnSSection photoLnSSection) {
        super(0);
        this.this$0 = photoLnSSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoLnSSection photoLnSSection = this.this$0;
        int i = PhotoLnSSection.F;
        photoLnSSection.g0().m(TrackHelper.KEY_CANCEL, this.this$0.d0().a());
        this.this$0.h0("onScrollCallback");
    }
}
