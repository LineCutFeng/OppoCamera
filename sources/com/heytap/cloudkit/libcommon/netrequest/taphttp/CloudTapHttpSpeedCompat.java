package com.heytap.cloudkit.libcommon.netrequest.taphttp;

import androidx.annotation.Keep;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libcommon.netrequest.taphttp.CloudSpeedListener;
import com.heytap.cloudkit.libcommon.netrequest.taphttp.CloudTapHttpSpeedCompat;
import com.heytap.common.iinterface.SpeedListener;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.mq3;
import com.oplus.aiunit.vision.s65;
import com.oplus.aiunit.vision.tr4;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

@Keep
/* loaded from: classes6.dex */
public class CloudTapHttpSpeedCompat {
    private static final String TAG = "CloudTapHttpSpeedCompat";

    @Keep
    /* loaded from: classes6.dex */
    public static class CloudTapHttpSpeedCompatHolder {
        private static final CloudTapHttpSpeedCompat cloudTapHttpSpeedCompat = new CloudTapHttpSpeedCompat();

        private CloudTapHttpSpeedCompatHolder() {
        }
    }

    private Object dispatchSpeedListener(CloudSpeedListener cloudSpeedListener, Method method, Object[] objArr) {
        if ("downSpeedCallback".equals(method.getName())) {
            cloudSpeedListener.downSpeedCallback(((Double) objArr[0]).doubleValue(), ((Double) objArr[1]).doubleValue());
            return null;
        } else if (!"upSpeedCallback".equals(method.getName())) {
            return null;
        } else {
            cloudSpeedListener.upSpeedCallback(((Double) objArr[0]).doubleValue(), ((Double) objArr[1]).doubleValue());
            return null;
        }
    }

    public static CloudTapHttpSpeedCompat getInstance() {
        return CloudTapHttpSpeedCompatHolder.cloudTapHttpSpeedCompat;
    }

    private Object getSpeedDispatcherInstance(int i) {
        OkHttpClient okHttpClient = mq3.b().d.get(Integer.valueOf(i));
        if (okHttpClient == null) {
            el3.h(TAG, "getSpeedDispatcherInstance limitIOHttpClient null");
            return null;
        }
        Object f = tr4.f(okHttpClient, "getSpeedDispatcher", new Class[0], null);
        if (f != null) {
            return f;
        }
        el3.b(TAG, "getSpeedDispatcherInstance limitIOHttpClient.getSpeedDispatcher() == null");
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object lambda$registerSpeedListener$0(CloudSpeedListener cloudSpeedListener, Object obj, Method method, Object[] objArr) {
        el3.a(TAG, "invoke method:" + method);
        return dispatchSpeedListener(cloudSpeedListener, method, objArr);
    }

    public final boolean registerSpeedListener(int i, CloudSpeedListener cloudSpeedListener, int i2, TimeUnit timeUnit) {
        Boolean bool = null;
        try {
            Object newProxyInstance = Proxy.newProxyInstance(CloudTapHttpSpeedCompat.class.getClassLoader(), new Class[]{SpeedListener.class}, new InvocationHandler(cloudSpeedListener) { // from class: com.oplus.aiunit.vision.bv3
                public final /* synthetic */ CloudSpeedListener b;

                {
                    this.b = r2;
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return CloudTapHttpSpeedCompat.a(CloudTapHttpSpeedCompat.this, this.b, obj, method, objArr);
                }
            });
            Object speedDispatcherInstance = getSpeedDispatcherInstance(i);
            if (speedDispatcherInstance != null) {
                Object f = tr4.f(speedDispatcherInstance, "registerSpeedListener", new Class[]{SpeedListener.class, Integer.TYPE, TimeUnit.class}, new Object[]{newProxyInstance, Integer.valueOf(i2), timeUnit});
                if (f != null) {
                    bool = (Boolean) f;
                }
                el3.d(TAG, "registerSpeedListener returnResult:" + bool);
            }
        } catch (Exception e) {
            s65.a(e, new StringBuilder("exception "), TAG);
        }
        if (bool == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void setDownSpeedLimit(double d) {
        Class[] clsArr = {Double.TYPE};
        Object[] objArr = {Double.valueOf(d)};
        Object speedDispatcherInstance = getSpeedDispatcherInstance(CloudIOType.DOWNLOAD.getType());
        if (speedDispatcherInstance != null) {
            tr4.f(speedDispatcherInstance, "setDownSpeedLimit", clsArr, objArr);
        }
    }

    public final void setDownSpeedUpperBound(long j) {
        Class[] clsArr = {Long.TYPE};
        Object[] objArr = {Long.valueOf(j)};
        Object speedDispatcherInstance = getSpeedDispatcherInstance(CloudIOType.DOWNLOAD.getType());
        if (speedDispatcherInstance != null) {
            tr4.f(speedDispatcherInstance, "setDownSpeedUpperBound", clsArr, objArr);
        }
    }

    public final void setUpSpeedLimit(double d) {
        Class[] clsArr = {Double.TYPE};
        Object[] objArr = {Double.valueOf(d)};
        Object speedDispatcherInstance = getSpeedDispatcherInstance(CloudIOType.UPLOAD.getType());
        if (speedDispatcherInstance != null) {
            tr4.f(speedDispatcherInstance, "setUpSpeedLimit", clsArr, objArr);
        }
    }

    public final void setUpSpeedUpperBound(long j) {
        Class[] clsArr = {Long.TYPE};
        Object[] objArr = {Long.valueOf(j)};
        Object speedDispatcherInstance = getSpeedDispatcherInstance(CloudIOType.UPLOAD.getType());
        if (speedDispatcherInstance != null) {
            tr4.f(speedDispatcherInstance, "setUpSpeedUpperBound", clsArr, objArr);
        }
    }

    public final void unregisterSpeedListener(int i) {
        Object speedDispatcherInstance = getSpeedDispatcherInstance(i);
        if (speedDispatcherInstance != null) {
            tr4.f(speedDispatcherInstance, "unregisterSpeedListener", new Class[0], null);
        }
    }
}
