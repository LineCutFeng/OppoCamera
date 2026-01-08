package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$gifSynthesisExecute$2", f = "GifSynthesisViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class o59 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RectF $clipViewPortRectF;
    final /* synthetic */ e39 $gifSynthesisListener;
    final /* synthetic */ List<fue> $gifSynthesisPathList;
    final /* synthetic */ Size $size;
    final /* synthetic */ RectF $viewPortRectF;
    int label;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o59(GifSynthesisViewModel gifSynthesisViewModel, List<fue> list, RectF rectF, RectF rectF2, Size size, e39 e39, Continuation<? super o59> continuation) {
        super(2, continuation);
        this.this$0 = gifSynthesisViewModel;
        this.$gifSynthesisPathList = list;
        this.$viewPortRectF = rectF;
        this.$clipViewPortRectF = rectF2;
        this.$size = size;
        this.$gifSynthesisListener = e39;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o59(this.this$0, this.$gifSynthesisPathList, this.$viewPortRectF, this.$clipViewPortRectF, this.$size, this.$gifSynthesisListener, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d19 d19;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
            List<fue> list = this.$gifSynthesisPathList;
            RectF rectF = this.$viewPortRectF;
            RectF rectF2 = this.$clipViewPortRectF;
            Size size = this.$size;
            e39 e39 = this.$gifSynthesisListener;
            gifSynthesisViewModel.getClass();
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                fue fue = (fue) it.next();
                if (!gifSynthesisViewModel.x) {
                    qlc i = fwb.i(fue, false, false);
                    Unit unit = null;
                    if (i != null) {
                        Bitmap O = gifSynthesisViewModel.O(i);
                        if (O != null) {
                            Bitmap b = g59.b(O, rectF, rectF2, size);
                            O.recycle();
                            if (!(b == null || (d19 = gifSynthesisViewModel.p) == null)) {
                                Intrinsics.checkNotNullParameter(b, "inBitmap");
                                d19.h.put(b);
                                unit = Unit.INSTANCE;
                            }
                            if (unit == null) {
                                kg8.i("GifSynthesisViewModel", k59.INSTANCE, 2);
                                e39.c(1, "");
                                break;
                            }
                            unit = Unit.INSTANCE;
                        }
                        if (unit == null) {
                            kg8.i("GifSynthesisViewModel", l59.INSTANCE, 2);
                            e39.c(1, "");
                            break;
                        }
                        unit = Unit.INSTANCE;
                        continue;
                    }
                    if (unit == null) {
                        kg8.i("GifSynthesisViewModel", m59.INSTANCE, 2);
                        e39.c(2, "");
                        break;
                    }
                } else {
                    break;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((o59) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
