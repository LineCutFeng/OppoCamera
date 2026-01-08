package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuControlViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$updateMenuData$2", f = "PhotoMenuControlViewModel.kt", i = {}, l = {1203}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class o6g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhotoItemViewData $slotViewData;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qxc $menuState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qxc qxc) {
            super(0);
            this.$menuState = qxc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyMenuItemClicked] post photoMenu: " + this.$menuState;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o6g(PhotoItemViewData photoItemViewData, PhotoMenuControlViewModel photoMenuControlViewModel, Continuation<? super o6g> continuation) {
        super(2, continuation);
        this.$slotViewData = photoItemViewData;
        this.this$0 = photoMenuControlViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        o6g o6g = new o6g(this.$slotViewData, this.this$0, continuation);
        o6g.L$0 = obj;
        return o6g;
    }

    /* JADX WARNING: Removed duplicated region for block: B:145:0x033a  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x036d  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0387 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x0397  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x039b  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x03c7  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x03d3  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x03e0  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x03fe  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x040e  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0428  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x0437  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x043d  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x0471  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x048f  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x0492  */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x04a0  */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x04a5  */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x04a9  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x04c9  */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x04e9 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x050b A[LOOP:0: B:232:0x0509->B:233:0x050b, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x052e  */
    /* JADX WARNING: Removed duplicated region for block: B:241:0x0549  */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x0562  */
    /* JADX WARNING: Removed duplicated region for block: B:255:0x058c  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x058e  */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x059b A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x05c0  */
    /* JADX WARNING: Removed duplicated region for block: B:265:0x05c8  */
    /* JADX WARNING: Removed duplicated region for block: B:266:0x05cd  */
    /* JADX WARNING: Removed duplicated region for block: B:269:0x05e0  */
    /* JADX WARNING: Removed duplicated region for block: B:270:0x05e5  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x05e8 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:276:0x0608 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:280:0x063e A[LOOP:1: B:279:0x063c->B:280:0x063e, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x064e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
        // Method dump skipped, instructions count: 1865
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o6g.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((o6g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
