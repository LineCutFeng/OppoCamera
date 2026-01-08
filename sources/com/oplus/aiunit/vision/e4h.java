package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType;
import com.oplus.gallery.albumsetpage.picked.viewmodel.PickedAlbumSetViewModel;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.List;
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

/* compiled from: PickedAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.picked.viewmodel.PickedAlbumSetViewModel$updateThumbnailRadiusAsync$1", f = "PickedAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPickedAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/picked/viewmodel/PickedAlbumSetViewModel$updateThumbnailRadiusAsync$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,595:1\n1855#2,2:596\n*S KotlinDebug\n*F\n+ 1 PickedAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/picked/viewmodel/PickedAlbumSetViewModel$updateThumbnailRadiusAsync$1\n*L\n107#1:596,2\n*E\n"})
/* loaded from: classes8.dex */
public final class e4h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PickedAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e4h(PickedAlbumSetViewModel pickedAlbumSetViewModel, Continuation<? super e4h> continuation) {
        super(2, continuation);
        this.this$0 = pickedAlbumSetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        e4h e4h = new e4h(this.this$0, continuation);
        e4h.L$0 = obj;
        return e4h;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ax1 ax1;
        hw5 hw5;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            this.this$0.f.clear();
            List<j4h> value = this.this$0.l.getValue();
            if (value != null) {
                PickedAlbumSetViewModel pickedAlbumSetViewModel = this.this$0;
                for (j4h j4h : value) {
                    PickedAlbumSetType pickedAlbumSetType = j4h.b;
                    if (!(pickedAlbumSetType == null || (ax1 = j4h.c) == null)) {
                        Unit unit = null;
                        if (ax1 instanceof hw5) {
                            hw5 = (hw5) ax1;
                        } else {
                            hw5 = null;
                        }
                        if (hw5 != null) {
                            Drawable F = pickedAlbumSetViewModel.F(pickedAlbumSetType);
                            hw5.g = F;
                            hw5.h(F);
                            unit = Unit.INSTANCE;
                        }
                        if (unit == null) {
                            StyleData H = pickedAlbumSetViewModel.H(j4h.b);
                            Intrinsics.checkNotNullParameter(H, "thumbStyle");
                            ax1.b = H;
                            pickedAlbumSetViewModel.g.a(-1, ax1);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e4h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
