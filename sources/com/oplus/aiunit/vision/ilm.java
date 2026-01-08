package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.glm;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TrackApi.kt */
/* loaded from: classes11.dex */
public final class ilm extends Lambda implements Function0<Unit> {
    public static final ilm INSTANCE = new ilm();

    public ilm() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ConcurrentHashMap<Long, glm> concurrentHashMap = au4.f2090a;
        Long[] c = au4.c();
        if (c != null) {
            for (Long l : c) {
                long longValue = l.longValue();
                glm.v.getClass();
                if (!glm.b.a(longValue).b || glm.b.a(longValue).j.k()) {
                    i0c i0c = tmm.f10424a;
                    String str = glm.s;
                    StringBuilder a2 = gq.a("appId=[", longValue, "] isInit = ");
                    a2.append(glm.b.a(longValue).b);
                    a2.append(", disableNetConnectedFlush = ");
                    a2.append(glm.b.a(longValue).j.k());
                    i0c.b(i0c, str, a2.toString(), null, 12);
                } else {
                    glm.b.a(longValue).i().e();
                }
            }
        }
    }
}
