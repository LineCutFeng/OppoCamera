package com.oplus.stdmpp.pixelatesdk.cmm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.awl;
import com.oplus.aiunit.vision.ozl;
import com.oplus.aiunit.vision.xnh;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.stdmpp.pixelatesdk.ParseException;
import com.oplus.stdmpp.pixelatesdk.biz.Cache;
import com.oplus.stdmpp.pixelatesdk.util.LogUtil;
import com.oplus.stdmpp.pixelateservice.IPixelate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class CmmHelper {
    private static final int BINDING_TIMEOUT;
    private static final String TAG;
    private static final int UNBIND_DELAY;
    private Context context;
    private final Object lock = new Object();
    private IPixelate mRemoteService = null;
    Handler handler = new Handler(Looper.getMainLooper());
    private Runnable unBindTask = new a();
    private List<Object> runnings = new ArrayList();
    private ServiceConnection mConnection = new b();

    /* loaded from: classes11.dex */
    public class a implements Runnable {

        /* renamed from: com.oplus.stdmpp.pixelatesdk.cmm.CmmHelper$a$a */
        /* loaded from: classes11.dex */
        public class RunnableC1056a implements Runnable {
            public RunnableC1056a() {
                a.this = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    CmmHelper.this.unBindService();
                } catch (ParseException unused) {
                    LogUtil.e(CmmHelper.TAG, "unbind() exp");
                }
            }
        }

        public a() {
            CmmHelper.this = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Cache.getInstance().executorService().execute(new RunnableC1056a());
        }
    }

    /* loaded from: classes11.dex */
    public class b implements ServiceConnection {
        public b() {
            CmmHelper.this = r1;
        }

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            LogUtil.i(CmmHelper.TAG, "onNullBinding() start");
            Cache.getInstance().executorService().execute(new ozl(this, 4));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            LogUtil.i(CmmHelper.TAG, "onServiceConnected() start");
            Cache.getInstance().executorService().execute(new xnh(3, this, iBinder));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            LogUtil.i(CmmHelper.TAG, "onServiceDisconnected() start");
            Cache.getInstance().executorService().execute(new awl(this, 6));
        }
    }

    public CmmHelper(Context context) {
        this.context = context.getApplicationContext();
    }

    private IPixelate bindService() {
        LogUtil.i(TAG, "bindService()  start");
        synchronized (this.lock) {
            if (this.mRemoteService != null) {
                LogUtil.i(TAG, "bindService(): already done");
                return this.mRemoteService;
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.oplus.stdsp", "com.oplus.stdmpp.pixelateservice.PixelateService"));
            intent.putExtra(NotificationCompat.CATEGORY_SERVICE, "pix");
            try {
                if (this.context.bindService(intent, this.mConnection, 1)) {
                    try {
                        this.lock.wait(5000);
                    } catch (InterruptedException unused) {
                        LogUtil.e(TAG, "bindService() fail, interrupted exp");
                        throw new ParseException(ParseException.COMMUNICATE_ERROR_THREAD_INTERRUPT_WHEN_BIND);
                    }
                }
                LogUtil.i(TAG, "bindService() done");
                IPixelate iPixelate = this.mRemoteService;
                if (iPixelate != null) {
                    return iPixelate;
                }
                throw new ParseException(ParseException.COMMUNICATE_ERROR_BIND_SERVICE_FAILED);
            } catch (Exception e) {
                LogUtil.e(TAG, "bindService() fail, no app or no permission");
                throw new ParseException(ParseException.COMMUNICATE_ERROR_BIND_SERVICE_FAILED, e.getClass() + EventType.EventAssociationExtra.JOINT + e.getMessage());
            }
        }
    }

    public boolean killService() {
        LogUtil.i(TAG, "killService() start");
        try {
            synchronized (this.lock) {
                try {
                    IPixelate iPixelate = this.mRemoteService;
                    if (iPixelate != null) {
                        iPixelate.cancel();
                    }
                } catch (RemoteException unused) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public String request(Bitmap bitmap, String str) {
        Object obj;
        try {
            LogUtil.i(TAG, "request() start");
            obj = new Object();
            try {
                try {
                    try {
                        try {
                            this.handler.removeCallbacks(this.unBindTask);
                            long currentTimeMillis = System.currentTimeMillis();
                            synchronized (this.lock) {
                                try {
                                    this.runnings.add(obj);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            IPixelate bindService = bindService();
                            long currentTimeMillis2 = System.currentTimeMillis();
                            LogUtil.i(TAG, "request() bind timeCost: " + (currentTimeMillis2 - currentTimeMillis));
                            String request = bindService.request(bitmap, str);
                            LogUtil.i(TAG, "request() request timeCost: " + (System.currentTimeMillis() - currentTimeMillis2));
                            LogUtil.i(TAG, "request() done");
                            synchronized (this.lock) {
                                try {
                                    this.runnings.remove(obj);
                                    if (this.runnings.isEmpty()) {
                                        this.handler.postDelayed(this.unBindTask, 600000);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            return request;
                        } catch (ParseException e) {
                            LogUtil.e(TAG, "request() fail, " + e.getClass().getName() + EventType.EventAssociationExtra.JOINT + e.getMessage());
                            throw e;
                        }
                    } catch (IllegalStateException e2) {
                        LogUtil.e(TAG, "request() fail, illegal state:" + e2.getMessage());
                        throw new ParseException(ParseException.COMMUNICATE_ERROR_BMP_RELEASED, e2.getClass().getName() + EventType.EventAssociationExtra.JOINT + e2.getMessage());
                    }
                } catch (RemoteException e3) {
                    LogUtil.e(TAG, "request() fail, " + e3.getClass().getName() + EventType.EventAssociationExtra.JOINT + e3.getMessage());
                    throw new ParseException(ParseException.COMMUNICATE_ERROR_REMOTE_EXCEPTION, e3.getClass().getName() + EventType.EventAssociationExtra.JOINT + e3.getMessage());
                }
            } catch (Exception e4) {
                LogUtil.e(TAG, "request() fail, " + e4.getClass().getName() + EventType.EventAssociationExtra.JOINT + e4.getMessage());
                throw new ParseException(ParseException.COMMUNICATE_ERROR_OTHER_EXP, e4.getClass().getName() + EventType.EventAssociationExtra.JOINT + e4.getMessage());
            }
        } catch (Throwable th3) {
            synchronized (this.lock) {
                try {
                    this.runnings.remove(obj);
                    if (this.runnings.isEmpty()) {
                        this.handler.postDelayed(this.unBindTask, 600000);
                    }
                    throw th3;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public boolean unBindService() {
        LogUtil.i(TAG, "unBindService() start");
        synchronized (this.lock) {
            if (!this.runnings.isEmpty()) {
                LogUtil.i(TAG, "unBindService() fail, other task is running");
                return false;
            } else if (this.mRemoteService != null) {
                try {
                    this.context.unbindService(this.mConnection);
                    LogUtil.i(TAG, "unBindService() success");
                    this.mRemoteService = null;
                    return true;
                } catch (Exception unused) {
                    throw new ParseException(ParseException.COMMUNICATE_ERROR_UNBIND_SERVICE_FAILED);
                }
            } else {
                LogUtil.i(TAG, "unBindService() already done");
                return true;
            }
        }
    }
}
