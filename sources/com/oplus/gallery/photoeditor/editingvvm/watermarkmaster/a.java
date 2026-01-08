package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster;

import com.oplus.aiunit.vision.tyl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterSection.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ tyl $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(tyl tyl) {
        super(0);
        this.$item = tyl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "seriesItem Click " + this.$item.getItemId();
    }
}
