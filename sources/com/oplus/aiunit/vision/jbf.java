package com.oplus.aiunit.vision;

import android.view.ViewStub;
import com.oplus.gallery.photo_page.R$id;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCastingOverlay.kt */
/* loaded from: classes9.dex */
public final class jbf extends Lambda implements Function0<ViewStub> {
    final /* synthetic */ kbf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jbf(kbf kbf) {
        super(0);
        this.this$0 = kbf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ViewStub invoke() {
        return (ViewStub) this.this$0.f6253a.findViewById(R$id.vs_casting);
    }
}
