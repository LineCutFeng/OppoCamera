package com.oplus.aiunit.vision;

import android.widget.ImageView;
import android.widget.TextView;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SetAsWallpaperActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity$showWallpaperImg$1$1$1", f = "SetAsWallpaperActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class k1k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $color;
    int label;
    final /* synthetic */ SetAsWallpaperActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k1k(SetAsWallpaperActivity setAsWallpaperActivity, Integer num, Continuation<? super k1k> continuation) {
        super(2, continuation);
        this.this$0 = setAsWallpaperActivity;
        this.$color = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k1k(this.this$0, this.$color, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SetAsWallpaperActivity setAsWallpaperActivity = this.this$0;
            Integer num = this.$color;
            Intrinsics.checkNotNullExpressionValue(num, "$color");
            int intValue = num.intValue();
            if (setAsWallpaperActivity.b0 != intValue) {
                setAsWallpaperActivity.b0 = intValue;
                i6a i6a = (i6a) setAsWallpaperActivity.O.getValue();
                if (i6a != null) {
                    i6a.setClockColor(intValue);
                }
                Object value = setAsWallpaperActivity.G.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((TextView) value).setTextColor(intValue);
                ImageView y0 = setAsWallpaperActivity.y0();
                if (intValue == -16777216) {
                    i = R$drawable.picture_select_btn_black_selector;
                } else {
                    i = R$drawable.picture_select_btn_white_selector;
                }
                y0.setImageResource(i);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((k1k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
