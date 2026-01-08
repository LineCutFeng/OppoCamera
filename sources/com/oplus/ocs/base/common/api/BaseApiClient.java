package com.oplus.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.ifo;
import com.oplus.aiunit.vision.jr4;
import com.oplus.aiunit.vision.m9e;
import com.oplus.aiunit.vision.n9e;
import com.oplus.aiunit.vision.wfo;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.ocs.base.common.AuthResult;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.common.api.a;
import com.oplus.ocs.base.common.api.h;
import com.oplus.ocs.base.utils.CapabilityBaseLog;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

@Keep
/* loaded from: classes11.dex */
public abstract class BaseApiClient<T extends IBinder> implements a.e, OnServiceStateChangeListener {
    private static final String TAG = "BaseApiClient";
    private IAuthenticateCustomer mAuthenticateCustomer;
    private CapabilityInfo mCapabilityInfo;
    private Context mContext;
    private BaseClientHandler mHandler;
    private Looper mLooper;
    private wfo mOnCapabilityAuthListener;
    private ifo mOnClearListener;
    private volatile int mConnectState = 4;
    private Queue<f> mQueue = new LinkedList();
    private g mBusinessHandler = null;

    /* loaded from: classes11.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n9e f15965a;

        public a(n9e n9e) {
            this.f15965a = n9e;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f15965a.a();
        }
    }

    public BaseApiClient(Context context, Looper looper) {
        if (context != null) {
            this.mContext = context;
            if (looper != null) {
                this.mLooper = looper;
                this.mHandler = BaseClientHandler.newInstance(this);
                this.mAuthenticateCustomer = buildAuthenticateCustomer(this.mContext, getClientName(), this.mHandler, this, isFrom(this.mContext));
                return;
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("null reference");
    }

    private void addTask2Queue(f fVar, boolean z) {
        this.mQueue.add(fVar);
        if (z) {
            connect();
        }
    }

    private CapabilityInfo buildErrorCapabilityInfo(int i) {
        return new CapabilityInfo(new ArrayList(), 1, new AuthResult("", 0, 0, i, new byte[0]));
    }

    private void checkTaskState(f fVar) {
        CapabilityInfo capabilityInfo = this.mCapabilityInfo;
        if (capabilityInfo != null && capabilityInfo.getAuthResult() != null) {
            if (this.mCapabilityInfo.getAuthResult().getErrrorCode() == 1001) {
                fVar.f15977a = 0;
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.arg1 = fVar.f15977a;
                fVar.b.sendMessage(obtain);
                return;
            }
            fVar.f15977a = this.mCapabilityInfo.getAuthResult().getErrrorCode();
            Message obtain2 = Message.obtain();
            obtain2.what = 1;
            obtain2.arg1 = fVar.f15977a;
            fVar.b.sendMessage(obtain2);
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    private void connectFail() {
        this.mCapabilityInfo = buildErrorCapabilityInfo(3);
        handleAuthenticateFailure(3);
        ifo ifo = this.mOnClearListener;
        if (ifo != null) {
            h.a aVar = (h.a) ifo;
            a.f<?> a2 = aVar.f15981a.getApi().a();
            h.this.getClass();
            h.d.remove(a2);
        }
    }

    private void ensureConnected() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    private void handleAuthenticateFailure(int i) {
        CapabilityBaseLog.d(TAG, "handleAuthenticateFailure");
        if (this.mBusinessHandler == null) {
            initBusinessHandler(null);
        }
        Message obtain = Message.obtain();
        obtain.what = 101;
        obtain.arg1 = i;
        this.mBusinessHandler.sendMessage(obtain);
    }

    private void handleAuthenticateSuccess() {
        CapabilityBaseLog.d(TAG, "handleAuthenticateSuccess");
        if (this.mBusinessHandler == null) {
            initBusinessHandler(null);
        }
        Message obtain = Message.obtain();
        obtain.what = 100;
        this.mBusinessHandler.sendMessage(obtain);
    }

    private void initBusinessHandler(Handler handler) {
        g gVar = this.mBusinessHandler;
        if (gVar == null) {
            if (handler == null) {
                this.mBusinessHandler = new g(this.mLooper, this.mHandler);
            } else {
                this.mBusinessHandler = new g(handler.getLooper(), this.mHandler);
            }
        } else if (handler != null && gVar.getLooper() != handler.getLooper()) {
            CapabilityBaseLog.d(TAG, "the new handler looper is not the same as the old one.");
        }
    }

    private boolean isAbnormalExit() {
        if (this.mConnectState == 13) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.ocs.base.common.api.a.e
    public <T> void addQueue(f<T> fVar) {
        if (isConnected()) {
            checkTaskState(fVar);
        } else if (isAbnormalExit()) {
            addTask2Queue(fVar, true);
        } else {
            addTask2Queue(fVar, false);
        }
    }

    public void authenticate() {
        this.mAuthenticateCustomer.authenticate();
    }

    public abstract IAuthenticateCustomer buildAuthenticateCustomer(Context context, String str, BaseClientHandler baseClientHandler, OnServiceStateChangeListener onServiceStateChangeListener, String str2);

    @Override // com.oplus.ocs.base.common.api.a.e
    public void connect() {
        IAuthenticateCustomer iAuthenticateCustomer = this.mAuthenticateCustomer;
        if (iAuthenticateCustomer != null) {
            iAuthenticateCustomer.connect();
        } else {
            connectFail();
        }
    }

    @Override // com.oplus.ocs.base.common.api.a.e
    public void disconnect() {
        this.mAuthenticateCustomer.disconnect();
    }

    @Override // com.oplus.ocs.base.common.api.a.e
    public AuthResult getAuthResult() {
        return this.mCapabilityInfo.getAuthResult();
    }

    public abstract String getClientName();

    public Looper getLooper() {
        return this.mLooper;
    }

    @Override // com.oplus.ocs.base.common.api.a.e
    public int getMinApkVersion() {
        ensureConnected();
        return this.mCapabilityInfo.getVersion();
    }

    @Override // com.oplus.ocs.base.common.api.a.e
    public T getRemoteService() {
        ensureConnected();
        return (T) this.mCapabilityInfo.getBinder();
    }

    public void handleQueQue() {
        while (this.mQueue.size() > 0) {
            CapabilityBaseLog.d(TAG, "handleQue");
            checkTaskState(this.mQueue.poll());
        }
        CapabilityBaseLog.d(TAG, "task queue is end");
    }

    @Override // com.oplus.ocs.base.common.api.a.e
    public boolean isConnected() {
        if (this.mConnectState == 1) {
            return true;
        }
        return false;
    }

    public boolean isConnecting() {
        if (this.mConnectState == 2) {
            return true;
        }
        return false;
    }

    public String isFrom(Context context) {
        return GalleryOpenProvider.FROM_OCS;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    public void onAuthenticateFailed(int i) {
        this.mConnectState = 4;
        disconnect();
        CapabilityInfo buildErrorCapabilityInfo = buildErrorCapabilityInfo(i);
        this.mCapabilityInfo = buildErrorCapabilityInfo;
        wfo wfo = this.mOnCapabilityAuthListener;
        if (wfo != null) {
            h.b bVar = (h.b) wfo;
            if (buildErrorCapabilityInfo != null) {
                bVar.f15982a.checkAuthResult(buildErrorCapabilityInfo);
            }
        }
        CapabilityBaseLog.d(TAG, "connect failed , error code is " + i);
        handleAuthenticateFailure(i);
        ifo ifo = this.mOnClearListener;
        if (ifo != null) {
            h.a aVar = (h.a) ifo;
            a.f<?> a2 = aVar.f15981a.getApi().a();
            h.this.getClass();
            h.d.remove(a2);
        }
    }

    public void onAuthenticateSucceed(CapabilityInfo capabilityInfo) {
        CapabilityBaseLog.i(TAG, "onAuthenticateSucceed");
        this.mConnectState = 1;
        this.mCapabilityInfo = capabilityInfo;
        wfo wfo = this.mOnCapabilityAuthListener;
        if (wfo != null) {
            h.b bVar = (h.b) wfo;
            if (capabilityInfo != null) {
                bVar.f15982a.checkAuthResult(capabilityInfo);
            }
        }
        handleAuthenticateSuccess();
        disconnect();
    }

    @Override // com.oplus.ocs.base.common.api.OnServiceStateChangeListener
    public void onStateChange(int i) {
        this.mConnectState = i;
    }

    @Override // com.oplus.ocs.base.common.api.a.e
    public void setOnCapabilityAuthListener(wfo wfo) {
        this.mOnCapabilityAuthListener = wfo;
    }

    @Override // com.oplus.ocs.base.common.api.a.e
    public void setOnClearListener(ifo ifo) {
        this.mOnClearListener = ifo;
    }

    @Override // com.oplus.ocs.base.common.api.a.e
    public void setOnConnectionFailedListener(m9e m9e, Handler handler) {
        CapabilityInfo capabilityInfo = this.mCapabilityInfo;
        if (capabilityInfo == null || capabilityInfo.getAuthResult() == null || this.mCapabilityInfo.getAuthResult().getErrrorCode() == 1001) {
            initBusinessHandler(handler);
            this.mBusinessHandler.c = m9e;
        } else if (m9e != null) {
            m9e.a(new jr4(this.mCapabilityInfo.getAuthResult().getErrrorCode()));
        }
    }

    @Override // com.oplus.ocs.base.common.api.a.e
    public void setOnConnectionSucceedListener(n9e n9e, Handler handler) {
        CapabilityInfo capabilityInfo = this.mCapabilityInfo;
        if (capabilityInfo == null || capabilityInfo.getAuthResult() == null || this.mCapabilityInfo.getAuthResult().getErrrorCode() != 1001) {
            initBusinessHandler(handler);
            this.mBusinessHandler.b = n9e;
        } else if (n9e == null) {
        } else {
            if (handler == null) {
                n9e.a();
            } else {
                handler.post(new a(n9e));
            }
        }
    }
}
