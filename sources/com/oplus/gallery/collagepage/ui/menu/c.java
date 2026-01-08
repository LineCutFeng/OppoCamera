package com.oplus.gallery.collagepage.ui.menu;

import com.oplus.aiunit.vision.ea4;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageFloatActionBarViewBinder.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ Pair<Float, Float> $position;
    final /* synthetic */ ea4.b $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(Pair<Float, Float> pair, ea4.b bVar) {
        super(0);
        this.$position = pair;
        this.$state = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[floatActionBarState] show : [position]= " + this.$position + "], floatActionBarState=" + this.$state;
    }
}
