package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.baselib.database.TapDatabase;
import com.heytap.nearx.cloudconfig.util.LogUtils;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashWifi;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventRealTime;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventWifi;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: TrackDbManager.kt */
/* loaded from: classes11.dex */
public final class cmm {
    public static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(cmm.class), "dbName", "getDbName()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(cmm.class), "trackDataDao", "getTrackDataDao()Lcom/oplus/nearx/track/internal/storage/db/app/track/dao/TrackEventDao;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(cmm.class), "balanceDataDao", "getBalanceDataDao()Lcom/oplus/nearx/track/internal/storage/db/app/balance/dao/BalanceEventDao;"))};
    public static final Class<? extends Object>[] i = {TrackEventAllNet.class, TrackEventWifi.class, TrackEventRealTime.class, TrackEventHashWifi.class, TrackEventHashAllNet.class, BalanceCompleteness.class, BalanceRealtimeCompleteness.class, BalanceHashCompleteness.class};
    public final Lazy b;
    public final TapDatabase c;
    public final File d;
    public final long g;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2903a = h79.e;
    public final Lazy e = LazyKt.lazy(new d(this));
    public final Lazy f = LazyKt.lazy(new b(this));

    /* compiled from: TrackDbManager.kt */
    /* loaded from: classes11.dex */
    public final class a extends os5 {
        @Override // com.oplus.aiunit.vision.os5
        public final void c(int i, int i2) {
            i0c.b(tmm.f10424a, "TrackDbManager", cfi.a("downgrade database from version ", i, " to ", i2), null, 12);
        }
    }

    /* compiled from: TrackDbManager.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<dk1> {
        final /* synthetic */ cmm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cmm cmm) {
            super(0);
            this.this$0 = cmm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dk1 invoke() {
            i0c i0c = tmm.f10424a;
            StringBuilder sb = new StringBuilder("appId=");
            sb.append(this.this$0.g);
            sb.append(", balanceDataDao isMainProcess=");
            h5i.d.getClass();
            sb.append(h5i.c());
            i0c.b(i0c, "TrackDbManager", sb.toString(), null, 12);
            cmm cmm = this.this$0;
            boolean z = cmm.f2903a;
            long j = cmm.g;
            if (z) {
                return new ek1(j, cmm.c);
            }
            return new hk1(j, h79.b());
        }
    }

    /* compiled from: TrackDbManager.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ cmm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(cmm cmm) {
            super(0);
            this.this$0 = cmm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            LogUtils logUtils = LogUtils.INSTANCE;
            StringBuilder sb = new StringBuilder("dbName: ");
            h5i.d.getClass();
            sb.append(h5i.c());
            sb.append(", ");
            sb.append(this.this$0.f2903a);
            LogUtils.d$default(logUtils, "TrackDbManager", sb.toString(), null, new Object[0], 4, null);
            if (h5i.c() || !this.this$0.f2903a) {
                return "track_sqlite_" + this.this$0.g;
            }
            String a2 = h5i.a();
            return "track_sqlite_" + a2 + '_' + this.this$0.g;
        }
    }

    /* compiled from: TrackDbManager.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<lmm> {
        final /* synthetic */ cmm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(cmm cmm) {
            super(0);
            this.this$0 = cmm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final lmm invoke() {
            i0c i0c = tmm.f10424a;
            StringBuilder sb = new StringBuilder("appId=");
            sb.append(this.this$0.g);
            sb.append(",  trackDataDao isMainProcess=");
            h5i.d.getClass();
            sb.append(h5i.c());
            i0c.b(i0c, "TrackDbManager", sb.toString(), null, 12);
            cmm cmm = this.this$0;
            boolean z = cmm.f2903a;
            long j = cmm.g;
            if (z) {
                return new mmm(j, cmm.c, cmm.d);
            }
            return new nmm(j, h79.b());
        }
    }

    public cmm(long j) {
        this.g = j;
        Lazy lazy = LazyKt.lazy(new c(this));
        this.b = lazy;
        Context b2 = h79.b();
        KProperty[] kPropertyArr = h;
        KProperty kProperty = kPropertyArr[0];
        TapDatabase tapDatabase = new TapDatabase(b2, new b75((String) lazy.getValue(), 5, i, new a()));
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("tapDatabase create in threadId=");
        Thread currentThread = Thread.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getId());
        i0c.b(i0c, "TrackDbManager", sb.toString(), null, 12);
        tapDatabase.b.setWriteAheadLoggingEnabled(false);
        this.c = tapDatabase;
        Context b3 = h79.b();
        KProperty kProperty2 = kPropertyArr[0];
        File databasePath = b3.getDatabasePath((String) lazy.getValue());
        Intrinsics.checkExpressionValueIsNotNull(databasePath, "GlobalConfigHelper.context.getDatabasePath(dbName)");
        this.d = databasePath;
    }

    public final dk1 a() {
        KProperty kProperty = h[2];
        return (dk1) this.f.getValue();
    }

    public final lmm b() {
        KProperty kProperty = h[1];
        return (lmm) this.e.getValue();
    }
}
