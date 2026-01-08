package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class caf extends Lambda implements Function0<String> {
    final /* synthetic */ g.a $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public caf(g.a aVar) {
        super(0);
        this.$it = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "PowerSave mode change to " + this.$it;
    }
}
