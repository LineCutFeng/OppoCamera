package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: AiLightingSection.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class i70 extends FunctionReferenceImpl implements Function0<RectF> {
    public i70(Object obj) {
        super(0, obj, AiLightingSection.class, "displayRectWrapper", "displayRectWrapper()Landroid/graphics/RectF;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final RectF invoke() {
        RectF rectF;
        doj doj = AiLightingSection.B;
        hm5 hm5 = (hm5) han.b(((AiLightingSection) this.receiver).j, "PreviewVM/DisplayRectWrapper");
        return (hm5 == null || (rectF = hm5.f5135a) == null) ? new RectF() : rectF;
    }
}
