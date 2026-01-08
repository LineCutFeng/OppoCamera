package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import com.oplus.aiunit.vision.rwn;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class e extends Lambda implements Function0<String> {
    final /* synthetic */ rwn $item;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i, rwn rwn) {
        super(0);
        this.$position = i;
        this.$item = rwn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onItemSelected] picture edit item position: " + this.$position + ", type: " + this.$item.f9674a;
    }
}
