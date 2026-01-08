package com.oplus.gallery.framework.abilities.hardware;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.cabc.CabcManager;
import android.hardware.foss.FossManager;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import com.oplus.aiunit.vision.dn9;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.h9f;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.abilities.hardware.HardwarePowerImpl$powerSaveModeReceiver$2;
import com.oplus.gallery.framework.abilities.hardware.g;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;

/* compiled from: HardwarePowerImpl.kt */
@SourceDebugExtension({"SMAP\nHardwarePowerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HardwarePowerImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/HardwarePowerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1855#2,2:195\n*S KotlinDebug\n*F\n+ 1 HardwarePowerImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/HardwarePowerImpl\n*L\n135#1:195,2\n*E\n"})
/* loaded from: classes9.dex */
public final class HardwarePowerImpl implements g {
    public boolean c;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14134a = LazyKt.lazy(a.INSTANCE);
    public final Lazy b = LazyKt.lazy(b.INSTANCE);
    public final Lazy d = LazyKt.lazy(new Function0<HardwarePowerImpl$powerSaveModeReceiver$2.AnonymousClass1>(this) { // from class: com.oplus.gallery.framework.abilities.hardware.HardwarePowerImpl$powerSaveModeReceiver$2
        final /* synthetic */ HardwarePowerImpl this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final HardwarePowerImpl hardwarePowerImpl = this.this$0;
            return new BroadcastReceiver() { // from class: com.oplus.gallery.framework.abilities.hardware.HardwarePowerImpl$powerSaveModeReceiver$2.1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    String action;
                    boolean z = false;
                    if (!(intent == null || (action = intent.getAction()) == null || !action.equals("android.os.action.POWER_SAVE_MODE_CHANGED"))) {
                        z = true;
                    }
                    if (z) {
                        HardwarePowerImpl.e(hardwarePowerImpl);
                    }
                }
            };
        }
    });
    public final Lazy e = LazyKt.lazy(new c(this));

    /* compiled from: HardwarePowerImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<PowerManager> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PowerManager invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Object systemService = context.getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            return (PowerManager) systemService;
        }
    }

    /* compiled from: HardwarePowerImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<CopyOnWriteArrayList<g.b>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<g.b> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    /* compiled from: HardwarePowerImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<a> {
        final /* synthetic */ HardwarePowerImpl this$0;

        /* compiled from: HardwarePowerImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends dn9 {
            public final /* synthetic */ HardwarePowerImpl b;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(HardwarePowerImpl hardwarePowerImpl, Handler handler) {
                super(handler);
                this.b = hardwarePowerImpl;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                HardwarePowerImpl.e(this.b);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(HardwarePowerImpl hardwarePowerImpl) {
            super(0);
            this.this$0 = hardwarePowerImpl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0, new Handler(Looper.getMainLooper()));
        }
    }

    public static final void e(HardwarePowerImpl hardwarePowerImpl) {
        g.a d = hardwarePowerImpl.d();
        for (g.b bVar : CollectionsKt.toList(hardwarePowerImpl.f())) {
            bVar.a(d);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.g
    public final void a(h9f h9f) {
        Intrinsics.checkNotNullParameter(h9f, "observer");
        fw4.g(tfj.h(Dispatchers.INSTANCE), new d(this, h9f), 1);
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.g
    public final void b(boolean z) {
        synchronized (this) {
            kg8.e("HardwarePowerImpl", "[setAutoBacklightEnabledInternal] isEnabled: " + z, null);
            Result.Companion companion = Result.Companion;
            if (z) {
                CabcManager cabcManagerInstance = CabcManager.getCabcManagerInstance();
                Intrinsics.checkNotNullExpressionValue(cabcManagerInstance, "getCabcManagerInstance(...)");
                cabcManagerInstance.openCabc();
                FossManager instance = FossManager.getInstance();
                Intrinsics.checkNotNullExpressionValue(instance, "getInstance(...)");
                if (!instance.queryFossState()) {
                    FossManager instance2 = FossManager.getInstance();
                    Intrinsics.checkNotNullExpressionValue(instance2, "getInstance(...)");
                    instance2.enableFoss();
                }
            } else {
                CabcManager cabcManagerInstance2 = CabcManager.getCabcManagerInstance();
                Intrinsics.checkNotNullExpressionValue(cabcManagerInstance2, "getCabcManagerInstance(...)");
                cabcManagerInstance2.closeCabc();
                FossManager instance3 = FossManager.getInstance();
                Intrinsics.checkNotNullExpressionValue(instance3, "getInstance(...)");
                if (instance3.queryFossState()) {
                    FossManager instance4 = FossManager.getInstance();
                    Intrinsics.checkNotNullExpressionValue(instance4, "getInstance(...)");
                    instance4.disableFoss();
                }
            }
            Throwable r5 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
            if (r5 != null) {
                kg8.o("HardwarePowerImpl", "[setAutoBacklightEnabledInternal] error: " + r5, r5);
            }
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.g
    public final void c(h9f h9f) {
        Intrinsics.checkNotNullParameter(h9f, "observer");
        fw4.g(tfj.h(Dispatchers.INSTANCE), new e(this, h9f), 1);
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.g
    public final g.a d() {
        g.a aVar = g.a.c.b;
        if (((PowerManager) this.f14134a.getValue()).isPowerSaveMode()) {
            Intrinsics.checkNotNullParameter(g.a.C0793a.b, "other");
            aVar = new g.a.d(1);
        }
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (Settings.System.getInt(context.getContentResolver(), "super_powersave_mode_state", 0) != 1) {
            return aVar;
        }
        Intrinsics.checkNotNullParameter(g.a.e.b, "other");
        return new g.a.d(aVar.f14149a | 2);
    }

    public final CopyOnWriteArrayList<g.b> f() {
        return (CopyOnWriteArrayList) this.b.getValue();
    }
}
