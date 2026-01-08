package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class zkj implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f13040a;
    public final /* synthetic */ List b;
    public final /* synthetic */ int c;

    public /* synthetic */ zkj(int i, List list, boolean z) {
        this.f13040a = z;
        this.b = list;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb = new StringBuilder("[handleSearchGuideResult], isOnlyFuzzySearchResult=");
        sb.append(this.f13040a);
        sb.append(", guideEntries=");
        nd5.a(this.b, sb, ", multiModalResultCount=");
        sb.append(this.c);
        return sb.toString();
    }
}
