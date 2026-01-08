package com.oplus.appability.impl;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.a2a;
import com.oplus.aiunit.vision.aic;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.fk;
import com.oplus.aiunit.vision.fw5;
import com.oplus.aiunit.vision.gk;
import com.oplus.aiunit.vision.h8i;
import com.oplus.aiunit.vision.hk;
import com.oplus.aiunit.vision.i8i;
import com.oplus.aiunit.vision.ik;
import com.oplus.aiunit.vision.j6a;
import com.oplus.aiunit.vision.jn9;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.n3a;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.p01;
import com.oplus.aiunit.vision.q01;
import com.oplus.aiunit.vision.r01;
import com.oplus.aiunit.vision.tma;
import com.oplus.aiunit.vision.u01;
import com.oplus.aiunit.vision.v11;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppAbilityBrokerImpl.kt */
/* loaded from: classes7.dex */
public final class AppAbilityBrokerImpl implements n3a {

    /* renamed from: a  reason: collision with root package name */
    public final e f13227a;
    public final c b;
    public final d c;
    public final b d;
    public volatile LinkedHashMap e = new LinkedHashMap();
    public volatile LinkedHashMap f = new LinkedHashMap();
    public final LinkedHashMap g = new LinkedHashMap();
    public CountDownLatch h = new CountDownLatch(1);

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public static final class AbilityRecord implements a2a {

        /* renamed from: a  reason: collision with root package name */
        public final String f13228a;
        public final String b;
        public final Class<? extends AutoCloseable> c;
        public final Class<? extends m3a> d;
        public final tma e;
        public final j6a f;
        public final e.a g;
        public final AtomicInteger h;
        public m3a i;
        public final AtomicReference<AbilityState> j;
        public f k;
        public f l;

        /* compiled from: AppAbilityBrokerImpl.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/appability/impl/AppAbilityBrokerImpl$AbilityRecord$AbilityState;", "", "(Ljava/lang/String;I)V", "UNLOADED", "LOADING", "LOADED", "appabilitylib_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        /* loaded from: classes7.dex */
        public enum AbilityState {
            UNLOADED,
            LOADING,
            LOADED
        }

        public AbilityRecord() {
            throw null;
        }

        public AbilityRecord(String str, String str2, Class cls, Class cls2, tma tma, j6a j6a, e.a aVar, AtomicInteger atomicInteger) {
            AtomicReference<AbilityState> atomicReference = new AtomicReference<>(AbilityState.UNLOADED);
            Intrinsics.checkNotNullParameter(str, "domainAlias");
            Intrinsics.checkNotNullParameter(str2, "processName");
            Intrinsics.checkNotNullParameter(cls, "domainInterfaceClass");
            Intrinsics.checkNotNullParameter(cls2, "abilityInstanceClass");
            Intrinsics.checkNotNullParameter(tma, "abilityStartStrategy");
            Intrinsics.checkNotNullParameter(j6a, "abilityCloseStrategy");
            Intrinsics.checkNotNullParameter(aVar, "abilityZygote");
            Intrinsics.checkNotNullParameter(atomicInteger, "abilityRefCounter");
            Intrinsics.checkNotNullParameter(atomicReference, "abilityState");
            this.f13228a = str;
            this.b = str2;
            this.c = cls;
            this.d = cls2;
            this.e = tma;
            this.f = j6a;
            this.g = aVar;
            this.h = atomicInteger;
            this.i = null;
            this.j = atomicReference;
            this.k = null;
            this.l = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AbilityRecord)) {
                return false;
            }
            AbilityRecord abilityRecord = (AbilityRecord) obj;
            if (Intrinsics.areEqual(this.f13228a, abilityRecord.f13228a) && Intrinsics.areEqual(this.b, abilityRecord.b) && Intrinsics.areEqual(this.c, abilityRecord.c) && Intrinsics.areEqual(this.d, abilityRecord.d) && Intrinsics.areEqual(this.e, abilityRecord.e) && Intrinsics.areEqual(this.f, abilityRecord.f) && Intrinsics.areEqual(this.g, abilityRecord.g) && Intrinsics.areEqual(this.h, abilityRecord.h) && Intrinsics.areEqual(this.i, abilityRecord.i) && Intrinsics.areEqual(this.j, abilityRecord.j) && Intrinsics.areEqual(this.k, abilityRecord.k) && Intrinsics.areEqual(this.l, abilityRecord.l)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int b = nl.b(this.b, this.f13228a.hashCode() * 31, 31);
            int hashCode = this.d.hashCode();
            int hashCode2 = this.e.hashCode();
            int hashCode3 = this.f.hashCode();
            int hashCode4 = (this.h.hashCode() + ((this.g.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.c.hashCode() + b) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
            m3a m3a = this.i;
            int i3 = 0;
            if (m3a == null) {
                i = 0;
            } else {
                i = m3a.hashCode();
            }
            int hashCode5 = (this.j.hashCode() + ((hashCode4 + i) * 31)) * 31;
            f fVar = this.k;
            if (fVar == null) {
                i2 = 0;
            } else {
                i2 = fVar.hashCode();
            }
            int i4 = (hashCode5 + i2) * 31;
            f fVar2 = this.l;
            if (fVar2 != null) {
                i3 = fVar2.hashCode();
            }
            return i4 + i3;
        }

        public final String toString() {
            return "AbilityRecord(domainAlias=" + this.f13228a + ", processName=" + this.b + ", domainInterfaceClass=" + this.c + ", abilityInstanceClass=" + this.d + ", abilityStartStrategy=" + this.e + ", abilityCloseStrategy=" + this.f + ", abilityZygote=" + this.g + ", abilityRefCounter=" + this.h + ", abilityInstance=" + this.i + ", abilityState=" + this.j + ", loadTask=" + this.k + ", unloadTask=" + this.l + ')';
        }
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public final class a implements c.a {

        /* renamed from: a  reason: collision with root package name */
        public final AtomicBoolean f13229a = new AtomicBoolean(false);
        public final /* synthetic */ AppAbilityBrokerImpl b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(AppAbilityBrokerImpl appAbilityBrokerImpl) {
            Intrinsics.checkNotNullParameter(appAbilityBrokerImpl, "this$0");
            this.b = appAbilityBrokerImpl;
        }

        @Override // com.oplus.appability.impl.AppAbilityBrokerImpl.c.a
        public final void a(Class<? extends AutoCloseable> cls) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(cls, "interfaceClass");
            if (!this.f13229a.compareAndSet(false, true)) {
                String stringPlus = Intrinsics.stringPlus("[CloseWatcherImpl] redundant call close, check your code, interfaceClass=", cls);
                Function3<? super String, ? super Throwable, ? super Function0<String>, Unit> function3 = fk.f4172a;
                Intrinsics.checkNotNullParameter("AppAbilityBrokerImpl", TriggerEvent.NOTIFICATION_TAG);
                Intrinsics.checkNotNullParameter(stringPlus, NotificationCompat.CATEGORY_MESSAGE);
                fk.d.invoke("AppAbilityBrokerImpl", null, new gk(stringPlus));
                return;
            }
            AppAbilityBrokerImpl appAbilityBrokerImpl = this.b;
            Class[] clsArr = {cls};
            CountDownLatch countDownLatch = appAbilityBrokerImpl.h;
            if (countDownLatch != null) {
                countDownLatch.await();
            }
            LinkedHashMap linkedHashMap = appAbilityBrokerImpl.f;
            ArrayList arrayList = new ArrayList();
            AbilityRecord abilityRecord = (AbilityRecord) linkedHashMap.get(clsArr[0]);
            if (abilityRecord != null) {
                arrayList.add(abilityRecord);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((AbilityRecord) next).j.get() == AbilityRecord.AbilityState.LOADED) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((AbilityRecord) it2.next()).h.decrementAndGet();
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (((AbilityRecord) next2).h.get() <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList3.add(next2);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                AbilityRecord abilityRecord2 = (AbilityRecord) it4.next();
                f fVar = abilityRecord2.k;
                if (fVar != null) {
                    fVar.b.c.a(fVar.f13230a);
                }
                abilityRecord2.k = null;
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                AbilityRecord abilityRecord3 = (AbilityRecord) it5.next();
                f fVar2 = abilityRecord3.l;
                if (fVar2 != null) {
                    fVar2.b.c.a(fVar2.f13230a);
                }
                abilityRecord3.l = null;
            }
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                appAbilityBrokerImpl.g((AbilityRecord) it6.next());
            }
        }
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public interface b {
        boolean check();
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public interface c {

        /* compiled from: AppAbilityBrokerImpl.kt */
        /* loaded from: classes7.dex */
        public interface a {
            void a(Class<? extends AutoCloseable> cls);
        }

        AutoCloseable a(Class cls, AutoCloseable autoCloseable, a aVar);
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public interface d {
        void a(Runnable runnable);

        void b(long j, Runnable runnable);

        void schedule(Runnable runnable);
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public interface e {

        /* compiled from: AppAbilityBrokerImpl.kt */
        /* loaded from: classes7.dex */
        public interface a {
            m3a newInstance();
        }

        a get(Object obj);
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public final class f {

        /* renamed from: a  reason: collision with root package name */
        public final Runnable f13230a;
        public final /* synthetic */ AppAbilityBrokerImpl b;

        public f(AppAbilityBrokerImpl appAbilityBrokerImpl, Runnable runnable) {
            Intrinsics.checkNotNullParameter(appAbilityBrokerImpl, "this$0");
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.b = appAbilityBrokerImpl;
            this.f13230a = runnable;
        }

        public final void a(long j) {
            int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            Runnable runnable = this.f13230a;
            AppAbilityBrokerImpl appAbilityBrokerImpl = this.b;
            if (i > 0) {
                appAbilityBrokerImpl.c.b(j, runnable);
            } else {
                appAbilityBrokerImpl.c.schedule(runnable);
            }
        }
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ List<h8i> $publishConfigs;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(List<h8i> list) {
            super(0);
            this.$publishConfigs = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return Intrinsics.stringPlus("[doCheckPublishConfigValidityOrThrow]Publishing configs contain repeated abilityAlias and abilityInterfaceClass: ", this.$publishConfigs);
        }
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ List<h8i> $publishedAbilities;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(List<h8i> list) {
            super(0);
            this.$publishedAbilities = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return Intrinsics.stringPlus("[doCheckPublishConfigValidityOrThrow]Publishing configs contain published abilities: ", this.$publishedAbilities);
        }
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ List<h8i> $publishConfigs;
        final /* synthetic */ List<h8i> $validConfigs;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(List<h8i> list, List<h8i> list2) {
            super(0);
            this.$validConfigs = list;
            this.$publishConfigs = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[doCheckPublishConfigValidityOrThrow] validConfigs size = ");
            nd5.a(this.$validConfigs, sb, ", publishConfigs size = ");
            return dic.a(this.$publishConfigs, sb);
        }
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ m3a $ability;
        final /* synthetic */ AbilityRecord $abilityRecord;
        final /* synthetic */ AppAbilityBrokerImpl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(m3a m3a, AppAbilityBrokerImpl appAbilityBrokerImpl, AbilityRecord abilityRecord) {
            super(0);
            this.$ability = m3a;
            this.this$0 = appAbilityBrokerImpl;
            this.$abilityRecord = abilityRecord;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$ability.G0(this.this$0, this.$abilityRecord);
        }
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ AbilityRecord $abilityRecord;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(AbilityRecord abilityRecord) {
            super(0);
            this.$abilityRecord = abilityRecord;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return Intrinsics.stringPlus("[loadAbilitiesIfNeeded] load end, abilityRecord: ", this.$abilityRecord.f13228a);
        }
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public static final class l extends Lambda implements Function0<m3a> {
        final /* synthetic */ AbilityRecord $abilityRecord;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(AbilityRecord abilityRecord) {
            super(0);
            this.$abilityRecord = abilityRecord;
        }

        @Override // kotlin.jvm.functions.Function0
        public final m3a invoke() {
            return this.$abilityRecord.g.newInstance();
        }
    }

    /* compiled from: AppAbilityBrokerImpl.kt */
    /* loaded from: classes7.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ int $level;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i) {
            super(0);
            this.$level = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return Intrinsics.stringPlus("[requireTrimMemory] level: ", Integer.valueOf(this.$level));
        }
    }

    public AppAbilityBrokerImpl() {
        ik ikVar = new ik();
        hk hkVar = new hk();
        jn9 jn9 = new jn9();
        fw5 fw5 = new fw5();
        Intrinsics.checkNotNullParameter(ikVar, "zygoteFactory");
        Intrinsics.checkNotNullParameter(hkVar, "proxyFactory");
        Intrinsics.checkNotNullParameter(jn9, "workScheduler");
        Intrinsics.checkNotNullParameter(fw5, "isolatedProcessChecker");
        this.f13227a = ikVar;
        this.b = hkVar;
        this.c = jn9;
        this.d = fw5;
    }

    @Override // com.oplus.aiunit.vision.n3a
    public final synchronized void a(int i2) {
        m3a m3a;
        fk.a(new m(i2));
        ArrayList arrayList = new ArrayList();
        for (AbilityRecord abilityRecord : CollectionsKt.toList(this.f.values())) {
            if (abilityRecord == null) {
                m3a = null;
            } else {
                m3a = abilityRecord.i;
            }
            if (m3a != null) {
                arrayList.add(m3a);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((m3a) it.next()).onTrimMemory(i2);
        }
    }

    @Override // com.oplus.aiunit.vision.n3a
    public final synchronized void b(v11 v11) {
        Intrinsics.checkNotNullParameter(v11, "publishScope");
        fk.a(u01.INSTANCE);
        if (this.h == null) {
            this.h = new CountDownLatch(1);
        }
        if (!this.d.check()) {
            i8i i8i = new i8i(null);
            v11.invoke((v11) i8i);
            f(d(CollectionsKt.toList(i8i.f5391a)));
            CountDownLatch countDownLatch = this.h;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            this.h = null;
        } else {
            fk.b(q01.INSTANCE);
            throw new IllegalStateException("Only main process can publish abilities, isolated process is not permitted!");
        }
    }

    @Override // com.oplus.aiunit.vision.z1a
    public final <T extends AutoCloseable> T c(Class<? extends T> cls) {
        AutoCloseable autoCloseable;
        boolean z;
        Intrinsics.checkNotNullParameter(cls, "domainInterfaceClass");
        CountDownLatch countDownLatch = this.h;
        if (countDownLatch != null) {
            countDownLatch.await();
        }
        AbilityRecord abilityRecord = (AbilityRecord) this.f.get(cls);
        if (abilityRecord == null) {
            return null;
        }
        e(abilityRecord);
        m3a m3a = abilityRecord.i;
        if (m3a == null) {
            autoCloseable = null;
        } else {
            autoCloseable = m3a.n0();
        }
        if (autoCloseable == null) {
            return null;
        }
        if (!cls.isInstance(autoCloseable)) {
            fk.b(new r01(autoCloseable));
            return null;
        }
        T t = (T) this.b.a(cls, autoCloseable, new a(this));
        Class[] clsArr = {cls};
        CountDownLatch countDownLatch2 = this.h;
        if (countDownLatch2 != null) {
            countDownLatch2.await();
        }
        LinkedHashMap linkedHashMap = this.f;
        ArrayList arrayList = new ArrayList();
        AbilityRecord abilityRecord2 = (AbilityRecord) linkedHashMap.get(clsArr[0]);
        if (abilityRecord2 != null) {
            arrayList.add(abilityRecord2);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((AbilityRecord) next).j.get() == AbilityRecord.AbilityState.LOADED) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((AbilityRecord) it2.next()).h.incrementAndGet();
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            AbilityRecord abilityRecord3 = (AbilityRecord) it3.next();
            f fVar = abilityRecord3.k;
            if (fVar != null) {
                fVar.b.c.a(fVar.f13230a);
            }
            abilityRecord3.k = null;
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            AbilityRecord abilityRecord4 = (AbilityRecord) it4.next();
            f fVar2 = abilityRecord4.l;
            if (fVar2 != null) {
                fVar2.b.c.a(fVar2.f13230a);
            }
            abilityRecord4.l = null;
        }
        return t;
    }

    public final List<h8i> d(List<h8i> list) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((h8i) obj).f)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (hashSet2.add(((h8i) next).f4966a)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (((h8i) next2).f4966a.isInterface()) {
                arrayList3.add(next2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            if (AutoCloseable.class.isAssignableFrom(((h8i) next3).f4966a)) {
                arrayList4.add(next3);
            }
        }
        if (arrayList4.size() == list.size()) {
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = arrayList4.iterator();
            while (true) {
                boolean z = true;
                if (!it4.hasNext()) {
                    break;
                }
                Object next4 = it4.next();
                h8i h8i = (h8i) next4;
                if (!this.f.containsKey(h8i.f4966a) && !this.e.containsKey(h8i.f)) {
                    z = false;
                }
                if (z) {
                    arrayList5.add(next4);
                }
            }
            if (!(!arrayList5.isEmpty())) {
                List<h8i> minus = CollectionsKt.minus((Iterable) list, (Iterable) CollectionsKt.toSet(arrayList5));
                fk.a(new i(minus, list));
                return minus;
            }
            fk.b(new h(arrayList5));
            throw new IllegalArgumentException(Intrinsics.stringPlus("Publishing configs contain published abilities: ", arrayList5));
        }
        fk.b(new g(list));
        throw new IllegalArgumentException(Intrinsics.stringPlus("Publishing configs contain repeated abilityAlias and abilityInterfaceClass: ", list));
    }

    public final void e(AbilityRecord abilityRecord) {
        synchronized (abilityRecord) {
            if (abilityRecord.j.compareAndSet(AbilityRecord.AbilityState.UNLOADED, AbilityRecord.AbilityState.LOADING)) {
                m3a invoke = new l(abilityRecord).invoke();
                abilityRecord.i = invoke;
                new j(invoke, this, abilityRecord).invoke();
                abilityRecord.j.set(AbilityRecord.AbilityState.LOADED);
                fk.a(new k(abilityRecord));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void f(List<h8i> list) {
        AtomicInteger atomicInteger;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        List<h8i> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (h8i h8i : list2) {
            Object obj = h8i.c;
            if (obj == null && (obj = h8i.d) == null) {
                obj = h8i.b;
            }
            e.a aVar = this.f13227a.get(obj);
            m3a m3a = h8i.c;
            if (m3a == null) {
                atomicInteger = null;
            } else {
                LinkedHashMap linkedHashMap3 = this.g;
                Object obj2 = linkedHashMap3.get(m3a);
                if (obj2 == null) {
                    obj2 = new AtomicInteger();
                    linkedHashMap3.put(m3a, obj2);
                }
                atomicInteger = (AtomicInteger) obj2;
            }
            if (atomicInteger == null) {
                atomicInteger = new AtomicInteger();
            }
            arrayList.add(new AbilityRecord(h8i.f, h8i.e, h8i.f4966a, h8i.b, h8i.g, h8i.h, aVar, atomicInteger));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbilityRecord abilityRecord = (AbilityRecord) it.next();
            linkedHashMap.put(abilityRecord.c, abilityRecord);
            linkedHashMap2.put(abilityRecord.f13228a, abilityRecord.c);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbilityRecord abilityRecord2 = (AbilityRecord) it2.next();
            f fVar = new f(this, new p01(0, abilityRecord2, this));
            abilityRecord2.k = fVar;
            abilityRecord2.e.a(fVar);
        }
        linkedHashMap.putAll(this.f);
        linkedHashMap2.putAll(this.e);
        this.f = linkedHashMap;
        this.e = linkedHashMap2;
    }

    public final void g(AbilityRecord abilityRecord) {
        boolean z;
        synchronized (abilityRecord) {
            if (abilityRecord.j.get() == AbilityRecord.AbilityState.LOADED) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                f fVar = new f(this, new aic(2, abilityRecord, this));
                abilityRecord.l = fVar;
                abilityRecord.f.a(fVar);
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
