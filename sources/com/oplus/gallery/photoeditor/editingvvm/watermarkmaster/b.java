package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster;

import com.oplus.aiunit.vision.pzn;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterSection.kt */
/* loaded from: classes10.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ pzn $item;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(pzn pzn, int i) {
        super(0);
        this.$item = pzn;
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "styleItem Click " + this.$item.getItemId() + ", position=" + this.$position;
    }
}
