package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterTypeAdapter.kt */
/* loaded from: classes10.dex */
public final class jun extends Lambda implements Function0<Drawable> {
    final /* synthetic */ WatermarkMasterTypeAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jun(WatermarkMasterTypeAdapter watermarkMasterTypeAdapter) {
        super(0);
        this.this$0 = watermarkMasterTypeAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Drawable invoke() {
        return AppCompatResources.getDrawable(this.this$0.d, R$drawable.ic_camera_watermark_hassel_text_unselectable);
    }
}
