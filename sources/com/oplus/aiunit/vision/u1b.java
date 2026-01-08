package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class u1b implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10614a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u1b(int i, Object obj, Object obj2) {
        this.f10614a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f10614a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return "classifyBucketEntriesByConfig: userHideIds:" + ((Set) obj2) + ",userShowIds:" + ((Set) obj);
            default:
                hs6 hs6 = (hs6) obj2;
                zd6 zd6 = (zd6) obj;
                gia a2 = hs6.g.n0.c.a();
                if (a2 != null) {
                    a2.c();
                }
                hs6.f5195a.post(new cl2(6, hs6, zd6));
                return null;
        }
    }
}
