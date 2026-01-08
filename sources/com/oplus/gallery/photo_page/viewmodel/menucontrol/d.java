package com.oplus.gallery.photo_page.viewmodel.menucontrol;

import com.oplus.gallery.photo_page.viewmodel.menucontrol.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function1<Function1<? super Integer, ? extends e.d>, e.d> {
    final /* synthetic */ Ref.IntRef $innerOrder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(Ref.IntRef intRef) {
        super(1);
        this.$innerOrder = intRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ e.d invoke(Function1<? super Integer, ? extends e.d> function1) {
        return invoke((Function1<? super Integer, e.d>) function1);
    }

    public final e.d invoke(Function1<? super Integer, e.d> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        Ref.IntRef intRef = this.$innerOrder;
        int i = intRef.element;
        intRef.element = i + 1;
        return function1.invoke(Integer.valueOf(i));
    }
}
