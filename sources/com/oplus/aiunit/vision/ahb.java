package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ehb;
import com.oplus.aiunit.vision.wel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ahb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ehb.a f1931a;
    public final /* synthetic */ List b;
    public final /* synthetic */ wel.a c;
    public final /* synthetic */ long d;

    public /* synthetic */ ahb(ehb.a aVar, ArrayList arrayList, wel.a aVar2, long j) {
        this.f1931a = aVar;
        this.b = arrayList;
        this.c = aVar2;
        this.d = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        ehb.a aVar = this.f1931a;
        List list = this.b;
        wel.a aVar2 = this.c;
        long j = this.d;
        aVar.getClass();
        StringBuilder sb = new StringBuilder("run, load size=");
        nd5.a(list, sb, "->");
        u4c.b(ehb.this.r, sb, ", hasStudyLabelData:");
        if (aVar2.f11669a <= 0 || aVar2.b <= 0) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(",cost:");
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
