package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: NetworkRequestTrigger.kt */
@SourceDebugExtension({"SMAP\nNetworkRequestTrigger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkRequestTrigger.kt\ncom/oplus/gallery/business_lib/permission/NetworkRequestTrigger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,82:1\n1855#2,2:83\n29#3:85\n81#4:86\n*S KotlinDebug\n*F\n+ 1 NetworkRequestTrigger.kt\ncom/oplus/gallery/business_lib/permission/NetworkRequestTrigger\n*L\n67#1:83,2\n77#1:85\n77#1:86\n*E\n"})
/* loaded from: classes8.dex */
public final class wid {

    /* renamed from: a  reason: collision with root package name */
    public static final wid f11707a = new wid();
    public static final a b = new a();
    public static final ArrayList c = new ArrayList();

    /* compiled from: NetworkRequestTrigger.kt */
    /* loaded from: classes8.dex */
    public static final class a implements tj8 {

        /* compiled from: NetworkRequestTrigger.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.permission.NetworkRequestTrigger$networkStateListener$1$onStateChanged$1", f = "NetworkRequestTrigger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.wid$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0535a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public C0535a(Continuation<? super C0535a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0535a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                    if (vid.b(false)) {
                        wid wid = wid.f11707a;
                        if (wid.c()) {
                            wid.a();
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0535a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Override // com.oplus.aiunit.vision.tj8
        public final void a(int i) {
            sum.a("onStateChanged: state = ", i, "NetworkRequestTrigger", null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new C0535a(null), 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    public static boolean c() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        boolean z;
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
            autoCloseable = galleryApplication.a(bja.class);
        } else {
            autoCloseable = th;
        }
        bja bja = (bja) autoCloseable;
        if (bja == null) {
            return true;
        }
        try {
            Boolean A1 = bja.A1("authorize_request_server_update_and_download");
            if (A1 != null) {
                z = A1.booleanValue();
            } else {
                z = false;
            }
            return z;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final void a() {
        synchronized (this) {
            if (skh.c()) {
                Iterator it = c.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
            } else {
                kg8.K("NetworkRequestTrigger", "fireRequest, request forbid because the screen is off.", null);
            }
            c.clear();
            Unit unit = Unit.INSTANCE;
        }
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        a aVar = b;
        Intrinsics.checkNotNullParameter(aVar, "listener");
        vid.f11277a.remove(aVar);
    }

    @WorkerThread
    public final void b(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, SearchProtocol.ARG_REQUEST);
        synchronized (this) {
            c.add(function0);
        }
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        if (!vid.b(false) || !c()) {
            a aVar = b;
            Intrinsics.checkNotNullParameter(aVar, "listener");
            vid.f11277a.addIfAbsent(aVar);
            return;
        }
        a();
    }
}
