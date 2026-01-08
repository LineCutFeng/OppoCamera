package com.oplus.tblplayer.cache.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Pair;
import com.oplus.aiunit.vision.nl;
import com.oplus.tblplayer.cache.ICacheListener;
import com.oplus.tblplayer.cache.ICacheManager;
import com.oplus.tblplayer.misc.MediaUrl;
import com.oplus.tblplayer.utils.LogUtil;
import com.oplus.tblplayer.utils.ParcelUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public class CacheManagerProxy implements ICacheManager, ServiceConnection, IBinder.DeathRecipient {
    private static final String TAG = "CacheManagerProxy";
    private IBinder mBinder;
    private Context mContext;
    private Intent mIntent;
    private List<Pair<Integer, Object[]>> mPendingOps;
    private boolean mEnablePendingOps = true;
    private boolean mAutoReBind = true;
    private RemoteCacheListener mRemoteListener = new RemoteCacheListener();

    public CacheManagerProxy(Context context, Intent intent) {
        this.mContext = context.getApplicationContext();
        this.mIntent = intent;
        startBind();
    }

    private void addPendingOps(int i, Object[] objArr) {
        if (this.mPendingOps == null) {
            this.mPendingOps = new CopyOnWriteArrayList();
        }
        this.mPendingOps.add(new Pair<>(Integer.valueOf(i), objArr));
    }

    private boolean checkBinderState() {
        if (this.mBinder != null) {
            return true;
        }
        return false;
    }

    private void executePendingOps() {
        boolean z;
        List<Pair<Integer, Object[]>> list = this.mPendingOps;
        if (list != null && list.size() > 0) {
            Iterator<Pair<Integer, Object[]>> it = this.mPendingOps.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Pair<Integer, Object[]> next = it.next();
                if (next == null) {
                    LogUtil.d(TAG, "executePendingOps pending op is null.", new Exception());
                    break;
                }
                try {
                    invokeMethod(((Integer) next.first).intValue(), (Object[]) next.second);
                    this.mPendingOps.remove(next);
                } catch (RemoteException e) {
                    onBinderDied();
                    String str = TAG;
                    LogUtil.e(str, "executePendingOps error. method:" + next.first + ", param:" + next.second + ", error:" + e.getMessage());
                    z = true;
                }
            }
            z = false;
            if (z) {
                this.mPendingOps.clear();
            }
        }
    }

    private Object invokeMethod(int i, Object[] objArr) {
        return ParcelUtils.invokeRemoteMethod(this.mBinder, "RemoteCacheManagerService", i, objArr);
    }

    private void invokeMethodAndRetryIfNeeded(int i, Object[] objArr) {
        if (!checkBinderState()) {
            if (this.mEnablePendingOps) {
                addPendingOps(i, objArr);
            }
            if (this.mAutoReBind) {
                startBind();
                return;
            }
            return;
        }
        invokeMethod(i, objArr);
    }

    private void onBindFailed() {
        this.mBinder = null;
    }

    private void onBinderDied() {
        this.mBinder = null;
    }

    private void onBound(IBinder iBinder) {
        String str;
        try {
            str = iBinder.getInterfaceDescriptor();
        } catch (RemoteException e) {
            binderDied();
            nl.e(e, new StringBuilder("getInterfaceDescriptor error:"), TAG);
            str = null;
        }
        if ("RemoteCacheManagerService".equals(str)) {
            try {
                iBinder.linkToDeath(this, 0);
            } catch (RemoteException e2) {
                onBinderDied();
                nl.e(e2, new StringBuilder("linkToDeath error: "), TAG);
            }
            this.mBinder = iBinder;
            try {
                RemoteCacheListener remoteCacheListener = this.mRemoteListener;
                invokeMethod(4, new Object[]{remoteCacheListener, Boolean.valueOf(!remoteCacheListener.isEmpty())});
            } catch (RemoteException e3) {
                onBinderDied();
                nl.e(e3, new StringBuilder("add listener error: "), TAG);
            }
            executePendingOps();
        }
    }

    private void startBind() {
        String str = TAG;
        LogUtil.d(str, "[CACHE] startBind");
        if (checkBinderState()) {
            LogUtil.d(str, "startBind ignore due to binder alive");
            return;
        }
        boolean z = false;
        try {
            z = this.mContext.bindService(this.mIntent, this, 1);
            LogUtil.d(str, "[CACHE] bindService RET : " + z);
        } catch (Exception e) {
            String str2 = TAG;
            LogUtil.e(str2, "bindService failed: " + e.getMessage());
            this.mContext.unbindService(this);
            onBindFailed();
        }
        if (!z) {
            try {
                this.mContext.unbindService(this);
            } catch (Exception unused) {
            }
            onBindFailed();
            LogUtil.e(TAG, "bindService return false");
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        onBinderDied();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        onBound(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        onBinderDied();
    }

    @Override // com.oplus.tblplayer.cache.ICacheManager
    public void registerCacheListener(ICacheListener iCacheListener) {
        if (!checkBinderState()) {
            this.mRemoteListener.registerCacheListener(iCacheListener);
            return;
        }
        try {
            if (this.mRemoteListener.registerCacheListener(iCacheListener)) {
                invokeMethodAndRetryIfNeeded(5, new Object[]{Boolean.TRUE});
            }
        } catch (RemoteException e) {
            nl.e(e, new StringBuilder("registerCacheListener error. error:"), TAG);
        }
    }

    @Override // com.oplus.tblplayer.cache.ICacheManager
    public void startCache(MediaUrl mediaUrl, long j, long j2) {
        startCache(mediaUrl, j, j2, -1000);
    }

    @Override // com.oplus.tblplayer.cache.ICacheManager
    public void stopAllCache() {
        try {
            invokeMethodAndRetryIfNeeded(3, null);
        } catch (RemoteException e) {
            nl.e(e, new StringBuilder("stopAllCache error. error: "), TAG);
        }
    }

    @Override // com.oplus.tblplayer.cache.ICacheManager
    public void stopCache(MediaUrl mediaUrl) {
        try {
            invokeMethodAndRetryIfNeeded(2, new Object[]{mediaUrl});
        } catch (RemoteException e) {
            String str = TAG;
            StringBuilder sb = new StringBuilder("stopCache error. url: ");
            sb.append(mediaUrl);
            sb.append(" error: ");
            nl.e(e, sb, str);
        }
    }

    @Override // com.oplus.tblplayer.cache.ICacheManager
    public void unregisterCacheListener(ICacheListener iCacheListener) {
        if (!checkBinderState()) {
            this.mRemoteListener.unregisterCacheListener(iCacheListener);
            return;
        }
        try {
            if (this.mRemoteListener.unregisterCacheListener(iCacheListener)) {
                boolean z = true;
                Object[] objArr = new Object[1];
                if (this.mRemoteListener.isEmpty()) {
                    z = false;
                }
                objArr[0] = Boolean.valueOf(z);
                invokeMethodAndRetryIfNeeded(5, objArr);
            }
        } catch (RemoteException e) {
            nl.e(e, new StringBuilder("unregisterCacheListener error. error:"), TAG);
        }
    }

    @Override // com.oplus.tblplayer.cache.ICacheManager
    public void startCache(MediaUrl mediaUrl, long j, long j2, int i) {
        try {
            invokeMethodAndRetryIfNeeded(1, new Object[]{mediaUrl, Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i)});
        } catch (RemoteException e) {
            String str = TAG;
            StringBuilder sb = new StringBuilder("startCache error. url: ");
            sb.append(mediaUrl);
            sb.append(" error:%s");
            nl.e(e, sb, str);
        }
    }
}
