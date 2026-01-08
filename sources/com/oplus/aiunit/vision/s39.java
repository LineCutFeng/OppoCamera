package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisPreviewOperator.kt */
/* loaded from: classes10.dex */
public final class s39 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<PlayOrder, Unit> $callback;
    final /* synthetic */ l39<Object> this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s39(Function1<? super PlayOrder, Unit> function1, l39<Object> l39) {
        super(0);
        this.$callback = function1;
        this.this$0 = l39;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Function1<PlayOrder, Unit> function1 = this.$callback;
        if (function1 != null) {
            function1.invoke(this.this$0.f);
        }
    }
}
