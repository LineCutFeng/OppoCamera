package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class ize implements hbe<fue> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vye f5696a;

    /* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumSetHeaderViewDataBinding$selectionListener$1$onSelectItemChange$1", f = "PersonPetAlbumSetHeaderViewDataBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPersonPetAlbumSetHeaderViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetHeaderViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/personpet/PersonPetAlbumSetHeaderViewDataBinding$selectionListener$1$onSelectItemChange$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,556:1\n1#2:557\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $position;
        int label;
        final /* synthetic */ vye this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vye vye, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = vye;
            this.$position = i;
        }

        /* access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(vye vye, int i) {
            vye.s.notifyItemChanged(i);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$position, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                vye vye = this.this$0;
                int i = vye.A;
                vye.i().post(new hze(this.this$0, this.$position));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ize(vye vye) {
        this.f5696a = vye;
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i, boolean z) {
        RecyclerView.ViewHolder viewHolder;
        BaseListViewHolder baseListViewHolder;
        bob bob;
        Function1<? super Integer, Unit> function1;
        RecyclerView recyclerView;
        vye vye = this.f5696a;
        PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = vye.u;
        if (personPetAlbumSetHeaderView == null || (recyclerView = personPetAlbumSetHeaderView.getRecyclerView()) == null) {
            viewHolder = null;
        } else {
            viewHolder = recyclerView.findViewHolderForAdapterPosition(i);
        }
        if (viewHolder instanceof BaseListViewHolder) {
            baseListViewHolder = (BaseListViewHolder) viewHolder;
        } else {
            baseListViewHolder = null;
        }
        if (baseListViewHolder != null) {
            bob = baseListViewHolder.c;
        } else {
            bob = null;
        }
        if (bob != null) {
            bob.m(z, !vye.s.v);
        }
        if (viewHolder == null || bob == null) {
            kg8.l("PersonPetAlbumSetHeaderViewDataBinding", 3, "onSelectionChange. position=" + i + ", selected=" + z + ", viewHolder=" + viewHolder + ", viewData=" + bob + ", thread:" + Thread.currentThread().getId() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + Thread.currentThread().getName(), null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(vye.g), tfj.i(Dispatchers.INSTANCE).plus(tfj.f10336a), null, new a(vye, i, null), 2, null);
        }
        if (vye.n && (function1 = vye.o) != null) {
            function1.invoke(Integer.valueOf(vye.y().getSelectedItemCount()));
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemsChange(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
    }

    @Override // com.oplus.aiunit.vision.fbe
    public final void onSelectionChange(Object obj, NotifyState notifyState) {
        Function1<? super Integer, Unit> function1;
        fue fue = (fue) obj;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        vye vye = this.f5696a;
        if (vye.m) {
            if (!vye.s.h.c()) {
                if (bi8.f2380a) {
                    kg8.b("PersonPetAlbumSetHeaderViewDataBinding", 3, "onSelectionChange trigger notifyItemRangeChanged, thread:" + Thread.currentThread().getId() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + Thread.currentThread().getName());
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(vye.g), tfj.i(Dispatchers.INSTANCE).plus(tfj.f10336a), null, new jze(vye, null), 2, null);
            }
            if (vye.n && (function1 = vye.o) != null) {
                function1.invoke(Integer.valueOf(vye.y().getSelectedItemCount()));
            }
        }
    }
}
