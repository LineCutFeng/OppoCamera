package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiVM.kt */
/* loaded from: classes10.dex */
public final class ve extends Lambda implements Function0<String> {
    final /* synthetic */ AIGraffitiStatus $status;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ve(AIGraffitiStatus aIGraffitiStatus) {
        super(0);
        this.$status = aIGraffitiStatus;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateTitleBarEnableStateInner] status:" + this.$status;
    }
}
