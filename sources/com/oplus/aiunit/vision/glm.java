package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.dd7;
import com.oplus.aiunit.vision.y21;
import com.oplus.nearx.track.internal.common.TrackEnv;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: TrackApi.kt */
/* loaded from: classes11.dex */
public final class glm {
    public static boolean t;

    /* renamed from: a  reason: collision with root package name */
    public AppConfig f4634a;
    public boolean b;
    public boolean c;
    public final com.oplus.nearx.track.internal.remoteconfig.a j;
    public volatile String m;
    public volatile String n;
    public volatile String o;
    public final long q;
    public static final /* synthetic */ KProperty[] r = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(glm.class), "collector", "getCollector()Lcom/oplus/nearx/track/TrackExceptionCollector;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(glm.class), "trackDbManager", "getTrackDbManager$core_statistics_release()Lcom/oplus/nearx/track/internal/storage/db/TrackDbManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(glm.class), "recordCountManager", "getRecordCountManager$core_statistics_release()Lcom/oplus/nearx/track/internal/record/RecordCountManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(glm.class), "trackRecordManager", "getTrackRecordManager()Lcom/oplus/nearx/track/internal/record/TrackRecordManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(glm.class), "trackUploadManager", "getTrackUploadManager$core_statistics_release()Lcom/oplus/nearx/track/internal/upload/ITrackUpload;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(glm.class), "trackBalanceManager", "getTrackBalanceManager$core_statistics_release()Lcom/oplus/nearx/track/internal/balance/TrackBalanceManager;"))};
    public static final b v = new b();
    public static final String s = "Track.TrackApi";
    public static final a u = new a();
    public final Lazy d = LazyKt.lazy(new f(this));
    public final ConcurrentHashMap<jmm, qc7> e = new ConcurrentHashMap<>();
    public final Lazy f = LazyKt.lazy(new i(this));
    public final Lazy g = LazyKt.lazy(new g(this));
    public final Lazy h = LazyKt.lazy(new j(this));
    public final Lazy i = LazyKt.lazy(new k(this));
    public final Lazy k = LazyKt.lazy(new h(this));
    public Pair<String, String> l = new Pair<>("", "");
    public long p = 33554432;

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class a implements iba {
        @Override // com.oplus.aiunit.vision.iba
        public final void a() {
            glm.v.getClass();
            if (h79.f) {
                tmm.a(hlm.INSTANCE);
            }
            tm9 a2 = tm9.a();
            Intrinsics.checkExpressionValueIsNotNull(a2, "HLogManager.getInstance()");
            a2.getClass();
            if (tm9.e) {
                tmm.a(llm.INSTANCE);
            }
        }
    }

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class b {
        @JvmStatic
        public static glm a(long j) {
            return au4.b.a(j);
        }

        @JvmStatic
        public static glm b() {
            long j = w41.f11547a;
            if (j == 0) {
                return null;
            }
            return a(j);
        }
    }

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final JSONObject f4635a;
        public final String b;
        public final Pair<String, String> c;
        public final long d;

        /* compiled from: TrackApi.kt */
        /* loaded from: classes11.dex */
        public static final class a {
            public final Pair<String, String> c;

            /* renamed from: a  reason: collision with root package name */
            public final JSONObject f4636a = new JSONObject();
            public final String b = "";
            public final long d = 33554432;

            public a(String str, String str2) {
                Intrinsics.checkParameterIsNotNull(str, "appKey");
                Intrinsics.checkParameterIsNotNull(str2, "appSecret");
                this.c = new Pair<>("", "");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format("%s can't be empty", Arrays.copyOf(new Object[]{"appKey"}, 1));
                Intrinsics.checkExpressionValueIsNotNull(format, "java.lang.String.format(format, *args)");
                of1.a(!TextUtils.isEmpty(str), format);
                String format2 = String.format("%s can't be empty", Arrays.copyOf(new Object[]{"appSecret"}, 1));
                Intrinsics.checkExpressionValueIsNotNull(format2, "java.lang.String.format(format, *args)");
                of1.a(!TextUtils.isEmpty(str2), format2);
                this.c = new Pair<>(str, str2);
            }
        }

        public c(a aVar) {
            this.f4635a = aVar.f4636a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
        }
    }

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final String f4637a;
        public final boolean b;
        public final boolean c;
        public final e8k d;
        public final boolean e;

        /* compiled from: TrackApi.kt */
        /* loaded from: classes11.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public final String f4638a;
            public boolean b;
            public final boolean c = true;
            public final e8k d = e8k.f3584a;
            public boolean e;

            public a(String str) {
                Intrinsics.checkParameterIsNotNull(str, "region");
                this.f4638a = "";
                this.f4638a = TextUtils.isEmpty(str) ? "" : str;
            }
        }

        public d(a aVar) {
            this.f4637a = aVar.f4638a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
        }

        public final String toString() {
            return "region=" + this.f4637a + ", enableLog=" + this.b + ", enableTrackSdkCrash=" + this.c + ", defaultToDeviceProtectedStorage=false, enableTrackInCurrentProcess=" + this.e;
        }
    }

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public interface e {
    }

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<qmm> {
        final /* synthetic */ glm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(glm glm) {
            super(0);
            this.this$0 = glm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final qmm invoke() {
            return new qmm(this.this$0.q, h79.b());
        }
    }

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<khi> {
        final /* synthetic */ glm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(glm glm) {
            super(0);
            this.this$0 = glm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final khi invoke() {
            return new khi(this.this$0.g().b());
        }
    }

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function0<tlm> {
        final /* synthetic */ glm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(glm glm) {
            super(0);
            this.this$0 = glm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final tlm invoke() {
            glm glm = this.this$0;
            return new tlm(glm.q, glm.g().a(), this.this$0.j);
        }
    }

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function0<cmm> {
        final /* synthetic */ glm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(glm glm) {
            super(0);
            this.this$0 = glm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final cmm invoke() {
            return new cmm(this.this$0.q);
        }
    }

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class j extends Lambda implements Function0<pnm> {
        final /* synthetic */ glm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(glm glm) {
            super(0);
            this.this$0 = glm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pnm invoke() {
            glm glm = this.this$0;
            return new pnm(glm.q, glm.g().b(), this.this$0.j);
        }
    }

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class k extends Lambda implements Function0<dom> {
        final /* synthetic */ glm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(glm glm) {
            super(0);
            this.this$0 = glm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dom invoke() {
            glm glm = this.this$0;
            return new dom(glm.q, glm.g().b(), this.this$0.j);
        }
    }

    static {
        new Handler(Looper.getMainLooper());
    }

    public glm(long j2) {
        this.q = j2;
        this.j = new com.oplus.nearx.track.internal.remoteconfig.a(j2);
    }

    @JvmStatic
    public static final glm d(long j2) {
        v.getClass();
        return b.a(j2);
    }

    @JvmStatic
    @MainThread
    public static final void l(Application application, d dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        v.getClass();
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(dVar, "staticConfig");
        boolean z4 = h79.f4943a;
        if (!h79.f4943a) {
            i0c i0c = tmm.f10424a;
            String str = s;
            i0c.b(i0c, str, "SDK call the TrackApi.staticInitIfUninitialized method!", null, 12);
            Intrinsics.checkParameterIsNotNull(application, "application");
            Intrinsics.checkParameterIsNotNull(dVar, "staticConfig");
            if (application.getApplicationContext() != null) {
                Context applicationContext = application.getApplicationContext();
                Intrinsics.checkExpressionValueIsNotNull(applicationContext, "application.applicationContext");
                Intrinsics.checkParameterIsNotNull(applicationContext, "<set-?>");
                h79.b = applicationContext;
            } else {
                Intrinsics.checkParameterIsNotNull(application, "<set-?>");
                h79.b = application;
            }
            i0c i0c2 = new i0c(dVar.b);
            Intrinsics.checkParameterIsNotNull(i0c2, "<set-?>");
            tmm.f10424a = i0c2;
            e8k e8k = dVar.d;
            Intrinsics.checkParameterIsNotNull(e8k, "logHook");
            i0c2.c = e8k;
            i0c.b(tmm.f10424a, str, "SDK call the TrackApi.staticInit method!, staticConfig=[" + dVar.toString() + ']', null, 12);
            TrackEnv trackEnv = TrackEnv.RELEASE;
            Intrinsics.checkParameterIsNotNull(trackEnv, "<set-?>");
            h79.g = trackEnv;
            o95 o95 = new o95(h79.b());
            Intrinsics.checkParameterIsNotNull(o95, "<set-?>");
            h79.c = o95;
            String str2 = dVar.f4637a;
            Intrinsics.checkParameterIsNotNull(str2, "regionMark");
            String obj = StringsKt.trim((CharSequence) str2).toString();
            Locale locale = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
            if (obj != null) {
                String upperCase = obj.toUpperCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                if (!new Regex("[A-Z]{2,4}").matches(upperCase)) {
                    String b2 = w0m.b();
                    if (b2.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        Log.v("Track.TrackApiHelper", "==== getRegion【" + b2 + "】 from RegionMark");
                    } else {
                        b2 = w0m.a();
                        if (b2.length() > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            Log.v("Track.TrackApiHelper", "==== getRegion【" + b2 + "】 from UserRegionCode");
                        } else {
                            b2 = "";
                        }
                    }
                    String obj2 = StringsKt.trim((CharSequence) b2).toString();
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.getDefault()");
                    if (obj2 != null) {
                        upperCase = obj2.toUpperCase(locale2);
                        Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                }
                Intrinsics.checkParameterIsNotNull(upperCase, "<set-?>");
                h79.d = upperCase;
                i0c.b(tmm.f10424a, str, "GlobalConfigHelper.region=[" + h79.c() + ']', null, 12);
                if (h79.c().length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    h79.f4943a = false;
                    i0c.d(tmm.f10424a, str, "SDK TrackApi.staticInit fail, because region is empty!", null, 12);
                    return;
                }
                boolean z5 = dVar.e;
                h5i.d.getClass();
                if (h5i.c()) {
                    z5 = true;
                }
                h79.e = z5;
                y21.i.getClass();
                Lazy lazy = y21.h;
                KProperty[] kPropertyArr = y21.b.f12365a;
                KProperty kProperty = kPropertyArr[0];
                y21 y21 = (y21) lazy.getValue();
                y21.getClass();
                Intrinsics.checkParameterIsNotNull(application, "application");
                y21.b = application;
                application.registerActivityLifecycleCallbacks(y21);
                HashSet<dd7.a> hashSet = dd7.b;
                synchronized (dd7.class) {
                    if (dd7.c == null) {
                        dd7.c = new dd7();
                    }
                }
                KProperty kProperty2 = kPropertyArr[0];
                y21 y212 = (y21) lazy.getValue();
                if (y212 != null) {
                    dd7.b.add(y212);
                }
                KProperty kProperty3 = kPropertyArr[0];
                y21 y213 = (y21) lazy.getValue();
                a aVar = u;
                y213.getClass();
                Intrinsics.checkParameterIsNotNull(aVar, "listener");
                CopyOnWriteArrayList copyOnWriteArrayList = y213.d;
                if (!copyOnWriteArrayList.contains(aVar)) {
                    copyOnWriteArrayList.add(aVar);
                }
                com.i.getClass();
                StringBuffer stringBuffer = new StringBuffer();
                bom[] bomArr = com.b;
                int i2 = 0;
                for (bom bom : bomArr) {
                    stringBuffer.append("1");
                    i2 |= bom.f2458a;
                }
                com.c = i2;
                com.d = com.b.length;
                i0c i0c3 = tmm.f10424a;
                StringBuilder sb = new StringBuilder("initTrackTypeDefaultParams TRACK_TYPES_DECIMAL_DEFAULT[");
                sb.append(com.c);
                sb.append("], TRACK_TYPES_MAX_BINARY_FIGURES[");
                i0c.b(i0c3, "TrackTypeHelper", kj1.a(sb, com.d, ']'), null, 12);
                tmm.a(new klm(dVar));
                boolean z6 = h79.f4943a;
                h79.f4943a = true;
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }

    public final boolean a() {
        boolean z = h79.f4943a;
        if (!h79.f4943a) {
            i0c.b(tmm.f10424a, s, tmc.a(new StringBuilder("appId=["), this.q, "] SDK has not init, Make sure you have called the TrackApi.staticInit method!"), null, 12);
            return false;
        } else if (this.b) {
            return true;
        } else {
            i0c.b(tmm.f10424a, s, tmc.a(new StringBuilder("appId=["), this.q, "] You have to call the TrackApi.init method first!"), null, 12);
            return false;
        }
    }

    public final String b() {
        String string;
        if (!a()) {
            return "";
        }
        if (this.n == null && (string = l8k.c(this.q).getString("client_id", "")) != null) {
            this.n = string;
        }
        return this.n;
    }

    public final String c() {
        String string;
        if (!a()) {
            return "";
        }
        if (this.o == null && (string = l8k.c(this.q).getString("custom_client_id", "")) != null) {
            this.o = string;
        }
        return this.o;
    }

    public final khi e() {
        KProperty kProperty = r[2];
        return (khi) this.g.getValue();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(glm.class, cls)) {
            return false;
        }
        if (obj != null) {
            if (this.q != ((glm) obj).q) {
                return false;
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.TrackApi");
    }

    public final tlm f() {
        KProperty kProperty = r[5];
        return (tlm) this.k.getValue();
    }

    public final cmm g() {
        KProperty kProperty = r[1];
        return (cmm) this.f.getValue();
    }

    public final pnm h() {
        KProperty kProperty = r[3];
        return (pnm) this.h.getValue();
    }

    public final int hashCode() {
        return Long.hashCode(this.q);
    }

    public final roa i() {
        KProperty kProperty = r[4];
        return (roa) this.i.getValue();
    }

    public final String j() {
        String string;
        if (!a()) {
            return "";
        }
        if (this.m == null && (string = l8k.c(this.q).getString("user_id", "")) != null) {
            this.m = string;
        }
        return this.m;
    }

    @MainThread
    public final void k(c cVar) {
        boolean z;
        boolean z2;
        String str;
        Intrinsics.checkParameterIsNotNull(cVar, "config");
        boolean z3 = h79.f4943a;
        if (!h79.f4943a) {
            this.b = false;
            i0c.b(tmm.f10424a, s, tmc.a(new StringBuilder("appId=["), this.q, "] SdkVersion=[30420] has not init, Make sure you have called the TrackApi.staticInit method!"), null, 12);
            return;
        }
        if (cVar.c.getFirst().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.b = false;
            i0c.b(tmm.f10424a, s, tmc.a(new StringBuilder("appId=["), this.q, "] SdkVersion=[30420] appKey can't be empty"), null, 12);
            return;
        }
        if (cVar.c.getSecond().length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.b = false;
            i0c.b(tmm.f10424a, s, tmc.a(new StringBuilder("appId=["), this.q, "] SdkVersion=[30420] appSecret can't be empty"), null, 12);
        } else if (this.b) {
            i0c.b(tmm.f10424a, s, tmc.a(new StringBuilder("appId=["), this.q, "] SdkVersion=[30420] You have already called the TrackApi.init method!"), null, 12);
        } else {
            Intrinsics.checkParameterIsNotNull(cVar, "config");
            this.l = cVar.c;
            this.p = cVar.d;
            long j2 = this.q;
            String str2 = cVar.b;
            JSONObject jSONObject = cVar.f4635a;
            i0c i0c = tmm.f10424a;
            Intrinsics.checkParameterIsNotNull(jSONObject, "$this$toStringFormat");
            if (jSONObject.length() == 0) {
                str = "";
            } else {
                str = jSONObject.toString();
                Intrinsics.checkExpressionValueIsNotNull(str, "toString()");
            }
            this.f4634a = new AppConfig(0, j2, str2, str);
            tmm.a(new mlm(this, cVar));
            this.b = true;
            i0c.b(tmm.f10424a, s, tmc.a(new StringBuilder("appId=["), this.q, "] SdkVersion=[30420] TrackApi.init success!!!"), null, 12);
        }
    }

    public final void m(String str, String str2, Map<String, ? extends Object> map) {
        Intrinsics.checkParameterIsNotNull(str, "eventGroup");
        Intrinsics.checkParameterIsNotNull(str2, "eventId");
        Intrinsics.checkParameterIsNotNull(map, "properties");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        n(jSONObject, str, str2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0109, code lost:
        if (r12.getUploadType() == com.oplus.nearx.track.internal.common.UploadType.REALTIME.value()) goto L_0x010d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n(org.json.JSONObject r13, java.lang.String r14, java.lang.String r15) {
        /*
        // Method dump skipped, instructions count: 283
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.glm.n(org.json.JSONObject, java.lang.String, java.lang.String):void");
    }
}
