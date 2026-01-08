package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.transition.BrightenPreviewTransitionCompatLHDR$getEnterTransitionEdrFlags$2", f = "BrightenPreviewTransitionCompatLHDR.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class le2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EdrFlags>, Object> {
    final /* synthetic */ qlc $mediaItem;
    int label;
    final /* synthetic */ je2 this$0;

    /* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<EdrFlags> {
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ je2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qlc qlc, je2 je2) {
            super(0);
            this.$mediaItem = qlc;
            this.this$0 = je2;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0030, code lost:
            if (r0.j == true) goto L_0x0034;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags invoke() {
            /*
                r2 = this;
                com.oplus.aiunit.vision.qlc r0 = r2.$mediaItem
                boolean r0 = com.oplus.aiunit.vision.jkn.d(r0)
                com.oplus.aiunit.vision.je2 r1 = r2.this$0
                kotlin.Lazy r1 = r1.l
                java.lang.Object r1 = r1.getValue()
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L_0x001b
                if (r0 == 0) goto L_0x001b
                com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags r2 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags.DEFAULT_EDR_VALUE
                goto L_0x0076
            L_0x001b:
                com.oplus.aiunit.vision.je2 r0 = r2.this$0
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r0.b
                com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r0 = r0.J()
                androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c> r0 = r0.n
                java.lang.Object r0 = r0.getValue()
                com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c r0 = (com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.c) r0
                if (r0 == 0) goto L_0x0033
                boolean r0 = r0.j
                r1 = 1
                if (r0 != r1) goto L_0x0033
                goto L_0x0034
            L_0x0033:
                r1 = 0
            L_0x0034:
                if (r1 == 0) goto L_0x0039
                com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags r2 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags.ENABLE_HDR_IMAGE_ANIMATED
                goto L_0x0076
            L_0x0039:
                com.oplus.aiunit.vision.je2 r0 = r2.this$0
                kotlin.Lazy r0 = r0.m
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L_0x004c
                com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags r2 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags.ENABLE_HDR_IMAGE_ANIMATED
                goto L_0x0076
            L_0x004c:
                com.oplus.aiunit.vision.je2 r2 = r2.this$0
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r2 = r2.b
                com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r2 = r2.J()
                androidx.lifecycle.MutableLiveData<com.oplus.gallery.basebiz.transition.InvokeFrom> r2 = r2.e
                java.lang.Object r2 = r2.getValue()
                com.oplus.gallery.basebiz.transition.InvokeFrom r2 = (com.oplus.gallery.basebiz.transition.InvokeFrom) r2
                if (r2 == 0) goto L_0x0061
                com.oplus.gallery.basebiz.transition.InvokeFrom$EnterPhotoType r2 = r2.e
                goto L_0x0062
            L_0x0061:
                r2 = 0
            L_0x0062:
                com.oplus.gallery.basebiz.transition.InvokeFrom$EnterPhotoType r0 = com.oplus.gallery.basebiz.transition.InvokeFrom.EnterPhotoType.FROM_FILE_MANAGER
                if (r2 != r0) goto L_0x0069
                com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags r2 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags.ENABLE_HDR_IMAGE_ANIMATED
                goto L_0x0076
            L_0x0069:
                kotlin.Lazy r2 = com.oplus.aiunit.vision.gbn.f4514a
                boolean r2 = com.oplus.aiunit.vision.gbn.e()
                if (r2 == 0) goto L_0x0074
                com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags r2 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags.ENABLE_HDR_IMAGE_ANIMATED
                goto L_0x0076
            L_0x0074:
                com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags r2 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags.ENABLE_HDR_IMAGE
            L_0x0076:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.le2.a.invoke():com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public le2(qlc qlc, je2 je2, Continuation<? super le2> continuation) {
        super(2, continuation);
        this.$mediaItem = qlc;
        this.this$0 = je2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new le2(this.$mediaItem, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return qi8.b("getEnterTransitionEdrFlags", new a(this.$mediaItem, this.this$0));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EdrFlags> continuation) {
        return ((le2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
