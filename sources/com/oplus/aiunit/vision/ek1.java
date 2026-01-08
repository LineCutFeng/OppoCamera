package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.heytap.baselib.database.TapDatabase;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: BalanceEventDaoImpl.kt */
/* loaded from: classes11.dex */
public final class ek1 implements dk1 {

    /* renamed from: a  reason: collision with root package name */
    public final long f3718a;
    public final TapDatabase b;

    /* compiled from: BalanceEventDaoImpl.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function2<Long, Integer, Unit> {
        final /* synthetic */ ek1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ek1 ek1) {
            super(2);
            this.this$0 = ek1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
            invoke(l.longValue(), num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j, int i) {
            Object obj;
            i0c.b(tmm.f10424a, "TrackBalance", tmc.a(new StringBuilder("appId=["), this.this$0.f3718a, "] start clean overdue balance data..."), null, 12);
            try {
                Result.Companion companion = Result.Companion;
                TapDatabase tapDatabase = this.this$0.b;
                StringBuilder sb = new StringBuilder("DELETE FROM balance_completeness WHERE event_time<");
                long j2 = j - 604800000;
                sb.append(j2);
                tapDatabase.d(sb.toString());
                TapDatabase tapDatabase2 = this.this$0.b;
                tapDatabase2.d("DELETE FROM balance_realtime_completeness WHERE event_time<" + j2);
                TapDatabase tapDatabase3 = this.this$0.b;
                tapDatabase3.d("DELETE FROM balance_hash_completeness WHERE event_time<" + j2);
                i0c i0c = tmm.f10424a;
                i0c.b(i0c, "TrackBalance", "appId=[" + this.this$0.f3718a + "] clean overdue balance data success", null, 12);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r11 = Result.m102exceptionOrNullimpl(obj);
            if (r11 != null) {
                i0c i0c2 = tmm.f10424a;
                i0c.d(i0c2, "TrackBalance", "appId=[" + this.this$0.f3718a + "] clean overdue balance data exception:" + r11, null, 12);
            }
        }
    }

    /* compiled from: BalanceEventDaoImpl.kt */
    /* loaded from: classes11.dex */
    public static final class b implements h8a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Ref.ObjectRef f3719a;

        public b(Ref.ObjectRef objectRef) {
            this.f3719a = objectRef;
        }

        /* JADX WARN: Type inference failed for: r11v1, types: [T, java.util.ArrayList] */
        @Override // com.oplus.aiunit.vision.h8a
        public final void a(TapDatabase.b bVar) {
            Intrinsics.checkParameterIsNotNull(bVar, "db");
            ArrayList d = bVar.d(new xai("sequence_id=0 OR sequence_id IS NULL", null, null, null, 251), BalanceCompleteness.class);
            if (d != null) {
                Iterator it = d.iterator();
                while (it.hasNext()) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("sequence_id", UUID.randomUUID().toString());
                    bVar.e(contentValues, "event_time=" + ((BalanceCompleteness) it.next()).getEventTime() + " AND (sequence_id=0 OR sequence_id IS NULL)", BalanceCompleteness.class);
                }
            }
            this.f3719a.element = bVar.d(new xai("sequence_id!=0 AND sequence_id IS NOT NULL", null, null, null, 251), BalanceCompleteness.class);
        }
    }

    /* compiled from: BalanceEventDaoImpl.kt */
    /* loaded from: classes11.dex */
    public static final class c implements h8a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Ref.ObjectRef f3720a;

        public c(Ref.ObjectRef objectRef) {
            this.f3720a = objectRef;
        }

        /* JADX WARN: Type inference failed for: r11v1, types: [T, java.util.ArrayList] */
        @Override // com.oplus.aiunit.vision.h8a
        public final void a(TapDatabase.b bVar) {
            Intrinsics.checkParameterIsNotNull(bVar, "db");
            ArrayList d = bVar.d(new xai("sequence_id=0 OR sequence_id IS NULL", null, null, null, 251), BalanceHashCompleteness.class);
            if (d != null) {
                Iterator it = d.iterator();
                while (it.hasNext()) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("sequence_id", UUID.randomUUID().toString());
                    bVar.e(contentValues, "event_time=" + ((BalanceHashCompleteness) it.next()).getEventTime() + " AND (sequence_id=0 OR sequence_id IS NULL)", BalanceHashCompleteness.class);
                }
            }
            this.f3720a.element = bVar.d(new xai("sequence_id!=0 AND sequence_id IS NOT NULL", null, null, null, 251), BalanceHashCompleteness.class);
        }
    }

    /* compiled from: BalanceEventDaoImpl.kt */
    /* loaded from: classes11.dex */
    public static final class d implements h8a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Ref.ObjectRef f3721a;

        public d(Ref.ObjectRef objectRef) {
            this.f3721a = objectRef;
        }

        /* JADX WARN: Type inference failed for: r11v1, types: [T, java.util.ArrayList] */
        @Override // com.oplus.aiunit.vision.h8a
        public final void a(TapDatabase.b bVar) {
            Intrinsics.checkParameterIsNotNull(bVar, "db");
            ArrayList d = bVar.d(new xai("sequence_id=0 OR sequence_id IS NULL", null, null, null, 251), BalanceRealtimeCompleteness.class);
            if (d != null) {
                Iterator it = d.iterator();
                while (it.hasNext()) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("sequence_id", UUID.randomUUID().toString());
                    bVar.e(contentValues, "event_time=" + ((BalanceRealtimeCompleteness) it.next()).getEventTime() + " AND (sequence_id=0 OR sequence_id IS NULL)", BalanceRealtimeCompleteness.class);
                }
            }
            this.f3721a.element = bVar.d(new xai("sequence_id!=0 AND sequence_id IS NOT NULL", null, null, null, 251), BalanceRealtimeCompleteness.class);
        }
    }

    public ek1(long j, TapDatabase tapDatabase) {
        Intrinsics.checkParameterIsNotNull(tapDatabase, "database");
        this.f3718a = j;
        this.b = tapDatabase;
    }

    @Override // com.oplus.aiunit.vision.dk1
    public final void a(int i, long j, long j2) {
        this.b.c(new gk1(this, j, i, j2));
    }

    @Override // com.oplus.aiunit.vision.dk1
    public final void b(int i, long j, long j2) {
        this.b.c(new fk1(this, j, i, j2));
    }

    @Override // com.oplus.aiunit.vision.dk1
    public final void c() {
        bnd.e.b(new a(this));
    }

    @Override // com.oplus.aiunit.vision.dk1
    public final List<BalanceRealtimeCompleteness> d() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        this.b.c(new d(objectRef));
        return (List) objectRef.element;
    }

    @Override // com.oplus.aiunit.vision.dk1
    public final void e(List<? extends h4a> list) {
        Object obj;
        long j = this.f3718a;
        if (list != null) {
            for (h4a h4a : list) {
                try {
                    Result.Companion companion = Result.Companion;
                    TapDatabase tapDatabase = this.b;
                    tapDatabase.b(h4a.getClass(), "event_time=" + h4a.getEventTime() + " AND sequence_id='" + h4a.getSequenceId() + '\'');
                    obj = Result.m99constructorimpl(0);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r6 = Result.m102exceptionOrNullimpl(obj);
                if (r6 != null) {
                    i0c i0c = tmm.f10424a;
                    i0c.d(i0c, "TrackBalance", "appId=[" + j + "] remove exception:" + r6, null, 12);
                }
            }
        }
        i0c.b(tmm.f10424a, "TrackBalance", lp6.a("appId=[", j, "] remove success"), null, 12);
    }

    @Override // com.oplus.aiunit.vision.dk1
    public final List<BalanceHashCompleteness> f() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        this.b.c(new c(objectRef));
        return (List) objectRef.element;
    }

    @Override // com.oplus.aiunit.vision.dk1
    public final List<BalanceCompleteness> g() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        this.b.c(new b(objectRef));
        return (List) objectRef.element;
    }
}
