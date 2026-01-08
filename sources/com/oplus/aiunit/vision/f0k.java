package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SessionProxy.kt */
@SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$batchRemoveEffect$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1211:1\n1#2:1212\n1855#3,2:1213\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$batchRemoveEffect$1\n*L\n523#1:1213,2\n*E\n"})
/* loaded from: classes10.dex */
public final class f0k extends Lambda implements Function1<b4a, Unit> {
    final /* synthetic */ List<yde> $recordList;
    final /* synthetic */ boolean $removeCache;
    final /* synthetic */ c9a $session;
    final /* synthetic */ IAvSink $sink;
    final /* synthetic */ a0k this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f0k(IAvSink iAvSink, List<? extends yde> list, c9a c9a, a0k a0k, boolean z) {
        super(1);
        this.$sink = iAvSink;
        this.$recordList = list;
        this.$session = c9a;
        this.this$0 = a0k;
        this.$removeCache = z;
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
        a0k a0k = this.this$0;
        boolean z = this.$removeCache;
        for (yde yde : this.$recordList) {
            a0k.H(a0k, yde, z, false, 12);
        }
    }
}
