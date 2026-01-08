package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.i4a;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: IBaseBRComponent.kt */
/* loaded from: classes9.dex */
public abstract class gn1 implements i4a {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super Integer, Unit> f4660a;

    @Override // com.oplus.aiunit.vision.i4a
    public aj1 c(AbstractPlugin abstractPlugin, String str) {
        return i4a.a.b(str, abstractPlugin);
    }

    @Override // com.oplus.aiunit.vision.i4a
    public aj1 d() {
        return i4a.a.a();
    }
}
