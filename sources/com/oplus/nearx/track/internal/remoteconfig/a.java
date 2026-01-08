package com.oplus.nearx.track.internal.remoteconfig;

import com.heytap.nearx.cloudconfig.AreaHostEntity;
import com.heytap.nearx.cloudconfig.AreaHostService;
import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import com.heytap.nearx.cloudconfig.observable.Observable;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.oplus.aiunit.vision.d21;
import com.oplus.aiunit.vision.e21;
import com.oplus.aiunit.vision.e79;
import com.oplus.aiunit.vision.f21;
import com.oplus.aiunit.vision.f79;
import com.oplus.aiunit.vision.g21;
import com.oplus.aiunit.vision.glm;
import com.oplus.aiunit.vision.i0c;
import com.oplus.aiunit.vision.l79;
import com.oplus.aiunit.vision.l8k;
import com.oplus.aiunit.vision.m79;
import com.oplus.aiunit.vision.opi;
import com.oplus.aiunit.vision.ppi;
import com.oplus.aiunit.vision.rja;
import com.oplus.aiunit.vision.tmc;
import com.oplus.aiunit.vision.tmm;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigFlexibleEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventBlackEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.random.Random;

/* compiled from: RemoteAppConfigManager.kt */
/* loaded from: classes11.dex */
public final class a implements rja {
    public l79 b;
    public d21 c;
    public opi e;
    public final long f;

    /* renamed from: a  reason: collision with root package name */
    public final e79 f15941a = new e79();
    public long d = l();

    /* compiled from: RemoteAppConfigManager.kt */
    /* renamed from: com.oplus.nearx.track.internal.remoteconfig.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public static final class C1052a extends Lambda implements Function1<List<? extends AreaHostEntity>, Unit> {
        final /* synthetic */ boolean $isTest$inlined;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C1052a(a aVar, boolean z) {
            super(1);
            this.this$0 = aVar;
            this.$isTest$inlined = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends AreaHostEntity> list) {
            invoke((List<AreaHostEntity>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<AreaHostEntity> list) {
            Intrinsics.checkParameterIsNotNull(list, AreaHostServiceKt.AREA_HOST);
            i0c i0c = tmm.f10424a;
            i0c.b(i0c, "RemoteConfigManager", "appId=[" + this.this$0.f + "] isTestDevice=[" + this.$isTest$inlined + "] query appConfig success... globalDomain result: " + list, null, 12);
            e79 e79 = this.this$0.f15941a;
            e79.getClass();
            Intrinsics.checkParameterIsNotNull(list, "value");
            for (AreaHostEntity areaHostEntity : list) {
                String tag = areaHostEntity.getTag();
                int hashCode = tag.hashCode();
                if (hashCode != 65779) {
                    if (hashCode == 2570902 && tag.equals("TECH")) {
                        e79.d = areaHostEntity.getHost();
                    }
                    i0c.d(tmm.f10424a, "AppGlobalCloudConfig", "globalDomain tag not in [BIZ,TECH]", null, 12);
                } else if (tag.equals("BIZ")) {
                    e79.c = areaHostEntity.getHost();
                } else {
                    i0c.d(tmm.f10424a, "AppGlobalCloudConfig", "globalDomain tag not in [BIZ,TECH]", null, 12);
                }
            }
            e79.e = list;
        }
    }

    /* compiled from: RemoteAppConfigManager.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function1<AppConfigEntity, Unit> {
        final /* synthetic */ boolean $isTest$inlined;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, boolean z) {
            super(1);
            this.this$0 = aVar;
            this.$isTest$inlined = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppConfigEntity appConfigEntity) {
            invoke(appConfigEntity);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:119:0x0348  */
        /* JADX WARNING: Removed duplicated region for block: B:126:0x0392  */
        /* JADX WARNING: Removed duplicated region for block: B:130:0x03aa  */
        /* JADX WARNING: Removed duplicated region for block: B:134:0x03ba  */
        /* JADX WARNING: Removed duplicated region for block: B:150:0x0499  */
        /* JADX WARNING: Removed duplicated region for block: B:78:0x025a  */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x0269  */
        /* JADX WARNING: Removed duplicated region for block: B:83:0x0281  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigEntity r22) {
            /*
            // Method dump skipped, instructions count: 1229
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.nearx.track.internal.remoteconfig.a.b.invoke(com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigEntity):void");
        }
    }

    /* compiled from: RemoteAppConfigManager.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function1<AppConfigFlexibleEntity, Unit> {
        final /* synthetic */ boolean $isTest$inlined;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar, boolean z) {
            super(1);
            this.this$0 = aVar;
            this.$isTest$inlined = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppConfigFlexibleEntity appConfigFlexibleEntity) {
            invoke(appConfigFlexibleEntity);
            return Unit.INSTANCE;
        }

        public final void invoke(AppConfigFlexibleEntity appConfigFlexibleEntity) {
            d21 d21;
            Intrinsics.checkParameterIsNotNull(appConfigFlexibleEntity, "appConfigFlexibleEntity");
            i0c i0c = tmm.f10424a;
            i0c.b(i0c, "RemoteConfigManager", "appId=[" + this.this$0.f + "] isTestDevice=[" + this.$isTest$inlined + "] query appConfigFlexibleEntity success... appConfigFlexibleEntity result: " + appConfigFlexibleEntity, null, 12);
            e79 e79 = this.this$0.f15941a;
            e79.getClass();
            Intrinsics.checkParameterIsNotNull(appConfigFlexibleEntity, "<set-?>");
            e79.b = appConfigFlexibleEntity;
            if (!appConfigFlexibleEntity.getEnableUploadTrack() && (d21 = this.this$0.c) != null) {
                d21.a();
            }
        }
    }

    /* compiled from: RemoteAppConfigManager.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function1<List<? extends EventRuleEntity>, Unit> {
        final /* synthetic */ boolean $isTest$inlined;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar, boolean z) {
            super(1);
            this.this$0 = aVar;
            this.$isTest$inlined = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends EventRuleEntity> list) {
            invoke((List<EventRuleEntity>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<EventRuleEntity> list) {
            Intrinsics.checkParameterIsNotNull(list, "result");
            e79 e79 = this.this$0.f15941a;
            e79.getClass();
            Intrinsics.checkParameterIsNotNull(list, "eventRuleList");
            if (!list.isEmpty()) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                for (EventRuleEntity eventRuleEntity : list) {
                    concurrentHashMap.put(eventRuleEntity.getEventType() + '_' + eventRuleEntity.getEventId(), eventRuleEntity);
                }
                e79.f = concurrentHashMap;
            }
            d21 d21 = this.this$0.c;
            Pair<String, Integer> e = d21 != null ? d21.e() : null;
            glm.b bVar = glm.v;
            long j = this.this$0.f;
            bVar.getClass();
            if (glm.b.a(j).c && (e == null || e.getSecond().intValue() != 0)) {
                glm.b.a(this.this$0.f).c = false;
                l8k.c(this.this$0.f).a(false);
            }
            opi opi = this.this$0.e;
            if (opi != null) {
                opi.b();
            }
            i0c i0c = tmm.f10424a;
            i0c.b(i0c, "RemoteConfigManager", "appId=[" + this.this$0.f + "] isTestDevice=[" + this.$isTest$inlined + "] query appConfig success... eventRule result: " + list, null, 12);
        }
    }

    /* compiled from: RemoteAppConfigManager.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ boolean $isTest$inlined;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(a aVar, boolean z) {
            super(1);
            this.this$0 = aVar;
            this.$isTest$inlined = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke(th);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th) {
            Intrinsics.checkParameterIsNotNull(th, "error");
            a aVar = this.this$0;
            opi opi = aVar.e;
            if (opi != null) {
                opi.a(aVar.f);
            }
            i0c i0c = tmm.f10424a;
            i0c.b(i0c, "RemoteConfigManager", "appId=[" + this.this$0.f + "] isTestDevice=[" + this.$isTest$inlined + "] eventRule subscribe error: " + th.getMessage(), null, 12);
        }
    }

    /* compiled from: RemoteAppConfigManager.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function1<List<? extends EventBlackEntity>, Unit> {
        final /* synthetic */ boolean $isTest$inlined;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(a aVar, boolean z) {
            super(1);
            this.this$0 = aVar;
            this.$isTest$inlined = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends EventBlackEntity> list) {
            invoke((List<EventBlackEntity>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<EventBlackEntity> list) {
            Intrinsics.checkParameterIsNotNull(list, "result");
            e79 e79 = this.this$0.f15941a;
            e79.getClass();
            Intrinsics.checkParameterIsNotNull(list, "blackEventList");
            if (!list.isEmpty()) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                for (EventBlackEntity eventBlackEntity : list) {
                    concurrentHashMap.put(eventBlackEntity.getEventType() + '_' + eventBlackEntity.getEventId(), eventBlackEntity);
                }
                e79.g = concurrentHashMap;
            }
            i0c i0c = tmm.f10424a;
            i0c.b(i0c, "RemoteConfigManager", "appId=[" + this.this$0.f + "] isTestDevice=[" + this.$isTest$inlined + "] query appConfig success... blackEventRule result: " + list, null, 12);
        }
    }

    public a(long j) {
        this.f = j;
    }

    @Override // com.oplus.aiunit.vision.rja
    public final boolean a() {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.f);
        sb.append("] getBalanceSwitch: ");
        e79 e79 = this.f15941a;
        sb.append(e79.f3570a.getBalanceSwitch());
        i0c.b(i0c, "RemoteConfigManager", sb.toString(), null, 12);
        return e79.f3570a.getBalanceSwitch();
    }

    @Override // com.oplus.aiunit.vision.rja
    public final long b() {
        i0c i0c = tmm.f10424a;
        i0c.b(i0c, "RemoteConfigManager", "appId=[" + this.f + "] getHashUploadIntervalTime: " + this.d, null, 12);
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.rja
    public final String c() {
        return this.f15941a.d;
    }

    @Override // com.oplus.aiunit.vision.rja
    public final long d() {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.f);
        sb.append("] getUploadIntervalTime: ");
        e79 e79 = this.f15941a;
        sb.append(e79.f3570a.getUploadIntervalTime());
        i0c.b(i0c, "RemoteConfigManager", sb.toString(), null, 12);
        return e79.f3570a.getUploadIntervalTime();
    }

    @Override // com.oplus.aiunit.vision.rja
    public final long e() {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.f);
        sb.append("] getBalanceHeaderSwitch: ");
        e79 e79 = this.f15941a;
        sb.append(e79.f3570a.getBalanceHeadSwitch());
        i0c.b(i0c, "RemoteConfigManager", sb.toString(), null, 12);
        return e79.f3570a.getBalanceHeadSwitch();
    }

    @Override // com.oplus.aiunit.vision.rja
    public final String f() {
        return this.f15941a.c;
    }

    @Override // com.oplus.aiunit.vision.rja
    public final long g() {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.f);
        sb.append("] getBalanceFlushIntervalTime: ");
        e79 e79 = this.f15941a;
        sb.append(e79.f3570a.getBalanceFlushIntervalTime());
        i0c.b(i0c, "RemoteConfigManager", sb.toString(), null, 12);
        return e79.f3570a.getBalanceFlushIntervalTime();
    }

    @Override // com.oplus.aiunit.vision.rja
    public final int h() {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.f);
        sb.append("] getUploadIntervalCount: ");
        e79 e79 = this.f15941a;
        sb.append(e79.f3570a.getUploadIntervalCount());
        i0c.b(i0c, "RemoteConfigManager", sb.toString(), null, 12);
        return e79.f3570a.getUploadIntervalCount();
    }

    @Override // com.oplus.aiunit.vision.rja
    public final boolean i() {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.f);
        sb.append("] enableUploadTrack: ");
        e79 e79 = this.f15941a;
        sb.append(e79.b.getEnableUploadTrack());
        i0c.b(i0c, "RemoteConfigManager", sb.toString(), null, 12);
        return e79.b.getEnableUploadTrack();
    }

    @Override // com.oplus.aiunit.vision.rja
    public final int j() {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.f);
        sb.append("] getHashUploadIntervalCount: ");
        e79 e79 = this.f15941a;
        sb.append(e79.f3570a.getHashUploadIntervalCount());
        i0c.b(i0c, "RemoteConfigManager", sb.toString(), null, 12);
        return e79.f3570a.getHashUploadIntervalCount();
    }

    public final boolean k() {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.f);
        sb.append("] getDisableNetConnectedFlush: ");
        e79 e79 = this.f15941a;
        sb.append(e79.f3570a.getDisableNetConnectedFlush());
        i0c.b(i0c, "RemoteConfigManager", sb.toString(), null, 12);
        return e79.f3570a.getDisableNetConnectedFlush();
    }

    public final long l() {
        e79 e79 = this.f15941a;
        long hashTimeFrom = e79.f3570a.getHashTimeFrom();
        long hashTimeUntil = e79.f3570a.getHashTimeUntil();
        if (hashTimeFrom <= hashTimeUntil) {
            return Random.Default.nextLong(hashTimeFrom, hashTimeUntil + 1);
        }
        return Random.Default.nextLong(hashTimeUntil, hashTimeFrom);
    }

    public final void m(boolean z) {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        long j = this.f;
        sb.append(j);
        sb.append("] init appConfig starting... isTestDevice=[");
        sb.append(z);
        sb.append(']');
        i0c.b(i0c, "RemoteConfigManager", sb.toString(), null, 12);
        l79 l79 = new l79(j, z);
        C1052a aVar = new C1052a(this, z);
        Intrinsics.checkParameterIsNotNull(aVar, "subscriber");
        Observable observeHosts$default = AreaHostService.DefaultImpls.observeHosts$default((AreaHostService) l79.d().create(AreaHostService.class, l79.g, 1), null, 1, null);
        Scheduler.Companion companion = Scheduler.Companion;
        l79.f = observeHosts$default.subscribeOn(companion.io()).subscribe(aVar, m79.INSTANCE);
        this.b = l79;
        d21 d21 = new d21(j, z);
        b bVar = new b(this, z);
        Intrinsics.checkParameterIsNotNull(bVar, "subscriber");
        d21.j = d21.d().from(d21.f).defaultValue(new AppConfigEntity(0, 0, false, 0, false, 0, null, 0, 0, 0, 0, false, false, 8191, null)).observable(AppConfigEntity.class).subscribeOn(companion.io()).subscribe(bVar, e21.INSTANCE);
        c cVar = new c(this, z);
        Intrinsics.checkParameterIsNotNull(cVar, "subscriber");
        d21.k = d21.d().from(d21.g).defaultValue(new AppConfigFlexibleEntity(false, 1, null)).observable(AppConfigFlexibleEntity.class).subscribeOn(companion.io()).subscribe(cVar, f21.INSTANCE);
        d dVar = new d(this, z);
        e eVar = new e(this, z);
        Intrinsics.checkParameterIsNotNull(dVar, "subscriber");
        Intrinsics.checkParameterIsNotNull(eVar, "error");
        d21.m = d21.d().from(d21.i).defaultValue(CollectionsKt.emptyList()).observableList(EventRuleEntity.class).subscribeOn(companion.io()).subscribe(dVar, eVar);
        f fVar = new f(this, z);
        Intrinsics.checkParameterIsNotNull(fVar, "subscriber");
        d21.l = d21.d().from(d21.h).defaultValue(CollectionsKt.emptyList()).observableList(EventBlackEntity.class).subscribeOn(companion.io()).subscribe(fVar, g21.INSTANCE);
        this.c = d21;
        Pair<String, Integer> e2 = d21.e();
        if (e2 != null && e2.getSecond().intValue() == 0) {
            l8k.c(j).a(true);
        }
        glm.v.getClass();
        glm.b.a(j).c = l8k.c(j).c();
    }

    public final void n(int i, String str) {
        Intrinsics.checkParameterIsNotNull(str, "productId");
        i0c.b(tmm.f10424a, "RemoteConfigManager", tmc.a(new StringBuilder("appId=["), this.f, "] ===notifyUpdate==="), null, 12);
        String str2 = ppi.f8603a;
        Intrinsics.checkParameterIsNotNull(str, "productId");
        i0c.b(tmm.f10424a, "RemoteGlobalConfigManager", "notifyUpdate globalConfig...", null, 12);
        f79 f79 = ppi.d;
        if (f79 != null) {
            f79.f(i, str);
        }
        l79 l79 = this.b;
        if (l79 != null) {
            l79.f(i, str);
        }
        d21 d21 = this.c;
        if (d21 != null) {
            d21.f(i, str);
        }
    }
}
