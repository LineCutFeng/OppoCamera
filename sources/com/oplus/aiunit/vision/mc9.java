package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoDetectorConstant;
import com.oplus.aiunit.download.api.CustomTerms;
import com.oplus.gallery.photo_page.R$string;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GroupPhotoModelUpdater.kt */
/* loaded from: classes8.dex */
public final class mc9 extends cs1 {
    public static final mc9 g = new mc9();

    /* compiled from: GroupPhotoModelUpdater.kt */
    @DebugMetadata(c = "com.oplus.gallery.business.aiunitdownload.groupphoto.GroupPhotoModelUpdater$updateDownloadConfig$1", f = "GroupPhotoModelUpdater.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                mh.c(this.$context);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.oplus.aiunit.vision.cs1
    public final CustomTerms a(Context context, boolean z) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(context, "context");
        CustomTerms customTerms = new CustomTerms();
        String string = context.getString(R$string.photopage_group_photo_install_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        customTerms.setTitle(string);
        if (z) {
            str = context.getString(R$string.photopage_group_photo_update_desc);
            Intrinsics.checkNotNull(str);
        } else {
            str = context.getString(R$string.photopage_group_photo_install_desc);
            Intrinsics.checkNotNull(str);
        }
        customTerms.setDescription(str);
        String string2 = context.getString(R$string.photopage_group_photo_toast_download_fail);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        customTerms.setDownloadRetry(string2);
        String string3 = context.getString(R$string.photopage_group_photo_toast_install_fail);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        customTerms.setInstallRetry(string3);
        if (z) {
            str2 = context.getString(R$string.photopage_group_photo_updating);
            Intrinsics.checkNotNull(str2);
        } else {
            str2 = context.getString(R$string.photopage_group_photo_downloading);
            Intrinsics.checkNotNull(str2);
        }
        customTerms.setDownloading(str2);
        if (z) {
            str3 = context.getString(R$string.photopage_group_photo_update_finish);
            Intrinsics.checkNotNull(str3);
        } else {
            str3 = context.getString(R$string.photopage_group_photo_download_finish);
            Intrinsics.checkNotNull(str3);
        }
        customTerms.setComplete(str3);
        return customTerms;
    }

    @Override // com.oplus.aiunit.vision.cs1
    public final String b() {
        return GroupPhotoDetectorConstant.DETECT_NAME;
    }

    @Override // com.oplus.aiunit.vision.cs1
    public final String c() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.cs1
    public final String d() {
        return "GroupPhotoModelUpdater";
    }

    @Override // com.oplus.aiunit.vision.cs1
    public final void f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(context, null), 2, null);
    }
}
