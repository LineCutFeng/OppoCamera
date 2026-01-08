package com.oplus.aiunit.vision;

import java.io.File;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.filefilter.AndFileFilter;
import org.apache.commons.io.filefilter.IOFileFilter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class eqh implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3804a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eqh(Object obj, int i) {
        this.f3804a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f3804a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return fqh.invoke$lambda$0((Function1) obj2, obj);
            case 1:
                Function1 function1 = (Function1) obj2;
                fk0 fk0 = fk0.f4173a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            case 2:
                Function1 function12 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function12, "$tmp0");
                return ((Boolean) function12.invoke(obj)).booleanValue();
            default:
                return AndFileFilter.b((File) obj2, (IOFileFilter) obj);
        }
    }
}
