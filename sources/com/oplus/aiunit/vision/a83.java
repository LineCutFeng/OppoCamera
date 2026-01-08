package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CastServiceOs13.kt */
/* loaded from: classes9.dex */
public final class a83 extends Lambda implements Function0<lnh> {
    final /* synthetic */ x73 this$0;

    /* compiled from: CastServiceOs13.kt */
    /* loaded from: classes9.dex */
    public static final class a implements u5a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ x73 f1823a;

        public a(x73 x73) {
            this.f1823a = x73;
        }

        @Override // com.oplus.aiunit.vision.u5a
        public final void c(List<t5a> list) {
            Intrinsics.checkNotNullParameter(list, "castDevices");
            x73 x73 = this.f1823a;
            x73.o = list;
            x73.c();
            u5a u5a = x73.n;
            if (u5a != null) {
                u5a.c(x73.r);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a83(x73 x73) {
        super(0);
        this.this$0 = x73;
    }

    @Override // kotlin.jvm.functions.Function0
    public final lnh invoke() {
        lnh lnh = new lnh();
        lnh.i = new a(this.this$0);
        return lnh;
    }
}
