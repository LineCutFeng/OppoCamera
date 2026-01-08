package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import com.oplus.aiunit.vision.oxn;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class k extends Lambda implements Function0<String> {
    final /* synthetic */ oxn $item;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i, oxn oxn) {
        super(0);
        this.$position = i;
        this.$item = oxn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onItemUnselected] text edit item position: " + this.$position + ", title: " + this.$item.b;
    }
}
