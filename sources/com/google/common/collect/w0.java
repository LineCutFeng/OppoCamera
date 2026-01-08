package com.google.common.collect;

import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import java.util.Collection;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class w0 implements Maps.EntryTransformer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Multimaps.TransformedEntriesMultimap f1443a;

    public /* synthetic */ w0(Multimaps.TransformedEntriesMultimap transformedEntriesMultimap) {
        this.f1443a = transformedEntriesMultimap;
    }

    @Override // com.google.common.collect.Maps.EntryTransformer
    public final Object transformEntry(Object obj, Object obj2) {
        return this.f1443a.lambda$createAsMap$0(obj, (Collection) obj2);
    }
}
