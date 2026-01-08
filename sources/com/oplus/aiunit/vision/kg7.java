package com.oplus.aiunit.vision;

import android.os.HandlerThread;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.List;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class kg7 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6298a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ kg7(Function1 function1, int i) {
        this.f6298a = i;
        this.b = function1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f6298a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (a) function1.invoke(obj);
            default:
                Lazy<HandlerThread> lazy = s45.h;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
        }
    }
}
