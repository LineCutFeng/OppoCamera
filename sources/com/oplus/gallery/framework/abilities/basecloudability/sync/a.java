package com.oplus.gallery.framework.abilities.basecloudability.sync;

import com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseConditionManager.kt */
/* loaded from: classes9.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ float $temperature;
    final /* synthetic */ BaseConditionManager.a $temperatureLimitConfig;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(float f, BaseConditionManager.a aVar) {
        super(0);
        this.$temperature = f;
        this.$temperatureLimitConfig = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkTemperatureState] temperature: " + this.$temperature + ", temperatureLimitConfig: " + this.$temperatureLimitConfig;
    }
}
