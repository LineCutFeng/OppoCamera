package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.bj6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: EditorGroupPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class jj6 implements bj6.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f5921a;
    public final /* synthetic */ oc9 b;
    public final /* synthetic */ Function0<Unit> c;

    public jj6(cj6 cj6, oc9 oc9, dj6 dj6) {
        this.f5921a = cj6;
        this.b = oc9;
        this.c = dj6;
    }

    @Override // com.oplus.aiunit.vision.bj6.a
    public final void a() {
        this.c.invoke();
        this.b.f = null;
    }

    @Override // com.oplus.aiunit.vision.bj6.a
    public final void b() {
        this.f5921a.invoke();
        this.b.f = null;
    }
}
