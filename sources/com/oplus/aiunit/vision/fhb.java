package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.explorepage.label.LabelAlbumSetViewModel;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LabelAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.explorepage.label.LabelAlbumSetViewModel$updateThumbnailRadiusAsync$1", f = "LabelAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nLabelAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelAlbumSetViewModel.kt\ncom/oplus/gallery/explorepage/label/LabelAlbumSetViewModel$updateThumbnailRadiusAsync$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,66:1\n13309#2,2:67\n*S KotlinDebug\n*F\n+ 1 LabelAlbumSetViewModel.kt\ncom/oplus/gallery/explorepage/label/LabelAlbumSetViewModel$updateThumbnailRadiusAsync$1\n*L\n49#1:67,2\n*E\n"})
/* loaded from: classes8.dex */
public final class fhb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LabelAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fhb(LabelAlbumSetViewModel labelAlbumSetViewModel, Continuation<? super fhb> continuation) {
        super(2, continuation);
        this.this$0 = labelAlbumSetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fhb(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AlbumViewData[] albumViewDataArr;
        ax1 thumbnail;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ListViewModel<wmc, AlbumViewData>.a value = this.this$0.getActiveInfoLiveData().getValue();
            if (!(value == null || (albumViewDataArr = value.f13734a) == null)) {
                LabelAlbumSetViewModel labelAlbumSetViewModel = this.this$0;
                for (AlbumViewData albumViewData : albumViewDataArr) {
                    if (!(albumViewData == null || (thumbnail = albumViewData.getThumbnail()) == null)) {
                        StyleData style = labelAlbumSetViewModel.getStyle(StyleType.TYPE_THUMB_STYLE);
                        Intrinsics.checkNotNullParameter(style, "thumbStyle");
                        thumbnail.b = style;
                        int i = LabelAlbumSetViewModel.d;
                        labelAlbumSetViewModel.getThumbTaskManager().a(-1, thumbnail);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fhb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
