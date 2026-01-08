package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.baselib.database.TapDatabase;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: TrackCommonDbManager.kt */
/* loaded from: classes11.dex */
public final class ylm {
    public static final String c;
    public static final Lazy d;
    public static final Lazy e;

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f12606a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ylm.class), "context", "getContext()Landroid/content/Context;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ylm.class), "commonDatabase", "getCommonDatabase()Lcom/heytap/baselib/database/TapDatabase;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ylm.class), "commonDao", "getCommonDao()Lcom/oplus/nearx/track/internal/storage/db/common/dao/TrackCommonDao;"))};
    public static final ylm f = new ylm();
    public static final Lazy b = LazyKt.lazy(d.INSTANCE);

    /* compiled from: TrackCommonDbManager.kt */
    /* loaded from: classes11.dex */
    public static final class a extends os5 {
        @Override // com.oplus.aiunit.vision.os5
        public final void c(int i, int i2) {
            i0c.b(tmm.f10424a, "TrackCommonDbManager", cfi.a("downgrade database from version ", i, " to ", i2), null, 12);
        }
    }

    /* compiled from: TrackCommonDbManager.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<vlm> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final vlm invoke() {
            if (h79.e) {
                ylm.f.getClass();
                KProperty kProperty = ylm.f12606a[1];
                return new wlm((TapDatabase) ylm.d.getValue());
            }
            ylm.f.getClass();
            KProperty kProperty2 = ylm.f12606a[0];
            return new xlm((Context) ylm.b.getValue());
        }
    }

    /* compiled from: TrackCommonDbManager.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<TapDatabase> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final TapDatabase invoke() {
            ylm.f.getClass();
            KProperty kProperty = ylm.f12606a[0];
            TapDatabase tapDatabase = new TapDatabase((Context) ylm.b.getValue(), new b75(ylm.c, 1, new Class[]{AppConfig.class, AppIds.class}, new a()));
            i0c i0c = tmm.f10424a;
            StringBuilder sb = new StringBuilder("tapDatabase create in threadId=");
            Thread currentThread = Thread.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getId());
            i0c.b(i0c, "TrackCommonDbManager", sb.toString(), null, 12);
            return tapDatabase;
        }
    }

    /* compiled from: TrackCommonDbManager.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<Context> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Context invoke() {
            return h79.b();
        }
    }

    static {
        String str;
        h5i.d.getClass();
        if (h5i.c() || !h79.e) {
            str = "track_sqlite_common";
        } else {
            str = lda.b("track_sqlite_common_", h5i.a());
        }
        c = str;
        d = LazyKt.lazy(c.INSTANCE);
        e = LazyKt.lazy(b.INSTANCE);
    }

    public static vlm a() {
        KProperty kProperty = f12606a[2];
        return (vlm) e.getValue();
    }
}
