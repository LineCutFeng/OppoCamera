package com.oplus.aiunit.vision;

import java.util.function.UnaryOperator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class edb implements UnaryOperator {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Long l;
        long j;
        Long l2;
        long j2;
        Boolean bool;
        boolean z;
        Boolean bool2;
        boolean z2;
        Long l3;
        long j3;
        Long l4;
        long j4;
        Boolean bool3;
        boolean z3;
        Float f;
        float f2;
        Long l5;
        long j5;
        Long l6;
        long j6;
        Integer num;
        int i;
        Integer num2;
        int i2;
        long j7;
        yde yde = (yde) obj;
        Intrinsics.checkNotNullParameter(yde, "it");
        if (yde instanceof gv) {
            return iv.a(yde);
        }
        if (!(yde instanceof t6e)) {
            return yde;
        }
        t6e t6e = (t6e) yde;
        Object obj2 = t6e.d().get("olive_cover_time");
        Long l7 = null;
        if (obj2 instanceof Long) {
            l = (Long) obj2;
        } else {
            l = null;
        }
        if (l != null) {
            j = l.longValue();
        } else {
            j = 0;
        }
        Object obj3 = t6e.d().get("olive_original_time");
        if (obj3 instanceof Long) {
            l2 = (Long) obj3;
        } else {
            l2 = null;
        }
        if (l2 != null) {
            j2 = l2.longValue();
        } else {
            j2 = 0;
        }
        Object obj4 = t6e.d().get("olive_enable");
        if (obj4 instanceof Boolean) {
            bool = (Boolean) obj4;
        } else {
            bool = null;
        }
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = true;
        }
        Object obj5 = t6e.d().get("olive_sound_enable");
        if (obj5 instanceof Boolean) {
            bool2 = (Boolean) obj5;
        } else {
            bool2 = null;
        }
        if (bool2 != null) {
            z2 = bool2.booleanValue();
        } else {
            z2 = true;
        }
        Object obj6 = t6e.d().get("olive_play_in");
        if (obj6 instanceof Long) {
            l3 = (Long) obj6;
        } else {
            l3 = null;
        }
        if (l3 != null) {
            j3 = l3.longValue();
        } else {
            j3 = 0;
        }
        Object obj7 = t6e.d().get("olive_play_out");
        if (obj7 instanceof Long) {
            l4 = (Long) obj7;
        } else {
            l4 = null;
        }
        if (l4 != null) {
            j4 = l4.longValue();
        } else {
            j4 = -1;
        }
        Object obj8 = t6e.d().get("olive_slow_motion_enable");
        if (obj8 instanceof Boolean) {
            bool3 = (Boolean) obj8;
        } else {
            bool3 = null;
        }
        if (bool3 != null) {
            z3 = bool3.booleanValue();
        } else {
            z3 = false;
        }
        Object obj9 = t6e.d().get("olive_multiple");
        if (obj9 instanceof Float) {
            f = (Float) obj9;
        } else {
            f = null;
        }
        if (f != null) {
            f2 = f.floatValue();
        } else {
            f2 = 4.0f;
        }
        Object obj10 = t6e.d().get("olive_trim_In");
        if (obj10 instanceof Long) {
            l5 = (Long) obj10;
        } else {
            l5 = null;
        }
        if (l5 != null) {
            j5 = l5.longValue();
        } else {
            j5 = 0;
        }
        Object obj11 = t6e.d().get("olive_trim_out");
        if (obj11 instanceof Long) {
            l6 = (Long) obj11;
        } else {
            l6 = null;
        }
        if (l6 != null) {
            j6 = l6.longValue();
        } else {
            j6 = -1;
        }
        Object obj12 = t6e.d().get("olive_slow_width");
        if (obj12 instanceof Integer) {
            num = (Integer) obj12;
        } else {
            num = null;
        }
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        Object obj13 = t6e.d().get("olive_slow_height");
        if (obj13 instanceof Integer) {
            num2 = (Integer) obj13;
        } else {
            num2 = null;
        }
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        Object obj14 = t6e.d().get("olive_slow_duration");
        if (obj14 instanceof Long) {
            l7 = (Long) obj14;
        }
        if (l7 != null) {
            j7 = l7.longValue();
        } else {
            j7 = 0;
        }
        return new t6e(j, j2, z, z2, j3, j4, z3, f2, j5, j6, i, i2, j7, 2108);
    }
}
