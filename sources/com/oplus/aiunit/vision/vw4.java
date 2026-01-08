package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.heytap.common.bean.NetworkType;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import com.oplus.gallery.framework.editingability.pipeline.frame.a;
import com.oplus.gallery.framework.editingability.pipeline.frame.b;
import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import okhttp3.Call;
import okhttp3.internal.connection.RealCall;

/* compiled from: CpuFrame.kt */
@SourceDebugExtension({"SMAP\nCpuFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CpuFrame.kt\ncom/oplus/gallery/framework/editingability/pipeline/frame/CpuFrameKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
/* loaded from: classes9.dex */
public final class vw4 {
    public static final void a(float f) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new go9(f, null), 2, null);
    }

    @JvmStatic
    public static final zv2 b(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        if (call instanceof RealCall) {
            return ((RealCall) call).getAttachInfo();
        }
        return null;
    }

    @JvmStatic
    public static final uw2 c(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        if (call instanceof RealCall) {
            return ((RealCall) call).getCallStat();
        }
        return null;
    }

    @JvmStatic
    public static final qam d(Call call) {
        if (call instanceof RealCall) {
            return ((RealCall) call).getTimeStat();
        }
        return null;
    }

    @JvmStatic
    public static final void e(Call call, NetworkType networkType) {
        zv2 b;
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        if (networkType != null && (b = b(call)) != null) {
            b.f13149a.put("NETWORK_TYPE", networkType);
        }
    }

    @JvmStatic
    public static final void f(int i, boolean z) {
        if (y37.c != -1) {
            ynm.c(kom.b, "2006025016", "2006025", null, false, new z37(z, i), 12);
        }
    }

    public static final d g(b bVar, se8 se8, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(se8, "glEngine");
        bVar.getClass();
        if (BaseFrame.a.f(bVar) && z) {
            return se8.e(bVar);
        }
        d k = se8.k(bVar);
        if (k == null) {
            return null;
        }
        a.e(k, se8, bVar.b, bVar);
        return k;
    }
}
