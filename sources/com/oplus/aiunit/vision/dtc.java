package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.etc;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class dtc implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ etc.a f3409a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ long c;

    public /* synthetic */ dtc(etc.a aVar, ArrayList arrayList, long j) {
        this.f3409a = aVar;
        this.b = arrayList;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        etc.a aVar = this.f3409a;
        ArrayList arrayList = this.b;
        long j = this.c;
        aVar.getClass();
        StringBuilder sb = new StringBuilder("run,size=");
        u4c.b(arrayList, sb, "->");
        u4c.b(etc.this.r, sb, ",cost=");
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
