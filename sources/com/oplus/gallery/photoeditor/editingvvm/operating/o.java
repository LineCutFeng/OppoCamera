package com.oplus.gallery.photoeditor.editingvvm.operating;

import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class o extends Lambda implements Function0<String> {
    final /* synthetic */ f.a $saveDialogActionInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o(f.a aVar) {
        super(0);
        this.$saveDialogActionInfo = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[save] saveDialogActionInfo = " + this.$saveDialogActionInfo;
    }
}
