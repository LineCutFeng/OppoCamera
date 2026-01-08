package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: EditorIntroActivity.kt */
/* loaded from: classes11.dex */
public final class yk6 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Ref.ObjectRef<jla> $seekingListener;
    final /* synthetic */ ch6 $this_run;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yk6(ch6 ch6, Ref.ObjectRef<jla> objectRef) {
        super(1);
        this.$this_run = ch6;
        this.$seekingListener = objectRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        this.$this_run.d.remove(this.$seekingListener.element);
    }
}
