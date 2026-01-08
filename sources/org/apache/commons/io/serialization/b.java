package org.apache.commons.io.serialization;

import java.util.List;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f16376a;

    public /* synthetic */ b(List list) {
        this.f16376a = list;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f16376a.add((WildcardClassNameMatcher) obj);
    }
}
