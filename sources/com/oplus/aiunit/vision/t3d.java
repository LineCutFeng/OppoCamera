package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.channel.client.utils.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ModuleAccessAbilityImp.kt */
@SourceDebugExtension({"SMAP\nModuleAccessAbilityImp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleAccessAbilityImp.kt\ncom/oplus/gallery/abilities/moduleaccess/ModuleAccessAbilityImp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
/* loaded from: classes6.dex */
public final class t3d extends fl implements pda {
    public final Lazy b = LazyKt.lazy(e.INSTANCE);
    public final Lazy c = LazyKt.lazy(d.INSTANCE);
    public final t3d d = this;

    /* compiled from: ModuleAccessAbilityImp.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $topic;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$topic = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clearStickyRecord] clear sticky record. topic: " + this.$topic;
        }
    }

    /* compiled from: ModuleAccessAbilityImp.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $topic;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$topic = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[registerCallback] topic already registered: ["), this.$topic, "].");
        }
    }

    /* compiled from: ModuleAccessAbilityImp.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $topic;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.$topic = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[registerCallback] callback registered. topic: " + this.$topic;
        }
    }

    /* compiled from: ModuleAccessAbilityImp.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<ConcurrentHashMap<String, Bundle>> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, Bundle> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: ModuleAccessAbilityImp.kt */
    /* loaded from: classes6.dex */
    public static final class e extends Lambda implements Function0<ConcurrentHashMap<String, Function1<? super Bundle, ? extends Bundle>>> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        /* Return type fixed from 'java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlin.jvm.functions.Function1<android.os.Bundle, android.os.Bundle>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, Function1<? super Bundle, ? extends Bundle>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: ModuleAccessAbilityImp.kt */
    /* loaded from: classes6.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ String $topic;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.$topic = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[unregisterCallback] callback unregistered. topic: " + this.$topic;
        }
    }

    @Override // com.oplus.aiunit.vision.pda
    public final Boolean K0(String str, boolean z, boolean z2, Function1<? super Bundle, Bundle> function1) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Lazy lazy = this.b;
        if (z2 || !((Map) lazy.getValue()).containsKey(str)) {
            ((Map) lazy.getValue()).put(str, function1);
            if (z && (bundle = (Bundle) ((Map) this.c.getValue()).get(str)) != null) {
                function1.invoke(bundle);
            }
            kg8.c("ModuleAccessAbilityImp", 3, new c(str));
            return Boolean.TRUE;
        }
        kg8.H("ModuleAccessAbilityImp", 5, new b(str));
        return Boolean.FALSE;
    }

    @Override // com.oplus.aiunit.vision.pda
    public final void K7(String str) {
        Intrinsics.checkNotNullParameter(str, "topic");
        ((Map) this.c.getValue()).remove(str);
        kg8.c("ModuleAccessAbilityImp", 3, new a(str));
    }

    @Override // com.oplus.aiunit.vision.pda
    public final Bundle c3(String str, Bundle bundle, boolean z) {
        Bundle bundle2;
        Intrinsics.checkNotNullParameter(str, "topic");
        if (z) {
            Lazy lazy = this.c;
            if (bundle != null) {
                ((Map) lazy.getValue()).put(str, bundle);
            } else {
                ((Map) lazy.getValue()).remove(str);
            }
        }
        Function1 function1 = (Function1) ((Map) this.b.getValue()).get(str);
        if (function1 != null && (bundle2 = (Bundle) function1.invoke(bundle)) != null) {
            return bundle2;
        }
        kg8.H("ModuleAccessAbilityImp", 3, new u3d(str));
        return null;
    }

    @Override // com.oplus.aiunit.vision.pda
    public final void k2(String str) {
        Intrinsics.checkNotNullParameter(str, "topic");
        ((Map) this.b.getValue()).remove(str);
        kg8.c("ModuleAccessAbilityImp", 3, new f(str));
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        ((Map) this.b.getValue()).clear();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
