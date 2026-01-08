package com.oplus.gallery.framework.abilities.ocloudsync;

import android.app.Application;
import android.content.Context;
import android.icu.text.SimpleDateFormat;
import android.text.TextUtils;
import com.heytap.cloudkit.libsync.ext.CloudSyncManager;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.cea;
import com.oplus.aiunit.vision.fd8;
import com.oplus.aiunit.vision.i3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m7a;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.vnd;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OCloudSyncApi.kt */
@SourceDebugExtension({"SMAP\nOCloudSyncApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OCloudSyncApi.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/OCloudSyncApi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,379:1\n1#2:380\n50#3:381\n29#3:382\n50#3:384\n29#3:385\n81#4:383\n81#4:386\n*S KotlinDebug\n*F\n+ 1 OCloudSyncApi.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/OCloudSyncApi\n*L\n324#1:381\n324#1:382\n342#1:384\n342#1:385\n324#1:383\n342#1:386\n*E\n"})
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f14171a = LazyKt.lazy(C0799a.INSTANCE);
    public static final List<String> b = CollectionsKt.listOf((Object[]) new String[]{"cn", "in"});
    public static final Application c;
    public static boolean d;

    /* compiled from: OCloudSyncApi.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0799a extends Lambda implements Function0<Boolean> {
        public static final C0799a INSTANCE = new C0799a();

        public C0799a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Map<String, cea> map = fd8.f4086a;
            return Boolean.valueOf(fd8.b("pref_hlog_enable"));
        }
    }

    /* compiled from: OCloudSyncApi.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, long j) {
            super(0);
            this.$it = z;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("startCloudSyncService, startServiceSuccess = ");
            sb.append(this.$it);
            sb.append(", cost time = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Application");
        c = (Application) context;
    }

    public static CloudSyncManager a() {
        long j = 0;
        while (!d && j < 4000) {
            Thread.sleep(20);
            j += 20;
            kg8.K("OCloudSyncApi", "apiClient not init, waitTime:" + j, null);
        }
        CloudSyncManager instance = CloudSyncManager.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "getInstance(...)");
        return instance;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: com.oplus.aiunit.vision.m7a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, java.lang.String] */
    public static String b() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        String str;
        kg8.b("OCloudSyncApi", 3, "getTraceId");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(m7a.class);
        } else {
            autoCloseable = th;
        }
        try {
            m7a m7a = (m7a) autoCloseable;
            if (m7a != 0) {
                str = m7a.R6("track_sync_trace_id", th);
            } else {
                str = th;
            }
            if (TextUtils.isEmpty(str)) {
                long currentTimeMillis = System.currentTimeMillis();
                Locale locale = Locale.US;
                uam.k kVar = uam.f10726a;
                str = new SimpleDateFormat("yyyyMMddHHmmss", locale).format(new Date(currentTimeMillis));
                Intrinsics.checkNotNull(str);
                d(str);
            }
            return str;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static void c(CloudDataType cloudDataType, String str) {
        Intrinsics.checkNotNullParameter("albumMetadata", "module");
        Intrinsics.checkNotNullParameter("albumMetadata", "zone");
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
        Intrinsics.checkNotNullParameter(str, "reportInfo");
        kg8.b("OCloudSyncApi", 3, "reportSyncEnd");
        a().reportSyncEnd("albumMetadata", "albumMetadata", cloudDataType, str, new vnd(b()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    public static void d(String str) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(str, "newTraceId");
        kg8.b("OCloudSyncApi", 3, "setTraceId");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(m7a.class);
        } else {
            autoCloseable = th;
        }
        try {
            m7a m7a = (m7a) autoCloseable;
            if (m7a != null) {
                m7a.d0("track_sync_trace_id", str);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static boolean e() {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        if (vid.d()) {
            z = a().startCloudSyncService();
            a().setTraceId(b());
            a().setEnableCtaRequest(true);
        } else {
            z = false;
        }
        kg8.i("OCloudSyncApi", new b(z, currentTimeMillis), 2);
        return z;
    }
}
