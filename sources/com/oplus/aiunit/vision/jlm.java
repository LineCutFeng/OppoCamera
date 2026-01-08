package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.glm;
import com.oplus.nearx.track.internal.utils.NetworkUtil;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: TrackApi.kt */
/* loaded from: classes11.dex */
public final class jlm implements NetworkUtil.b {

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        public a() {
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
                    if (glm.b.a(longValue).b) {
                        if ((glm.b.a(longValue).j.f15941a.c.length() > 0) && !glm.b.a(longValue).j.k()) {
                            glm.b.a(longValue).i().e();
                        }
                    }
                    i0c i0c = tmm.f10424a;
                    String str = glm.s;
                    StringBuilder a2 = gq.a("appId=[", longValue, "] onNetConnectSuccess isInit = ");
                    a2.append(glm.b.a(longValue).b);
                    a2.append(", disableNetConnectedFlush = ");
                    a2.append(glm.b.a(longValue).j.k());
                    a2.append(", BziuploadHost = ");
                    a2.append(glm.b.a(longValue).j.f15941a.c);
                    i0c.b(i0c, str, a2.toString(), null, 12);
                }
            }
        }
    }

    @Override // com.oplus.nearx.track.internal.utils.NetworkUtil.b
    public final void a() {
        boolean z = h79.f4943a;
        if (!h79.f4943a) {
            i0c.b(tmm.f10424a, glm.s, "SDK has not init, Make sure you have called the TrackApi.staticInit method!", null, 12);
        } else if (h79.f) {
            if (StringsKt.isBlank(ppi.f8603a)) {
                tmm.a(a.INSTANCE);
                i0c.b(tmm.f10424a, "RemoteGlobalConfigManager", "checkUpdate globalConfig...", null, 12);
                f79 f79 = ppi.d;
                if (f79 != null) {
                    f79.a();
                    return;
                }
                return;
            }
            glm.v.getClass();
            tmm.a(ilm.INSTANCE);
        }
    }
}
