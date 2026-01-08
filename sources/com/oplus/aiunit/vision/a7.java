package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class a7 extends Lambda implements Function1<f, Boolean> {
    final /* synthetic */ ie7 $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a7(ie7 ie7) {
        super(1);
        this.$arg = ie7;
    }

    public final Boolean invoke(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "it");
        this.$arg.a(true, true);
        return Boolean.TRUE;
    }
}
