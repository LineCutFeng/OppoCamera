package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterTypeAdapter.kt */
/* loaded from: classes10.dex */
public final class mun extends Lambda implements Function0<Integer> {
    final /* synthetic */ WatermarkMasterTypeAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mun(WatermarkMasterTypeAdapter watermarkMasterTypeAdapter) {
        super(0);
        this.this$0 = watermarkMasterTypeAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.this$0.d.getColor(R$color.picture3d_editor_watermark_master_type_item_select_text_color));
    }
}
