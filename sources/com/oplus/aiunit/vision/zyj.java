package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.service.ServiceManager;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.p;
import java.io.Serializable;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class zyj implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13191a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zyj(Serializable serializable, int i) {
        this.f13191a = i;
        this.b = serializable;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f13191a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ServiceManager.removeDestroyUnit$lambda$26((Function1) obj2, obj);
            case 1:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            case 2:
                return p.a(obj, (Function1) obj2);
            case 3:
                Function1 function12 = (Function1) obj2;
                fk0 fk0 = fk0.f4173a;
                Intrinsics.checkNotNullParameter(function12, "$tmp0");
                return ((Boolean) function12.invoke(obj)).booleanValue();
            case 4:
                Function1 function13 = (Function1) obj2;
                int i2 = xh2.f;
                Intrinsics.checkNotNullParameter(function13, "$tmp0");
                return ((Boolean) function13.invoke(obj)).booleanValue();
            default:
                return ((Set) obj2).contains(Integer.valueOf(((xt0) obj).f12256a));
        }
    }
}
