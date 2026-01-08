package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.service.ServiceManager;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class azj implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2160a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ azj(Function1 function1, int i) {
        this.f2160a = i;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f2160a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                return ServiceManager.removeConnectionCallback$lambda$4(function1, obj);
            case 1:
                AtomicLong atomicLong = vz5.i;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            case 2:
                fk0 fk0 = fk0.f4173a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            default:
                int i2 = xh2.f;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
        }
    }
}
