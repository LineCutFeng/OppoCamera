package com.oplus.aiunit.vision;

import com.oplus.cloudkitlib.metadata.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivateMetadataFlow.kt */
/* loaded from: classes7.dex */
public final class l4i implements g4a<wn<?>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c<wn<?>> f6613a;

    public l4i(c<wn<?>> cVar) {
        this.f6613a = cVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.wn<?>>] */
    @Override // com.oplus.aiunit.vision.g4a
    public final e5i a(List<? extends wn<?>> list) {
        Intrinsics.checkNotNullParameter(list, "errorDataList");
        return this.f6613a.C(list);
    }
}
