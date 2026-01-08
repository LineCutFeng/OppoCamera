package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.R$array;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConcisePlaybackSection.kt */
/* loaded from: classes8.dex */
public final class xef extends Lambda implements Function0<String[]> {
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xef(cla<PhotoFragment, PhotoViewModel> cla) {
        super(0);
        this.$sectionPage = cla;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String[] invoke() {
        return this.$sectionPage.w1().getResources().getStringArray(R$array.picture_thumbnail_seek_bar_time_text_format);
    }
}
