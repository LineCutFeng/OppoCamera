package com.oplus.gallery.photo_page.ui.section.details.transition.controller;

import com.oplus.gallery.photo_page.ui.section.details.transition.controller.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PositionController.kt */
/* loaded from: classes9.dex */
public final class d extends Lambda implements Function0<String> {
    final /* synthetic */ a.b $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(a.b bVar) {
        super(0);
        this.$this_runCatching = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[snapExpand] invalid range. startPosition =" + this.$this_runCatching.c + ", finalPosition = " + this.$this_runCatching.d;
    }
}
