package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFrequencyCalculator.kt */
/* loaded from: classes7.dex */
public final class g2 extends Lambda implements Function0<String> {
    final /* synthetic */ a.d $reloadType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g2(a.d dVar) {
        super(0);
        this.$reloadType = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[emitDataNoFrequency]  reloadType " + this.$reloadType;
    }
}
