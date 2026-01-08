package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CastServiceOs13.kt */
/* loaded from: classes9.dex */
public final class z73 extends Lambda implements Function0<hy9> {
    final /* synthetic */ x73 this$0;

    /* compiled from: CastServiceOs13.kt */
    /* loaded from: classes9.dex */
    public static final class a implements u5a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ x73 f12870a;

        public a(x73 x73) {
            this.f12870a = x73;
        }

        @Override // com.oplus.aiunit.vision.u5a
        public final void c(List<t5a> list) {
            Intrinsics.checkNotNullParameter(list, "castDevices");
            x73 x73 = this.f12870a;
            x73.p = list;
            x73.c();
            u5a u5a = x73.n;
            if (u5a != null) {
                u5a.c(x73.r);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z73(x73 x73) {
        super(0);
        this.this$0 = x73;
    }

    @Override // kotlin.jvm.functions.Function0
    public final hy9 invoke() {
        hy9 hy9 = new hy9();
        x73 x73 = this.this$0;
        hy9.i = new a(x73);
        hy9.m = new b(x73);
        return hy9;
    }

    /* compiled from: CastServiceOs13.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ x73 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(x73 x73) {
            super(1);
            this.this$0 = x73;
        }

        public final void invoke(boolean z) {
            StringBuilder a2 = ddo.a("heyOafCast, connected=", z, " castingDevice=");
            a2.append(this.this$0.f10888a);
            kg8.e("CastServiceOs13", a2.toString(), null);
            if (z && !this.this$0.L5()) {
                this.this$0.j0();
            }
            if (!z && this.this$0.L5()) {
                x73 x73 = this.this$0;
                if (Intrinsics.areEqual(x73.s, (p5a) x73.l.getValue())) {
                    this.this$0.C3(null, false, true);
                }
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }
}
