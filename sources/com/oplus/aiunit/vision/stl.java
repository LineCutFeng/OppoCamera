package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.re8;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TaskManagerExt.kt */
/* loaded from: classes10.dex */
public final class stl implements g9a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rtl f10075a;

    public stl(rtl rtl) {
        this.f10075a = rtl;
    }

    @Override // com.oplus.aiunit.vision.g9a
    public final <T> na1.a<T> g(re8.a<T> aVar, na1.c<T> cVar) {
        Intrinsics.checkNotNullParameter(aVar, "job");
        re8.c b = this.f10075a.b(aVar, cVar);
        Intrinsics.checkNotNullExpressionValue(b, "submitGLTask(...)");
        return b;
    }
}
