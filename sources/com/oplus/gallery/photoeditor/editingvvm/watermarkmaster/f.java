package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster;

import com.oplus.aiunit.vision.r0o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterSection.kt */
/* loaded from: classes10.dex */
public final class f extends Lambda implements Function0<String> {
    final /* synthetic */ r0o $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(r0o r0o) {
        super(0);
        this.$item = r0o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("TypeItem Unselected ");
        r0o r0o = this.$item;
        sb.append(r0o != null ? Integer.valueOf(r0o.getItemId()) : null);
        return sb.toString();
    }
}
