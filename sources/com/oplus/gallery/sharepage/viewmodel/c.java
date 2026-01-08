package com.oplus.gallery.sharepage.viewmodel;

import com.oplus.aiunit.vision.fue;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareInnerViewModel.kt */
/* loaded from: classes10.dex */
public final class c extends Lambda implements Function0<Unit> {
    final /* synthetic */ Set<fue> $selectedItems;
    final /* synthetic */ Function1<Set<fue>, Unit> $successCallback;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.Set<com.oplus.aiunit.vision.fue>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(Function1<? super Set<fue>, Unit> function1, Set<fue> set) {
        super(0);
        this.$successCallback = function1;
        this.$selectedItems = set;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Function1<Set<fue>, Unit> function1 = this.$successCallback;
        if (function1 != null) {
            function1.invoke(this.$selectedItems);
        }
    }
}
