package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecoverPreviewManager.kt */
/* loaded from: classes10.dex */
public final class s extends Lambda implements Function0<String> {
    final /* synthetic */ String $editType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str) {
        super(0);
        this.$editType = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isSupportParametricEntry] editType = " + this.$editType;
    }
}
