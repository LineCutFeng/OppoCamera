package com.oplus.aiunit.vision;

import java.nio.file.Path;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class tc2 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10284a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tc2(Object obj, int i) {
        this.f10284a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f10284a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (Boolean) function1.invoke(obj);
            default:
                return ((Path) obj2).relativize((Path) obj);
        }
    }
}
