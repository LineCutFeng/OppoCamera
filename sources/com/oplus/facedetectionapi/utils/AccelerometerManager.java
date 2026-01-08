package com.oplus.facedetectionapi.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.oplus.facedetectionapi.model.FaceOrientation;

/* loaded from: classes5.dex */
public class AccelerometerManager {
    private static AccelerometerManager instance;
    private AccelerometerSensorListener mAccListener;
    private boolean mHasStarted = false;
    private SensorManager mSensorManager;

    private AccelerometerManager() {
    }

    public static int getDegree(boolean z) {
        return getDir(z) * 90;
    }

    public static int getDir(boolean z) {
        return getInstance().getDirection(z);
    }

    private int getDirection(boolean z) {
        AccelerometerSensorListener accelerometerSensorListener = this.mAccListener;
        if (accelerometerSensorListener == null) {
            return -1;
        }
        int i = accelerometerSensorListener.dir;
        if (!z || (i & 1) != 1) {
            return i;
        }
        return i ^ 2;
    }

    public static FaceOrientation getFaceOrientation(boolean z) {
        return getFaceOrientation(getDir(z));
    }

    public static AccelerometerManager getInstance() {
        if (instance == null) {
            instance = new AccelerometerManager();
        }
        return instance;
    }

    private void registerListener(Context context) {
        if (!this.mHasStarted) {
            this.mHasStarted = true;
            SensorManager sensorManager = (SensorManager) context.getApplicationContext().getSystemService("sensor");
            this.mSensorManager = sensorManager;
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            if (defaultSensor != null) {
                AccelerometerSensorListener accelerometerSensorListener = new AccelerometerSensorListener();
                this.mAccListener = accelerometerSensorListener;
                this.mSensorManager.registerListener(accelerometerSensorListener, defaultSensor, 3);
            }
        }
    }

    public static void start(Context context) {
        getInstance().registerListener(context);
    }

    public static void stop() {
        getInstance().unregisterListener();
    }

    private void unregisterListener() {
        SensorManager sensorManager;
        if (this.mHasStarted && (sensorManager = this.mSensorManager) != null) {
            this.mHasStarted = false;
            sensorManager.unregisterListener(this.mAccListener);
        }
    }

    public static int getDegree() {
        return getDir() * 90;
    }

    public static int getDir() {
        return getDir(false);
    }

    public static FaceOrientation getFaceOrientation(int i) {
        if (i == 0) {
            return FaceOrientation.UP;
        }
        if (i == 1) {
            return FaceOrientation.LEFT;
        }
        if (i == 2) {
            return FaceOrientation.DOWN;
        }
        if (i != 3) {
            return FaceOrientation.UNKNOWN;
        }
        return FaceOrientation.RIGHT;
    }

    /* loaded from: classes5.dex */
    public class AccelerometerSensorListener implements SensorEventListener {
        private int dir;

        private AccelerometerSensorListener() {
            this.dir = -1;
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float f = fArr[0];
                float f2 = fArr[1];
                if (Math.abs(f) <= 0.5f && Math.abs(f2) <= 0.5f) {
                    return;
                }
                if (Math.abs(f) > Math.abs(f2)) {
                    if (f > 0.0f) {
                        this.dir = 0;
                    } else {
                        this.dir = 2;
                    }
                } else if (f2 > 0.0f) {
                    this.dir = 1;
                } else {
                    this.dir = 3;
                }
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }
    }
}
