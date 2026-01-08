package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class egg extends Lambda implements Function0<Boolean> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public egg(PhotoOliveSection photoOliveSection) {
        super(0);
        this.this$0 = photoOliveSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(Intrinsics.areEqual(this.this$0.D().K().o.getValue(), Boolean.TRUE));
    }
}
