package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnSDetectResult.kt */
/* loaded from: classes9.dex */
public abstract class ppb {

    /* renamed from: a  reason: collision with root package name */
    public final List<prb> f8597a;

    public ppb(List<prb> list) {
        Intrinsics.checkNotNullParameter(list, "lnSResultData");
        this.f8597a = list;
    }

    public abstract prb a(osb osb);

    public abstract boolean b(osb osb);
}
