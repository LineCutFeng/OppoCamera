package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.heytap.cloudkit.libcommon.provider.LogoutDeleteDataResult;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: CloudAccountManager.java */
/* loaded from: classes6.dex */
public final class id3 implements k6a {

    /* renamed from: a  reason: collision with root package name */
    public volatile k6a f5450a;
    public final CountDownLatch b = new CountDownLatch(1);

    /* compiled from: CloudAccountManager.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final id3 f5451a = new id3();
    }

    @Override // com.oplus.aiunit.vision.k6a
    public final void a(@NonNull gd3 gd3) {
        if (this.f5450a == null) {
            el3.a("CloudAccountManager", "refreshTokenWhenTokenExpire mAccountAgent is not init");
        } else {
            this.f5450a.a(gd3);
        }
    }

    @Override // com.oplus.aiunit.vision.k6a
    public final LogoutDeleteDataResult b(boolean z) {
        try {
            if (this.f5450a == null) {
                Log.w("CloudAccountManager", "onLogout mAccountAgent is not init");
                this.b.await();
            }
        } catch (Exception e) {
            df1.a(e, new StringBuilder("onLogout mAccountAgent is not init e: "), "CloudAccountManager");
        }
        el3.h("CloudAccountManager", "onLogout deleteData:" + z);
        LogoutDeleteDataResult logoutDeleteDataResult = null;
        int i = 0;
        while (true) {
            if (logoutDeleteDataResult == null || (!logoutDeleteDataResult.isSuccess() && logoutDeleteDataResult.isCanRetry() && i < 3)) {
                i++;
                long currentTimeMillis = System.currentTimeMillis();
                logoutDeleteDataResult = this.f5450a.b(z);
                el3.h("CloudAccountManager", "onLogout deleteData waste time:" + (System.currentTimeMillis() - currentTimeMillis));
            }
        }
        return logoutDeleteDataResult;
    }

    @Override // com.oplus.aiunit.vision.k6a
    public final void c(@NonNull fd3 fd3) {
        if (this.f5450a == null) {
            el3.a("CloudAccountManager", "getSignInAccount mAccountAgent is not init");
        } else {
            this.f5450a.c(fd3);
        }
    }

    @NonNull
    @WorkerThread
    public final ed3 d() {
        if (this.f5450a == null) {
            return new ed3();
        }
        k6a k6a = this.f5450a;
        hd3 hd3 = new hd3(k6a);
        hd3.b = null;
        hd3.f5023a = new CountDownLatch(1);
        k6a.c(new fd3(hd3, 0));
        try {
            boolean await = hd3.f5023a.await(10, TimeUnit.SECONDS);
            hd3.a("await result " + await);
        } catch (InterruptedException e) {
            hd3.a("getSignInAccount error " + e.toString());
        }
        ed3 ed3 = hd3.b;
        if (ed3 == null) {
            return new ed3();
        }
        return ed3;
    }

    @WorkerThread
    public final boolean e() {
        return d().d;
    }
}
