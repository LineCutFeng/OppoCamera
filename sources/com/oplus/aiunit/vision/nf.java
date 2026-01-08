package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIRepairSection.kt */
/* loaded from: classes10.dex */
public final class nf extends Lambda implements Function0<RectF> {
    final /* synthetic */ AIRepairSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nf(AIRepairSection aIRepairSection) {
        super(0);
        this.this$0 = aIRepairSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final RectF invoke() {
        j3a<RectF> j3a;
        AIRepairSection aIRepairSection = this.this$0;
        doj doj = AIRepairSection.y;
        mth mth = (mth) han.b(aIRepairSection.j, "PreviewVM/PreviewAnimationProperties");
        if (mth == null || (j3a = mth.e) == null) {
            return null;
        }
        return j3a.a();
    }
}
