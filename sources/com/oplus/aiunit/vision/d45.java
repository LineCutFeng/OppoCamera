package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataGateWayFactory.kt */
/* loaded from: classes9.dex */
public final class d45 extends Lambda implements Function0<String> {
    final /* synthetic */ a<qlc> $albumModel;
    final /* synthetic */ m45<Object> $dataGateWay;
    final /* synthetic */ f45 $dataKey;
    final /* synthetic */ pb5<Object> $operator;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d45(f45 f45, m45<Object> m45, a<qlc> aVar, pb5<Object> pb5) {
        super(0);
        this.$dataKey = f45;
        this.$dataGateWay = m45;
        this.$albumModel = aVar;
        this.$operator = pb5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createDataGateWay]create dataGateWay by dataKey succeeded, dataKey:" + this.$dataKey + ", dataGateWay:" + this.$dataGateWay + " ,albumModel:" + this.$albumModel + " , operator : " + this.$operator;
    }
}
