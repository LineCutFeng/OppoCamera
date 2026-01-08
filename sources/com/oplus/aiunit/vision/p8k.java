package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareSessionImpl.kt */
/* loaded from: classes9.dex */
public final class p8k implements o8k {

    /* renamed from: a  reason: collision with root package name */
    public final String f8383a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public Object c;

    /* compiled from: ShareSessionImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ p8k this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(p8k p8k) {
            super(0);
            this.this$0 = p8k;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] close share session, id:" + this.this$0.f8383a;
        }
    }

    /* compiled from: ShareSessionImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ p8k this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(p8k p8k) {
            super(0);
            this.this$0 = p8k;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close]share session is close! should not close is again, id:" + this.this$0.f8383a + ", payload:" + this.this$0.c;
        }
    }

    /* compiled from: ShareSessionImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ p8k this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(p8k p8k) {
            super(0);
            this.this$0 = p8k;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getPayload]get pay load failed, cause:share session closed, id:" + this.this$0.f8383a + ", payload:" + this.this$0.c;
        }
    }

    public p8k(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.f8383a = str;
    }

    @Override // com.oplus.aiunit.vision.o8k
    public final Object a() {
        if (!isClosed()) {
            return this.c;
        }
        kg8.z("DataAbility.ShareSessionImpl", null, new c(this));
        return null;
    }

    public final void b(pzk pzk) {
        kg8.z("DataAbility.ShareSessionImpl", null, new q8k(pzk, this));
        if (isClosed()) {
            kg8.z("DataAbility.ShareSessionImpl", null, new r8k(this, pzk));
        } else {
            this.c = pzk;
        }
    }

    @Override // com.oplus.aiunit.vision.o8k
    public final void close() {
        kg8.z("DataAbility.ShareSessionImpl", null, new a(this));
        if (isClosed()) {
            kg8.z("DataAbility.ShareSessionImpl", null, new b(this));
        } else {
            this.b.set(true);
        }
    }

    @Override // com.oplus.aiunit.vision.o8k
    public final String getId() {
        return this.f8383a;
    }

    @Override // com.oplus.aiunit.vision.o8k
    public final boolean isClosed() {
        return this.b.get();
    }
}
