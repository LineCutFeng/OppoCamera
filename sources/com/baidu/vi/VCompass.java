package com.baidu.vi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Message;
import java.util.List;

/* loaded from: classes.dex */
public class VCompass {
    @SuppressLint({"HandlerLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static final Handler f1221a = new a();
    private float c;
    private SensorManager b = null;
    private float d = 2.0f;
    private int e = 0;
    private SensorEventListener f = new b();

    /* loaded from: classes.dex */
    public static class a extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            VCompass vCompass = (VCompass) message.obj;
            if (vCompass != null) {
                int i = message.what;
                if (i == 1) {
                    Context context = VIContext.getContext();
                    if (vCompass.b == null) {
                        vCompass.b = (SensorManager) context.getSystemService("sensor");
                    }
                    List<Sensor> sensorList = vCompass.b.getSensorList(3);
                    if (sensorList.size() > 0) {
                        vCompass.b.registerListener(vCompass.f, sensorList.get(0), 1);
                    }
                } else if (i == 2) {
                    vCompass.b.unregisterListener(vCompass.f);
                }
            }
        }
    }

    private float a(float f, float f2, float f3) {
        float f4 = f - f2;
        if (f4 > 180.0f || f4 < -180.0f) {
            return f2;
        }
        return (f4 < (-f3) || f3 < f4) ? (f + f2) / 2.0f : f;
    }

    /* access modifiers changed from: private */
    public native void updateCompass(int i);

    /* access modifiers changed from: private */
    public float a(float f) {
        float a2 = a(this.c, f, this.d);
        this.c = a2;
        return a2;
    }

    /* loaded from: classes.dex */
    public class b implements SensorEventListener {
        public b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 3) {
                VCompass.this.updateCompass((int) VCompass.this.a(sensorEvent.values[0]));
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }
    }
}
