package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class xcg extends Lambda implements Function0<saf> {
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xcg(cla<PhotoFragment, PhotoViewModel> cla) {
        super(0);
        this.$sectionPage = cla;
    }

    @Override // kotlin.jvm.functions.Function0
    public final saf invoke() {
        return new saf(this.$sectionPage);
    }
}
