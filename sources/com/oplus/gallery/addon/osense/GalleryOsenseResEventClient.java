package com.oplus.gallery.addon.osense;

import android.os.Bundle;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.q8j;
import com.oplus.channel.client.utils.Constants;
import com.oplus.osense.OsenseResEventClient;
import com.oplus.osense.eventinfo.EventConfig;
import com.oplus.osense.eventinfo.OsenseConfig;
import com.oplus.osense.eventinfo.OsenseEventCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GalleryOsenseResEventClient.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\t\u001a\u00020\u00072%\b\u0002\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002J\u0006\u0010\n\u001a\u00020\u0007R#\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/addon/osense/GalleryOsenseResEventClient;", "", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "reason", "", Constants.METHOD_CALLBACK, "registerEventCallback", "unregisterEventCallback", "Lcom/oplus/osense/OsenseResEventClient;", "kotlin.jvm.PlatformType", "osenseClient$delegate", "Lkotlin/Lazy;", "getOsenseClient", "()Lcom/oplus/osense/OsenseResEventClient;", "osenseClient", "Lcom/oplus/gallery/addon/osense/GalleryOsenseEventCallback;", "osenseEventCallback", "Lcom/oplus/gallery/addon/osense/GalleryOsenseEventCallback;", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGalleryOsenseResEventClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryOsenseResEventClient.kt\ncom/oplus/gallery/addon/osense/GalleryOsenseResEventClient\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,97:1\n37#2,2:98\n*S KotlinDebug\n*F\n+ 1 GalleryOsenseResEventClient.kt\ncom/oplus/gallery/addon/osense/GalleryOsenseResEventClient\n*L\n61#1:98,2\n*E\n"})
/* loaded from: classes6.dex */
public final class GalleryOsenseResEventClient {
    private static final String CLEARTYPES = "clearTypes";
    public static final a Companion = new a();
    private static final String KS_CPULIMIT_CPUHIGHLOAD = "ks_cpulimit_cpuhighload";
    private static final String MEMORY_GUARD2 = "memory_guard2";
    private static final String TAG = "GalleryOsenseResEventClient";
    private final Lazy osenseClient$delegate = LazyKt.lazy(b.INSTANCE);
    private GalleryOsenseEventCallback osenseEventCallback;

    /* compiled from: GalleryOsenseResEventClient.kt */
    /* loaded from: classes6.dex */
    public static final class a {
    }

    /* compiled from: GalleryOsenseResEventClient.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<OsenseResEventClient> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final OsenseResEventClient invoke() {
            return OsenseResEventClient.getInstance();
        }
    }

    private final OsenseResEventClient getOsenseClient() {
        return (OsenseResEventClient) this.osenseClient$delegate.getValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.addon.osense.GalleryOsenseResEventClient */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void registerEventCallback$default(GalleryOsenseResEventClient galleryOsenseResEventClient, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        galleryOsenseResEventClient.registerEventCallback(function1);
    }

    public final void registerEventCallback(Function1<? super String, Unit> function1) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (csd.a() < 33) {
            q8j.e(TAG, "registerEventCallback the OplusOS version is low OPLUS_OS_14_1_0");
            return;
        }
        this.osenseEventCallback = new GalleryOsenseEventCallback(function1);
        EventConfig eventConfig = new EventConfig();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(CLEARTYPES, new ArrayList<>(CollectionsKt.mutableListOf(MEMORY_GUARD2, KS_CPULIMIT_CPUHIGHLOAD)));
        HashSet hashSet = new HashSet();
        hashSet.add(new OsenseConfig(106, bundle));
        eventConfig.setOsenseConfigSet(hashSet);
        int registerEventCallback = getOsenseClient().registerEventCallback(this.osenseEventCallback, eventConfig);
        StringBuilder sb = new StringBuilder("resgisterEventCallback ret: ");
        sb.append(registerEventCallback);
        sb.append(" eventConfig: ");
        sb.append(eventConfig);
        sb.append(" mEventSet: ");
        Set eventSet = eventConfig.getEventSet();
        Intrinsics.checkNotNullExpressionValue(eventSet, "getEventSet(...)");
        sb.append(Arrays.toString(eventSet.toArray(new Integer[0])));
        q8j.e(TAG, sb.toString());
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            q8j.f(TAG, "resgisterEventCallback exception: " + r8, null);
        }
    }

    public final void unregisterEventCallback() {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (csd.a() < 33) {
            q8j.e(TAG, "unregisterEventCallback the OplusOS version is low OPLUS_OS_14_1_0");
            return;
        }
        OsenseEventCallback osenseEventCallback = this.osenseEventCallback;
        if (osenseEventCallback != null) {
            int unregisterEventCallback = getOsenseClient().unregisterEventCallback(osenseEventCallback);
            q8j.e(TAG, "unregisterEventCallback ret: " + unregisterEventCallback);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        obj = Result.m99constructorimpl(unit);
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            q8j.f(TAG, "unregisterEventCallback exception: " + r4, null);
        }
    }
}
