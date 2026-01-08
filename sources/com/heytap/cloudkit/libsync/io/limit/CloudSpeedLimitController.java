package com.heytap.cloudkit.libsync.io.limit;

import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libcommon.netrequest.taphttp.CloudSpeedListener;
import com.heytap.cloudkit.libcommon.netrequest.taphttp.CloudTapHttpSpeedCompat;
import com.heytap.cloudkit.libsync.io.CloudIOConfig;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.net.CloudIOLimitResult;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.kn3;
import com.oplus.aiunit.vision.mq3;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public class CloudSpeedLimitController implements kn3.a {
    private static final long SPEED_UP_256 = 256;
    private static final long SPEED_UP_GAP = 1024;
    private static final String TAG = "CloudSpeedLimitController";
    private static volatile CloudSpeedLimitController cloudSpeedLimitController;
    private final Map<String, ICloudSpeedLimiter> cloudSpeedLimiterMap;
    private boolean register = false;
    private double downSpeed = -1.0d;
    private double upSpeed = -1.0d;
    private double maxDownSpeed = 0.0d;
    private double maxUpSpeed = 0.0d;

    /* loaded from: classes6.dex */
    public static class MySpeedListener implements CloudSpeedListener {
        private final WeakReference<CloudSpeedLimitController> speedLimitControllerWeakReference;

        public MySpeedListener(WeakReference<CloudSpeedLimitController> weakReference) {
            this.speedLimitControllerWeakReference = weakReference;
        }

        @Override // com.heytap.cloudkit.libcommon.netrequest.taphttp.CloudSpeedListener
        public void downSpeedCallback(double d, double d2) {
            CloudIOLogger.d(CloudSpeedLimitController.TAG, "downSpeedCallback downSpeed:" + d + " downLimit:" + d2);
            CloudSpeedLimitController cloudSpeedLimitController = this.speedLimitControllerWeakReference.get();
            if (cloudSpeedLimitController != null) {
                cloudSpeedLimitController.setDownSpeed(d);
                CloudIOLogger.d(CloudSpeedLimitController.TAG, "downSpeedCallback maxDownSpeed:" + cloudSpeedLimitController.maxDownSpeed);
                if (d < CloudIOConfig.getMinDownSpeed()) {
                    CloudIOLogger.w(CloudSpeedLimitController.TAG, "downSpeedCallback speed too low,restore down speed");
                    cloudSpeedLimitController.restoreDownSpeed();
                }
            }
        }

        @Override // com.heytap.cloudkit.libcommon.netrequest.taphttp.CloudSpeedListener
        public void upSpeedCallback(double d, double d2) {
            CloudIOLogger.d(CloudSpeedLimitController.TAG, "upSpeedCallback upSpeed:" + d + " upLimit:" + d2);
            CloudSpeedLimitController cloudSpeedLimitController = this.speedLimitControllerWeakReference.get();
            if (cloudSpeedLimitController != null) {
                cloudSpeedLimitController.setUpSpeed(d);
                CloudIOLogger.d(CloudSpeedLimitController.TAG, "upSpeedCallback maxUpSpeed:" + cloudSpeedLimitController.maxUpSpeed);
                if (d < CloudIOConfig.getMinUpSpeed()) {
                    CloudIOLogger.w(CloudSpeedLimitController.TAG, "upSpeedCallback speed too low,restore up speed");
                    cloudSpeedLimitController.restoreUpSpeed();
                }
            }
        }
    }

    private CloudSpeedLimitController() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.cloudSpeedLimiterMap = linkedHashMap;
        linkedHashMap.put(CloudSpeedLimitType.SERVER.type, new CloudServerSpeedLimiter());
        linkedHashMap.put(CloudSpeedLimitType.APP.type, new CloudAppSpeedLimiter());
        kn3.a().f6388a.add(this);
        mq3 b = mq3.b();
        AnonymousClass1 r1 = new mq3.a() { // from class: com.heytap.cloudkit.libsync.io.limit.CloudSpeedLimitController.1
            @Override // com.oplus.aiunit.vision.mq3.a
            public void setSuccess() {
                CloudIOLogger.i(CloudSpeedLimitController.TAG, "setLimitIOHttpClientListener setSuccess");
                CloudSpeedLimitController.this.checkAndLimitSpeed();
            }
        };
        if (b.e == null) {
            b.e = r1;
        }
    }

    private synchronized void clearMaxSpeed() {
        this.maxDownSpeed = 0.0d;
        this.maxUpSpeed = 0.0d;
        this.downSpeed = -1.0d;
        this.upSpeed = -1.0d;
        restoreDownSpeed();
        restoreUpSpeed();
        CloudIOLogger.i(TAG, "clearMaxSpeed");
    }

    private void doDownLimitSpeed(double d) {
        CloudIOLogger.d(TAG, "doDownLimitSpeed limitPercent:" + d + ", downSpeed:" + this.downSpeed);
        double d2 = this.downSpeed;
        double d3 = 0.0d;
        if (d2 >= 0.0d) {
            if (d2 < CloudIOConfig.getMinDownSpeed()) {
                CloudTapHttpSpeedCompat.getInstance().setDownSpeedLimit(1.0d);
                CloudIOLogger.i(TAG, "doDownLimitSpeed restoreDownSpeed downSpeed:" + this.downSpeed);
                restoreDownSpeed();
                return;
            }
            double d4 = this.maxDownSpeed;
            if (d4 > 1.0d) {
                d3 = this.downSpeed / d4;
            }
            CloudIOLogger.d(TAG, "doDownLimitSpeed currentDownPercent:" + d3 + ", limitPercent:" + d);
            if (d3 < d) {
                long j = (long) (this.downSpeed + 256.0d);
                CloudIOLogger.i(TAG, "doDownLimitSpeed up speed limit abs:" + j);
                CloudTapHttpSpeedCompat.getInstance().setDownSpeedUpperBound(j * 1024);
                return;
            }
            long j2 = (long) (this.maxDownSpeed * d);
            CloudIOLogger.i(TAG, "doDownLimitSpeed apply speed limit abs:" + j2);
            if (j2 > 0) {
                CloudTapHttpSpeedCompat.getInstance().setDownSpeedUpperBound(j2 * 1024);
            }
        }
    }

    private void doLimitSpeed(ICloudSpeedLimiter iCloudSpeedLimiter) {
        registerSpeedListener();
        double limitPercent = iCloudSpeedLimiter.limitPercent();
        doDownLimitSpeed(limitPercent);
        doUpLimitSpeed(limitPercent);
    }

    private void doUpLimitSpeed(double d) {
        CloudIOLogger.i(TAG, "doUpLimitSpeed limitPercent:" + d + ", upSpeed:" + this.upSpeed);
        double d2 = this.upSpeed;
        double d3 = 0.0d;
        if (d2 >= 0.0d) {
            if (d2 < CloudIOConfig.getMinUpSpeed()) {
                CloudIOLogger.i(TAG, "doUpLimitSpeed restoreUpSpeed upSpeed:" + this.upSpeed);
                restoreUpSpeed();
                return;
            }
            double d4 = this.maxUpSpeed;
            if (d4 > 1.0d) {
                d3 = this.upSpeed / d4;
            }
            CloudIOLogger.i(TAG, "doUpLimitSpeed currentUploadPercent:" + d3 + ", limitPercent:" + d);
            if (d3 < d) {
                long j = (long) (this.upSpeed + 256.0d);
                CloudIOLogger.i(TAG, "doUpLimitSpeed up speed limit abs:" + j);
                CloudTapHttpSpeedCompat.getInstance().setUpSpeedUpperBound(j * 1024);
                return;
            }
            long j2 = (long) (this.maxUpSpeed * d);
            StringBuilder a2 = gq.a("doUpLimitSpeed apply speed limit abs:", j2, ", maxUpSpeed:");
            a2.append(this.maxUpSpeed);
            CloudIOLogger.i(TAG, a2.toString());
            if (j2 > 0) {
                CloudTapHttpSpeedCompat.getInstance().setUpSpeedUpperBound(j2 * 1024);
            }
        }
    }

    public static CloudSpeedLimitController getInstance() {
        if (cloudSpeedLimitController == null) {
            synchronized (CloudSpeedLimitController.class) {
                if (cloudSpeedLimitController == null) {
                    cloudSpeedLimitController = new CloudSpeedLimitController();
                }
            }
        }
        return cloudSpeedLimitController;
    }

    private synchronized void registerSpeedListener() {
        try {
            if (!this.register) {
                CloudTapHttpSpeedCompat instance = CloudTapHttpSpeedCompat.getInstance();
                int type = CloudIOType.UPLOAD.getType();
                MySpeedListener mySpeedListener = new MySpeedListener(new WeakReference(this));
                TimeUnit timeUnit = TimeUnit.SECONDS;
                instance.registerSpeedListener(type, mySpeedListener, 8, timeUnit);
                this.register = CloudTapHttpSpeedCompat.getInstance().registerSpeedListener(CloudIOType.DOWNLOAD.getType(), new MySpeedListener(new WeakReference(this)), 8, timeUnit);
                CloudIOLogger.i(TAG, "registerSpeedListener register:" + this.register);
            }
        } catch (Exception unused) {
            CloudIOLogger.e(TAG, "registerSpeedListener exception");
        }
    }

    /* access modifiers changed from: private */
    public void restoreDownSpeed() {
        CloudTapHttpSpeedCompat.getInstance().setDownSpeedLimit(1.0d);
    }

    /* access modifiers changed from: private */
    public void restoreUpSpeed() {
        CloudTapHttpSpeedCompat.getInstance().setUpSpeedLimit(1.0d);
    }

    /* access modifiers changed from: private */
    public synchronized void setDownSpeed(double d) {
        this.downSpeed = d;
        if (this.maxDownSpeed < d) {
            this.maxDownSpeed = d;
            checkAndLimitSpeed();
        }
    }

    private synchronized void setServerSpeedLimiter(ICloudSpeedLimiter iCloudSpeedLimiter) {
        ICloudSpeedLimiter iCloudSpeedLimiter2 = this.cloudSpeedLimiterMap.get(CloudSpeedLimitType.SERVER.type);
        if (iCloudSpeedLimiter2 != null) {
            iCloudSpeedLimiter2.setLimit(iCloudSpeedLimiter.isLimit());
            iCloudSpeedLimiter2.setLimitPercent(iCloudSpeedLimiter.limitPercent());
            iCloudSpeedLimiter2.setLimitToTs(iCloudSpeedLimiter.limitToTs());
            checkAndLimitSpeed();
        }
    }

    /* access modifiers changed from: private */
    public synchronized void setUpSpeed(double d) {
        this.upSpeed = d;
        if (this.maxUpSpeed < d) {
            this.maxUpSpeed = d;
            checkAndLimitSpeed();
        }
    }

    private synchronized void unRegisterSpeedListener() {
        try {
            if (this.register) {
                CloudTapHttpSpeedCompat.getInstance().unregisterSpeedListener(CloudIOType.UPLOAD.getType());
                CloudTapHttpSpeedCompat.getInstance().unregisterSpeedListener(CloudIOType.DOWNLOAD.getType());
                CloudIOLogger.i(TAG, "unRegisterSpeedListener ");
                this.register = false;
            }
        } catch (Exception unused) {
            CloudIOLogger.e(TAG, "unregisterSpeedListener exception");
        }
    }

    public synchronized void cancelAppSpeedLimiter() {
        ICloudSpeedLimiter iCloudSpeedLimiter = this.cloudSpeedLimiterMap.get(CloudSpeedLimitType.APP.type);
        if (iCloudSpeedLimiter != null) {
            iCloudSpeedLimiter.setLimit(false);
            iCloudSpeedLimiter.setLimitPercent(1.0d);
            CloudIOLogger.i(TAG, "cancelAppSpeedLimiter ");
            checkAndLimitSpeed();
        }
    }

    public synchronized void checkAndLimitSpeed() {
        CloudIOLogger.d(TAG, "checkAndLimitSpeed ");
        for (Map.Entry<String, ICloudSpeedLimiter> entry : this.cloudSpeedLimiterMap.entrySet()) {
            ICloudSpeedLimiter value = entry.getValue();
            if (value.isLimit()) {
                CloudIOLogger.i(TAG, "checkAndLimitSpeed apply " + value);
                doLimitSpeed(value);
                return;
            }
        }
        CloudIOLogger.i(TAG, "checkAndLimitSpeed not isLimit");
        restoreToNormalSpeed();
    }

    @Override // com.oplus.aiunit.vision.kn3.a
    public void onNetChange(int i) {
        CloudIOLogger.i(TAG, "onNetChange");
        clearMaxSpeed();
    }

    public synchronized void restoreToNormalSpeed() {
        restoreDownSpeed();
        restoreUpSpeed();
        unRegisterSpeedListener();
    }

    public synchronized void setAppSpeedLimiter(double d) {
        ICloudSpeedLimiter iCloudSpeedLimiter = this.cloudSpeedLimiterMap.get(CloudSpeedLimitType.APP.type);
        if (iCloudSpeedLimiter != null) {
            iCloudSpeedLimiter.setLimit(true);
            iCloudSpeedLimiter.setLimitPercent(d);
            CloudIOLogger.i(TAG, "setAppSpeedLimiter limitPercent:" + d);
            checkAndLimitSpeed();
        }
    }

    public synchronized void setServerLimitConfig(CloudIOLimitResult cloudIOLimitResult) {
        if (cloudIOLimitResult != null) {
            if (cloudIOLimitResult.speedRate > 0.0d && cloudIOLimitResult.limitSpeedMin > 0) {
                ICloudSpeedLimiter iCloudSpeedLimiter = this.cloudSpeedLimiterMap.get(CloudSpeedLimitType.SERVER.type);
                if (iCloudSpeedLimiter != null) {
                    if (cloudIOLimitResult.speedRate < iCloudSpeedLimiter.limitPercent()) {
                        CloudServerSpeedLimiter cloudServerSpeedLimiter = new CloudServerSpeedLimiter();
                        long currentTimeMillis = (((long) (cloudIOLimitResult.limitSpeedMin * 60)) * 1000) + System.currentTimeMillis();
                        cloudServerSpeedLimiter.setLimitPercent(cloudIOLimitResult.speedRate);
                        cloudServerSpeedLimiter.setLimitToTs(currentTimeMillis);
                        CloudIOLogger.i(TAG, "setServerLimitConfig apply " + cloudServerSpeedLimiter);
                        setServerSpeedLimiter(cloudServerSpeedLimiter);
                    }
                    return;
                }
                return;
            }
        }
        CloudServerSpeedLimiter cloudServerSpeedLimiter2 = new CloudServerSpeedLimiter();
        cloudServerSpeedLimiter2.setLimitPercent(1.0d);
        cloudServerSpeedLimiter2.setLimitToTs(0);
        CloudIOLogger.i(TAG, "setServerLimitConfig clear :" + cloudServerSpeedLimiter2);
        setServerSpeedLimiter(cloudServerSpeedLimiter2);
    }

    @Override // com.oplus.aiunit.vision.kn3.a
    public void onNetConnected() {
    }
}
