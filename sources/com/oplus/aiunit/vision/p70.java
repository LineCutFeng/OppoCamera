package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingSection;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.ui.AiLightingSectionViewBinding;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingSection.kt */
/* loaded from: classes10.dex */
public final class p70 extends Lambda implements Function0<Unit> {
    final /* synthetic */ LightType $lightType;
    final /* synthetic */ Bitmap $previewBitmap;
    final /* synthetic */ AiLightingSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p70(AiLightingSection aiLightingSection, LightType lightType, Bitmap bitmap) {
        super(0);
        this.this$0 = aiLightingSection;
        this.$lightType = lightType;
        this.$previewBitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        AiLightingSection aiLightingSection = this.this$0;
        AiLightingSectionViewBinding aiLightingSectionViewBinding = aiLightingSection.q;
        if (aiLightingSectionViewBinding != null) {
            AiLightingSectionViewBinding.f(aiLightingSectionViewBinding, this.$lightType, aiLightingSection.y);
        }
        this.$previewBitmap.recycle();
    }
}
