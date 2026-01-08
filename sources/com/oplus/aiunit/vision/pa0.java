package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AihdSection.kt */
/* loaded from: classes10.dex */
public final class pa0 extends Lambda implements Function0<RectF> {
    final /* synthetic */ AihdSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pa0(AihdSection aihdSection) {
        super(0);
        this.this$0 = aihdSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final RectF invoke() {
        j3a<RectF> j3a;
        AihdSection aihdSection = this.this$0;
        doj doj = AihdSection.B;
        mth mth = (mth) han.b(aihdSection.j, "PreviewVM/PreviewAnimationProperties");
        if (mth == null || (j3a = mth.e) == null) {
            return null;
        }
        return j3a.a();
    }
}
