package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SessionProxy.kt */
@SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$insertSingleEffectOnce$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1211:1\n1#2:1212\n*E\n"})
/* loaded from: classes10.dex */
public final class i0k extends Lambda implements Function1<b4a, Unit> {
    final /* synthetic */ a4a $clip;
    final /* synthetic */ b4a $editor;
    final /* synthetic */ yde $nextRecord;
    final /* synthetic */ yde $record;
    final /* synthetic */ c9a $session;
    final /* synthetic */ IAvSink $sink;
    final /* synthetic */ a0k this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i0k(IAvSink iAvSink, a0k a0k, yde yde, yde yde2, c9a c9a, b4a b4a, a4a a4a) {
        super(1);
        this.$sink = iAvSink;
        this.this$0 = a0k;
        this.$nextRecord = yde;
        this.$record = yde2;
        this.$session = c9a;
        this.$editor = b4a;
        this.$clip = a4a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
        invoke(b4a);
        return Unit.INSTANCE;
    }

    public final void invoke(b4a b4a) {
        Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
        IAvSink iAvSink = this.$sink;
        if (iAvSink != null) {
            this.$session.X().f12982a.b(iAvSink.c(), iAvSink);
        }
        d4a d4a = this.this$0.g.get(this.$nextRecord);
        this.this$0.x(this.$record, d4a != null ? this.$editor.m(this.$clip, d4a) : 0, true);
    }
}
