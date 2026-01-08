package com.oplus.aiunit.vision;

import com.oplus.gallery.widgetpage.ui.picturemanager.CustomPictureManagerViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CustomPictureManagerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.picturemanager.CustomPictureManagerViewModel$reload$1", f = "CustomPictureManagerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class l15 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CustomPictureManagerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l15(CustomPictureManagerViewModel customPictureManagerViewModel, Continuation<? super l15> continuation) {
        super(2, continuation);
        this.this$0 = customPictureManagerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l15(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        int i;
        int i2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            x2o x2o = this.this$0.d;
            if (x2o == null) {
                return Unit.INSTANCE;
            }
            x2o.reload();
            v1o mediaSet = x2o.getMediaSet();
            int i3 = 0;
            if (mediaSet != null) {
                z = mediaSet.z;
            } else {
                z = false;
            }
            String str = null;
            if (!z) {
                String str2 = this.this$0.c;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("widgetCode");
                    str2 = null;
                }
                Intrinsics.checkNotNullParameter(str2, "widgetCode");
                x2o.h().q(str2);
            }
            v1o mediaSet2 = x2o.getMediaSet();
            if (mediaSet2 != null) {
                i = mediaSet2.B;
            } else {
                i = 0;
            }
            if (i != 0) {
                if (i == 1) {
                    int count = x2o.getCount();
                    String str3 = this.this$0.c;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widgetCode");
                    } else {
                        str = str3;
                    }
                    Intrinsics.checkNotNullParameter(str, "displayListId");
                    Integer l = x2o.h().l(str);
                    if (l != null) {
                        i3 = l.intValue();
                    }
                    i2 = i3;
                    i3 = count;
                } else if (i != 2) {
                    kg8.o("WidgetModeSelectionViewModel", "reload widgetMode:" + i + " invalid!", null);
                    i2 = 0;
                }
                this.this$0.f15929a.postValue(new k15(i, i3, i2));
                return Unit.INSTANCE;
            }
            Integer b = x2o.h().b();
            if (b != null) {
                i3 = b.intValue();
            }
            i2 = x2o.getCount();
            this.this$0.f15929a.postValue(new k15(i, i3, i2));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((l15) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
