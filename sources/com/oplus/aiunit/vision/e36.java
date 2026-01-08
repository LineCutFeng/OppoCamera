package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditShortcutAccessibilityUtils.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.utils.EditShortcutAccessibilityUtils$updateAccessibilityText$1", f = "EditShortcutAccessibilityUtils.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class e36 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $count;
    final /* synthetic */ boolean $isAdded;
    final /* synthetic */ CharSequence $name;
    final /* synthetic */ boolean $showCount;
    final /* synthetic */ View $view;
    int label;

    /* compiled from: EditShortcutAccessibilityUtils.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.utils.EditShortcutAccessibilityUtils$updateAccessibilityText$1$1", f = "EditShortcutAccessibilityUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        final /* synthetic */ View $view;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$view = view;
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$view, this.$text, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$view.setContentDescription(this.$text);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e36(boolean z, boolean z2, Context context, int i, CharSequence charSequence, View view, Continuation<? super e36> continuation) {
        super(2, continuation);
        this.$isAdded = z;
        this.$showCount = z2;
        this.$context = context;
        this.$count = i;
        this.$name = charSequence;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e36(this.$isAdded, this.$showCount, this.$context, this.$count, this.$name, this.$view, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00aa A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x00ab
        L_0x0010:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0018:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7.$isAdded
            r1 = 0
            if (r8 == 0) goto L_0x0043
            boolean r3 = r7.$showCount
            if (r3 == 0) goto L_0x0043
            android.content.Context r8 = r7.$context
            android.content.res.Resources r8 = r8.getResources()
            if (r8 == 0) goto L_0x0094
            int r3 = com.oplus.gallery.albumsetpage.R$plurals.already_add_to_shortcut_countted
            int r4 = r7.$count
            java.lang.CharSequence r5 = r7.$name
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            java.lang.String r6 = com.oplus.aiunit.vision.xxb.b(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            java.lang.String r8 = r8.getQuantityString(r3, r4, r5)
            goto L_0x0095
        L_0x0043:
            if (r8 != 0) goto L_0x0068
            boolean r3 = r7.$showCount
            if (r3 == 0) goto L_0x0068
            android.content.Context r8 = r7.$context
            android.content.res.Resources r8 = r8.getResources()
            if (r8 == 0) goto L_0x0094
            int r3 = com.oplus.gallery.albumsetpage.R$plurals.add_to_shortcut_countted
            int r4 = r7.$count
            java.lang.CharSequence r5 = r7.$name
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            java.lang.String r6 = com.oplus.aiunit.vision.xxb.b(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            java.lang.String r8 = r8.getQuantityString(r3, r4, r5)
            goto L_0x0095
        L_0x0068:
            if (r8 == 0) goto L_0x007f
            android.content.Context r8 = r7.$context
            android.content.res.Resources r8 = r8.getResources()
            if (r8 == 0) goto L_0x0094
            int r3 = com.oplus.gallery.albumsetpage.R$string.already_add_to_shortcut
            java.lang.CharSequence r4 = r7.$name
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r8 = r8.getString(r3, r4)
            goto L_0x0095
        L_0x007f:
            android.content.Context r8 = r7.$context
            android.content.res.Resources r8 = r8.getResources()
            if (r8 == 0) goto L_0x0094
            int r3 = com.oplus.gallery.albumsetpage.R$string.add_to_shortcut
            java.lang.CharSequence r4 = r7.$name
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r8 = r8.getString(r3, r4)
            goto L_0x0095
        L_0x0094:
            r8 = r1
        L_0x0095:
            kotlinx.coroutines.Dispatchers r3 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r3 = com.oplus.aiunit.vision.tfj.i(r3)
            com.oplus.aiunit.vision.e36$a r4 = new com.oplus.aiunit.vision.e36$a
            android.view.View r5 = r7.$view
            r4.<init>(r5, r8, r1)
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r3, r4, r7)
            if (r7 != r0) goto L_0x00ab
            return r0
        L_0x00ab:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e36.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e36) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
