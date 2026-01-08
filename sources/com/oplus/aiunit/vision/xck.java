package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.u4j;
import com.oplus.gallery.framework.abilities.sharealbum.SharedAlbumEnvironment;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* compiled from: SharedAlbumHttpManager.kt */
/* loaded from: classes11.dex */
public final class xck {
    public static final String b = SharedAlbumEnvironment.f14239a.getShareDefaultHost();
    public static String c = "";
    public static final Lazy<xck> d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final u4j f12058a;

    /* compiled from: SharedAlbumHttpManager.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<xck> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final xck invoke() {
            return new xck();
        }
    }

    /* compiled from: SharedAlbumHttpManager.kt */
    /* loaded from: classes11.dex */
    public static final class b {
        public static xck a() {
            return xck.d.getValue();
        }
    }

    public xck() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        yd3.a(builder);
        OkHttpClient.Builder addInterceptor = builder.addInterceptor(new ja3()).addInterceptor(new mp5()).addInterceptor(new c87());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient build = addInterceptor.callTimeout(30, timeUnit).writeTimeout(30, timeUnit).connectTimeout(30, timeUnit).build();
        u4j.b bVar = new u4j.b();
        boolean isEmpty = TextUtils.isEmpty(c);
        String str = b;
        if (!isEmpty) {
            List<String> pathSegments = HttpUrl.Companion.get(c).pathSegments();
            if (!Intrinsics.areEqual("", pathSegments.get(pathSegments.size() - 1))) {
                c = str;
            }
            str = c;
        }
        bVar.c(str);
        bVar.a(new g8j());
        bVar.b(new mg9(new Gson()));
        Objects.requireNonNull(build, "client == null");
        bVar.b = build;
        u4j d2 = bVar.d();
        Intrinsics.checkNotNullExpressionValue(d2, "build(...)");
        this.f12058a = d2;
    }

    public final Object a() {
        Intrinsics.checkNotNullParameter(cma.class, "serviceClass");
        return this.f12058a.b(cma.class);
    }
}
