package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.common.collect.ImmutableSet;
import com.oplus.aiunit.vision.iq4;
import com.oplus.aiunit.vision.kcl;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ConfigAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nConfigAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/config/ConfigAbilityImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,351:1\n215#2,2:352\n215#2,2:354\n215#2,2:358\n1855#3,2:356\n1855#3,2:360\n*S KotlinDebug\n*F\n+ 1 ConfigAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/config/ConfigAbilityImpl\n*L\n263#1:352,2\n277#1:354,2\n307#1:358,2\n293#1:356,2\n322#1:360,2\n*E\n"})
/* loaded from: classes9.dex */
public final class zp4 extends fl implements m7a {
    public static boolean f;
    public final Context b;
    public final zp4 c = this;
    public final Lazy d = LazyKt.lazy(c.INSTANCE);
    public final Lazy e = LazyKt.lazy(new b(this));

    /* compiled from: ConfigAbilityImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.config.ConfigAbilityImpl$1", f = "ConfigAbilityImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ zp4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zp4 zp4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = zp4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                zp4 zp4 = this.this$0;
                synchronized (zp4) {
                    if (!zp4.f) {
                        qi8.b("ConfigAbilityImpl.configInitializerInit", new aq4(zp4));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ConfigAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<nq4> {
        final /* synthetic */ zp4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(zp4 zp4) {
            super(0);
            this.this$0 = zp4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final nq4 invoke() {
            Context context = this.this$0.b;
            return new nq4(context, new y6o(context), (ar4) this.this$0.d.getValue());
        }
    }

    /* compiled from: ConfigAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<ar4> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ar4 invoke() {
            return new ar4();
        }
    }

    public zp4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        synchronized (this) {
            if (!f) {
                qi8.b("ConfigAbilityImpl.configInitializerInit", new aq4(this));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.h7a
    public final String R6(String str, String str2) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(str, "configId");
        rq4 Y0 = Y0(str);
        mkd mkd = Y0.c;
        if (mkd == null || mkd.c != 4) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String str3 = null;
            try {
                Result.Companion companion = Result.Companion;
                ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
                str3 = kcl.a.a(this.b, this, Y0).a().c(Y0, str2);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.o("ConfigAbilityImpl", "getStringConfig failed:", r2);
            }
            return str3;
        }
        throw new IllegalAccessException("You called wrong api to read this config, data type not match");
    }

    @Override // com.oplus.aiunit.vision.h7a
    public final Object T1(iq4.a aVar, Object obj) {
        boolean z;
        Object obj2;
        Intrinsics.checkNotNullParameter("platform_codec_capability_query", "configId");
        Intrinsics.checkNotNullParameter(aVar, Constants.MessagerConstants.ARGS_KEY);
        rq4 Y0 = Y0("platform_codec_capability_query");
        mkd mkd = Y0.c;
        if (mkd == null || mkd.c != 5) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Object obj3 = null;
            try {
                Result.Companion companion = Result.Companion;
                ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
                obj3 = kcl.a.a(this.b, this, Y0).a().d(Y0, aVar, obj);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj2);
            if (r3 != null) {
                kg8.o("ConfigAbilityImpl", "getConfigWithArgs failed:", r3);
            }
            return obj3;
        }
        throw new IllegalAccessException("You called wrong api to read this config, data type not match");
    }

    public final rq4 Y0(String str) {
        ((ar4) this.d.getValue()).getClass();
        Intrinsics.checkNotNullParameter(str, "id");
        rq4 rq4 = ar4.b.get(str);
        if (rq4 != null) {
            return rq4;
        }
        throw new IllegalArgumentException("Your configId is invalid");
    }

    @Override // com.oplus.aiunit.vision.h7a
    public final void Y7(String str, l7a l7a) {
        Intrinsics.checkNotNullParameter(str, "configId");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        rq4 Y0 = Y0(str);
        ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
        kcl.a.a(this.b, this, Y0).a().a(Y0, l7a);
    }

    @Override // com.oplus.aiunit.vision.h7a
    public final boolean contains(String str) {
        Intrinsics.checkNotNullParameter(str, "configId");
        rq4 Y0 = Y0(str);
        ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
        return kcl.a.a(this.b, this, Y0).a().f(Y0);
    }

    @Override // com.oplus.aiunit.vision.m7a
    public final void d0(String str, String str2) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "configId");
        rq4 Y0 = Y0(str);
        mkd mkd = Y0.c;
        if (mkd == null || mkd.c != 4) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
            kcl.a.a(this.b, this, Y0).a().k(str2, Y0);
            return;
        }
        throw new IllegalAccessException("You called wrong api to write this config, data type not match");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0010, code lost:
        if (r0.c == 1) goto L_0x0014;
     */
    @Override // com.oplus.aiunit.vision.h7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Integer d4(int r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "configId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.oplus.aiunit.vision.rq4 r4 = r2.Y0(r4)
            com.oplus.aiunit.vision.mkd r0 = r4.c
            if (r0 == 0) goto L_0x0013
            int r0 = r0.c
            r1 = 1
            if (r0 != r1) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            r1 = 0
        L_0x0014:
            if (r1 == 0) goto L_0x0049
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0030
            java.util.concurrent.ConcurrentHashMap<int[], com.oplus.aiunit.vision.kcl> r1 = com.oplus.aiunit.vision.kcl.b     // Catch: all -> 0x0030
            android.content.Context r1 = r2.b     // Catch: all -> 0x0030
            com.oplus.aiunit.vision.kcl r2 = com.oplus.aiunit.vision.kcl.a.a(r1, r2, r4)     // Catch: all -> 0x0030
            com.oplus.aiunit.vision.hl r2 = r2.a()     // Catch: all -> 0x0030
            java.lang.Integer r0 = r2.i(r4, r3)     // Catch: all -> 0x0030
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0030
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x0030
            goto L_0x003b
        L_0x0030:
            r2 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
        L_0x003b:
            java.lang.Throwable r2 = kotlin.Result.m102exceptionOrNullimpl(r2)
            if (r2 == 0) goto L_0x0048
            java.lang.String r3 = "ConfigAbilityImpl"
            java.lang.String r4 = "getIntConfig failed:"
            com.oplus.aiunit.vision.kg8.o(r3, r4, r2)
        L_0x0048:
            return r0
        L_0x0049:
            java.lang.IllegalAccessException r2 = new java.lang.IllegalAccessException
            java.lang.String r3 = "You called wrong api to read this config, data type not match"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zp4.d4(int, java.lang.String):java.lang.Integer");
    }

    @Override // com.oplus.aiunit.vision.h7a
    public final void i8(String str, l7a l7a) {
        Intrinsics.checkNotNullParameter(str, "configId");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        rq4 Y0 = Y0(str);
        ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
        kcl.a.a(this.b, this, Y0).a().j(Y0, l7a);
    }

    @Override // com.oplus.aiunit.vision.h7a
    public final Boolean l6(String str, boolean z) {
        boolean z2;
        Object obj;
        Intrinsics.checkNotNullParameter(str, "configId");
        rq4 Y0 = Y0(str);
        mkd mkd = Y0.c;
        if (mkd == null || mkd.c != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            Boolean bool = null;
            try {
                Result.Companion companion = Result.Companion;
                ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
                bool = kcl.a.a(this.b, this, Y0).a().g(Y0, z);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.o("ConfigAbilityImpl", "getBooleanConfig failed:", r2);
            }
            return bool;
        }
        throw new IllegalAccessException("You called wrong api to read this config, data type not match");
    }

    @Override // com.oplus.aiunit.vision.m7a
    public final void m0(float f2, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "configId");
        rq4 Y0 = Y0(str);
        mkd mkd = Y0.c;
        if (mkd == null || mkd.c != 3) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
            kcl.a.a(this.b, this, Y0).a().k(Float.valueOf(f2), Y0);
            return;
        }
        throw new IllegalAccessException("You called wrong api to write this config, data type not match");
    }

    @Override // com.oplus.aiunit.vision.m7a
    public final void m6(Object obj, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "configId");
        rq4 Y0 = Y0(str);
        mkd mkd = Y0.c;
        if (mkd == null || mkd.c != 5) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
            kcl.a.a(this.b, this, Y0).a().k(obj, Y0);
            return;
        }
        throw new IllegalAccessException("You called wrong api to write this config, data type not match");
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.h7a
    public final Long n7(long j, String str) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(str, "configId");
        rq4 Y0 = Y0(str);
        mkd mkd = Y0.c;
        if (mkd == null || mkd.c != 2) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Long l = null;
            try {
                Result.Companion companion = Result.Companion;
                ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
                l = kcl.a.a(this.b, this, Y0).a().h(Y0, j);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.o("ConfigAbilityImpl", "getLongConfig failed:", r2);
            }
            return l;
        }
        throw new IllegalAccessException("You called wrong api to read this config, data type not match");
    }

    @Override // com.oplus.aiunit.vision.m7a
    public final void p6(long j, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "configId");
        rq4 Y0 = Y0(str);
        mkd mkd = Y0.c;
        if (mkd == null || mkd.c != 2) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
            kcl.a.a(this.b, this, Y0).a().k(Long.valueOf(j), Y0);
            return;
        }
        throw new IllegalAccessException("You called wrong api to write this config, data type not match");
    }

    @Override // com.oplus.aiunit.vision.m7a
    public final void q2(ImmutableSet immutableSet) {
        Object obj;
        Intrinsics.checkNotNullParameter(immutableSet, "configIds");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<E> it = immutableSet.iterator();
        while (it.hasNext()) {
            String b2 = Y0((String) it.next()).b();
            if (b2 != null) {
                linkedHashSet.add(b2);
            }
        }
        if (linkedHashSet.size() == 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<E> it2 = immutableSet.iterator();
            while (it2.hasNext()) {
                rq4 Y0 = Y0((String) it2.next());
                mkd mkd = Y0.c;
                if (mkd != null) {
                    int i = mkd.f7213a;
                    if (linkedHashMap.containsKey(Integer.valueOf(i))) {
                        Set set = (Set) linkedHashMap.get(Integer.valueOf(i));
                        if (set != null) {
                            obj = Boolean.valueOf(set.add(Y0));
                            continue;
                        } else {
                            obj = null;
                            continue;
                        }
                    } else {
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        linkedHashSet2.add(Y0);
                        linkedHashMap.put(Integer.valueOf(i), linkedHashSet2);
                        obj = Unit.INSTANCE;
                        continue;
                    }
                    if (obj == null) {
                    }
                }
                throw new IllegalArgumentException("Not yet supported config group request");
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Set<rq4> set2 = (Set) entry.getValue();
                for (rq4 rq4 : set2) {
                    ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
                    kcl.a.a(this.b, this, rq4).a().e(set2);
                }
            }
            return;
        }
        throw new IllegalArgumentException("Can't set configs which come from difference top function category");
    }

    @Override // com.oplus.aiunit.vision.h7a
    public final Object u0(Object obj, String str) {
        boolean z;
        Object obj2;
        Intrinsics.checkNotNullParameter(str, "configId");
        rq4 Y0 = Y0(str);
        mkd mkd = Y0.c;
        if (mkd == null || mkd.c != 5) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Object obj3 = null;
            try {
                Result.Companion companion = Result.Companion;
                ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
                obj3 = kcl.a.a(this.b, this, Y0).a().b(obj, Y0);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj2);
            if (r2 != null) {
                kg8.o("ConfigAbilityImpl", "getObjectConfig failed:", r2);
            }
            return obj3;
        }
        throw new IllegalAccessException("You called wrong api to read this config, data type not match");
    }

    @Override // com.oplus.aiunit.vision.m7a
    public final void w2(String str, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "configId");
        rq4 Y0 = Y0(str);
        mkd mkd = Y0.c;
        if (mkd == null || mkd.c != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
            kcl.a.a(this.b, this, Y0).a().k(Boolean.valueOf(z), Y0);
            return;
        }
        throw new IllegalAccessException("You called wrong api to write this config, data type not match");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0010, code lost:
        if (r0.c == 1) goto L_0x0014;
     */
    @Override // com.oplus.aiunit.vision.m7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z1(int r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "configId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.oplus.aiunit.vision.rq4 r4 = r2.Y0(r4)
            com.oplus.aiunit.vision.mkd r0 = r4.c
            if (r0 == 0) goto L_0x0013
            int r0 = r0.c
            r1 = 1
            if (r0 != r1) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            r1 = 0
        L_0x0014:
            if (r1 == 0) goto L_0x002a
            java.util.concurrent.ConcurrentHashMap<int[], com.oplus.aiunit.vision.kcl> r0 = com.oplus.aiunit.vision.kcl.b
            android.content.Context r0 = r2.b
            com.oplus.aiunit.vision.kcl r2 = com.oplus.aiunit.vision.kcl.a.a(r0, r2, r4)
            com.oplus.aiunit.vision.hl r2 = r2.a()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.k(r3, r4)
            return
        L_0x002a:
            java.lang.IllegalAccessException r2 = new java.lang.IllegalAccessException
            java.lang.String r3 = "You called wrong api to write this config, data type not match"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zp4.z1(int, java.lang.String):void");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
