package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxInputManager.kt */
/* loaded from: classes8.dex */
public final class o24 extends b16 implements v2b {
    public final String b = "input";
    public final q24 c = new q24();
    public final r44 d = new r44();

    /* compiled from: CoBoxInputManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release] release";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o24(ly3 ly3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "coboxContext");
    }

    @Override // com.oplus.aiunit.vision.v2b
    public final okm A() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.b16, com.oplus.aiunit.vision.wol
    public final void release() {
        cj.d("CoBoxInputManager", null, a.INSTANCE, 2);
    }
}
