package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsPanelSection.kt */
/* loaded from: classes9.dex */
public final class nqf extends Lambda implements Function0<re5> {
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nqf(cla<PhotoFragment, PhotoViewModel> cla) {
        super(0);
        this.$sectionPage = cla;
    }

    @Override // kotlin.jvm.functions.Function0
    public final re5 invoke() {
        return new re5(this.$sectionPage);
    }
}
