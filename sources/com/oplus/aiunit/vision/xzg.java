package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.lifecycle.SingleLiveEvent;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class xzg extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xzg(PhotoThumbLineSection photoThumbLineSection) {
        super(0);
        this.this$0 = photoThumbLineSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        SingleLiveEvent<Boolean> singleLiveEvent = PhotoThumbLineSection.b0(this.this$0).S().d0;
        Boolean bool = Boolean.FALSE;
        bd2.f(singleLiveEvent, bool);
        bd2.f(PhotoThumbLineSection.b0(this.this$0).S().f0, bool);
    }
}
