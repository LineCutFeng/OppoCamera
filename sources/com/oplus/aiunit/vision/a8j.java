package com.oplus.aiunit.vision;

import android.graphics.PorterDuff;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.Layer;
import com.oplus.vfxsdk.common.UniformType;
import java.util.HashMap;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RuntimeShaderAnimator.kt */
@RequiresApi(33)
@SourceDebugExtension({"SMAP\nRuntimeShaderAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeShaderAnimator.kt\ncom/oplus/vfxsdk/rsview/RuntimeShaderAnimator\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,313:1\n215#2:314\n215#2,2:315\n216#2:317\n1855#3:318\n731#3,9:319\n1856#3:330\n37#4,2:328\n*S KotlinDebug\n*F\n+ 1 RuntimeShaderAnimator.kt\ncom/oplus/vfxsdk/rsview/RuntimeShaderAnimator\n*L\n38#1:314\n39#1:315,2\n38#1:317\n168#1:318\n194#1:319,9\n168#1:330\n194#1:328,2\n*E\n"})
/* loaded from: classes4.dex */
public abstract class a8j extends com.oplus.vfxsdk.common.a {
    public final e8j j;
    public final String k;
    public final HashMap<String, PorterDuff.Mode> l = new HashMap<>();

    /* compiled from: RuntimeShaderAnimator.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1829a;

        static {
            int[] iArr = new int[UniformType.values().length];
            try {
                iArr[UniformType.Int.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UniformType.Range.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UniformType.Float.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UniformType.Vec2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UniformType.Vec3.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[UniformType.Vec4.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f1829a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a8j(COEData cOEData, e8j e8j) {
        super(cOEData, 0);
        Intrinsics.checkNotNullParameter(cOEData, "coeData");
        Intrinsics.checkNotNullParameter(e8j, "options");
        this.j = e8j;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.k = simpleName;
    }

    public static PorterDuff.Mode i(a8j a8j) {
        Integer num;
        COEData cOEData = a8j.f16214a;
        Layer layer = (Layer) ArraysKt.getOrNull(cOEData.getLayers(), 0);
        Integer num2 = null;
        if (layer != null) {
            num = Integer.valueOf(layer.getBlendSfactor());
        } else {
            num = null;
        }
        Layer layer2 = (Layer) ArraysKt.getOrNull(cOEData.getLayers(), 0);
        if (layer2 != null) {
            num2 = Integer.valueOf(layer2.getBlendDfactor());
        }
        String str = a8j.k;
        Log.d(str, "getPorterDuffMode srcFactor:" + num + ", dstFactor:" + num2);
        if (num == null || num2 == null) {
            return PorterDuff.Mode.SRC_OVER;
        }
        String str2 = num + "+" + num2;
        PorterDuff.Mode orDefault = a8j.l.getOrDefault(str2, PorterDuff.Mode.SRC_OVER);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        PorterDuff.Mode mode = orDefault;
        Log.d(str, "getPorterDuffMode, key: " + str2 + " mode:" + mode.name());
        return mode;
    }

    @RequiresApi(33)
    public final <T> void j(String str, T... tArr) {
        v93 c;
        Intrinsics.checkNotNullParameter(tArr, "value");
        if (str != null && (c = c(str)) != null) {
            c.d = true;
            int length = tArr.length;
            if (length != 0) {
                int i = 0;
                if (length != 1) {
                    T t = tArr[0];
                    if (t instanceof Integer) {
                        int[] iArr = new int[tArr.length];
                        int length2 = tArr.length;
                        while (i < length2) {
                            T t2 = tArr[i];
                            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.Int");
                            iArr[i] = ((Integer) t2).intValue();
                            i++;
                        }
                        Intrinsics.checkNotNullParameter(iArr, "values");
                        c.c = iArr;
                    } else if (t instanceof Float) {
                        float[] fArr = new float[tArr.length];
                        int length3 = tArr.length;
                        while (i < length3) {
                            T t3 = tArr[i];
                            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type kotlin.Float");
                            fArr[i] = ((Float) t3).floatValue();
                            i++;
                        }
                        Intrinsics.checkNotNullParameter(fArr, "values");
                        c.c = fArr;
                    }
                } else {
                    T t4 = tArr[0];
                    Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type kotlin.Any");
                    c.c(t4);
                }
            }
        }
    }

    public final void k(int i, String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(obj, "value");
        v93 c = c(str);
        if (c != null) {
            c.d = true;
            Object obj2 = c.c;
            if (obj2 == null) {
                return;
            }
            if (obj2 instanceof float[]) {
                ((float[]) obj2)[i] = ((Float) obj).floatValue();
                return;
            }
            Intrinsics.checkNotNullParameter(obj, "values");
            c.c = obj;
        }
    }
}
