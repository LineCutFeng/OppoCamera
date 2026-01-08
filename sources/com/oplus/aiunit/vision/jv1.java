package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ISaveTask.kt */
/* loaded from: classes10.dex */
public abstract class jv1 implements tka {

    /* renamed from: a  reason: collision with root package name */
    public final laj f6060a;

    /* compiled from: ISaveTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ jv1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jv1 jv1) {
            super(0);
            this.this$0 = jv1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.a();
        }
    }

    public jv1(laj laj) {
        Intrinsics.checkNotNullParameter(laj, "saveData");
        this.f6060a = laj;
    }

    public abstract void a();

    public final laj b() {
        return this.f6060a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qi8.b(getName() + ".run", new a(this));
    }
}
