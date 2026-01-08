package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.av8;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class zu8 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f13141a;

    public /* synthetic */ zu8(av8.a.C0097a aVar) {
        this.f13141a = aVar;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return av8.a.a(obj, this.f13141a);
    }
}
