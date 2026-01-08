package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class p1g extends Lambda implements Function0<umb> {
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p1g(b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final umb invoke() {
        return new umb((vca) this.this$0.x.getValue());
    }
}
