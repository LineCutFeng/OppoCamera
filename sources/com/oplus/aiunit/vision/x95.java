package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.SearchManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IDmpAbility.kt */
/* loaded from: classes7.dex */
public final class x95 implements p8a {

    /* renamed from: a  reason: collision with root package name */
    public final float f12017a = 0.85f;

    public x95() {
        SearchManager instance = SearchManager.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "getInstance(...)");
        Intrinsics.checkNotNullParameter(instance, "searchManager");
    }

    @Override // com.oplus.aiunit.vision.p8a
    public final float a() {
        return this.f12017a;
    }
}
