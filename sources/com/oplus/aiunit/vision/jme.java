package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.output.ContentEditFileProcessType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class jme extends Lambda implements Function0<String> {
    final /* synthetic */ ContentEditFileProcessType $contentEditFileProcessType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jme(ContentEditFileProcessType contentEditFileProcessType) {
        super(0);
        this.$contentEditFileProcessType = contentEditFileProcessType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectDataForParametric] contentEditFileProcessType: " + this.$contentEditFileProcessType;
    }
}
