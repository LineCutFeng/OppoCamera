package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.gallery.widgetpage.ui.picturemanager.CustomPictureManagerFragment;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CustomPictureManagerFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.picturemanager.CustomPictureManagerFragment$onSelectionFinished$1$1$onFinished$1", f = "CustomPictureManagerFragment.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCustomPictureManagerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomPictureManagerFragment.kt\ncom/oplus/gallery/widgetpage/ui/picturemanager/CustomPictureManagerFragment$onSelectionFinished$1$1$onFinished$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,272:1\n1549#2:273\n1620#2,3:274\n*S KotlinDebug\n*F\n+ 1 CustomPictureManagerFragment.kt\ncom/oplus/gallery/widgetpage/ui/picturemanager/CustomPictureManagerFragment$onSelectionFinished$1$1$onFinished$1\n*L\n238#1:273\n238#1:274,3\n*E\n"})
/* loaded from: classes11.dex */
public final class i15 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<fue> $paths;
    int label;
    final /* synthetic */ CustomPictureManagerFragment this$0;

    /* compiled from: CustomPictureManagerFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.picturemanager.CustomPictureManagerFragment$onSelectionFinished$1$1$onFinished$1$2", f = "CustomPictureManagerFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CustomPictureManagerFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CustomPictureManagerFragment customPictureManagerFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = customPictureManagerFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CustomPictureManagerFragment customPictureManagerFragment = this.this$0;
                int i = CustomPictureManagerFragment.P;
                PanelFragment panelFragment = customPictureManagerFragment.C;
                if (panelFragment != null) {
                    panelFragment.dismiss();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i15(CustomPictureManagerFragment customPictureManagerFragment, List<fue> list, Continuation<? super i15> continuation) {
        super(2, continuation);
        this.this$0 = customPictureManagerFragment;
        this.$paths = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i15(this.this$0, this.$paths, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0079  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 1
            if (r1 == 0) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x00c0
        L_0x0010:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0018:
            kotlin.ResultKt.throwOnFailure(r13)
            com.oplus.gallery.widgetpage.ui.picturemanager.CustomPictureManagerFragment r13 = r12.this$0
            com.oplus.gallery.widgetpage.ui.picturemanager.CustomPictureManagerViewModel r1 = r13.E
            if (r1 == 0) goto L_0x00a9
            java.util.List<com.oplus.aiunit.vision.fue> r3 = r12.$paths
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = kotlin.collections.CollectionsKt.h(r3)
            r4.<init>(r5)
            java.util.Iterator r3 = r3.iterator()
        L_0x0032:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x0051
            java.lang.Object r5 = r3.next()
            com.oplus.aiunit.vision.fue r5 = (com.oplus.aiunit.vision.fue) r5
            java.lang.String r5 = r5.b
            java.lang.String r6 = "getSuffix(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            int r5 = java.lang.Integer.parseInt(r5)
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            r4.add(r5)
            goto L_0x0032
        L_0x0051:
            java.lang.String r3 = r13.D
            java.lang.String r5 = "galleryIds"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            java.lang.String r6 = "displayListId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
            com.oplus.aiunit.vision.x2o r7 = r1.d
            if (r7 == 0) goto L_0x0076
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
            com.oplus.gallery.business_lib.api.IWidgetDM r5 = r7.h()
            java.lang.Integer r3 = r5.e(r3, r4)
            if (r3 == 0) goto L_0x0076
            int r3 = r3.intValue()
            goto L_0x0077
        L_0x0076:
            r3 = 0
        L_0x0077:
            if (r3 <= 0) goto L_0x00a9
            int r3 = r13.F
            com.oplus.aiunit.vision.i3o r9 = new com.oplus.aiunit.vision.i3o
            r11 = 2
            r9.<init>(r3, r11)
            java.lang.String r5 = "2006020002"
            com.oplus.aiunit.vision.ynm r4 = com.oplus.aiunit.vision.kom.b
            java.lang.String r6 = "2006020"
            r7 = 0
            r8 = 0
            r10 = 12
            com.oplus.aiunit.vision.ynm.c(r4, r5, r6, r7, r8, r9, r10)
            java.lang.String r13 = r13.D
            java.lang.String r3 = "widgetCode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r3)
            com.oplus.aiunit.vision.x2o r1 = r1.d
            if (r1 == 0) goto L_0x00a9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r3)
            com.oplus.gallery.business_lib.api.IWidgetDM r1 = r1.h()
            java.lang.Boolean r13 = r1.s(r11, r13)
            if (r13 == 0) goto L_0x00a9
            r13.booleanValue()
        L_0x00a9:
            kotlinx.coroutines.Dispatchers r13 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r13 = com.oplus.aiunit.vision.tfj.i(r13)
            com.oplus.aiunit.vision.i15$a r1 = new com.oplus.aiunit.vision.i15$a
            com.oplus.gallery.widgetpage.ui.picturemanager.CustomPictureManagerFragment r3 = r12.this$0
            r4 = 0
            r1.<init>(r3, r4)
            r12.label = r2
            java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r13, r1, r12)
            if (r12 != r0) goto L_0x00c0
            return r0
        L_0x00c0:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i15.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((i15) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
