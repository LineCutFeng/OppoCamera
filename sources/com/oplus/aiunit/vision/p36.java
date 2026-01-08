package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTitleBinding;
import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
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

/* compiled from: EditShortcutAlbumSetFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment$foldItemsByType$2", f = "EditShortcutAlbumSetFragment.kt", i = {}, l = {730, 732}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class p36 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AlbumSetTitleBinding $binding;
    final /* synthetic */ AlbumRecycleView $rv;
    final /* synthetic */ EditGroupType $targetType;
    int label;
    final /* synthetic */ EditShortcutAlbumSetFragment this$0;

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumRecycleView $rv;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AlbumRecycleView albumRecycleView) {
            super(0);
            this.$rv = albumRecycleView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "foldItemsByType rv.isAnimating=" + this.$rv.isAnimating();
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment$foldItemsByType$2$2", f = "EditShortcutAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AlbumSetTitleBinding $binding;
        final /* synthetic */ Boolean $isFolded;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AlbumSetTitleBinding albumSetTitleBinding, Boolean bool, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$binding = albumSetTitleBinding;
            this.$isFolded = bool;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$binding, this.$isFolded, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$binding.b(this.$isFolded.booleanValue());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p36(AlbumRecycleView albumRecycleView, EditShortcutAlbumSetFragment editShortcutAlbumSetFragment, EditGroupType editGroupType, AlbumSetTitleBinding albumSetTitleBinding, Continuation<? super p36> continuation) {
        super(2, continuation);
        this.$rv = albumRecycleView;
        this.this$0 = editShortcutAlbumSetFragment;
        this.$targetType = editGroupType;
        this.$binding = albumSetTitleBinding;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new p36(this.$rv, this.this$0, this.$targetType, this.$binding, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0079  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x0020
            if (r1 == r4) goto L_0x001c
            if (r1 != r2) goto L_0x0014
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x008f
        L_0x0014:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x001c:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x0073
        L_0x0020:
            kotlin.ResultKt.throwOnFailure(r9)
            com.oplus.gallery.basebiz.widget.AlbumRecycleView r9 = r8.$rv
            boolean r9 = r9.isAnimating()
            r1 = 3
            if (r9 != 0) goto L_0x0092
            com.oplus.gallery.basebiz.widget.AlbumRecycleView r9 = r8.$rv
            boolean r9 = r9.isComputingLayout()
            if (r9 == 0) goto L_0x0035
            goto L_0x0092
        L_0x0035:
            com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment r9 = r8.this$0
            com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel r9 = r9.d0
            if (r9 == 0) goto L_0x0076
            com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType r5 = r8.$targetType
            r8.label = r4
            com.oplus.gallery.framework.abilities.data.model.a r6 = r9.getModel()
            com.oplus.aiunit.vision.r56 r6 = (com.oplus.aiunit.vision.r56) r6
            if (r6 != 0) goto L_0x0054
            com.oplus.aiunit.vision.r46 r9 = new com.oplus.aiunit.vision.r46
            r9.<init>(r6)
            r4 = 4
            java.lang.String r5 = "EditShortcutAlbumSetViewModel"
            com.oplus.aiunit.vision.kg8.s(r5, r1, r3, r9, r4)
            r9 = r3
            goto L_0x0070
        L_0x0054:
            java.util.LinkedHashSet r1 = r9.p
            boolean r7 = r1.contains(r5)
            if (r7 == 0) goto L_0x0060
            r1.remove(r5)
            goto L_0x0063
        L_0x0060:
            r1.add(r5)
        L_0x0063:
            java.util.ArrayList r1 = r9.H(r6)
            r9.J(r1)
            r9 = r7 ^ 1
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
        L_0x0070:
            if (r9 != r0) goto L_0x0073
            return r0
        L_0x0073:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            goto L_0x0077
        L_0x0076:
            r9 = r3
        L_0x0077:
            if (r9 == 0) goto L_0x008f
            kotlinx.coroutines.Dispatchers r1 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r1 = com.oplus.aiunit.vision.tfj.i(r1)
            com.oplus.aiunit.vision.p36$b r4 = new com.oplus.aiunit.vision.p36$b
            com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTitleBinding r5 = r8.$binding
            r4.<init>(r5, r9, r3)
            r8.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r8)
            if (r8 != r0) goto L_0x008f
            return r0
        L_0x008f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x0092:
            com.oplus.aiunit.vision.p36$a r9 = new com.oplus.aiunit.vision.p36$a
            com.oplus.gallery.basebiz.widget.AlbumRecycleView r8 = r8.$rv
            r9.<init>(r8)
            java.lang.String r8 = "EditShortcutAlbumSetFragment"
            com.oplus.aiunit.vision.kg8.c(r8, r1, r9)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p36.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((p36) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
