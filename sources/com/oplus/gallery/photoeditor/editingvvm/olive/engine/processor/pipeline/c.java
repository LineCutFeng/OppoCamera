package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline;

import com.oplus.aiunit.vision.kqa;
import com.oplus.aiunit.vision.lui;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WorkChain.kt */
/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final lui f14876a;
    public final List<kqa> b;
    public final int c;
    public final Function1<SingleThreadBlockingPipeline.a, Unit> d;
    public final Function1<SingleThreadBlockingPipeline.a, Unit> e;
    public final SingleThreadBlockingPipeline.a f;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.kqa> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline$a, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline$a, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public c(lui lui, List<? extends kqa> list, int i, Function1<? super SingleThreadBlockingPipeline.a, Unit> function1, Function1<? super SingleThreadBlockingPipeline.a, Unit> function12, SingleThreadBlockingPipeline.a aVar) {
        Intrinsics.checkNotNullParameter(lui, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(list, "workers");
        Intrinsics.checkNotNullParameter(function1, "onSuccessCallback");
        Intrinsics.checkNotNullParameter(function12, "onFailCallback");
        Intrinsics.checkNotNullParameter(aVar, "param");
        this.f14876a = lui;
        this.b = list;
        this.c = i;
        this.d = function1;
        this.e = function12;
        this.f = aVar;
    }

    public final SingleThreadBlockingPipeline.a a() {
        return this.f;
    }

    public final void b(SingleThreadBlockingPipeline.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "param");
        List<kqa> list = this.b;
        int size = list.size();
        int i = this.c;
        if (i >= size) {
            Intrinsics.checkNotNullParameter(aVar, "param");
            this.d.invoke(aVar);
            return;
        }
        list.get(i).b(this.f14876a, new c(this.f14876a, this.b, i + 1, this.d, this.e, aVar));
    }
}
