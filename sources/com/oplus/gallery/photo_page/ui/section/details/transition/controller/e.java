package com.oplus.gallery.photo_page.ui.section.details.transition.controller;

import com.oplus.aiunit.vision.hb5;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PositionController.kt */
/* loaded from: classes9.dex */
public final class e extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(Throwable th) {
        super(0);
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return hb5.b(this.$it, new StringBuilder("[snapExpand] failure = "));
    }
}
