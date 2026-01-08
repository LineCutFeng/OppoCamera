package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.f47;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class j47 implements d4a.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f47.b f5744a;

    public /* synthetic */ j47(f47.b bVar) {
        this.f5744a = bVar;
    }

    @Override // com.oplus.aiunit.vision.d4a.a
    public final void a(Object obj, String str) {
        f47.b bVar = this.f5744a;
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        bVar.B((Map) obj);
    }
}
