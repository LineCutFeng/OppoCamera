package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: VVMBusExt.kt */
/* loaded from: classes10.dex */
public final class gan extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ Function1<Object, Unit> $action;
    final /* synthetic */ Ref.ObjectRef<Function1<Object, Unit>> $observer;
    final /* synthetic */ z4a $this_subscribeOnce;
    final /* synthetic */ String $topic;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gan(Function1<Object, Unit> function1, Ref.ObjectRef<Function1<Object, Unit>> objectRef, z4a z4a, String str) {
        super(1);
        this.$action = function1;
        this.$observer = objectRef;
        this.$this_subscribeOnce = z4a;
        this.$topic = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final void invoke(Object obj) {
        this.$action.invoke(obj);
        Function1<Object, Unit> function1 = this.$observer.element;
        if (function1 != null) {
            this.$this_subscribeOnce.h(this.$topic, function1);
        }
    }
}
