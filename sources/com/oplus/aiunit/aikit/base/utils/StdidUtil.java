package com.oplus.aiunit.aikit.base.utils;

import android.content.Context;
import com.oplus.aiunit.vision.s8l;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StdidUtil {
    private static final long DUID_TIMEOUT_MS = 2000;
    private static final String TAG = "StdidUtil";
    public static final StdidUtil INSTANCE = new StdidUtil();
    private static volatile String duid = "";
    private static final Object duidLock = new Object();

    private StdidUtil() {
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r1v4 long), (r12v10 int)] */
    @JvmStatic
    public static final String getDuid(Context context) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z3 = false;
        if (duid.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return duid;
        }
        synchronized (duidLock) {
            if (duid.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return duid;
            }
            LogUtil.i(TAG, "getDUID: starting initialization");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ThreadsKt.thread$default(false, false, null, "DUID-Initializer", 0, new Function0<Unit>(context, countDownLatch) { // from class: com.oplus.aiunit.aikit.base.utils.StdidUtil$getDuid$1$1
                public final /* synthetic */ Context $context;
                public final /* synthetic */ CountDownLatch $locker;

                {
                    this.$context = r1;
                    this.$locker = r2;
                }

                /* JADX WARNING: Removed duplicated region for block: B:11:0x0019 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:3:0x0002, B:5:0x000d, B:11:0x0019, B:12:0x001c), top: B:20:0x0002 }] */
                /* JADX WARNING: Removed duplicated region for block: B:17:0x0034  */
                @Override // kotlin.jvm.functions.Function0
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final void invoke() {
                    /*
                        r3 = this;
                        com.oplus.aiunit.aikit.base.utils.StdidUtil r0 = com.oplus.aiunit.aikit.base.utils.StdidUtil.INSTANCE
                        kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x0023
                        r0 = 4
                        com.oplus.aiunit.vision.r8l r0 = com.oplus.aiunit.vision.s8l.b(r0)     // Catch: all -> 0x0023
                        java.lang.String r0 = r0.c     // Catch: all -> 0x0023
                        if (r0 == 0) goto L_0x0016
                        int r1 = r0.length()     // Catch: all -> 0x0023
                        if (r1 != 0) goto L_0x0014
                        goto L_0x0016
                    L_0x0014:
                        r1 = 0
                        goto L_0x0017
                    L_0x0016:
                        r1 = 1
                    L_0x0017:
                        if (r1 != 0) goto L_0x001c
                        com.oplus.aiunit.aikit.base.utils.StdidUtil.access$setDuid$p(r0)     // Catch: all -> 0x0023
                    L_0x001c:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0023
                        java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x0023
                        goto L_0x002e
                    L_0x0023:
                        r0 = move-exception
                        kotlin.Result$Companion r1 = kotlin.Result.Companion
                        java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                        java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
                    L_0x002e:
                        java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
                        if (r0 == 0) goto L_0x003b
                        java.lang.String r1 = "StdidUtil"
                        java.lang.String r2 = "Failed to get DUID"
                        com.oplus.aiunit.aikit.base.utils.LogUtil.e(r1, r2, r0)
                    L_0x003b:
                        java.util.concurrent.CountDownLatch r3 = r3.$locker
                        r3.countDown()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.aikit.base.utils.StdidUtil$getDuid$1$1.invoke():void");
                }
            }, 23, null);
            if (!countDownLatch.await(2000, TimeUnit.MILLISECONDS)) {
                LogUtil.w(TAG, "getDUID: initialization timed out after 2000ms");
            }
            if (duid.length() == 0) {
                z3 = true;
            }
            if (z3) {
                LogUtil.w(TAG, "getDUID: falling back to generated ID");
                long currentTimeMillis = System.currentTimeMillis();
                int random = (int) (Math.random() * ((double) 10000));
                StringBuilder sb = new StringBuilder();
                sb.append(currentTimeMillis);
                sb.append(random);
                duid = sb.toString();
            }
            LogUtil.i(TAG, "getDUID: initialization completed");
            return duid;
        }
    }

    @JvmStatic
    public static final void initContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        s8l.c(context);
    }
}
