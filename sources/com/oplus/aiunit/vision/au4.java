package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContextManager.kt */
/* loaded from: classes11.dex */
public final class au4 {
    public static final au4 b = new au4();

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap<Long, glm> f2090a = new ConcurrentHashMap<>();

    /* compiled from: ContextManager.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<AppConfig, Unit> {
        final /* synthetic */ Function1 $callback;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1 function1) {
            super(1);
            this.$callback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppConfig appConfig) {
            invoke(appConfig);
            return Unit.INSTANCE;
        }

        public final void invoke(AppConfig appConfig) {
            this.$callback.invoke(appConfig);
        }
    }

    public static Long[] c() {
        ylm.f.getClass();
        return ylm.a().b();
    }

    public final glm a(long j) {
        ConcurrentHashMap<Long, glm> concurrentHashMap = f2090a;
        glm glm = concurrentHashMap.get(Long.valueOf(j));
        if (glm == null) {
            synchronized (this) {
                if (concurrentHashMap.get(Long.valueOf(j)) == null) {
                    concurrentHashMap.putIfAbsent(Long.valueOf(j), new glm(j));
                }
                glm glm2 = concurrentHashMap.get(Long.valueOf(j));
                if (glm2 == null) {
                    Intrinsics.throwNpe();
                }
                glm = glm2;
            }
        }
        return glm;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003f, code lost:
        if (r5 != false) goto L_0x0041;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(long r3, kotlin.jvm.functions.Function1<? super com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig, kotlin.Unit> r5) {
        /*
            r2 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0)
            com.oplus.aiunit.vision.glm r2 = r2.a(r3)
            com.oplus.aiunit.vision.au4$a r3 = new com.oplus.aiunit.vision.au4$a
            r3.<init>(r5)
            r2.getClass()
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
            com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig r4 = r2.f4634a
            if (r4 == 0) goto L_0x0041
            java.lang.String r4 = r4.getCustomHead()
            r5 = 0
            r0 = 1
            if (r4 == 0) goto L_0x0029
            int r4 = r4.length()
            if (r4 != 0) goto L_0x0027
            goto L_0x0029
        L_0x0027:
            r4 = r5
            goto L_0x002a
        L_0x0029:
            r4 = r0
        L_0x002a:
            if (r4 != 0) goto L_0x0041
            com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig r4 = r2.f4634a
            if (r4 == 0) goto L_0x0035
            java.lang.String r4 = r4.getChannel()
            goto L_0x0036
        L_0x0035:
            r4 = 0
        L_0x0036:
            if (r4 == 0) goto L_0x003e
            int r4 = r4.length()
            if (r4 != 0) goto L_0x003f
        L_0x003e:
            r5 = r0
        L_0x003f:
            if (r5 == 0) goto L_0x0054
        L_0x0041:
            com.oplus.aiunit.vision.ylm r4 = com.oplus.aiunit.vision.ylm.f
            r4.getClass()
            com.oplus.aiunit.vision.vlm r4 = com.oplus.aiunit.vision.ylm.a()
            long r0 = r2.q
            com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig r4 = r4.e(r0)
            if (r4 == 0) goto L_0x0054
            r2.f4634a = r4
        L_0x0054:
            com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig r2 = r2.f4634a
            r3.invoke(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.au4.b(long, kotlin.jvm.functions.Function1):void");
    }
}
