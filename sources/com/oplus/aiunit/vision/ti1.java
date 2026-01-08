package com.oplus.aiunit.vision;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvTrackCompositor.kt */
/* loaded from: classes9.dex */
public final class ti1 extends Lambda implements Function2<fhm, fhm, Unit> {
    final /* synthetic */ oi1 this$0;

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ fhm $current;
        final /* synthetic */ fhm $duration;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fhm fhm, fhm fhm2) {
            super(0);
            this.$current = fhm;
            this.$duration = fhm2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[timelineChanging] current = " + this.$current + ", duration = " + this.$duration;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ti1(oi1 oi1) {
        super(2);
        this.this$0 = oi1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(fhm fhm, fhm fhm2) {
        invoke(fhm, fhm2);
        return Unit.INSTANCE;
    }

    public final void invoke(fhm fhm, fhm fhm2) {
        Intrinsics.checkNotNullParameter(fhm, "current");
        Intrinsics.checkNotNullParameter(fhm2, "duration");
        kg8 kg8 = kg8.f6299a;
        f96.a(kg8, "AvTrackCompositor", new a(fhm, fhm2));
        oi1 oi1 = this.this$0;
        oi1.getClass();
        f96.a(kg8, "AvTrackCompositor", new qi1(oi1));
        oi1.u2(oi1.f.a().intValue(), "");
        Iterator it = this.this$0.k.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }
}
