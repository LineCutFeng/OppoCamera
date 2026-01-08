package org.apache.commons.io.serialization;

import java.util.List;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f16377a;

    public /* synthetic */ c(List list) {
        this.f16377a = list;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f16377a.add((FullClassNameMatcher) obj);
    }
}
