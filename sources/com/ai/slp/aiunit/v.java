package com.ai.slp.aiunit;

import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.pm7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class v extends Lambda implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ iho f452a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v(iho iho) {
        super(0);
        this.f452a = iho;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new pm7(this.f452a.f5507a);
    }
}
