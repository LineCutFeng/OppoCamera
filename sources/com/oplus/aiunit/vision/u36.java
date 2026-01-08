package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditShortcutAlbumSetFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment$initPageTitle$1$3", f = "EditShortcutAlbumSetFragment.kt", i = {0, 1}, l = {299, 301}, m = "invokeSuspend", n = {"mark$iv$iv", "mark$iv$iv"}, s = {"J$0", "J$0"})
@SourceDebugExtension({"SMAP\nEditShortcutAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditShortcutAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/ui/EditShortcutAlbumSetFragment$initPageTitle$1$3\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,844:1\n18#2,4:845\n50#2,7:849\n*S KotlinDebug\n*F\n+ 1 EditShortcutAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/ui/EditShortcutAlbumSetFragment$initPageTitle$1$3\n*L\n292#1:845,4\n292#1:849,7\n*E\n"})
/* loaded from: classes8.dex */
public final class u36 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ EditShortcutAlbumSetFragment this$0;

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment$initPageTitle$1$3$1$1", f = "EditShortcutAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EditShortcutAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = editShortcutAlbumSetFragment;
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
                FragmentActivity activity = this.this$0.getActivity();
                if (activity == null) {
                    return null;
                }
                activity.onBackPressed();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "btnOK click, save failed.";
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "btnOK click finished, cost time is " + ((Object) Duration.m1465toStringimpl(this.$it));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u36(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment, Continuation<? super u36> continuation) {
        super(2, continuation);
        this.this$0 = editShortcutAlbumSetFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u36(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 3
            java.lang.String r3 = "EditShortcutAlbumSetFragment"
            r4 = 2
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L_0x002a
            if (r1 == r6) goto L_0x0020
            if (r1 != r4) goto L_0x0018
            long r0 = r9.J$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L_0x0075
        L_0x0018:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0020:
            long r7 = r9.J$0
            java.lang.Object r1 = r9.L$0
            com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment r1 = (com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L_0x004e
        L_0x002a:
            kotlin.ResultKt.throwOnFailure(r10)
            com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment r1 = r9.this$0
            kotlin.time.TimeSource$Monotonic r10 = kotlin.time.TimeSource.Monotonic.INSTANCE
            long r7 = r10.m1555markNowz9LOYto()
            com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel r10 = r1.d0
            if (r10 != 0) goto L_0x003a
            goto L_0x003d
        L_0x003a:
            r10.setNeedSkipRefreshData(r6)
        L_0x003d:
            com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel r10 = r1.d0
            if (r10 == 0) goto L_0x0051
            r9.L$0 = r1
            r9.J$0 = r7
            r9.label = r6
            java.lang.Object r10 = r10.K(r9)
            if (r10 != r0) goto L_0x004e
            return r0
        L_0x004e:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            goto L_0x0052
        L_0x0051:
            r10 = r5
        L_0x0052:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r6)
            if (r10 == 0) goto L_0x0077
            kotlinx.coroutines.Dispatchers r10 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r10 = com.oplus.aiunit.vision.tfj.i(r10)
            com.oplus.aiunit.vision.u36$a r6 = new com.oplus.aiunit.vision.u36$a
            r6.<init>(r1, r5)
            r9.L$0 = r5
            r9.J$0 = r7
            r9.label = r4
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r10, r6, r9)
            if (r9 != r0) goto L_0x0074
            return r0
        L_0x0074:
            r0 = r7
        L_0x0075:
            r7 = r0
            goto L_0x008b
        L_0x0077:
            com.oplus.aiunit.vision.u36$b r9 = com.oplus.aiunit.vision.u36.b.INSTANCE
            r10 = 4
            com.oplus.aiunit.vision.kg8.s(r3, r2, r5, r9, r10)
            com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel r9 = r1.d0
            if (r9 != 0) goto L_0x0082
            goto L_0x0086
        L_0x0082:
            r10 = 0
            r9.setNeedSkipRefreshData(r10)
        L_0x0086:
            int r9 = com.oplus.gallery.basebiz.R$string.common_saving_failure
            com.oplus.aiunit.vision.kim.g(r9)
        L_0x008b:
            long r9 = kotlin.time.TimeSource.Monotonic.ValueTimeMark.m1560elapsedNowUwyO8pc(r7)
            com.oplus.aiunit.vision.u36$c r0 = new com.oplus.aiunit.vision.u36$c
            r0.<init>(r9)
            com.oplus.aiunit.vision.kg8.c(r3, r2, r0)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u36.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((u36) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
