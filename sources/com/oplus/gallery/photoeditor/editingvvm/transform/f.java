package com.oplus.gallery.photoeditor.editingvvm.transform;

import com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSection.kt */
/* loaded from: classes10.dex */
public final class f extends Lambda implements Function1<Integer, TransformSection.b> {
    final /* synthetic */ TransformSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(TransformSection transformSection) {
        super(1);
        this.this$0 = transformSection;
    }

    public final TransformSection.b invoke(Integer num) {
        Intrinsics.checkNotNullParameter(num, "it");
        return new TransformSection.b();
    }
}
