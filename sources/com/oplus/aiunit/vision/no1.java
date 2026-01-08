package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.SystemClock;
import com.android.providers.downloads.Downloads;
import com.heytap.common.LogLevel;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.DynamicAreaHost;
import com.heytap.nearx.cloudconfig.Env;
import com.heytap.nearx.cloudconfig.api.ConfigParser;
import com.heytap.nearx.cloudconfig.device.ApkBuildInfo;
import com.heytap.nearx.cloudconfig.retry.CustomRetryPolicy;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: BaseControl.kt */
/* loaded from: classes11.dex */
public abstract class no1 {
    public static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(no1.class), Downloads.Impl.COLUMN_CONTROL, "getControl()Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;"))};

    /* renamed from: a  reason: collision with root package name */
    public long f7679a;
    public final Lazy b;
    public final String c;
    public final boolean d;

    /* compiled from: BaseControl.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<CloudConfigCtrl> {
        final /* synthetic */ long $appId;
        final /* synthetic */ no1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(no1 no1, long j) {
            super(0);
            this.this$0 = no1;
            this.$appId = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CloudConfigCtrl invoke() {
            Env env;
            no1 no1 = this.this$0;
            String str = no1.c;
            yf3 yf3 = new yf3(this.$appId);
            ConfigParser b = no1.b();
            Object[] array = this.this$0.c().toArray(new Class[0]);
            if (array != null) {
                Class[] clsArr = (Class[]) array;
                Class[] clsArr2 = (Class[]) Arrays.copyOf(clsArr, clsArr.length);
                Context b2 = h79.b();
                CloudConfigCtrl.Builder builder = new CloudConfigCtrl.Builder();
                if (mo1.f7254a[h79.g.ordinal()] != 1) {
                    env = Env.RELEASE;
                } else {
                    env = Env.TEST;
                }
                CloudConfigCtrl.Builder defaultConfigs = builder.apiEnv(env).logLevel(LogLevel.LEVEL_VERBOSE).logHook(new me3()).productId(str).areaHost(new DynamicAreaHost()).defaultConfigs(b, (Class[]) Arrays.copyOf(clsArr2, clsArr2.length));
                String c = h79.c();
                a6f.o.getClass();
                String d = a6f.d();
                if (d == null) {
                    d = "";
                }
                CloudConfigCtrl.Builder version = defaultConfigs.setBuildInfo(new ApkBuildInfo(null, null, c, 0, MapsKt.mapOf(TuplesKt.to("C_OS_VERSION", d)), 11, null)).setRetryPolicy(new CustomRetryPolicy(3, 30)).networkCallback(new oo1()).enableRandomTimeRequest(no1.d).setVersion(30419);
                if (h79.e) {
                    version.setGatewayUpdate();
                }
                return version.setHttpClient(yf3).build(b2);
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }

    public /* synthetic */ no1() {
        throw null;
    }

    public no1(long j, String str, boolean z) {
        Intrinsics.checkParameterIsNotNull(str, "productId");
        this.c = str;
        this.d = z;
        this.b = LazyKt.lazy(new a(this, j));
    }

    public final void a() {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (Math.abs(elapsedRealtime - this.f7679a) > 120000) {
            z = true;
        } else {
            z = false;
        }
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("[");
        String str = this.c;
        sb.append(str);
        sb.append("] [");
        sb.append(getClass().getSimpleName());
        sb.append("] checkUpdate lastCheckTime=");
        sb.append(this.f7679a);
        sb.append(", interval =");
        sb.append(Math.abs(elapsedRealtime - this.f7679a));
        sb.append(", isTimeToUpdate=");
        sb.append(z);
        i0c.b(i0c, "BaseControl", sb.toString(), null, 12);
        if (z) {
            this.f7679a = elapsedRealtime;
            if (d().checkUpdate()) {
                i0c i0c2 = tmm.f10424a;
                StringBuilder a2 = yxh.a("[", str, "] [");
                a2.append(getClass().getSimpleName());
                a2.append("] checkUpdate productId of [");
                a2.append(str);
                a2.append("], checkUpdate success!");
                i0c.b(i0c2, "BaseControl", a2.toString(), null, 12);
                return;
            }
            i0c i0c3 = tmm.f10424a;
            StringBuilder a3 = yxh.a("[", str, "] [");
            a3.append(getClass().getSimpleName());
            a3.append("] checkUpdate productId of [");
            a3.append(str);
            a3.append("], checkUpdate fail!");
            i0c.b(i0c3, "BaseControl", a3.toString(), null, 12);
        }
    }

    public abstract ConfigParser b();

    public abstract List<Class<?>> c();

    public final CloudConfigCtrl d() {
        KProperty kProperty = e[0];
        return (CloudConfigCtrl) this.b.getValue();
    }

    public final Pair<String, Integer> e() {
        return d().productVersion();
    }

    public final void f(int i, String str) {
        Intrinsics.checkParameterIsNotNull(str, "productId");
        if (Intrinsics.areEqual(this.c, str)) {
            d().notifyProductUpdated(i);
        }
    }
}
