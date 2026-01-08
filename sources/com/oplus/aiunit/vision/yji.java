package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.core.app.ActivityCompat;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: RecycleAlbumFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment$requestNotificationPermissionIfNeed$1", f = "RecycleAlbumFragment.kt", i = {}, l = {ModuleType.TYPE_CONTACTS_BLACKLIST}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRecycleAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/RecycleAlbumFragment$requestNotificationPermissionIfNeed$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,731:1\n29#2:732\n81#3:733\n*S KotlinDebug\n*F\n+ 1 RecycleAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/RecycleAlbumFragment$requestNotificationPermissionIfNeed$1\n*L\n588#1:732\n588#1:733\n*E\n"})
/* loaded from: classes8.dex */
public final class yji extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int label;

    /* compiled from: RecycleAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "requestNotificationPermissionIfNeed, no need request permission";
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "requestNotificationPermissionIfNeed, no need request permission";
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment$requestNotificationPermissionIfNeed$1$4", f = "RecycleAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $packageLabel;
        int label;

        /* compiled from: RecycleAlbumFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "requestNotificationPermissionIfNeed, activity is invalid";
            }
        }

        /* compiled from: RecycleAlbumFragment.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "requestNotificationPermissionIfNeed, confirm";
            }
        }

        /* compiled from: RecycleAlbumFragment.kt */
        /* renamed from: com.oplus.aiunit.vision.yji$c$c  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0585c extends Lambda implements Function0<String> {
            public static final C0585c INSTANCE = new C0585c();

            public C0585c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "requestNotificationPermissionIfNeed, cancel request";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$packageLabel = str;
        }

        /* access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(Context context, DialogInterface dialogInterface, int i) {
            kg8.c("RecycleAlbumFragment", 3, b.INSTANCE);
            Lazy lazy = owe.f8258a;
            Activity activity = (Activity) context;
            Intrinsics.checkNotNullParameter(activity, "activity");
            ActivityCompat.requestPermissions(activity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 3);
        }

        /* access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(DialogInterface dialogInterface, int i) {
            kg8.c("RecycleAlbumFragment", 3, C0585c.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$context, this.$packageLabel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (yt4.a((Activity) this.$context)) {
                    kg8.c("RecycleAlbumFragment", 3, a.INSTANCE);
                    return Unit.INSTANCE;
                }
                er4.a aVar = new er4.a(this.$context);
                String string = this.$context.getString(R$string.main_delete_protect_permission_dialog_content, this.$packageLabel);
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                cOUIAlertDialogBuilder.setMessage((CharSequence) string);
                cOUIAlertDialogBuilder.setPositiveButton(R$string.common_confirm, (DialogInterface.OnClickListener) new zji(this.$context, 0));
                cOUIAlertDialogBuilder.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) new aki(0));
                aVar.j(this.$context.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_notification_title));
                aVar.e(false);
                aVar.a().k();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yji(Context context, Continuation<? super yji> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new yji(this.$context, continuation);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, kotlin.coroutines.Continuation, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            th = 0;
            String i2 = bq4.i("package_label_un_tips", th);
            if (TextUtils.isEmpty(i2)) {
                kg8.D("RecycleAlbumFragment", a.INSTANCE);
                return Unit.INSTANCE;
            } else if (!(this.$context instanceof Activity) || bq4.f("request_notification_permission_count_for_recycle", 0) >= 2 || owe.e(this.$context)) {
                kg8.c("RecycleAlbumFragment", 3, b.INSTANCE);
                return Unit.INSTANCE;
            } else {
                Context applicationContext = this.$context.getApplicationContext();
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
                        yla.o5();
                        yla.h5("");
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                c cVar = new c(this.$context, i2, th);
                this.label = 1;
                if (BuildersKt.withContext(main, cVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((yji) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
