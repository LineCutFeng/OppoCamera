package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdSection;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdVmAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AihdSection.kt */
/* loaded from: classes10.dex */
public final class ra0 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AihdSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ra0(AihdSection aihdSection) {
        super(0);
        this.this$0 = aihdSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        AihdSection aihdSection = this.this$0;
        doj doj = AihdSection.B;
        aihdSection.getClass();
        kg8.c("AihdSection", 3, sa0.INSTANCE);
        han.e(aihdSection.j, "AihdVM/VmBean", new ub0(AihdVmAction.EXECUTE));
    }
}
