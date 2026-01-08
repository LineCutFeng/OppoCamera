package com.oplus.aiunit.vision;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import org.apache.commons.io.function.Erase;
import org.apache.commons.io.function.IOPredicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class yai implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12471a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yai(Object obj, int i) {
        this.f12471a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f12471a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((bbi) obj2).g(((Integer) obj).intValue());
            case 1:
                return xl0.a(obj, (Function1) obj2);
            default:
                return Erase.test((IOPredicate) obj2, obj);
        }
    }
}
