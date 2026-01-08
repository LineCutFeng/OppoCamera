package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Expr.kt */
/* loaded from: classes5.dex */
public final class pw2 extends cl7 {

    /* renamed from: a  reason: collision with root package name */
    public final String f8716a;
    public final List<cl7> b;

    public pw2(String str, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(arrayList, "arguments");
        this.f8716a = str;
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.cl7
    public final <R> R a(dl7<? extends R> dl7) {
        Intrinsics.checkNotNullParameter(dl7, "visitor");
        return (R) dl7.e(this);
    }
}
