package com.oplus.aiunit.vision;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class dv8 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3436a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dv8(Object obj, int i) {
        this.f3436a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f3436a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ev8.invoke$lambda$0((Function1) obj2, obj);
            case 1:
                return r66.invoke$lambda$0((Function1) obj2, obj);
            default:
                if (((kt0) obj).f6457a == lt0.b(((g5l) obj2).b)) {
                    return true;
                }
                return false;
        }
    }
}
