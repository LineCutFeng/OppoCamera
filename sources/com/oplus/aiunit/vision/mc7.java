package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;

/* compiled from: EventFactoryStub.kt */
/* loaded from: classes6.dex */
public final class mc7 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Call f7115a;

    public mc7(Call call) {
        this.f7115a = call;
    }

    public final Object a() {
        Intrinsics.checkNotNullParameter(nui.class, "type");
        return this.f7115a.request().tag(nui.class);
    }
}
