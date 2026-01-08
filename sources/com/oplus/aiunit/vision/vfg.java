package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class vfg extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vfg(PhotoOliveSection photoOliveSection) {
        super(0);
        this.this$0 = photoOliveSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ((PhotoViewModel) this.this$0.f13946a.B0()).L().j(true);
        this.this$0.z = null;
    }
}
