package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: GalleryScanMonitor.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.scan.manager.GalleryScanMonitor$killProcessIfNeed$1", f = "GalleryScanMonitor.kt", i = {}, l = {934}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nGalleryScanMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryScanMonitor.kt\ncom/oplus/gallery/framework/abilities/scan/manager/GalleryScanMonitor$killProcessIfNeed$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1045:1\n29#2:1046\n81#3:1047\n*S KotlinDebug\n*F\n+ 1 GalleryScanMonitor.kt\ncom/oplus/gallery/framework/abilities/scan/manager/GalleryScanMonitor$killProcessIfNeed$1\n*L\n937#1:1046\n937#1:1047\n*E\n"})
/* loaded from: classes9.dex */
public final class bn8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ long $delayTime;
    int label;

    /* compiled from: GalleryScanMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isInCharging;
        final /* synthetic */ boolean $isModelDownloadIdle;
        final /* synthetic */ boolean $needKillProcess;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2, boolean z3) {
            super(0);
            this.$needKillProcess = z;
            this.$isInCharging = z2;
            this.$isModelDownloadIdle = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "killProcessIfNeed, needKillProcess=" + this.$needKillProcess + ", isInCharging=" + this.$isInCharging + ", isModelDownloadIdle=" + this.$isModelDownloadIdle;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bn8(long j, Context context, Continuation<? super bn8> continuation) {
        super(2, continuation);
        this.$delayTime = j;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bn8(this.$delayTime, this.$context, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v11 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        boolean T2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$delayTime;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean c = qz1.c(false);
        Context applicationContext = this.$context.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj2 = galleryApplication.a(IDownloadAbility.class);
        } else {
            obj2 = th;
        }
        IDownloadAbility iDownloadAbility = (IDownloadAbility) obj2;
        if (iDownloadAbility != null) {
            try {
                T2 = iDownloadAbility.T2();
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            T2 = true;
        }
        if (nt.c() || !c || !T2) {
            z = false;
        }
        kg8.c("GalleryScan.GalleryScanMonitor", 3, new a(z, c, T2));
        if (z) {
            sej.d(this.$context, 2, "OverMemorySize");
            skh.d(this.$context);
            tt.a();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bn8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
