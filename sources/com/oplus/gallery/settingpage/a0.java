package com.oplus.gallery.settingpage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.n3k;
import com.oplus.aiunit.vision.s2i;
import com.oplus.aiunit.vision.x8b;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.api.ISharedSyncDM;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.settingpage.SettingsPrivacyActivity;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SettingsPrivacyActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.settingpage.SettingsPrivacyActivity$SettingsPrivacyFragment$handleCancelAuthorization$1", f = "SettingsPrivacyActivity.kt", i = {0}, l = {TsExtractor.TS_STREAM_TYPE_AC4, 182}, m = "invokeSuspend", n = {"cloudSyncCloseResult"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class a0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    Object L$0;
    int label;
    final /* synthetic */ SettingsPrivacyActivity.SettingsPrivacyFragment this$0;

    /* compiled from: SettingsPrivacyActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.settingpage.SettingsPrivacyActivity$SettingsPrivacyFragment$handleCancelAuthorization$1$1", f = "SettingsPrivacyActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.IntRef $cloudSyncCloseResult;
        int label;
        final /* synthetic */ SettingsPrivacyActivity.SettingsPrivacyFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, SettingsPrivacyActivity.SettingsPrivacyFragment settingsPrivacyFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$cloudSyncCloseResult = intRef;
            this.this$0 = settingsPrivacyFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$cloudSyncCloseResult, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.IntRef intRef = this.$cloudSyncCloseResult;
                SettingsPrivacyActivity.SettingsPrivacyFragment settingsPrivacyFragment = this.this$0;
                int i = SettingsPrivacyActivity.SettingsPrivacyFragment.h;
                settingsPrivacyFragment.getClass();
                ICloudSyncProxyDM c = e01.c();
                int i2 = 0;
                if (!c.Y0()) {
                    kg8.e("SettingsPrivacyActivity", "handleCloudSyncSwitch, isCloudSyncSwitchInGallery false", null);
                } else {
                    boolean b1 = c.b1();
                    boolean o0 = c.o0();
                    kg8.e("SettingsPrivacyActivity", x8b.a("handleCloudSyncSwitch: isAlbumSyncSwitchOpen = ", b1, ", needDownloadOrigin = ", o0), null);
                    if (b1) {
                        if (o0) {
                            i2 = 1;
                        } else {
                            c.C(false);
                            kg8.e("SettingsPrivacyActivity", "handleCloudSyncSwitch, setAlbumSyncSwitchDirectly = false", null);
                            i2 = 2;
                        }
                    }
                }
                intRef.element = i2;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SettingsPrivacyActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.settingpage.SettingsPrivacyActivity$SettingsPrivacyFragment$handleCancelAuthorization$1$2", f = "SettingsPrivacyActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SettingsPrivacyActivity.SettingsPrivacyFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SettingsPrivacyActivity.SettingsPrivacyFragment settingsPrivacyFragment, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = settingsPrivacyFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v7, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r9v12 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Application application;
            GalleryApplication galleryApplication;
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SettingsPrivacyActivity.SettingsPrivacyFragment settingsPrivacyFragment = this.this$0;
                int i = SettingsPrivacyActivity.SettingsPrivacyFragment.h;
                settingsPrivacyFragment.getClass();
                ISharedSyncDM l = e01.l();
                Throwable th = null;
                if (!l.g()) {
                    kg8.e("SettingsPrivacyActivity", "handleShareAlbumSwitch, isSupportSharedAlbum false", th);
                } else {
                    l.c(false);
                    kg8.e("SettingsPrivacyActivity", "handleShareAlbumSwitch, setSharedAlbumEnable = false", th);
                }
                FragmentActivity activity = this.this$0.getActivity();
                if (!(activity == null || (application = activity.getApplication()) == null)) {
                    Context applicationContext = application.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != 0) {
                        obj2 = galleryApplication.a(bja.class);
                    } else {
                        obj2 = th;
                    }
                    bja bja = (bja) obj2;
                    if (bja != null) {
                        try {
                            bja.s0();
                            ynm.c(kom.b, "2006023003", "2006023", null, false, s2i.INSTANCE, 12);
                            Unit unit = Unit.INSTANCE;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a0(SettingsPrivacyActivity.SettingsPrivacyFragment settingsPrivacyFragment, Context context, Continuation<? super a0> continuation) {
        super(2, continuation);
        this.this$0 = settingsPrivacyFragment;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a0(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.IntRef intRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Activity activity = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            intRef = new Ref.IntRef();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            a aVar = new a(intRef, this.this$0, null);
            this.L$0 = intRef;
            this.label = 1;
            if (BuildersKt.withContext(io2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            intRef = (Ref.IntRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            SettingsPrivacyActivity.SettingsPrivacyFragment settingsPrivacyFragment = this.this$0;
            int i2 = SettingsPrivacyActivity.SettingsPrivacyFragment.h;
            settingsPrivacyFragment.O1();
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i3 = intRef.element;
        if (i3 == 1) {
            SettingsPrivacyActivity.SettingsPrivacyFragment settingsPrivacyFragment2 = this.this$0;
            Context context = this.$context;
            int i4 = SettingsPrivacyActivity.SettingsPrivacyFragment.h;
            settingsPrivacyFragment2.getClass();
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context);
            cOUIAlertDialogBuilder.mo84setTitle(R$string.authorizing_close_cloud_sync);
            cOUIAlertDialogBuilder.setPositiveButton(R$string.authorizing_option_close, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(context) { // from class: com.oplus.aiunit.vision.m3k
                public final /* synthetic */ Context b;

                {
                    this.b = r2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i5) {
                    int i6 = SettingsPrivacyActivity.SettingsPrivacyFragment.h;
                    SettingsPrivacyActivity.SettingsPrivacyFragment settingsPrivacyFragment3 = SettingsPrivacyActivity.SettingsPrivacyFragment.this;
                    Intrinsics.checkNotNullParameter(settingsPrivacyFragment3, "this$0");
                    Context context2 = this.b;
                    Intrinsics.checkNotNullParameter(context2, "$context");
                    FragmentActivity activity2 = settingsPrivacyFragment3.getActivity();
                    Activity activity3 = null;
                    if (activity2 != null) {
                        e01.c().o(activity2, null, false);
                    }
                    if (context2 instanceof Activity) {
                        activity3 = (Activity) context2;
                    }
                    if (activity3 == null) {
                        return;
                    }
                    if (!activity3.isFinishing() || !activity3.isDestroyed()) {
                        dialogInterface.dismiss();
                    }
                }
            });
            cOUIAlertDialogBuilder.setNegativeButton(R$string.authorizing_option_cancel, (DialogInterface.OnClickListener) new n3k(context, 0));
            if (context instanceof Activity) {
                activity = (Activity) context;
            }
            if (activity != null && (!activity.isFinishing() || !activity.isDestroyed())) {
                cOUIAlertDialogBuilder.show();
            }
            return Unit.INSTANCE;
        }
        if (i3 == 2) {
            kim.g(R$string.authorizing_cloud_sync_closed);
        }
        CoroutineDispatcher io3 = Dispatchers.getIO();
        b bVar = new b(this.this$0, null);
        this.L$0 = null;
        this.label = 2;
        if (BuildersKt.withContext(io3, bVar, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        SettingsPrivacyActivity.SettingsPrivacyFragment settingsPrivacyFragment = this.this$0;
        int i2 = SettingsPrivacyActivity.SettingsPrivacyFragment.h;
        settingsPrivacyFragment.O1();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
