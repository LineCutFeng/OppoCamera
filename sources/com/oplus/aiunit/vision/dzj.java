package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.service.ServiceManager;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class dzj implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3487a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ dzj(Function1 function1, int i) {
        this.f3487a = i;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f3487a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                return ServiceManager.UnitStatusProxy.onDestroy$lambda$9(function1, obj);
            case 1:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            case 2:
                fk0 fk0 = fk0.f4173a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            case 3:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            default:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
        }
    }
}
