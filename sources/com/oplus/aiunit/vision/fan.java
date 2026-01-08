package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class fan implements dy2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z4a f4057a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Ref.ObjectRef c;

    public /* synthetic */ fan(z4a z4a, String str, Ref.ObjectRef objectRef) {
        this.f4057a = z4a;
        this.b = str;
        this.c = objectRef;
    }

    @Override // com.oplus.aiunit.vision.dy2
    public final void cancel() {
        z4a z4a = this.f4057a;
        Intrinsics.checkNotNullParameter(z4a, "$this_subscribeOnce");
        String str = this.b;
        Intrinsics.checkNotNullParameter(str, "$topic");
        Ref.ObjectRef objectRef = this.c;
        Intrinsics.checkNotNullParameter(objectRef, "$observer");
        z4a.h(str, (Function1) objectRef.element);
    }
}
