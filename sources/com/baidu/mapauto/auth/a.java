package com.baidu.mapauto.auth;

import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.util.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f790a;
    public final /* synthetic */ ILicenseAuthListener b;
    public final /* synthetic */ AuthCore.AuthParam c;
    public final /* synthetic */ AuthCore d;

    /* renamed from: com.baidu.mapauto.auth.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0019a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Map f791a;
        public final /* synthetic */ BaseLicenseAuthDataStandardProcess b;
        public final /* synthetic */ AtomicReference c;
        public final /* synthetic */ CountDownLatch d;

        public RunnableC0019a(HashMap hashMap, BaseLicenseAuthDataStandardProcess baseLicenseAuthDataStandardProcess, AtomicReference atomicReference, CountDownLatch countDownLatch) {
            this.f791a = hashMap;
            this.b = baseLicenseAuthDataStandardProcess;
            this.c = atomicReference;
            this.d = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                try {
                    this.f791a.putAll(this.b.a(a.this.c.a()));
                } catch (BaseLicenseAuthDataStandardProcess.ProcessException e) {
                    this.c.set(e);
                }
            } finally {
                this.d.countDown();
            }
        }
    }

    public a(AuthCore authCore, int i, AuthCore.b bVar, AuthCore.AuthParam authParam) {
        this.d = authCore;
        this.f790a = i;
        this.b = bVar;
        this.c = authParam;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (AuthCore.class) {
            ArrayList arrayList = new ArrayList(2);
            if ((this.f790a & 1) == 1) {
                arrayList.add(this.d.e);
                LogUtil.getInstance().i(AuthCore.TAG, "添加 license file 授权流程");
            }
            if ((this.f790a & 2) == 2) {
                arrayList.add(this.d.f);
                LogUtil.getInstance().i(AuthCore.TAG, "添加 license function 授权流程");
            }
            if (arrayList.isEmpty()) {
                this.b.onSuccess(new HashMap(0));
                return;
            }
            HashMap hashMap = new HashMap();
            CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
            AtomicReference atomicReference = new AtomicReference();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.d.d.submit(new RunnableC0019a(hashMap, (BaseLicenseAuthDataStandardProcess) it.next(), atomicReference, countDownLatch));
            }
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                atomicReference.set(new BaseLicenseAuthDataStandardProcess.ProcessException(-1001, "获取数据取消异常"));
            }
            BaseLicenseAuthDataStandardProcess.ProcessException processException = (BaseLicenseAuthDataStandardProcess.ProcessException) atomicReference.get();
            if (processException != null) {
                this.b.onError(processException.getCode(), processException.getMessage(), processException);
            } else {
                this.b.onSuccess(hashMap);
            }
        }
    }
}
