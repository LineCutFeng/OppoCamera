package com.oplus.aiunit.vision;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class gw8 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4816a;

    public /* synthetic */ gw8(int i) {
        this.f4816a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f4816a) {
            case 0:
                AtomicInteger atomicInteger = lyb.f6966a;
                if (!hh2.f()) {
                    kg8.D("LocationInfoUpdateManager", ryb.INSTANCE);
                } else {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new nyb(syb.INSTANCE, null), 2, null);
                }
                return null;
            default:
                List<String> list = q64.f8820a;
                return "decodeThumbnail";
        }
    }
}
