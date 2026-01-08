package com.google.common.collect;

import com.google.common.base.Predicate;
import com.google.common.collect.FilteredEntryMultimap;
import java.util.Map;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class l0 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Predicate f1426a;

    public /* synthetic */ l0(Predicate predicate) {
        this.f1426a = predicate;
    }

    @Override // com.google.common.base.Predicate
    public final boolean apply(Object obj) {
        return FilteredEntryMultimap.Keys.AnonymousClass1.lambda$removeEntriesIf$0(this.f1426a, (Map.Entry) obj);
    }
}
