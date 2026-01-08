package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ftl implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4277a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ftl(Object obj, int i) {
        this.f4277a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f4277a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return nl.c((Map) obj, new StringBuilder("deleteDirtyDataWhenQuickPublic, all dirtyData size="));
            default:
                Object obj2 = fp7.u;
                return "trackFaceScan, recordItem = " + ((vej) obj).toString();
        }
    }
}
