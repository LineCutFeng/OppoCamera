package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveHdrVideoFx.kt */
/* loaded from: classes6.dex */
public final class upm {

    /* renamed from: a  reason: collision with root package name */
    public boolean f10933a;
    public final Function0<Float> b;
    public final boolean c;

    public upm(boolean z, Function0 function0, int i) {
        z = (i & 1) != 0 ? false : z;
        function0 = (i & 2) != 0 ? spm.INSTANCE : function0;
        Intrinsics.checkNotNullParameter(function0, "hdrSdrRatioFunc");
        this.f10933a = z;
        this.b = function0;
        this.c = false;
    }
}
