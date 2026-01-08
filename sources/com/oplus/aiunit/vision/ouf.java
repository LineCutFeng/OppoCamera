package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFunctionalSection.kt */
/* loaded from: classes9.dex */
public final class ouf extends Lambda implements Function0<Integer> {
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ouf(cla<PhotoFragment, PhotoViewModel> cla) {
        super(0);
        this.$sectionPage = cla;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        Resources resources;
        Context P = this.$sectionPage.P();
        return Integer.valueOf((P == null || (resources = P.getResources()) == null) ? 0 : resources.getDimensionPixelSize(R$dimen.photopage_playback_thumbnail_seekbar_height));
    }
}
