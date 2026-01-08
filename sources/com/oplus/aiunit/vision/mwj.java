package com.oplus.aiunit.vision;

import android.content.Context;
import android.provider.Settings;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.sharepage.SendMediaFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SendMediaFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.SendMediaFragment$showOneTouchShareGuideDialogIfNeed$1", f = "SendMediaFragment.kt", i = {}, l = {643}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSendMediaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendMediaFragment.kt\ncom/oplus/gallery/sharepage/SendMediaFragment$showOneTouchShareGuideDialogIfNeed$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1154:1\n29#2:1155\n81#3:1156\n*S KotlinDebug\n*F\n+ 1 SendMediaFragment.kt\ncom/oplus/gallery/sharepage/SendMediaFragment$showOneTouchShareGuideDialogIfNeed$1\n*L\n640#1:1155\n640#1:1156\n*E\n"})
/* loaded from: classes10.dex */
public final class mwj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SendMediaFragment this$0;

    /* compiled from: SendMediaFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.SendMediaFragment$showOneTouchShareGuideDialogIfNeed$1$2", f = "SendMediaFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SendMediaFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SendMediaFragment sendMediaFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = sendMediaFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.getActivity() != null) {
                    FragmentActivity activity = this.this$0.getActivity();
                    boolean z2 = true;
                    if (activity == null || !activity.isFinishing()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        FragmentActivity activity2 = this.this$0.getActivity();
                        if (activity2 == null || !activity2.isDestroyed()) {
                            z2 = false;
                        }
                        if (!z2) {
                            FragmentActivity activity3 = this.this$0.getActivity();
                            if (activity3 != null) {
                                new bce(activity3).a();
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mwj(SendMediaFragment sendMediaFragment, Continuation<? super mwj> continuation) {
        super(2, continuation);
        this.this$0 = sendMediaFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new mwj(this.this$0, continuation);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!bq4.e("feature_is_support_one_touch_share", false, 6)) {
                return Unit.INSTANCE;
            }
            boolean b = csd.b(34);
            Context requireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            String[] strArr = ShareUtils.f13714a;
            Intrinsics.checkNotNullParameter(requireContext, "context");
            if (Settings.Secure.getInt(requireContext.getContentResolver(), "nfc_phone_share_support_settings", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            boolean e = bq4.e("share_page_as_first_enter", false, 4);
            if (!b || !z || e) {
                return Unit.INSTANCE;
            }
            FragmentActivity activity = this.this$0.getActivity();
            th = 0;
            if (activity != null) {
                Context applicationContext = activity.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(yla.class);
                } else {
                    autoCloseable = th;
                }
                yla yla = (yla) autoCloseable;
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
            }
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, th);
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((mwj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
