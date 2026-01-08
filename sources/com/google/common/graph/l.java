package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.graph.Graphs;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class l implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Graphs.TransposedGraph.AnonymousClass1 f1461a;

    public /* synthetic */ l(Graphs.TransposedGraph.AnonymousClass1 r1) {
        this.f1461a = r1;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        return this.f1461a.lambda$iterator$0((EndpointPair) obj);
    }
}
