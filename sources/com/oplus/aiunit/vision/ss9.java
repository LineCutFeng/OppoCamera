package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrOliveTransformImpl.kt */
/* loaded from: classes6.dex */
public final class ss9 extends Lambda implements Function0<wl9> {
    final /* synthetic */ ps9 this$0;

    /* compiled from: HdrOliveTransformImpl.kt */
    /* loaded from: classes6.dex */
    public static final class a implements eu9 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ps9 f10057a;

        public a(ps9 ps9) {
            this.f10057a = ps9;
        }

        @Override // com.oplus.aiunit.vision.eu9
        public final void a(int i) {
            this.f10057a.c.a((int) (((float) i) * 0.7f));
        }

        @Override // com.oplus.aiunit.vision.eu9
        public final void b(int i) {
            this.f10057a.c.b(i);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ss9(ps9 ps9) {
        super(0);
        this.this$0 = ps9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wl9 invoke() {
        ps9 ps9 = this.this$0;
        return new wl9(ps9.f8675a, new a(ps9));
    }
}
