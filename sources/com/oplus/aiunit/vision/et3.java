package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CloudSyncPermissionHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.CloudSyncPermissionHelper$showCloudSyncAuthorizingDialog$1", f = "CloudSyncPermissionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class et3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ boolean $checkNetworkConnected;
    final /* synthetic */ Function0<Unit> $onComplete;
    int label;

    /* compiled from: CloudSyncPermissionHelper.kt */
    @SourceDebugExtension({"SMAP\nCloudSyncPermissionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncPermissionHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/CloudSyncPermissionHelper$showCloudSyncAuthorizingDialog$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,154:1\n29#2:155\n81#3:156\n*S KotlinDebug\n*F\n+ 1 CloudSyncPermissionHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/CloudSyncPermissionHelper$showCloudSyncAuthorizingDialog$1$1\n*L\n102#1:155\n102#1:156\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a implements mwe.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Activity f3832a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Function0<Unit> c;

        public a(Activity activity, boolean z, Function0<Unit> function0) {
            this.f3832a = activity;
            this.b = z;
            this.c = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r0v11 */
        @Override // com.oplus.aiunit.vision.mwe.c
        public final void b() {
            GalleryApplication galleryApplication;
            Object obj;
            Context applicationContext = this.f3832a.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(bja.class);
            } else {
                obj = th;
            }
            bja bja = (bja) obj;
            if (bja != null) {
                try {
                    bja.r8("authorize_cloud_sync");
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(bja, th2);
                    }
                }
            }
            if (!vid.d()) {
                vid.h(true);
            }
            if (!this.b || NetworkMonitor.d) {
                this.c.invoke();
            } else {
                kim.g(R$string.common_network_disconnected);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public et3(Activity activity, boolean z, Function0<Unit> function0, Continuation<? super et3> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$checkNetworkConnected = z;
        this.$onComplete = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new et3(this.$activity, this.$checkNetworkConnected, this.$onComplete, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.e("CloudSyncPermissionHelper", "showCloudSyncAuthorizingDialog", null);
            int i = mwe.f7357a;
            Activity activity = this.$activity;
            mwe.c(activity, new a(activity, this.$checkNetworkConnected, this.$onComplete), null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((et3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
