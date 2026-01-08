package com.oplus.gallery.photo_page.viewmodel.inputarguments;

import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class f extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
    final /* synthetic */ PhotoInputArgumentsViewModel.c $feature;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(PhotoInputArgumentsViewModel.c cVar) {
        super(1);
        this.$feature = cVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
        invoke((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        if (!this.$feature.f14606a) {
            function0.invoke();
        }
    }
}
