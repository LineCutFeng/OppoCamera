package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class xng extends Lambda implements Function0<Unit> {
    final /* synthetic */ asf $it;
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xng(PhotoPagerSection photoPagerSection, asf asf) {
        super(0);
        this.this$0 = photoPagerSection;
        this.$it = asf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoPagerSection photoPagerSection = this.this$0;
        asf asf = this.$it;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        photoPagerSection.N0(asf);
    }
}
