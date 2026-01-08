package com.oplus.aiunit.vision;

import java.nio.file.Path;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.filefilter.WildcardFilter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class mw7 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7355a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mw7(Object obj, int i) {
        this.f7355a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f7355a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            case 1:
                return dxg.invoke$lambda$0((Function1) obj2, obj);
            default:
                return WildcardFilter.b((Path) obj2, (String) obj);
        }
    }
}
