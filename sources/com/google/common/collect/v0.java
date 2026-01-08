package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.collect.Multimaps;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class v0 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Multimaps.AsMap.EntrySet f1441a;

    public /* synthetic */ v0(Multimaps.AsMap.EntrySet entrySet) {
        this.f1441a = entrySet;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        return this.f1441a.lambda$iterator$0(obj);
    }
}
