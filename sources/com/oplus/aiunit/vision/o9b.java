package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.na1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IpuBeautyFacePreProcessor.kt */
/* loaded from: classes10.dex */
public final class o9b implements na1.c<on7> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1<Boolean, Unit> f7949a;

    public o9b(s40 s40) {
        this.f7949a = s40;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.na1.c
    public final void a(on7 on7) {
        on7 on72 = on7;
        Intrinsics.checkNotNullParameter(on72, "result");
        this.f7949a.invoke(Boolean.valueOf(on72.f8123a));
    }
}
