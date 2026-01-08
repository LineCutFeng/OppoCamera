package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.output.SaveType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class rme extends Lambda implements Function0<String> {
    final /* synthetic */ SaveType $saveType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rme(SaveType saveType) {
        super(0);
        this.$saveType = saveType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[executeSaveTaskAsync] saveType=" + this.$saveType;
    }
}
