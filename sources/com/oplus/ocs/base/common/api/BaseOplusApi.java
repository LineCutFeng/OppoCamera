package com.oplus.ocs.base.common.api;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.jc3;
import com.oplus.aiunit.vision.jz2;
import com.oplus.aiunit.vision.ldo;
import com.oplus.aiunit.vision.m9e;
import com.oplus.aiunit.vision.n9e;
import com.oplus.aiunit.vision.otl;
import com.oplus.aiunit.vision.usl;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.common.api.BaseOplusApi;
import com.oplus.ocs.base.common.api.a;
import com.oplus.ocs.base.common.api.a.c;
import com.oplus.ocs.base.common.api.f;
import com.oplus.ocs.base.common.constant.InternalClientConstants;
import com.oplus.ocs.base.utils.CapabilityBaseLog;
import com.oplus.ocs.base.utils.ServiceCheck;

@Keep
/* loaded from: classes11.dex */
public abstract class BaseOplusApi<O extends a.c, R extends BaseOplusApi> {
    private static final String TAG = "BaseOplusApi";
    private a<O> mApi;
    private O mApiOptions;
    protected jc3 mClientSettings;
    protected Context mContext;
    private boolean mIsAuth;
    private h mOplusApiManager;

    /* loaded from: classes11.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n9e f15966a;

        public a(n9e n9e) {
            this.f15966a = n9e;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f15966a.a();
        }
    }

    public BaseOplusApi(Context context, a<O> aVar, jc3 jc3) {
        this(context, aVar, null, jc3, true);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private <T> void addQueue(com.oplus.ocs.base.common.api.f<T> r3) {
        /*
            r2 = this;
            boolean r0 = r2.mIsAuth
            if (r0 == 0) goto L_0x003f
            com.oplus.ocs.base.common.api.h r0 = r2.mOplusApiManager
            r0.getClass()
            java.lang.Class r0 = r2.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "addQueue "
            java.lang.String r0 = r1.concat(r0)
            java.lang.String r1 = "OplusApiManager"
            com.oplus.ocs.base.utils.CapabilityBaseLog.d(r1, r0)
            java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge> r0 = com.oplus.ocs.base.common.api.h.d
            com.oplus.ocs.base.common.api.a r1 = r2.getApi()
            com.oplus.ocs.base.common.api.a$f r1 = r1.a()
            boolean r1 = r0.containsKey(r1)
            if (r1 == 0) goto L_0x003f
            com.oplus.ocs.base.common.api.a r2 = r2.getApi()
            com.oplus.ocs.base.common.api.a$f r2 = r2.a()
            java.lang.Object r2 = r0.get(r2)
            com.oplus.aiunit.vision.nge r2 = (com.oplus.aiunit.vision.nge) r2
            if (r2 == 0) goto L_0x003f
            r2.addQueue(r3)
        L_0x003f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.base.common.api.BaseOplusApi.addQueue(com.oplus.ocs.base.common.api.f):void");
    }

    public R addOnConnectionFailedListener(m9e m9e) {
        return addOnConnectionFailedListener(m9e, new Handler(Looper.getMainLooper()));
    }

    public R addOnConnectionSucceedListener(n9e n9e) {
        return addOnConnectionSucceedListener(n9e, new Handler(Looper.getMainLooper()));
    }

    public void addThis2Cache() {
        if (this.mIsAuth) {
            this.mOplusApiManager.a(this, this.mClientSettings);
        }
    }

    public void checkCapability() {
        if (this.mOplusApiManager != null) {
            CapabilityInfo capabilityInfo = (CapabilityInfo) jz2.f6096a.get(getApi());
            if (capabilityInfo != null) {
                checkAuthResult(capabilityInfo);
            }
        }
    }

    public boolean checkExist() {
        return ServiceCheck.check(this.mContext, InternalClientConstants.OCS_SERVICE_PACKAGE_NAME_NEW);
    }

    public abstract void connect4Stat();

    public void disconnect() {
        if (this.mIsAuth) {
            h hVar = this.mOplusApiManager;
            a<O> aVar = this.mApi;
            ldo ldo = hVar.b;
            Message obtainMessage = ldo.obtainMessage();
            obtainMessage.what = 1;
            obtainMessage.obj = aVar;
            ldo.sendMessage(obtainMessage);
        }
    }

    public <TResult> usl<TResult> doRegisterListener(f.b<TResult> bVar, f.a<TResult> aVar) {
        return doRegisterListener(Looper.getMainLooper(), bVar, aVar);
    }

    public a<O> getApi() {
        return this.mApi;
    }

    public O getApiOptions() {
        return this.mApiOptions;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.ocs.base.common.AuthResult getAuthResult() {
        /*
            r3 = this;
            boolean r0 = r3.mIsAuth
            r1 = 0
            if (r0 == 0) goto L_0x002e
            com.oplus.ocs.base.common.api.h r0 = r3.mOplusApiManager
            r0.getClass()
            java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge> r0 = com.oplus.ocs.base.common.api.h.d
            com.oplus.ocs.base.common.api.a r2 = r3.getApi()
            com.oplus.ocs.base.common.api.a$f r2 = r2.a()
            boolean r2 = r0.containsKey(r2)
            if (r2 == 0) goto L_0x002e
            com.oplus.ocs.base.common.api.a r3 = r3.getApi()
            com.oplus.ocs.base.common.api.a$f r3 = r3.a()
            java.lang.Object r3 = r0.get(r3)
            com.oplus.aiunit.vision.nge r3 = (com.oplus.aiunit.vision.nge) r3
            if (r3 == 0) goto L_0x002e
            com.oplus.ocs.base.common.AuthResult r1 = r3.getAuthResult()
        L_0x002e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.base.common.api.BaseOplusApi.getAuthResult():com.oplus.ocs.base.common.AuthResult");
    }

    public String getClientName() {
        return "";
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.os.IBinder getRemoteService() {
        /*
            r3 = this;
            boolean r0 = r3.mIsAuth
            r1 = 0
            if (r0 == 0) goto L_0x002e
            com.oplus.ocs.base.common.api.h r0 = r3.mOplusApiManager
            r0.getClass()
            java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge> r0 = com.oplus.ocs.base.common.api.h.d
            com.oplus.ocs.base.common.api.a r2 = r3.getApi()
            com.oplus.ocs.base.common.api.a$f r2 = r2.a()
            boolean r2 = r0.containsKey(r2)
            if (r2 == 0) goto L_0x002e
            com.oplus.ocs.base.common.api.a r3 = r3.getApi()
            com.oplus.ocs.base.common.api.a$f r3 = r3.a()
            java.lang.Object r3 = r0.get(r3)
            com.oplus.aiunit.vision.nge r3 = (com.oplus.aiunit.vision.nge) r3
            if (r3 == 0) goto L_0x002e
            android.os.IBinder r1 = r3.getRemoteService()
        L_0x002e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.base.common.api.BaseOplusApi.getRemoteService():android.os.IBinder");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getRemoteVersion() {
        /*
            r3 = this;
            boolean r0 = r3.mIsAuth
            r1 = 0
            if (r0 == 0) goto L_0x002e
            com.oplus.ocs.base.common.api.h r0 = r3.mOplusApiManager
            r0.getClass()
            java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge> r0 = com.oplus.ocs.base.common.api.h.d
            com.oplus.ocs.base.common.api.a r2 = r3.getApi()
            com.oplus.ocs.base.common.api.a$f r2 = r2.a()
            boolean r2 = r0.containsKey(r2)
            if (r2 == 0) goto L_0x002e
            com.oplus.ocs.base.common.api.a r3 = r3.getApi()
            com.oplus.ocs.base.common.api.a$f r3 = r3.a()
            java.lang.Object r3 = r0.get(r3)
            com.oplus.aiunit.vision.nge r3 = (com.oplus.aiunit.vision.nge) r3
            if (r3 == 0) goto L_0x002e
            int r1 = r3.a()
        L_0x002e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.base.common.api.BaseOplusApi.getRemoteVersion():int");
    }

    public abstract int getVersion();

    public abstract boolean hasFeature(String str);

    public abstract void init();

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isConnected() {
        /*
            r2 = this;
            boolean r0 = r2.mIsAuth
            if (r0 == 0) goto L_0x0030
            com.oplus.ocs.base.common.api.h r0 = r2.mOplusApiManager
            r0.getClass()
            java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge> r0 = com.oplus.ocs.base.common.api.h.d
            com.oplus.ocs.base.common.api.a r1 = r2.getApi()
            com.oplus.ocs.base.common.api.a$f r1 = r1.a()
            boolean r1 = r0.containsKey(r1)
            if (r1 == 0) goto L_0x002e
            com.oplus.ocs.base.common.api.a r2 = r2.getApi()
            com.oplus.ocs.base.common.api.a$f r2 = r2.a()
            java.lang.Object r2 = r0.get(r2)
            com.oplus.aiunit.vision.nge r2 = (com.oplus.aiunit.vision.nge) r2
            if (r2 == 0) goto L_0x002e
            boolean r2 = r2.isConnected()
            goto L_0x002f
        L_0x002e:
            r2 = 0
        L_0x002f:
            return r2
        L_0x0030:
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.base.common.api.BaseOplusApi.isConnected():boolean");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    public void releaseClientKey() {
        if (this.mIsAuth) {
            h hVar = this.mOplusApiManager;
            a.f<?> a2 = this.mApi.a();
            hVar.getClass();
            h.d.remove(a2);
        }
    }

    public BaseOplusApi(Activity activity, a<O> aVar, O o, jc3 jc3) {
        this(activity, aVar, o, jc3, true);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public R addOnConnectionFailedListener(com.oplus.aiunit.vision.m9e r3, android.os.Handler r4) {
        /*
            r2 = this;
            boolean r0 = r2.mIsAuth
            if (r0 == 0) goto L_0x002c
            com.oplus.ocs.base.common.api.h r0 = r2.mOplusApiManager
            r0.getClass()
            java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge> r0 = com.oplus.ocs.base.common.api.h.d
            com.oplus.ocs.base.common.api.a r1 = r2.getApi()
            com.oplus.ocs.base.common.api.a$f r1 = r1.a()
            boolean r1 = r0.containsKey(r1)
            if (r1 == 0) goto L_0x002c
            com.oplus.ocs.base.common.api.a r1 = r2.getApi()
            com.oplus.ocs.base.common.api.a$f r1 = r1.a()
            java.lang.Object r0 = r0.get(r1)
            com.oplus.aiunit.vision.nge r0 = (com.oplus.aiunit.vision.nge) r0
            if (r0 == 0) goto L_0x002c
            r0.setOnConnectionFailedListener(r3, r4)
        L_0x002c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.base.common.api.BaseOplusApi.addOnConnectionFailedListener(com.oplus.aiunit.vision.m9e, android.os.Handler):com.oplus.ocs.base.common.api.BaseOplusApi");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public R addOnConnectionSucceedListener(com.oplus.aiunit.vision.n9e r3, android.os.Handler r4) {
        /*
            r2 = this;
            boolean r0 = r2.mIsAuth
            if (r0 == 0) goto L_0x0048
            com.oplus.ocs.base.common.api.h r0 = r2.mOplusApiManager
            r0.getClass()
            java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge> r0 = com.oplus.ocs.base.common.api.h.d
            com.oplus.ocs.base.common.api.a r1 = r2.getApi()
            com.oplus.ocs.base.common.api.a$f r1 = r1.a()
            boolean r1 = r0.containsKey(r1)
            if (r1 == 0) goto L_0x0058
            com.oplus.ocs.base.common.api.a r1 = r2.getApi()
            com.oplus.ocs.base.common.api.a$f r1 = r1.a()
            java.lang.Object r0 = r0.get(r1)
            com.oplus.aiunit.vision.nge r0 = (com.oplus.aiunit.vision.nge) r0
            if (r0 == 0) goto L_0x0058
            boolean r1 = r2.isConnected()
            if (r1 == 0) goto L_0x0044
            if (r4 != 0) goto L_0x0036
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            goto L_0x003a
        L_0x0036:
            android.os.Looper r4 = r4.getLooper()
        L_0x003a:
            com.oplus.aiunit.vision.kgo r0 = new com.oplus.aiunit.vision.kgo
            r0.<init>(r4, r3)
            r3 = 0
            r0.sendEmptyMessage(r3)
            goto L_0x0058
        L_0x0044:
            r0.setOnConnectionSucceedListener(r3, r4)
            goto L_0x0058
        L_0x0048:
            if (r3 == 0) goto L_0x0058
            if (r4 != 0) goto L_0x0050
            r3.a()
            goto L_0x0058
        L_0x0050:
            com.oplus.ocs.base.common.api.BaseOplusApi$a r0 = new com.oplus.ocs.base.common.api.BaseOplusApi$a
            r0.<init>(r3)
            r4.post(r0)
        L_0x0058:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.base.common.api.BaseOplusApi.addOnConnectionSucceedListener(com.oplus.aiunit.vision.n9e, android.os.Handler):com.oplus.ocs.base.common.api.BaseOplusApi");
    }

    public <TResult> usl<TResult> doRegisterListener(Looper looper, f.b<TResult> bVar, f.a<TResult> aVar) {
        CapabilityBaseLog.d(TAG, "capability doRegisterListener");
        otl otl = new otl();
        addQueue(new f<>(looper, otl));
        return otl;
    }

    public BaseOplusApi(Context context, a<O> aVar, O o, jc3 jc3) {
        this(context, aVar, o, jc3, true);
    }

    public BaseOplusApi(Context context, a<O> aVar, O o, jc3 jc3, boolean z) {
        if (context == null) {
            throw new NullPointerException("Null context is not permitted.");
        } else if (aVar != null) {
            this.mContext = context;
            this.mApi = aVar;
            this.mApiOptions = o;
            this.mClientSettings = jc3;
            this.mIsAuth = z;
            if (z) {
                if (h.c == null) {
                    synchronized (h.class) {
                        if (h.c == null) {
                            HandlerThread handlerThread = new HandlerThread("OplusApiManager", 9);
                            handlerThread.start();
                            if (handlerThread.getLooper() != null) {
                                h.c = new h(context, handlerThread.getLooper());
                            } else {
                                h.c = new h(context, Looper.getMainLooper());
                            }
                        }
                    }
                }
                h hVar = h.c;
                this.mOplusApiManager = hVar;
                hVar.a(this, this.mClientSettings);
            } else if (!aVar.c) {
                connect4Stat();
            }
        } else {
            throw new NullPointerException("Api must not be null.");
        }
    }

    public void checkAuthResult(CapabilityInfo capabilityInfo) {
    }
}
