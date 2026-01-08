package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class kum extends Lambda implements Function1<f.a, Boolean> {
    final /* synthetic */ Function0<Unit> $block;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kum(Function0<Unit> function0) {
        super(1);
        this.$block = function0;
    }

    public final Boolean invoke(f.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        this.$block.invoke();
        return Boolean.TRUE;
    }
}
