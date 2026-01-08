package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class cfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2773a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cfc(Object obj, int i) {
        this.f2773a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f2773a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((MaterialDynamicColors) obj2).lambda$onPrimaryFixed$112((DynamicScheme) obj);
            case 1:
                g5l g5l = (g5l) obj2;
                kt0 kt0 = (kt0) obj;
                k5l k5l = new k5l();
                k5l.c = g5l;
                k5l.b = g5l.d;
                k5l.f3857a = g5l.b;
                k5l.d.addAll(kt0.d);
                k5l.h = g5l.g;
                if (k5l.d.size() > 0) {
                    k5l.g = (xt0) k5l.d.get(0);
                }
                String simpleName = g5l.class.getSimpleName();
                ng1.a(simpleName, "VirtualAlbum type = " + kt0.f6457a, k5l.d);
                return k5l;
            default:
                Function1 function1 = (Function1) obj2;
                u1f u1f = u1f.f10616a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (String) function1.invoke(obj);
        }
    }
}
