package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.aca;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoPageManagementViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$notifyFastCaptureBrowsingIfNeeded$4$2", f = "PhotoPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class rjg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ArrayList<Integer> $adjacentMediaIdList;
    final /* synthetic */ int $focusSrcMediaId;
    final /* synthetic */ Ref.LongRef $groupId;
    final /* synthetic */ Ref.BooleanRef $isBrowsingFinal;
    final /* synthetic */ long $time;
    int label;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ ArrayList<Integer> $adjacentMediaIdList;
        final /* synthetic */ int $focusSrcMediaId;
        final /* synthetic */ Ref.LongRef $groupId;
        final /* synthetic */ Ref.BooleanRef $isBrowsingFinal;
        final /* synthetic */ long $time;
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.rjg$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0436a extends Lambda implements Function0<String> {
            final /* synthetic */ ArrayList<Integer> $adjacentMediaIdList;
            final /* synthetic */ int $focusSrcMediaId;
            final /* synthetic */ Ref.LongRef $groupId;
            final /* synthetic */ Ref.BooleanRef $isBrowsingFinal;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0436a(int i, Ref.LongRef longRef, Ref.BooleanRef booleanRef, ArrayList<Integer> arrayList) {
                super(0);
                this.$focusSrcMediaId = i;
                this.$groupId = longRef;
                this.$isBrowsingFinal = booleanRef;
                this.$adjacentMediaIdList = arrayList;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[notifyBrowsingMedia] notify browsing media, focusSrcMediaId: " + this.$focusSrcMediaId + ", groupId=" + this.$groupId.element + ", isBrowsingFinal: " + this.$isBrowsingFinal.element + ", adjacent: " + CollectionsKt.getOrNull(this.$adjacentMediaIdList, 0) + " & " + CollectionsKt.getOrNull(this.$adjacentMediaIdList, 1) + ", isBrowsing: true";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPageManagementViewModel photoPageManagementViewModel, int i, Ref.LongRef longRef, Ref.BooleanRef booleanRef, ArrayList<Integer> arrayList, long j) {
            super(0);
            this.this$0 = photoPageManagementViewModel;
            this.$focusSrcMediaId = i;
            this.$groupId = longRef;
            this.$isBrowsingFinal = booleanRef;
            this.$adjacentMediaIdList = arrayList;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            aca.a J0;
            kg8.x("PhotoPageManagementViewModel", 3, new C0436a(this.$focusSrcMediaId, this.$groupId, this.$isBrowsingFinal, this.$adjacentMediaIdList));
            aca t = this.this$0.t();
            if (t != null && (J0 = t.J0()) != null) {
                J0.K4(this.this$0.c.getContext(), this.$focusSrcMediaId, this.$groupId.element, this.$isBrowsingFinal.element, this.$adjacentMediaIdList, this.$time);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rjg(PhotoPageManagementViewModel photoPageManagementViewModel, int i, Ref.LongRef longRef, Ref.BooleanRef booleanRef, ArrayList<Integer> arrayList, long j, Continuation<? super rjg> continuation) {
        super(2, continuation);
        this.this$0 = photoPageManagementViewModel;
        this.$focusSrcMediaId = i;
        this.$groupId = longRef;
        this.$isBrowsingFinal = booleanRef;
        this.$adjacentMediaIdList = arrayList;
        this.$time = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rjg(this.this$0, this.$focusSrcMediaId, this.$groupId, this.$isBrowsingFinal, this.$adjacentMediaIdList, this.$time, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("PhotoPageManagementViewModel.notifyBrowsingCShotMedia", new a(this.this$0, this.$focusSrcMediaId, this.$groupId, this.$isBrowsingFinal, this.$adjacentMediaIdList, this.$time));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rjg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
