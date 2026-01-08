package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hxe;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class gxe implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hxe.a f4831a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ long c;

    public /* synthetic */ gxe(hxe.a aVar, ArrayList arrayList, long j) {
        this.f4831a = aVar;
        this.b = arrayList;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        hxe.a aVar = this.f4831a;
        ArrayList arrayList = this.b;
        long j = this.c;
        StringBuilder sb = new StringBuilder("run,load albumSize:");
        sb.append(hxe.this.r.size());
        sb.append(", entrySize:");
        sb.append(arrayList.size());
        sb.append(",cost=");
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
