package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.myk;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class lyk implements d4a.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProducerScope f6975a;

    public /* synthetic */ lyk(ProducerScope producerScope) {
        this.f6975a = producerScope;
    }

    @Override // com.oplus.aiunit.vision.d4a.a
    public final void a(Object obj, String str) {
        myk.a.invokeSuspend$lambda$1(this.f6975a, str, obj);
    }
}
