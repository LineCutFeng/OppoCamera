package com.oplus.gallery.cobox.systemdependencies.config;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class n extends Lambda implements Function3<Integer, Object, Object, Unit> {
    public static final n INSTANCE = new n();

    public n() {
        super(3);
    }

    public final void invoke(int i, Object obj, Object obj2) {
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Object obj, Object obj2) {
        invoke(num.intValue(), obj, obj2);
        return Unit.INSTANCE;
    }
}
