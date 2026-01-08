package com.oplus.gallery.sharepage;

import com.oplus.aiunit.vision.cic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareGalleryAdapter.kt */
/* loaded from: classes10.dex */
public final class g extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i) {
        super(0);
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("[onBindViewHolder] position: "), this.$position, ", not find viewData, cache request.");
    }
}
