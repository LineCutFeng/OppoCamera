package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryPaging.kt */
/* loaded from: classes9.dex */
public final class rl8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ql8<Object, Object> this$0;

    /* compiled from: GalleryPaging.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] already close ! should not close it again .";
        }
    }

    /* compiled from: GalleryPaging.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] close paging";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rl8(ql8<Object, Object> ql8) {
        super(0);
        this.this$0 = ql8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.this$0.i.get()) {
            roe.b.a("Paging.GalleryPaging", null, a.INSTANCE);
            return;
        }
        roe.b.b("Paging.GalleryPaging", null, b.INSTANCE);
        this.this$0.i.set(true);
        this.this$0.h.clear();
        ktb<Object, Object> ktb = this.this$0.f9045a;
        ktb.getClass();
        ktb.a("close", new gtb(ktb));
        this.this$0.b.a();
    }
}
