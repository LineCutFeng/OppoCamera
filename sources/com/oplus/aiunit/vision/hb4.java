package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.button.COUIButton;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageLivePhotoToolViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.menu.CollageLivePhotoToolViewBinder$bind$1$1$2$1$1", f = "CollageLivePhotoToolViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCollageLivePhotoToolViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageLivePhotoToolViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageLivePhotoToolViewBinder$bind$1$1$2$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,154:1\n304#2,2:155\n304#2,2:157\n*S KotlinDebug\n*F\n+ 1 CollageLivePhotoToolViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageLivePhotoToolViewBinder$bind$1$1$2$1$1\n*L\n66#1:155,2\n67#1:157,2\n*E\n"})
/* loaded from: classes8.dex */
public final class hb4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ COUIButton $btnLivePlayMode;
    final /* synthetic */ View $btnLivePlayPreview;
    final /* synthetic */ boolean $it;
    int label;

    /* compiled from: CollageLivePhotoToolViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isLivePhotoToolEnable.collect]: " + this.$it;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hb4(View view, boolean z, COUIButton cOUIButton, Continuation<? super hb4> continuation) {
        super(2, continuation);
        this.$btnLivePlayPreview = view;
        this.$it = z;
        this.$btnLivePlayMode = cOUIButton;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new hb4(this.$btnLivePlayPreview, this.$it, this.$btnLivePlayMode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            View view = this.$btnLivePlayPreview;
            Intrinsics.checkNotNullExpressionValue(view, "$btnLivePlayPreview");
            int i2 = 8;
            if (!this.$it) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
            COUIButton cOUIButton = this.$btnLivePlayMode;
            Intrinsics.checkNotNullExpressionValue(cOUIButton, "$btnLivePlayMode");
            if (!(!this.$it)) {
                i2 = 0;
            }
            cOUIButton.setVisibility(i2);
            kg8.i("CollageLivePhotoToolViewBinder", new a(this.$it), 2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((hb4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
