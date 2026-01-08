package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AdjustRecord.kt */
@SourceDebugExtension({"SMAP\nAdjustRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjustRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/adjustment/AdjustRecordKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,372:1\n215#2,2:373\n*S KotlinDebug\n*F\n+ 1 AdjustRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/adjustment/AdjustRecordKt\n*L\n321#1:373,2\n*E\n"})
/* loaded from: classes10.dex */
public final class iv {
    public static final gv a(yde yde) {
        Boolean bool;
        boolean z;
        Boolean bool2;
        boolean z2;
        Boolean bool3;
        boolean z3;
        Boolean bool4;
        boolean z4;
        String str;
        List list;
        Boolean bool5;
        boolean z5;
        boolean z6;
        Intrinsics.checkNotNullParameter(yde, "<this>");
        ArrayMap<String, Object> d = yde.d();
        float c = c(d.get(Const.KEY_ADJUSTMENT_AUTO));
        Object obj = d.get("key_auto_switch");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj).booleanValue();
        float c2 = c(d.get(Const.KEY_ADJUSTMENT_EXPOSURE));
        Object obj2 = d.get("key_exposure_switch");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        float c3 = c(d.get(Const.KEY_ADJUSTMENT_CONTRAST));
        Object obj3 = d.get("key_contrast_switch");
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue3 = ((Boolean) obj3).booleanValue();
        float c4 = c(d.get(Const.KEY_ADJUSTMENT_TEMPERATURE));
        Object obj4 = d.get("key_temperature_switch");
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue4 = ((Boolean) obj4).booleanValue();
        float c5 = c(d.get(Const.KEY_ADJUSTMENT_HIGHLIGHT));
        Object obj5 = d.get("key_highlight_switch");
        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue5 = ((Boolean) obj5).booleanValue();
        float c6 = c(d.get(Const.KEY_ADJUSTMENT_VIBRANCE));
        Object obj6 = d.get("key_vibrance_switch");
        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue6 = ((Boolean) obj6).booleanValue();
        float c7 = c(d.get(Const.KEY_ADJUSTMENT_BRIGHTNESS));
        Object obj7 = d.get("key_brightness_switch");
        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue7 = ((Boolean) obj7).booleanValue();
        float c8 = c(d.get(Const.KEY_ADJUSTMENT_SHADOW));
        Object obj8 = d.get("key_shadow_switch");
        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue8 = ((Boolean) obj8).booleanValue();
        float c9 = c(d.get(Const.KEY_ADJUSTMENT_TINT));
        Object obj9 = d.get("key_tint_switch");
        Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue9 = ((Boolean) obj9).booleanValue();
        float c10 = c(d.get(Const.KEY_ADJUSTMENT_SHARPEN));
        Object obj10 = d.get("key_sharpen_switch");
        Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue10 = ((Boolean) obj10).booleanValue();
        float c11 = c(d.get(Const.KEY_ADJUSTMENT_DEFINITION));
        Object obj11 = d.get("key_definition_switch");
        Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue11 = ((Boolean) obj11).booleanValue();
        float c12 = c(d.get(Const.KEY_ADJUSTMENT_VIGNETTE));
        Object obj12 = d.get("key_vignette_switch");
        Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue12 = ((Boolean) obj12).booleanValue();
        float c13 = c(d.get(Const.KEY_ADJUSTMENT_SATURATION));
        Object obj13 = d.get("key_saturation_switch");
        Boolean bool6 = null;
        if (obj13 instanceof Boolean) {
            bool = (Boolean) obj13;
        } else {
            bool = null;
        }
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = true;
        }
        float c14 = c(d.get(Const.KEY_ADJUSTMENT_BLACKPOINT));
        Object obj14 = d.get("key_blackpoint_switch");
        if (obj14 instanceof Boolean) {
            bool2 = (Boolean) obj14;
        } else {
            bool2 = null;
        }
        if (bool2 != null) {
            z2 = bool2.booleanValue();
        } else {
            z2 = true;
        }
        float c15 = c(d.get(Const.KEY_ADJUSTMENT_DENOISE));
        Object obj15 = d.get("key_denoise_switch");
        if (obj15 instanceof Boolean) {
            bool3 = (Boolean) obj15;
        } else {
            bool3 = null;
        }
        if (bool3 != null) {
            z3 = bool3.booleanValue();
        } else {
            z3 = true;
        }
        float c16 = c(d.get(Const.KEY_ADJUSTMENT_BRILLIANCE));
        Object obj16 = d.get("key_brilliance_switch");
        if (obj16 instanceof Boolean) {
            bool4 = (Boolean) obj16;
        } else {
            bool4 = null;
        }
        if (bool4 != null) {
            z4 = bool4.booleanValue();
        } else {
            z4 = true;
        }
        Object obj17 = d.get(Constants.GLOBAL_KEY_EXECUTE_COMMAND);
        if (obj17 instanceof String) {
            str = (String) obj17;
        } else {
            str = null;
        }
        boolean areEqual = Intrinsics.areEqual(str, Const.CMD_ADJUSTMENT_AUTO);
        Float valueOf = Float.valueOf(c(d.get(Const.KEY_ADJUSTMENT_FACES_LIST)));
        if (valueOf instanceof List) {
            list = (List) valueOf;
        } else {
            list = null;
        }
        Object obj18 = d.get("should_cached_for_user");
        if (obj18 instanceof Boolean) {
            bool5 = (Boolean) obj18;
        } else {
            bool5 = null;
        }
        if (bool5 != null) {
            z5 = bool5.booleanValue();
        } else {
            z5 = false;
        }
        Object obj19 = d.get(Const.KEY_ADJUSTMENT_CACHE);
        if (obj19 instanceof Boolean) {
            bool6 = (Boolean) obj19;
        }
        if (bool6 != null) {
            z6 = bool6.booleanValue();
        } else {
            z6 = true;
        }
        return new gv(c, booleanValue, c2, booleanValue2, c3, booleanValue3, c4, booleanValue4, c5, booleanValue5, c6, booleanValue6, c7, booleanValue7, c8, booleanValue8, c9, booleanValue9, c10, booleanValue10, c11, booleanValue11, c12, booleanValue12, c13, z, c14, z2, c15, z3, c16, z4, areEqual, list, z5, z6);
    }

    public static final gv b(gv gvVar) {
        Intrinsics.checkNotNullParameter(gvVar, "<this>");
        return new gv(0.0f, false, gvVar.B, gvVar.C, gvVar.D, gvVar.E, gvVar.F, gvVar.G, gvVar.L, gvVar.M, false, null, -821821441, 15);
    }

    public static final float c(Object obj) {
        if (obj instanceof Integer) {
            return (float) ((Number) obj).intValue();
        }
        if (obj instanceof Float) {
            return ((Number) obj).floatValue();
        }
        if (obj instanceof Double) {
            return (float) ((Number) obj).doubleValue();
        }
        kg8.h(null, "AdjustmentVM", "getValue: " + obj);
        return 0.0f;
    }
}
