package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class jaf extends Lambda implements Function0<Boolean> {
    final /* synthetic */ i9f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jaf(i9f i9f) {
        super(0);
        this.this$0 = i9f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        PhotoInputArgumentsViewModel.c value = this.this$0.c.J().n.getValue();
        return Boolean.valueOf(!Intrinsics.areEqual(value != null ? value.C : null, "camera"));
    }
}
