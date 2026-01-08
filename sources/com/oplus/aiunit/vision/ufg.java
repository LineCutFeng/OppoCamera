package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class ufg extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ufg(PhotoOliveSection photoOliveSection) {
        super(0);
        this.this$0 = photoOliveSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoMenuControlViewModel.v(this.this$0.D().L(), R$id.action_olive_slow_motion, false, null, 6);
    }
}
