package com.oplus.gallery.photoeditor.editingvvm.watermark;

import com.oplus.aiunit.vision.jsn;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkSection.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isLostShootInfo;
    final /* synthetic */ jsn $watermarkInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z, jsn jsn) {
        super(0);
        this.$isLostShootInfo = z;
        this.$watermarkInfo = jsn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onItemClick] isLostShootInfo=");
        sb.append(this.$isLostShootInfo);
        sb.append(" watermarkInfo is null:");
        sb.append(this.$watermarkInfo == null);
        return sb.toString();
    }
}
