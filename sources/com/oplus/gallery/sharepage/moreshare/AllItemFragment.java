package com.oplus.gallery.sharepage.moreshare;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.aiunit.vision.et;
import com.oplus.aiunit.vision.f3a;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.k6k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.x6k;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.ui.widget.COUIRoundRecyclerView;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$layout;
import com.oplus.gallery.sharepage.moreshare.adaptor.AllItemAdapter;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AllItemFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharepage/moreshare/AllItemFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "Lcom/oplus/aiunit/vision/f3a;", "<init>", "()V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAllItemFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllItemFragment.kt\ncom/oplus/gallery/sharepage/moreshare/AllItemFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,102:1\n78#2,5:103\n*S KotlinDebug\n*F\n+ 1 AllItemFragment.kt\ncom/oplus/gallery/sharepage/moreshare/AllItemFragment\n*L\n37#1:103,5\n*E\n"})
/* loaded from: classes10.dex */
public final class AllItemFragment extends BaseFragment implements f3a {
    public static final /* synthetic */ int E = 0;
    public AllItemAdapter C;
    public final Lazy D = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ShareInnerViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharepage.moreshare.AllItemFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharepage.moreshare.AllItemFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });

    /* compiled from: AllItemFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ int $position;
        final /* synthetic */ View $view;
        final /* synthetic */ AllItemFragment this$0;

        /* compiled from: AllItemFragment.kt */
        /* renamed from: com.oplus.gallery.sharepage.moreshare.AllItemFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C1003a extends Lambda implements Function1<Integer, Unit> {
            final /* synthetic */ int $position;
            final /* synthetic */ ResolveInfo $resolveInfo;
            final /* synthetic */ Set<fue> $selectedItems;
            final /* synthetic */ AllItemFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1003a(AllItemFragment allItemFragment, int i, ResolveInfo resolveInfo, Set<fue> set) {
                super(1);
                this.this$0 = allItemFragment;
                this.$position = i;
                this.$resolveInfo = resolveInfo;
                this.$selectedItems = set;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                AllItemFragment allItemFragment = this.this$0;
                int i2 = AllItemFragment.E;
                ShareInnerViewModel G2 = allItemFragment.G2();
                FragmentActivity requireActivity = this.this$0.requireActivity();
                Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
                BaseActivity baseActivity = (BaseActivity) requireActivity;
                int i3 = this.$position;
                HashMap hashMap = k6k.b;
                ActivityInfo activityInfo = this.$resolveInfo.activityInfo;
                ResolveInfo resolveInfo = null;
                List list = (List) hashMap.get(activityInfo != null ? activityInfo.packageName : null);
                if (list != null) {
                    resolveInfo = (ResolveInfo) list.get(i);
                }
                G2.e0(baseActivity, i3, resolveInfo, this.$selectedItems);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AllItemFragment allItemFragment, int i, FragmentActivity fragmentActivity, View view) {
            super(1);
            this.this$0 = allItemFragment;
            this.$position = i;
            this.$activity = fragmentActivity;
            this.$view = view;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            AllItemFragment allItemFragment = this.this$0;
            int i = AllItemFragment.E;
            ResolveInfo resolveInfo = (ResolveInfo) allItemFragment.G2().Z.get(this.$position);
            HashMap hashMap = k6k.b;
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (hashMap.containsKey(activityInfo != null ? activityInfo.packageName : null)) {
                FragmentActivity fragmentActivity = this.$activity;
                Intrinsics.checkNotNullExpressionValue(fragmentActivity, "$activity");
                et.a(fragmentActivity, resolveInfo, this.$view, new C1003a(this.this$0, this.$position, resolveInfo, set));
                return;
            }
            ShareInnerViewModel G2 = this.this$0.G2();
            FragmentActivity fragmentActivity2 = this.$activity;
            Intrinsics.checkNotNullExpressionValue(fragmentActivity2, "$activity");
            G2.e0((BaseActivity) fragmentActivity2, this.$position, resolveInfo, set);
        }
    }

    public final ShareInnerViewModel G2() {
        return (ShareInnerViewModel) this.D.getValue();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        AllItemAdapter allItemAdapter;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ShareInnerViewModel G2 = G2();
        ArrayList h0 = G2.h0();
        kwi value = G2.Y().b.getValue();
        COUIRoundRecyclerView cOUIRoundRecyclerView = null;
        if (value != null) {
            ArrayList arrayList = G2.Z;
            arrayList.addAll(h0);
            Context context = getContext();
            if (context != null) {
                kg8.b("AllItemFragment", 3, "initRecycleView: " + arrayList.size());
                Intrinsics.checkNotNull(context);
                allItemAdapter = new AllItemAdapter(context, arrayList, G2.a0, new x6k(value.f6500a, this, null, null, null, 0, 124), G2.b0, G2.c0);
            } else {
                allItemAdapter = null;
            }
            this.C = allItemAdapter;
        }
        View view2 = this.v;
        if (view2 != null) {
            cOUIRoundRecyclerView = (COUIRoundRecyclerView) view2.findViewById(R$id.recycler_view);
        }
        if (cOUIRoundRecyclerView != null) {
            cOUIRoundRecyclerView.setLayoutManager(new COUILinearLayoutManager(cOUIRoundRecyclerView.getContext(), 1, false));
            cOUIRoundRecyclerView.setAdapter(this.C);
            cOUIRoundRecyclerView.setNestedScrollingEnabled(false);
            cOUIRoundRecyclerView.addItemDecoration(new COUIRecyclerView.COUIRecyclerViewItemDecoration(cOUIRoundRecyclerView.getContext()));
            cOUIRoundRecyclerView.setForceDarkAllowed(false);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.fragment_all_item;
    }

    @Override // com.oplus.aiunit.vision.f3a
    public final void b(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            G2().X((BaseActivity) activity, new a(this, i, activity, view));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        G2().W();
    }
}
