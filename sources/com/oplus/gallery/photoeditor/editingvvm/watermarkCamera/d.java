package com.oplus.gallery.photoeditor.editingvvm.watermarkCamera;

import com.oplus.aiunit.vision.pzn;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkCameraSection.kt */
/* loaded from: classes10.dex */
public final class d extends Lambda implements Function0<String> {
    final /* synthetic */ pzn $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(pzn pzn) {
        super(0);
        this.$item = pzn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("styleItem Unselected ");
        pzn pzn = this.$item;
        sb.append(pzn != null ? Integer.valueOf(pzn.getItemId()) : null);
        return sb.toString();
    }
}
