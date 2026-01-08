package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class olj implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f8107a;
    public final /* synthetic */ int b;
    public final /* synthetic */ List c;

    public /* synthetic */ olj(int i, ArrayList arrayList, ArrayList arrayList2) {
        this.f8107a = arrayList;
        this.b = i;
        this.c = arrayList2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb = new StringBuilder("sendMessageToUpdateResultList, guide=");
        nd5.a(this.f8107a, sb, ", search=");
        sb.append(this.b);
        sb.append(", recommend=");
        return dic.a(this.c, sb);
    }
}
