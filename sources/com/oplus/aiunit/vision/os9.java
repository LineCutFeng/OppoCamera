package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: HdrOliveTransformChannel.kt */
/* loaded from: classes6.dex */
public final class os9 extends kq {
    public final z1a t;
    public final String u = "HdrOliveTransformChannel";

    /* compiled from: HdrOliveTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cleanCache";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public os9(Context context, z1a z1a, t5o t5o, TransformMode transformMode) {
        super(context, t5o, transformMode);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(t5o, "workerSession");
        Intrinsics.checkNotNullParameter(transformMode, "transformMode");
        this.t = z1a;
    }

    @Override // com.oplus.aiunit.vision.kq, com.oplus.aiunit.vision.uoa
    public final boolean c() {
        kg8.c(this.u, 3, a.INSTANCE);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new lpm(null), 2, null);
        return true;
    }

    @Override // com.oplus.aiunit.vision.kq, com.oplus.aiunit.vision.uoa
    public final TransformType getType() {
        return TransformType.OLIVE;
    }

    @Override // com.oplus.aiunit.vision.kq
    public final String i() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.kq
    public final tpa j() {
        return new ps9(this.f11892a, this.t, this.s, this.c, Intrinsics.areEqual(this.f.get("force_use_open_uri"), Boolean.TRUE));
    }
}
