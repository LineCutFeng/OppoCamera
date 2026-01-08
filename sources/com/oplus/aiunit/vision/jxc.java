package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import com.platform.usercenter.sdk.AcCheckUpgradeUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: MenuOperationManager.kt */
@SourceDebugExtension({"SMAP\nMenuOperationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuOperationManager.kt\ncom/oplus/gallery/business_lib/menuoperation/MenuOperationManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
/* loaded from: classes8.dex */
public final class jxc implements k2a {
    @JvmStatic
    public static final nxc e(int i, Map map, Function2 function2, Function1 function1) {
        HashMap hashMap;
        gxc gxc;
        if (map != null) {
            hashMap = new HashMap(map);
        } else {
            hashMap = new HashMap();
        }
        hashMap.put("track_call_time", String.valueOf(System.currentTimeMillis()));
        switch (i) {
            case 0:
                gxc = new w9d(hashMap, function2, function1);
                break;
            case 1:
                gxc = new uc4(hashMap, function2);
                break;
            case 2:
            case 27:
            case 37:
            case 47:
            default:
                throw new UnsupportedOperationException();
            case 3:
                gxc = new ku(hashMap, function2);
                break;
            case 4:
                gxc = new eqi(hashMap, function2);
                break;
            case 5:
                gxc = new ac8(hashMap, function2);
                break;
            case 6:
                gxc = new fyc(hashMap, function2);
                break;
            case 7:
                gxc = new skk(hashMap, function2);
                break;
            case 8:
                gxc = new x5j(hashMap, function2);
                break;
            case 9:
                gxc = new p5c(hashMap, function2);
                break;
            case 10:
                gxc = new vli(hashMap, function2);
                break;
            case 11:
                gxc = new ezi(hashMap, function2);
                break;
            case 12:
                gxc = new kd5(hashMap, function2);
                break;
            case 13:
                gxc = new p79(hashMap, function2);
                break;
            case 14:
                gxc = new e7i(hashMap, function2);
                break;
            case 15:
                gxc = new b1k(hashMap, function2);
                break;
            case 16:
                gxc = new q1k(hashMap, function2);
                break;
            case 17:
                gxc = new he0(hashMap, function2);
                break;
            case 18:
                gxc = new k8k(hashMap, function2);
                break;
            case 19:
                gxc = new ioi(hashMap, function2);
                break;
            case 20:
                gxc = new i8d(hashMap, function2);
                break;
            case 21:
                gxc = new wf5(hashMap, function2);
                break;
            case 22:
                gxc = new c36(hashMap, function2);
                break;
            case 23:
                gxc = new e86(hashMap, function2);
                break;
            case 24:
                gxc = new gx4(hashMap, function2);
                break;
            case 25:
                gxc = new s9d(hashMap, function2);
                break;
            case 26:
                gxc = new dy4(hashMap, function2);
                break;
            case 28:
                gxc = new b0b(hashMap, function2);
                break;
            case 29:
                gxc = new mm9(hashMap, function2);
                break;
            case 30:
                gxc = new dm9(hashMap, function2);
                break;
            case 31:
                gxc = new gqi(hashMap, function2);
                break;
            case 32:
                gxc = new cd3(hashMap, function2);
                break;
            case 33:
                gxc = new m9d(hashMap, function2);
                break;
            case 34:
                gxc = new ari(hashMap, function2);
                break;
            case 35:
                gxc = new uqi(hashMap, function2);
                break;
            case 36:
                gxc = new iqi(hashMap, function2);
                break;
            case 38:
                gxc = new dfk(hashMap, function2);
                break;
            case 39:
                gxc = new tik(hashMap, function2);
                break;
            case 40:
                gxc = new ch7(hashMap, function2);
                break;
            case 41:
                gxc = new c59(hashMap, function2);
                break;
            case 42:
                gxc = new bsb(hashMap, function2);
                break;
            case 43:
                gxc = new qrb(hashMap, function2);
                break;
            case 44:
                gxc = new zv4(hashMap, function2);
                break;
            case 45:
                gxc = new tj7(hashMap, function2);
                break;
            case 46:
                gxc = new daj(hashMap, function2);
                break;
            case 48:
                gxc = new z0k(hashMap, function2);
                break;
            case 49:
                gxc = new i1h(hashMap, function2);
                break;
            case 50:
                gxc = new n8d(hashMap, function2, function1);
                break;
            case 51:
                gxc = new m1k(hashMap, function2);
                break;
            case 52:
                gxc = new gde(hashMap, function2);
                break;
            case 53:
                gxc = new y0h(hashMap, function2);
                break;
            case 54:
                gxc = new zg0(hashMap, function2);
                break;
            case 55:
                gxc = new pm0(hashMap, function2);
                break;
            case 56:
                gxc = new v26(hashMap, function2);
                break;
            case 57:
                gxc = new e86(hashMap, function2);
                break;
        }
        Intrinsics.checkNotNullParameter(gxc, "menuOperation");
        Job job = null;
        if (gxc.f4827a) {
            gxc.k();
        } else {
            job = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new vwc(gxc, null), 3, null);
        }
        return new nxc(gxc, job);
    }

    public static /* synthetic */ nxc f(int i, Map map, Function2 function2, int i2) {
        if ((i2 & 2) != 0) {
            map = null;
        }
        if ((i2 & 4) != 0) {
            function2 = null;
        }
        return e(i, map, function2, null);
    }

    public static FloatBuffer g(float[] fArr) {
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    public static byte[] h(byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("PARAMS_KEY", bArr);
        Response a2 = xb7.c(new Request("com.oplus.appplatform.CryptoengProvider", null, bundle, null, null)).a();
        if (a2.isSuccessful()) {
            return a2.getBundle().getByteArray("result");
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.k2a
    public w1b a(String str) {
        Intrinsics.checkNotNullParameter(str, "jsonAllConfig");
        return l2a.a(str, AcCheckUpgradeUtil.TYPE_NORMAL);
    }

    @Override // com.oplus.aiunit.vision.k2a
    public boolean b() {
        if (2 != c()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.k2a
    public int c() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return zn4.c(context, "aifilter_normal", 1);
    }

    @Override // com.oplus.aiunit.vision.k2a
    public void d(boolean z) {
        if (z) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            zn4.f(context, "aifilter_normal", 2);
        }
    }
}
