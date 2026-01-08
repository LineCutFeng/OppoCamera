package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.din;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.codec.extend.HdrTransformDataStruct;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel$initOliveThumbnailParser$2$2", f = "GifSynthesisAddPhotoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class x29 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ npd $oLivePhoto;
    int label;
    final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x29(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, qlc qlc, npd npd, Continuation<? super x29> continuation) {
        super(2, continuation);
        this.this$0 = gifSynthesisAddPhotoViewModel;
        this.$mediaItem = qlc;
        this.$oLivePhoto = npd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new x29(this.this$0, this.$mediaItem, this.$oLivePhoto, continuation);
    }

    /* JADX INFO: finally extract failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HdrTransformData hdrTransformData;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel = this.this$0;
            Uri e = this.$mediaItem.e();
            Intrinsics.checkNotNullExpressionValue(e, "getContentUri(...)");
            npd npd = this.$oLivePhoto;
            gifSynthesisAddPhotoViewModel.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            r6e r6e = new r6e(gifSynthesisAddPhotoViewModel.getContext());
            i0d i0d = npd.h;
            if (i0d == null) {
                kg8.K("GifSynthesisAddPhotoViewModel", "getOrLog: microVideo is null.", null);
                i0d = null;
            }
            if (i0d != null) {
                din.a aVar = new din.a(i0d.b, i0d.c);
                FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
                try {
                    FileExtendedContainer.setDataSource$default(fileExtendedContainer, gifSynthesisAddPhotoViewModel.getContext(), e, (OpenFileMode) null, 4, (Object) null);
                    byte[] extensionData = fileExtendedContainer.getExtensionData("hdr.transform.data");
                    if (extensionData != null) {
                        hdrTransformData = new HdrTransformDataStruct(extensionData).a();
                    } else {
                        hdrTransformData = null;
                    }
                    CloseableKt.closeFinally(fileExtendedContainer, null);
                    String c = r6e.c(e, aVar, new v3e(hdrTransformData));
                    if (c != null) {
                        kg8.l("GifSynthesisAddPhotoViewModel", 5, "[tryInitOliveVideoEngine] init engine failed: ".concat(c), null);
                    } else {
                        gifSynthesisAddPhotoViewModel.f = r6e;
                        db1.a("[tryInitOliveVideoEngine] init engine cost: ", System.currentTimeMillis() - currentTimeMillis, "GifSynthesisAddPhotoViewModel", null);
                    }
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th) {
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((x29) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
