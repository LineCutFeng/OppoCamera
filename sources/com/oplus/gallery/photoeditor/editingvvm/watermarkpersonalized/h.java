package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class h extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i) {
        super(0);
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onItemUnselected] restrict bg edit item position: " + this.$position;
    }
}
