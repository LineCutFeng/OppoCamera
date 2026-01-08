package com.oplus.aiunit.vision;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SensorHelper.kt */
@SourceDebugExtension({"SMAP\nSensorHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SensorHelper.kt\ncom/oplus/vfxsdk/naive/coe/engine/Sensor/SensorHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n1855#2,2:179\n1855#2,2:181\n1855#2,2:183\n*S KotlinDebug\n*F\n+ 1 SensorHelper.kt\ncom/oplus/vfxsdk/naive/coe/engine/Sensor/SensorHelper\n*L\n119#1:179,2\n141#1:181,2\n150#1:183,2\n*E\n"})
/* loaded from: classes4.dex */
public final class jyj implements SensorEventListener {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f6093a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final LinkedHashMap c = new LinkedHashMap();
    public final LinkedHashMap d = new LinkedHashMap();
    public final int e = 3;

    /* compiled from: SensorHelper.kt */
    /* loaded from: classes4.dex */
    public static final class a extends Lambda implements Function0<SensorManager> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SensorManager invoke() {
            Object systemService = this.$context.getSystemService("sensor");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            return (SensorManager) systemService;
        }
    }

    public jyj(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6093a = LazyKt.lazy(new a(context));
    }

    public final void a() {
        LinkedHashMap linkedHashMap = this.c;
        for (Number number : CollectionsKt.toList(linkedHashMap.keySet())) {
            int intValue = number.intValue();
            if (((Set) linkedHashMap.remove(Integer.valueOf(intValue))) != null) {
                LinkedHashMap linkedHashMap2 = this.d;
                Sensor sensor = (Sensor) linkedHashMap2.get(Integer.valueOf(intValue));
                if (sensor != null) {
                    ((SensorManager) this.f6093a.getValue()).unregisterListener(this, sensor);
                    Sensor sensor2 = (Sensor) linkedHashMap2.remove(Integer.valueOf(intValue));
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
        this.b.post(new yz4(3, this, sensor));
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Intrinsics.checkNotNullParameter(sensorEvent, NotificationCompat.CATEGORY_EVENT);
        this.b.post(new uyb(5, this, sensorEvent));
    }
}
