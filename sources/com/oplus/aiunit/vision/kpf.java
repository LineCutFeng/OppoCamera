package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection;
import com.oplus.gallery.photo_page.widget.infotag.PhotoTagContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsInfoSection.kt */
/* loaded from: classes9.dex */
public final class kpf extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoDetailsInfoSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kpf(PhotoDetailsInfoSection photoDetailsInfoSection) {
        super(0);
        this.this$0 = photoDetailsInfoSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoDetailsInfoSection photoDetailsInfoSection = this.this$0;
        PhotoTagContainer photoTagContainer = photoDetailsInfoSection.f;
        if (photoTagContainer != null) {
            photoTagContainer.setTheme(PhotoDetailsInfoSection.a0(photoDetailsInfoSection).S().f.b.getValue().d);
        }
    }
}
