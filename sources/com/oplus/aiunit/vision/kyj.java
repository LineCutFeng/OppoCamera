package com.oplus.aiunit.vision;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* compiled from: SensorHelperWrapper.kt */
@SourceDebugExtension({"SMAP\nSensorHelperWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SensorHelperWrapper.kt\ncom/oplus/vfxsdk/naive/coe/engine/Sensor/SensorHelperWrapper\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n33#2,3:188\n1855#3,2:191\n1855#3,2:193\n*S KotlinDebug\n*F\n+ 1 SensorHelperWrapper.kt\ncom/oplus/vfxsdk/naive/coe/engine/Sensor/SensorHelperWrapper\n*L\n25#1:188,3\n103#1:191,2\n140#1:193,2\n*E\n"})
/* loaded from: classes4.dex */
public final class kyj {
    public static volatile kyj f;

    /* renamed from: a  reason: collision with root package name */
    public final jyj f6541a;
    public final b b = new b(Boolean.TRUE, this);
    public final LinkedHashMap c = new LinkedHashMap();
    public static final /* synthetic */ KProperty<Object>[] e = {it1.a(kyj.class, "isEnabled", "isEnabled()Z", 0)};
    public static final a d = new a();

    /* compiled from: SensorHelperWrapper.kt */
    @SourceDebugExtension({"SMAP\nSensorHelperWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SensorHelperWrapper.kt\ncom/oplus/vfxsdk/naive/coe/engine/Sensor/SensorHelperWrapper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
    /* loaded from: classes4.dex */
    public static final class a {
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 SensorHelperWrapper.kt\ncom/oplus/vfxsdk/naive/coe/engine/Sensor/SensorHelperWrapper\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n26#2,4:74\n30#2:79\n31#2,2:81\n33#2:84\n36#2,4:86\n215#3:78\n216#3:85\n1855#4:80\n1856#4:83\n*S KotlinDebug\n*F\n+ 1 SensorHelperWrapper.kt\ncom/oplus/vfxsdk/naive/coe/engine/Sensor/SensorHelperWrapper\n*L\n29#1:78\n29#1:85\n30#1:80\n30#1:83\n*E\n"})
    /* loaded from: classes4.dex */
    public static final class b extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kyj f6542a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Boolean bool, kyj kyj) {
            super(bool);
            this.f6542a = kyj;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            boolean z;
            Intrinsics.checkNotNullParameter(kProperty, "property");
            boolean booleanValue = bool2.booleanValue();
            if (bool.booleanValue() != booleanValue) {
                kyj kyj = this.f6542a;
                if (booleanValue) {
                    for (Map.Entry entry : kyj.c.entrySet()) {
                        int intValue = ((Number) entry.getKey()).intValue();
                        for (Function1 function1 : (Set) entry.getValue()) {
                            jyj jyj = kyj.f6541a;
                            jyj.getClass();
                            Intrinsics.checkNotNullParameter(function1, "listener");
                            LinkedHashMap linkedHashMap = jyj.c;
                            if (linkedHashMap.get(Integer.valueOf(intValue)) == null) {
                                linkedHashMap.put(Integer.valueOf(intValue), new LinkedHashSet());
                            }
                            Set set = (Set) linkedHashMap.get(Integer.valueOf(intValue));
                            boolean z2 = false;
                            if (set != null) {
                                z = set.add(function1);
                            } else {
                                z = false;
                            }
                            if (z) {
                                Set set2 = (Set) linkedHashMap.get(Integer.valueOf(intValue));
                                if (set2 != null && set2.size() == 1) {
                                    z2 = true;
                                }
                                if (z2) {
                                    Lazy lazy = jyj.f6093a;
                                    Sensor defaultSensor = ((SensorManager) lazy.getValue()).getDefaultSensor(intValue);
                                    if (defaultSensor != null) {
                                        if (((SensorManager) lazy.getValue()).registerListener(jyj, defaultSensor, jyj.e)) {
                                            jyj.d.put(Integer.valueOf(intValue), defaultSensor);
                                        } else {
                                            Set set3 = (Set) linkedHashMap.get(Integer.valueOf(intValue));
                                            if (set3 != null) {
                                                set3.remove(function1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return;
                }
                kyj.f6541a.a();
            }
        }
    }

    public kyj(Context context) {
        this.f6541a = new jyj(context);
        Delegates delegates = Delegates.INSTANCE;
    }
}
