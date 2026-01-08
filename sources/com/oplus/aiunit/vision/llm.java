package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.glm;
import com.oplus.log.Logger;
import com.oplus.nearx.track.internal.remoteconfig.a;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TrackApi.kt */
/* loaded from: classes11.dex */
public final class llm extends Lambda implements Function0<Unit> {
    public static final llm INSTANCE = new llm();

    public llm() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Logger logger;
        ConcurrentHashMap<Long, glm> concurrentHashMap = au4.f2090a;
        Long[] c = au4.c();
        if (c != null) {
            for (Long l : c) {
                long longValue = l.longValue();
                glm.v.getClass();
                a aVar = glm.b.a(longValue).j;
                aVar.getClass();
                i0c i0c = tmm.f10424a;
                StringBuilder sb = new StringBuilder("appId=[");
                sb.append(aVar.f);
                sb.append("] isEnableHLog: ");
                e79 e79 = aVar.f15941a;
                sb.append(e79.f3570a.getEnableHLog());
                i0c.b(i0c, "RemoteConfigManager", sb.toString(), null, 12);
                if (e79.f3570a.getEnableHLog()) {
                    tm9 a2 = tm9.a();
                    if (!tm9.e) {
                        a2.getClass();
                        return;
                    } else if (a2.c && (logger = a2.f10417a) != null) {
                        logger.checkUpload("log_record", "", new sm9(a2));
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
