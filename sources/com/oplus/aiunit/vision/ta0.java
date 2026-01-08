package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AihdSection.kt */
/* loaded from: classes10.dex */
public final class ta0 extends Lambda implements Function0<String> {
    final /* synthetic */ AihdStatus $curStatus;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ta0(AihdStatus aihdStatus) {
        super(0);
        this.$curStatus = aihdStatus;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isIdle. curStatus: " + this.$curStatus;
    }
}
