package com.oplus.gallery.business_lib.helper;

import com.oplus.aiunit.vision.lcg;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class f0 implements BottomMenuHelper.g {

    /* renamed from: a  reason: collision with root package name */
    public Function0<Unit> f13569a;

    @Override // com.oplus.gallery.business_lib.helper.BottomMenuHelper.g
    public final void a(lcg.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f13569a = aVar;
    }

    @Override // com.oplus.gallery.business_lib.helper.BottomMenuHelper.g
    public final void cancel() {
    }
}
