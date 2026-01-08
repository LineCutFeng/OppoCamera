package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.j6a;
import com.oplus.aiunit.vision.tma;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: IAppAbilityBroker.kt */
/* loaded from: classes7.dex */
public final class h8i {

    /* renamed from: a  reason: collision with root package name */
    public final Class<? extends AutoCloseable> f4966a;
    public final Class<? extends m3a> b;
    public final m3a c;
    public final a<? extends m3a> d;
    public final String e;
    public String f;
    public tma g;
    public j6a h;

    /* compiled from: IAppAbilityBroker.kt */
    /* loaded from: classes7.dex */
    public interface a<T> {
        T get();
    }

    public /* synthetic */ h8i(Class cls, Class cls2, fl flVar, int i) {
        this(cls, cls2, (i & 4) != 0 ? null : flVar, (a<? extends m3a>) null);
    }

    public final void a(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        function1.invoke(this);
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        if (StringsKt.isBlank(str)) {
            str = this.f4966a.getName();
            Intrinsics.checkNotNullExpressionValue(str, "abilityInterfaceClass.name");
        }
        this.f = str;
    }

    public h8i(Class<? extends AutoCloseable> cls, Class<? extends m3a> cls2, m3a m3a, a<? extends m3a> aVar) {
        Intrinsics.checkNotNullParameter(cls, "abilityInterfaceClass");
        Intrinsics.checkNotNullParameter(cls2, "abilityInstanceClass");
        this.f4966a = cls;
        this.b = cls2;
        this.c = m3a;
        this.d = aVar;
        this.e = "";
        String name = cls.getName();
        Intrinsics.checkNotNullExpressionValue(name, "abilityInterfaceClass.name");
        this.f = name;
        this.g = tma.b.b;
        this.h = new j6a.a();
    }
}
