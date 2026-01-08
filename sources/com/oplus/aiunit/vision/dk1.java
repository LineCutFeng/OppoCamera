package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import java.util.List;

/* compiled from: BalanceEventDao.kt */
/* loaded from: classes11.dex */
public interface dk1 {
    void a(int i, long j, long j2);

    void b(int i, long j, long j2);

    void c();

    List<BalanceRealtimeCompleteness> d();

    void e(List<? extends h4a> list);

    List<BalanceHashCompleteness> f();

    List<BalanceCompleteness> g();
}
