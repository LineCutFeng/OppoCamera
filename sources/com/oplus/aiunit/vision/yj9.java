package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d07;
import com.oplus.aiunit.vision.kh9;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxRuntimeImpl.kt */
@SourceDebugExtension({"SMAP\nGxRuntimeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxRuntimeImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/GxRuntimeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
/* loaded from: classes8.dex */
public final class yj9 implements xj9 {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f12576a = new AtomicBoolean(false);
    public final kh9 b;
    public final vj9 c;
    public final boolean d;

    /* compiled from: GxRuntimeImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ yj9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yj9 yj9) {
            super(0);
            this.this$0 = yj9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lda.b("[close] ", this.this$0.c.j());
        }
    }

    public yj9(d07.a aVar, vj9 vj9) {
        vj9 vj92;
        boolean z = false;
        kh9 kh9 = new kh9();
        if (kh9.g(aVar)) {
            this.b = kh9;
            if (vj9 == null) {
                vj92 = new wj9();
            } else {
                vj92 = vj9;
            }
            this.c = vj92;
            this.d = vj9 == null ? true : z;
            return;
        }
        throw new IllegalStateException("Failed to install egl env");
    }

    @Override // com.oplus.aiunit.vision.xj9
    public final kh9 J4() {
        if (!this.f12576a.get()) {
            Unit unit = Unit.INSTANCE;
            return this.b;
        }
        throw new IllegalStateException("GLRuntime has been closed, can't access field! Check Coding!");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        kh9.a aVar;
        if (this.f12576a.compareAndSet(false, true)) {
            kh9 kh9 = this.b;
            if (kh9.f() && (aVar = kh9.f6313a) != null) {
                kh9.h(aVar);
            }
            kh9.i();
            if (this.d) {
                cj.f("GxRuntimeImpl", new a(this));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xj9
    public final vj9 getResources() {
        if (!this.f12576a.get()) {
            Unit unit = Unit.INSTANCE;
            return this.c;
        }
        throw new IllegalStateException("GLRuntime has been closed, can't access field! Check Coding!");
    }

    @Override // com.oplus.aiunit.vision.xj9
    public final boolean isClosed() {
        return this.f12576a.get();
    }
}
