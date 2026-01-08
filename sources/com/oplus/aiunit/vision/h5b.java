package com.oplus.aiunit.vision;

import com.oplus.channel.client.data.Action;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntelliFuncSwitchHelper.kt */
/* loaded from: classes10.dex */
public final class h5b extends Lambda implements Function0<String> {
    public static final h5b INSTANCE = new h5b();

    public h5b() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return Action.LIFE_CIRCLE_VALUE_DESTROY;
    }
}
