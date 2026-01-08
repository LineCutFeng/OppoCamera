package com.oplus.tblplayer.remote;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.oplus.aiunit.vision.sye;
import com.oplus.tblplayer.IRemoteLinker;
import com.oplus.tblplayer.IRemoteObservable;
import com.oplus.tblplayer.misc.TimedText;
import com.oplus.tblplayer.monitor.ErrorCode;
import com.oplus.tblplayer.monitor.Report;
import com.oplus.tblplayer.remote.TBLRemotePlayer;
import com.oplus.tblplayer.utils.LogUtil;
import com.oplus.tblplayer.utils.ParcelUtils;
import java.util.List;

/* loaded from: classes8.dex */
public class TBLRemotePlayer extends RemotePlayerProxy implements ServiceConnection, IBinder.DeathRecipient {
    private static final int BIND_SERVICE_TIMEOUT;
    private static final int BIND_STATE_BINDING;
    private static final int BIND_STATE_BOUND;
    private static final int BIND_STATE_IDLE;
    private static final int BIND_STATE_RELEASE;
    private static final String TAG;
    private final Context mAppContext;
    private IRemoteLinker mRemoteLinker;
    private final Intent mServiceIntent;
    private long startBindTime = 0;
    private long onBoundTime = 0;
    private int mBinderState = 0;
    private final Runnable mBindTimeOutRunnable = new sye(this, 11);
    private IRemoteObservable mRemoteObservable = new IRemoteObservable.Stub() { // from class: com.oplus.tblplayer.remote.TBLRemotePlayer.1
        public /* synthetic */ void lambda$notifyBufferedUpdate$3(int i) {
            TBLRemotePlayer.this.notifyOnBufferedUpdate(i);
        }

        public /* synthetic */ void lambda$notifyBufferingUpdate$2(int i) {
            TBLRemotePlayer.this.notifyOnBufferingUpdate(i);
        }

        public /* synthetic */ void lambda$notifyCompletion$1() {
            TBLRemotePlayer.this.notifyOnCompletion();
        }

        public /* synthetic */ void lambda$notifyDownstreamSizeChanged$12(int i, int i2, int i3, float f) {
            TBLRemotePlayer.this.notifyOnDownstreamSizeChanged(i, i2, i3, f);
        }

        public /* synthetic */ void lambda$notifyError$6(int i, int i2, String str) {
            TBLRemotePlayer.this.notifyOnError(i, i2, str);
        }

        public /* synthetic */ void lambda$notifyInfo$7(int i, List list) {
            TBLRemotePlayer.this.notifyOnInfo(i, list.toArray());
        }

        public /* synthetic */ void lambda$notifyIsPlayingChanged$11(boolean z) {
            TBLRemotePlayer.this.notifyOnIsPlayingChanged(z);
        }

        public /* synthetic */ void lambda$notifyPlaybackResult$9(Report report) {
            TBLRemotePlayer.this.notifyOnPlaybackResult(report);
        }

        public /* synthetic */ void lambda$notifyPlayerStateChanged$10(int i) {
            TBLRemotePlayer.this.notifyOnPlayerStateChanged(i);
        }

        public /* synthetic */ void lambda$notifyPrepared$0() {
            TBLRemotePlayer.this.notifyOnPrepared();
        }

        public /* synthetic */ void lambda$notifySeekComplete$4() {
            TBLRemotePlayer.this.notifyOnSeekComplete();
        }

        public /* synthetic */ void lambda$notifyTimedText$8(TimedText timedText) {
            TBLRemotePlayer.this.notifyOnTimedText(timedText);
        }

        public /* synthetic */ void lambda$notifyVideoSizeChanged$5(int i, int i2, int i3, float f) {
            TBLRemotePlayer.this.notifyOnVideoSizeChanged(i, i2, i3, f);
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public void notifyBufferedUpdate(int i) {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler != null) {
                handler.post(new i(this, i));
            }
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public void notifyBufferingUpdate(int i) {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler != null) {
                handler.post(new f(this, i));
            }
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public void notifyCompletion() {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler != null) {
                handler.post(new e(this));
            }
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public void notifyDownstreamSizeChanged(int i, int i2, int i3, float f) {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler != null) {
                handler.post(new m(this, i, i2, i3, f));
            }
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public boolean notifyError(int i, int i2, String str) {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler == null) {
                return false;
            }
            handler.post(new a(this, i, i2, str));
            return false;
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public boolean notifyInfo(int i, List<String> list) {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler == null) {
                return false;
            }
            handler.post(new h(this, i, list));
            return false;
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public void notifyIsPlayingChanged(boolean z) {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler != null) {
                handler.post(new j(this, z));
            }
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public void notifyPlaybackResult(Report report) {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler != null) {
                handler.post(new l(this, report));
            }
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public void notifyPlayerStateChanged(int i) {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler != null) {
                handler.post(new c(this, i));
            }
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public void notifyPrepared() {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler != null) {
                handler.post(new k(this));
            }
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public void notifySeekComplete() {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler != null) {
                handler.post(new d(this));
            }
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public void notifyTimedText(TimedText timedText) {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler != null) {
                handler.post(new b(this, timedText));
            }
        }

        @Override // com.oplus.tblplayer.IRemoteObservable
        public void notifyVideoSizeChanged(int i, int i2, int i3, float f) {
            Handler handler = TBLRemotePlayer.this.mEventHandler;
            if (handler != null) {
                handler.post(new g(this, i, i2, i3, f));
            }
        }
    };
    protected Handler mEventHandler = new Handler(getLooper());

    public TBLRemotePlayer(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.mAppContext = applicationContext;
        this.mServiceIntent = new Intent(applicationContext, TBLRemotePlayerService.class);
        startBindService();
    }

    public static Looper getLooper() {
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            return myLooper;
        }
        return Looper.getMainLooper();
    }

    private synchronized void handleBinderDied(boolean z, int i, String str) {
        LogUtil.d(TAG, "handleBinderDied: notify is " + z + ", binder state is " + this.mBinderState);
        if (this.mBinderState != 3) {
            if (z) {
                notifyBinderError(i, str);
            }
            unbindService();
        }
    }

    private synchronized void handleServiceBound(IBinder iBinder) {
        this.onBoundTime = System.currentTimeMillis();
        LogUtil.d(TAG, "handleServiceBound: onBoundTime is " + this.onBoundTime + ", bind consuming time is " + (this.onBoundTime - this.startBindTime));
        if (this.mBinderState == 1) {
            Handler handler = this.mEventHandler;
            if (handler != null) {
                handler.removeCallbacks(this.mBindTimeOutRunnable);
            }
            try {
                IRemoteLinker asInterface = IRemoteLinker.Stub.asInterface(iBinder);
                this.mRemoteLinker = asInterface;
                asInterface.asBinder().linkToDeath(this, 0);
                this.mRemotePlayer = this.mRemoteLinker.create();
                this.mBinderState = 2;
                invokeRemoteMethod(33, this.mRemoteObservable);
                this.mSurfaceCache.refreshSurface();
                flushPendingTaskStack();
            } catch (RemoteException e) {
                LogUtil.e(TAG, "handleServiceBound: Caught a  RemoteException.", e);
                binderDied();
            }
        }
    }

    public /* synthetic */ void lambda$new$1() {
        LogUtil.e(TAG, "startBindService: Fail to bind remote service because time out.");
        handleBinderDied(true, ErrorCode.REASON_BIND_TIMEOUT, "Waited for 5000ms, but service was never response.");
    }

    public /* synthetic */ void lambda$notifyBinderError$0(int i, String str) {
        notifyOnError(2, i, str);
        onRelease();
    }

    private void notifyBinderError(int i, String str) {
        LogUtil.d(TAG, "notifyBinderError: Notify APP binder error.");
        Handler handler = this.mEventHandler;
        if (handler != null) {
            handler.post(new Runnable(i, str) { // from class: com.oplus.aiunit.vision.rpl
                public final /* synthetic */ int b;
                public final /* synthetic */ String c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TBLRemotePlayer.this.lambda$notifyBinderError$0(this.b, this.c);
                }
            });
        }
    }

    private synchronized void startBindService() {
        this.startBindTime = System.currentTimeMillis();
        LogUtil.d(TAG, "startBindService: startBindTime is " + this.startBindTime);
        if (this.mBinderState == 0) {
            try {
                if (!this.mAppContext.bindService(this.mServiceIntent, this, 1)) {
                    LogUtil.e(TAG, "startBindService: Fail to bind remote service.");
                    handleBinderDied(true, ErrorCode.REASON_BIND_FAILED, "Bind service failed.");
                }
                this.mBinderState = 1;
                this.mEventHandler.postDelayed(this.mBindTimeOutRunnable, 5000);
            } catch (SecurityException e) {
                LogUtil.e(TAG, "startBindService: SecurityException.");
                handleBinderDied(true, ErrorCode.REASON_BIND_FAILED, "Bind service has exception. " + e.getMessage());
            }
        }
    }

    private void unbindService() {
        LogUtil.d(TAG, "unbindService");
        try {
            this.mAppContext.unbindService(this);
        } catch (IllegalArgumentException e) {
            LogUtil.e(TAG, "unbindService: Service is not exist. " + e.getMessage());
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        LogUtil.d(TAG, "binderDied");
        handleBinderDied(true, ErrorCode.REASON_BINDER_DISCONNECTED, "Binder disconnected.");
    }

    @Override // com.oplus.tblplayer.remote.RemotePlayerProxy
    public <T> T execRemoteMethod(int i, T t, Object... objArr) {
        try {
            T t2 = (T) ParcelUtils.invokeRemoteMethod(this.mRemotePlayer, "RemotePlayer", i, objArr);
            if (t2 == null) {
                return t;
            }
            return t2;
        } catch (RemoteException e) {
            LogUtil.e(TAG, "execRemoteMethod fail [IPC]: " + e.getMessage());
            this.binderDied();
            return t;
        }
    }

    @Override // com.oplus.tblplayer.remote.RemotePlayerProxy
    public void onRelease() {
        super.onRelease();
        this.mBinderState = 3;
        LogUtil.d(TAG, "onRelease");
        IRemoteLinker iRemoteLinker = this.mRemoteLinker;
        if (iRemoteLinker != null) {
            iRemoteLinker.asBinder().unlinkToDeath(this, 0);
            this.mRemoteLinker = null;
        }
        Handler handler = this.mEventHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mEventHandler = null;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        handleServiceBound(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        LogUtil.d(TAG, "onServiceDisconnected");
        handleBinderDied(true, ErrorCode.REASON_BINDER_DISCONNECTED, "Binder disconnected.");
    }

    @Override // com.oplus.tblplayer.remote.RemotePlayerProxy
    public boolean shouldInvoke() {
        if (this.mRemotePlayer == null || this.mBinderState != 2) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tblplayer.remote.RemotePlayerProxy
    public boolean shouldPending() {
        if (this.mRemotePlayer == null && this.mBinderState == 1) {
            return true;
        }
        return false;
    }
}
