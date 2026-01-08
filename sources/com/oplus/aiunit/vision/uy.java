package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AiCompositionRequestObserver.kt */
/* loaded from: classes10.dex */
public final class uy extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<Integer> $code;
    final /* synthetic */ String $msg;
    final /* synthetic */ Ref.ObjectRef<Integer> $specifyCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uy(Ref.ObjectRef<Integer> objectRef, Ref.ObjectRef<Integer> objectRef2, String str) {
        super(0);
        this.$code = objectRef;
        this.$specifyCode = objectRef2;
        this.$msg = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "assembleResult, Warning: force modifying algo return code! code:" + this.$code.element + ", specifyCode:" + this.$specifyCode.element + ", msg:" + this.$msg;
    }
}
