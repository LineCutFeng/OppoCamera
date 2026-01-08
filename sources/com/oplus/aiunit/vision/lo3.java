package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CloudPageHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$showCloudSpaceNotEnoughDialog$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCloudPageHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudPageHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudPageHelper$showCloudSpaceNotEnoughDialog$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1258:1\n29#2:1259\n81#3:1260\n*S KotlinDebug\n*F\n+ 1 CloudPageHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudPageHelper$showCloudSpaceNotEnoughDialog$1\n*L\n931#1:1259\n931#1:1260\n*E\n"})
/* loaded from: classes9.dex */
public final class lo3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ int $uploadingCount;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lo3(AppCompatActivity appCompatActivity, int i, Continuation<? super lo3> continuation) {
        super(2, continuation);
        this.$activity = appCompatActivity;
        this.$uploadingCount = i;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(AppCompatActivity appCompatActivity, int i, DialogInterface dialogInterface, int i2) {
        do3.p(appCompatActivity, CloudUpgradeDialogFromType.FROM_DIALOG, null, Integer.valueOf(i), null, 20);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lo3(this.$activity, this.$uploadingCount, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: com.coui.appcompat.dialog.COUIAlertDialogBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable, android.content.DialogInterface$OnClickListener] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            er4.a aVar = new er4.a(this.$activity);
            int i = R$string.cloudspace_dialog_tip_no_space_positive;
            ko3 ko3 = new DialogInterface.OnClickListener(this.$uploadingCount) { // from class: com.oplus.aiunit.vision.ko3
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    lo3.a(AppCompatActivity.this, this.b, dialogInterface, i2);
                }
            };
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setPositiveButton(i, (DialogInterface.OnClickListener) ko3);
            th = 0;
            cOUIAlertDialogBuilder.setNegativeButton(R$string.cloudspace_dialog_tip_no_space_negative, (DialogInterface.OnClickListener) th);
            cOUIAlertDialogBuilder.setMessage((CharSequence) this.$activity.getString(R$string.cloudspace_dialog_tip_no_space_content_new, Boxing.boxInt(this.$uploadingCount)));
            aVar.e(false);
            aVar.i(R$string.cloudspace_dialog_tip_no_space_title_new);
            aVar.a().k();
            Context context = zt4.f13129a;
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
                autoCloseable = galleryApplication.a(yla.class);
            } else {
                autoCloseable = th;
            }
            yla yla = (yla) autoCloseable;
            if (yla != null) {
                try {
                    yla.H(System.currentTimeMillis());
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((lo3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
