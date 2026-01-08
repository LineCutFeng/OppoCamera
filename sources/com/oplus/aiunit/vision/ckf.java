package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.etk;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PhotoContentLoadingViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.contentloading.PhotoContentLoadingViewModel$preloadFocusHintThumb$1", f = "PhotoContentLoadingViewModel.kt", i = {}, l = {794}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ckf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $itemPath;
    int label;
    final /* synthetic */ tjf this$0;

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $itemViewData;
        final /* synthetic */ etk.b $sizeType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoItemViewData photoItemViewData, etk.b bVar) {
            super(0);
            this.$itemViewData = photoItemViewData;
            this.$sizeType = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[preloadFocusHintThumb]preload complete , viewData : " + this.$itemViewData + " , sizeType : " + this.$sizeType;
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.contentloading.PhotoContentLoadingViewModel$preloadFocusHintThumb$1$itemViewData$1", f = "PhotoContentLoadingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PhotoItemViewData>, Object> {
        final /* synthetic */ String $itemPath;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$itemPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$itemPath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            qlc qlc;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$itemPath;
                Intrinsics.checkNotNullParameter(str, "path");
                fue b = fue.b(str);
                Intrinsics.checkNotNull(b);
                Intrinsics.checkNotNullParameter(b, "path");
                MediaObject g = j45.g(b);
                if (g instanceof qlc) {
                    qlc = (qlc) g;
                } else {
                    qlc = null;
                }
                if (qlc == null) {
                    return null;
                }
                Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                if (!qlc.W()) {
                    return null;
                }
                Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                return new PhotoItemViewData(qlc, 0);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PhotoItemViewData> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ckf(tjf tjf, String str, Continuation<? super ckf> continuation) {
        super(2, continuation);
        this.this$0 = tjf;
        this.$itemPath = str;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(PhotoItemViewData photoItemViewData, etk.b bVar, Drawable drawable) {
        kg8.z("PhotoContentLoadingViewModel", null, new a(photoItemViewData, bVar));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ckf(this.this$0, this.$itemPath, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        etb etb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            b bVar = new b(this.$itemPath, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, bVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PhotoItemViewData photoItemViewData = (PhotoItemViewData) obj;
        if (photoItemViewData == null) {
            return Unit.INSTANCE;
        }
        tjf tjf = this.this$0;
        int i2 = photoItemViewData.d;
        etk.b bVar2 = new etk.b(3, tjf.n(i2));
        tjf tjf2 = this.this$0;
        PhotoViewModel photoViewModel = tjf2.c;
        PhotoInputArgumentsViewModel.c value = photoViewModel.J().n.getValue();
        boolean z2 = false;
        if (value == null || !value.H) {
            z = false;
        } else {
            z = true;
        }
        if (photoItemViewData.a() == PhotoItemViewData.ContentQuality.LOW && !z) {
            z2 = true;
        }
        boolean o = photoViewModel.C().o(i2);
        tpm tpm = new tpm(new zjf(tjf2));
        if (z2) {
            etb = new etb(15.0f, tpm, o);
        } else {
            etb = new etb(tpm, o, 1);
        }
        tjf.t(tjf2, photoItemViewData, bVar2, etb, new tv5(bVar2) { // from class: com.oplus.aiunit.vision.bkf
            public final /* synthetic */ etk.b b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.tv5
            public final void a(Drawable drawable) {
                ckf.invokeSuspend$lambda$0(PhotoItemViewData.this, this.b, drawable);
            }
        }, 20);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ckf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
