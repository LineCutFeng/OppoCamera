package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.k66;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class kv8 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6482a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ kv8(Function1 function1, int i) {
        this.f6482a = i;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f6482a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                return lv8.invoke$lambda$0(function1, obj);
            default:
                return k66.k.a(obj, function1);
        }
    }
}
