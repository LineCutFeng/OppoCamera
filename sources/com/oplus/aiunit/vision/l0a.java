package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.http.detector.NetworkDetectorManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: HttpDetector.kt */
/* loaded from: classes6.dex */
public final class l0a {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f6568a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: HttpDetector.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<ConcurrentHashMap<String, WeakReference<NetworkDetectorManager>>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, WeakReference<NetworkDetectorManager>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    public static NetworkDetectorManager a(Context context, String str, CloudConfigCtrl cloudConfigCtrl, ExecutorService executorService) {
        NetworkDetectorManager networkDetectorManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(cloudConfigCtrl, "cloudConfigCtrl");
        Intrinsics.checkNotNullParameter(executorService, "threadPool");
        if (!StringsKt.isBlank(str)) {
            Lazy lazy = f6568a;
            WeakReference weakReference = (WeakReference) ((ConcurrentHashMap) lazy.getValue()).get(str);
            if (weakReference != null && (networkDetectorManager = (NetworkDetectorManager) weakReference.get()) != null) {
                return networkDetectorManager;
            }
            NetworkDetectorManager networkDetectorManager2 = new NetworkDetectorManager(context, str, cloudConfigCtrl, executorService, false, 16, (DefaultConstructorMarker) null);
            ((ConcurrentHashMap) lazy.getValue()).put(str, new WeakReference(networkDetectorManager2));
            return networkDetectorManager2;
        }
        throw new IllegalArgumentException("productId can not be blank!".toString());
    }

    public static /* synthetic */ NetworkDetectorManager b(Context context, String str, CloudConfigCtrl cloudConfigCtrl) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
        return a(context, str, cloudConfigCtrl, newSingleThreadExecutor);
    }
}
