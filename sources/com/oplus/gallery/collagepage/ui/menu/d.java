package com.oplus.gallery.collagepage.ui.menu;

import com.oplus.aiunit.vision.ea4;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageFloatActionBarViewBinder.kt */
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function0<String> {
    final /* synthetic */ ea4.b $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(ea4.b bVar) {
        super(0);
        this.$state = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[floatActionBarState] hide floatActionBarState=" + this.$state;
    }
}
