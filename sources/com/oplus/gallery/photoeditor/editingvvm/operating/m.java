package com.oplus.gallery.photoeditor.editingvvm.operating;

import com.oplus.aiunit.vision.yde;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class m extends Lambda implements Function1<yde, Boolean> {
    final /* synthetic */ String $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str) {
        super(1);
        this.$arg = str;
    }

    public final Boolean invoke(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "it");
        return Boolean.valueOf(Intrinsics.areEqual(this.$arg, yde.e()));
    }
}
