package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ywc;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class be5 extends Lambda implements Function0<String> {
    final /* synthetic */ ywc.a $currentMenuIcon;
    final /* synthetic */ int $currentState;
    final /* synthetic */ ywc $previousMenuIcon;
    final /* synthetic */ int $previousState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public be5(int i, int i2, ywc.a aVar, ywc ywc) {
        super(0);
        this.$previousState = i;
        this.$currentState = i2;
        this.$currentMenuIcon = aVar;
        this.$previousMenuIcon = ywc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getAnimateState] no find AnimationTransition,previousState:" + this.$previousState + ",currentState:" + this.$currentState + ",currentMenuIcon:" + this.$currentMenuIcon + ",previousMenuIcon:" + this.$previousMenuIcon;
    }
}
