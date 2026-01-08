package com.oplus.aiunit.vision;

import com.heytap.baselib.database.ITapDatabase$InsertType;
import com.heytap.baselib.database.TapDatabase;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BalanceEventDaoImpl.kt */
/* loaded from: classes11.dex */
public final class fk1 implements h8a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ek1 f4174a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;

    public fk1(ek1 ek1, long j, int i, long j2) {
        this.f4174a = ek1;
        this.b = j;
        this.c = i;
        this.d = j2;
    }

    @Override // com.oplus.aiunit.vision.h8a
    public final void a(TapDatabase.b bVar) {
        Object obj;
        Class cls;
        boolean z;
        long j;
        Object obj2;
        ek1 ek1 = this.f4174a;
        long j2 = this.b;
        int i = this.c;
        Intrinsics.checkParameterIsNotNull(bVar, "db");
        try {
            Result.Companion companion = Result.Companion;
            xai xai = new xai("event_time=" + j2 + " AND sequence_id=0", null, null, null, 251);
            UploadType uploadType = UploadType.REALTIME;
            if (i == uploadType.value()) {
                cls = BalanceRealtimeCompleteness.class;
            } else if (i == UploadType.HASH.value()) {
                cls = BalanceHashCompleteness.class;
            } else {
                cls = BalanceCompleteness.class;
            }
            ArrayList d = bVar.d(xai, cls);
            if (d == null || d.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            long j3 = this.d;
            if (z) {
                if (i == uploadType.value()) {
                    j = j3;
                    obj2 = new BalanceRealtimeCompleteness(0, this.b, this.d, 0, null, 25, null);
                } else {
                    j = j3;
                    if (i == UploadType.HASH.value()) {
                        obj2 = new BalanceHashCompleteness(0, this.b, this.d, 0, null, 25, null);
                    } else {
                        obj2 = new BalanceCompleteness(0, this.b, this.d, 0, null, 25, null);
                    }
                }
                bVar.c(CollectionsKt.listOf(obj2), ITapDatabase$InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT);
                i0c i0c = tmm.f10424a;
                i0c.b(i0c, "TrackBalance", "appId=[" + ek1.f3718a + "] uploadType=" + i + " insert [eventTime:" + j2 + ", createNum:" + j + ']', null, 12);
            } else {
                if (i == uploadType.value()) {
                    bVar.b("UPDATE balance_realtime_completeness SET create_num=create_num+" + j3 + " WHERE event_time=" + j2 + " AND sequence_id=0");
                } else if (i == UploadType.HASH.value()) {
                    bVar.b("UPDATE balance_hash_completeness SET create_num=create_num+" + j3 + " WHERE event_time=" + j2 + " AND sequence_id=0");
                } else {
                    bVar.b("UPDATE balance_completeness SET create_num=create_num+" + j3 + " WHERE event_time=" + j2 + " AND sequence_id=0");
                }
                i0c i0c2 = tmm.f10424a;
                i0c.b(i0c2, "TrackBalance", "appId=[" + ek1.f3718a + "] uploadType=" + i + " update [eventTime:" + j2 + ", createNum:" + j3 + ']', null, 12);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            i0c i0c3 = tmm.f10424a;
            i0c.d(i0c3, "TrackBalance", "appId=[" + ek1.f3718a + "] uploadType=" + i + " insertCreateCompletenessBeanList exception:" + r0, null, 12);
        }
    }
}
