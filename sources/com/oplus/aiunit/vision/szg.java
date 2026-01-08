package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class szg extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public szg(PhotoThumbLineSection photoThumbLineSection) {
        super(0);
        this.this$0 = photoThumbLineSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoThumbLineSection.k0(this.this$0, IndexProtocol.METHOD_DELETE, true, false, 4);
    }
}
