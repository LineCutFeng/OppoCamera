package com.oplus.gallery.framework.abilities.hardware;

import android.content.Context;
import com.oplus.aiunit.vision.et4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.abilities.hardware.HardwarePowerImpl;
import com.oplus.gallery.framework.abilities.hardware.HardwarePowerImpl$powerSaveModeReceiver$2;
import com.oplus.gallery.framework.abilities.hardware.g;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HardwarePowerImpl.kt */
/* loaded from: classes9.dex */
public final class e extends Lambda implements Function0<Unit> {
    final /* synthetic */ g.b $observer;
    final /* synthetic */ HardwarePowerImpl this$0;

    /* compiled from: HardwarePowerImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ g.b $observer;
        final /* synthetic */ HardwarePowerImpl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(HardwarePowerImpl hardwarePowerImpl, g.b bVar) {
            super(0);
            this.this$0 = hardwarePowerImpl;
            this.$observer = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f().remove(this.$observer);
            CopyOnWriteArrayList<g.b> f = this.this$0.f();
            HardwarePowerImpl hardwarePowerImpl = this.this$0;
            synchronized (f) {
                if (hardwarePowerImpl.f().isEmpty() && hardwarePowerImpl.c) {
                    Result.Companion companion = Result.Companion;
                    nf2 nf2 = nf2.f7573a;
                    Context context = zt4.f13129a;
                    Context context2 = null;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    nf2.getClass();
                    nf2.i(context, (HardwarePowerImpl$powerSaveModeReceiver$2.AnonymousClass1) hardwarePowerImpl.d.getValue());
                    Context context3 = zt4.f13129a;
                    if (context3 != null) {
                        context2 = context3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    et4.b(context2, (HardwarePowerImpl.c.a) hardwarePowerImpl.e.getValue());
                    hardwarePowerImpl.c = false;
                    Throwable r5 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r5 != null) {
                        kg8.o("HardwarePowerImpl", "unRegisterPowerSaveModeObserver", r5);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(HardwarePowerImpl hardwarePowerImpl, g.b bVar) {
        super(0);
        this.this$0 = hardwarePowerImpl;
        this.$observer = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        qi8.b("HardwarePowerImpl - unregisterPowerSaveModeObserver", new a(this.this$0, this.$observer));
    }
}
