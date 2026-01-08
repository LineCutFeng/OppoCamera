package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import com.coui.appcompat.button.COUIButton;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIGraffitiSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection$updateButtonStatus$1", f = "AIGraffitiSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class rd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AIGraffitiSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rd(AIGraffitiSection aIGraffitiSection, Continuation<? super rd> continuation) {
        super(2, continuation);
        this.this$0 = aIGraffitiSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rd(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        String str;
        Resources resources;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AIGraffitiSection aIGraffitiSection = this.this$0;
            int i2 = aIGraffitiSection.Z;
            int i3 = aIGraffitiSection.Y;
            if (i2 - i3 < 0) {
                i = 0;
            } else {
                i = i2 - i3;
            }
            COUIButton cOUIButton = aIGraffitiSection.V;
            if (cOUIButton != null) {
                Context context = aIGraffitiSection.h;
                if (context == null || (resources = context.getResources()) == null) {
                    str = null;
                } else {
                    str = resources.getString(R$string.common_generate, Boxing.boxInt(i), Boxing.boxInt(this.this$0.Z));
                }
                cOUIButton.setText(str, TextView.BufferType.NORMAL);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
