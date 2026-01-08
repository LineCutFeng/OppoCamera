package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiSection.kt */
/* loaded from: classes10.dex */
public final class vc extends Lambda implements Function0<RectF> {
    final /* synthetic */ AIGraffitiSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vc(AIGraffitiSection aIGraffitiSection) {
        super(0);
        this.this$0 = aIGraffitiSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final RectF invoke() {
        j3a<RectF> j3a;
        AIGraffitiSection aIGraffitiSection = this.this$0;
        doj doj = AIGraffitiSection.e0;
        mth E0 = aIGraffitiSection.E0();
        if (E0 == null || (j3a = E0.e) == null) {
            return null;
        }
        return j3a.a();
    }
}
