package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vz5;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.Erase;
import org.apache.commons.io.function.IOPredicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class h5l implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4926a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h5l(Object obj, int i) {
        this.f4926a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f4926a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            case 1:
                return vz5.j.invoke$lambda$3$lambda$2((Function1) obj2, obj);
            case 2:
                Function1 function12 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function12, "$tmp0");
                return ((Boolean) function12.invoke(obj)).booleanValue();
            case 3:
                Function1 function13 = (Function1) obj2;
                fk0 fk0 = fk0.f4173a;
                Intrinsics.checkNotNullParameter(function13, "$tmp0");
                return ((Boolean) function13.invoke(obj)).booleanValue();
            case 4:
                Function1 function14 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function14, "$tmp0");
                return ((Boolean) function14.invoke(obj)).booleanValue();
            default:
                return Erase.test((IOPredicate) obj2, obj);
        }
    }
}
