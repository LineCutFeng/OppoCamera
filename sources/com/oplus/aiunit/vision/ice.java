package com.oplus.aiunit.vision;

import android.content.Context;
import android.provider.Settings;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OneTouchShareViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.OneTouchShareViewModel$showGuideDialogIfNeed$1", f = "OneTouchShareViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nOneTouchShareViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneTouchShareViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/OneTouchShareViewModel$showGuideDialogIfNeed$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,149:1\n29#2:150\n81#3:151\n*S KotlinDebug\n*F\n+ 1 OneTouchShareViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/OneTouchShareViewModel$showGuideDialogIfNeed$1\n*L\n127#1:150\n127#1:151\n*E\n"})
/* loaded from: classes10.dex */
public final class ice extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ jce this$0;

    /* compiled from: OneTouchShareViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showGuideDialogIfNeed] load json anim fail";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ice(jce jce, Continuation<? super ice> continuation) {
        super(2, continuation);
        this.this$0 = jce;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(jce jce, ky6 ky6) {
        jce.e.postValue(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2(Throwable th) {
        kg8.H("OneTouchShareViewModel", 3, a.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ice(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r5v24 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) this.this$0.d.getValue()).booleanValue()) {
                return Unit.INSTANCE;
            }
            boolean b = csd.b(34);
            Context context = this.this$0.f5837a.getContext();
            String[] strArr = ShareUtils.f13714a;
            Intrinsics.checkNotNullParameter(context, "context");
            boolean z = true;
            if (Settings.Secure.getInt(context.getContentResolver(), "nfc_phone_share_support_settings", 0) != 1) {
                z = false;
            }
            boolean e = bq4.e("share_page_as_first_enter", false, 4);
            if (!b || !z || e) {
                return Unit.INSTANCE;
            }
            Context applicationContext = this.this$0.f5837a.getContext().getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj2 = galleryApplication.a(yla.class);
            } else {
                obj2 = th;
            }
            yla yla = (yla) obj2;
            if (yla != null) {
                try {
                    yla.V1();
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            if (bq4.e("is_use_fold_ptc_nfc_anim", false, 6)) {
                i = R$raw.one_touch_share_guide_fold;
            } else {
                i = R$raw.one_touch_share_guide;
            }
            Context context2 = this.this$0.f5837a.getContext();
            String i2 = sz6.i(i, context2);
            ez6<ky6> a2 = sz6.a(i2, new nz6(new WeakReference(context2), context2.getApplicationContext(), i, i2));
            a2.b(new bz6() { // from class: com.oplus.aiunit.vision.gce
                @Override // com.oplus.aiunit.vision.bz6
                public final void onResult(Object obj3) {
                    ice.invokeSuspend$lambda$1(jce.this, (ky6) obj3);
                }
            });
            a2.a(new hce());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ice) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
