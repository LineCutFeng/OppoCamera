package com.oplus.gallery.albumsetpage.shortcutedit.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.b31;
import com.oplus.aiunit.vision.b46;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.dkb;
import com.oplus.aiunit.vision.e46;
import com.oplus.aiunit.vision.f36;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l7a;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.m8l;
import com.oplus.aiunit.vision.n56;
import com.oplus.aiunit.vision.n76;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.q9j;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.qxi;
import com.oplus.aiunit.vision.r56;
import com.oplus.aiunit.vision.r76;
import com.oplus.aiunit.vision.umn;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y2n;
import com.oplus.aiunit.vision.zfj;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditShortcutLoadingType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.business_lib.drag.ItemDragHelper;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditShortcutAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutedit/ui/EditShortcutAlbumSetFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditShortcutAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditShortcutAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/ui/EditShortcutAlbumSetFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,844:1\n262#2,2:845\n262#2,2:847\n147#2,8:849\n262#2,2:857\n262#2,2:859\n*S KotlinDebug\n*F\n+ 1 EditShortcutAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/ui/EditShortcutAlbumSetFragment\n*L\n157#1:845,2\n180#1:847,2\n431#1:849,8\n636#1:857,2\n700#1:859,2\n*E\n"})
/* loaded from: classes8.dex */
public final class EditShortcutAlbumSetFragment extends TemplateFragment {
    public static final /* synthetic */ int q0 = 0;
    public EditShortcutAlbumSetViewModel d0;
    public int e0;
    public AlbumRecycleView f0;
    public View g0;
    public View h0;
    public FoldableAdapter<AlbumViewData> i0;
    public y2n j0;
    public ItemDragHelper k0;
    public umn<View> l0;
    public View o0;
    public EditShortcutLoadingType m0 = EditShortcutLoadingType.None;
    public final Lazy n0 = LazyKt.lazy(new e(this));
    public boolean p0 = true;

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13433a;

        static {
            int[] iArr = new int[EditShortcutLoadingType.values().length];
            try {
                iArr[EditShortcutLoadingType.ContentLoading.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EditShortcutLoadingType.ContentSaving.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13433a = iArr;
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
            return "hideLoading failed, view is null.";
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<Integer, AlbumViewData> {
        final /* synthetic */ EditShortcutAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
            super(1);
            this.this$0 = editShortcutAlbumSetFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AlbumViewData invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final AlbumViewData invoke(int i) {
            FoldableAdapter<AlbumViewData> foldableAdapter = this.this$0.i0;
            if (foldableAdapter != null) {
                return (AlbumViewData) MultiTypeListAdapter.J(foldableAdapter, i);
            }
            return null;
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $contentWidth;
        final /* synthetic */ EditShortcutAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
            super(0);
            this.$contentWidth = i;
            this.this$0 = editShortcutAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "width changed, contentWidth=" + this.$contentWidth + ", rv is " + this.this$0.f0;
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<l7a> {
        final /* synthetic */ EditShortcutAlbumSetFragment this$0;

        /* compiled from: EditShortcutAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.$it = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "updateSafeBox: configId=" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
            super(0);
            this.this$0 = editShortcutAlbumSetFragment;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment, String str) {
            Intrinsics.checkNotNullParameter(editShortcutAlbumSetFragment, "this$0");
            Intrinsics.checkNotNullParameter(str, "it");
            kg8.c("EditShortcutAlbumSetFragment", 3, new a(str));
            EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = editShortcutAlbumSetFragment.d0;
            if (editShortcutAlbumSetViewModel != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(editShortcutAlbumSetViewModel), editShortcutAlbumSetViewModel.getReloadTask(Dispatchers.INSTANCE), null, new n56(editShortcutAlbumSetViewModel, null), 2, null);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final l7a invoke() {
            return new b46(this.this$0);
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13435a;

        public f(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13435a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13435a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13435a;
        }

        public final int hashCode() {
            return this.f13435a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13435a.invoke(obj);
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showLoading failed, view is null.";
        }
    }

    public final View B3() {
        View view;
        umn<View> umn = this.l0;
        if (umn != null) {
            view = umn.a();
        } else {
            view = null;
        }
        boolean z = false;
        if (view != null && view.hasOnClickListeners()) {
            z = true;
        }
        if (!z && view != null) {
            view.setOnClickListener(new f36());
        }
        return view;
    }

    public final void C3(EditShortcutLoadingType editShortcutLoadingType) {
        EffectiveAnimationView effectiveAnimationView;
        COUICompProgressIndicator F3 = F3(editShortcutLoadingType);
        if (F3 != null) {
            effectiveAnimationView = F3.getAnimationView();
        } else {
            effectiveAnimationView = null;
        }
        if (effectiveAnimationView == null) {
            kg8.s("EditShortcutAlbumSetFragment", 3, null, b.INSTANCE, 4);
            return;
        }
        if (effectiveAnimationView.isAnimating()) {
            effectiveAnimationView.pauseAnimation();
        }
        View B3 = B3();
        if (B3 != null) {
            B3.setVisibility(8);
        }
        this.m0 = EditShortcutLoadingType.None;
    }

    public final void D3(AlbumRecycleView albumRecycleView) {
        y2n y2n = this.j0;
        if (y2n != null) {
            int itemDecorationCount = albumRecycleView.getItemDecorationCount();
            if (itemDecorationCount > 0) {
                for (int i = 0; i < itemDecorationCount; i++) {
                    albumRecycleView.removeItemDecorationAt(i);
                }
            }
            int paddingTop = albumRecycleView.getPaddingTop();
            int paddingBottom = albumRecycleView.getPaddingBottom();
            int i2 = y2n.b;
            albumRecycleView.setPaddingRelative(i2, paddingTop, i2, paddingBottom);
            albumRecycleView.addItemDecoration(new EditShortcutPageItemDecoration(new n76(y2n.e, y2n.f, y2n.g, y2n.i, new c(this), ResourceUtils.e(getContext()), y2n.h)));
        }
    }

    public final void E3(EditShortcutLoadingType editShortcutLoadingType) {
        EffectiveAnimationView effectiveAnimationView;
        COUICompProgressIndicator F3 = F3(editShortcutLoadingType);
        if (F3 != null) {
            effectiveAnimationView = F3.getAnimationView();
        } else {
            effectiveAnimationView = null;
        }
        if (effectiveAnimationView == null) {
            kg8.s("EditShortcutAlbumSetFragment", 3, null, g.INSTANCE, 4);
            return;
        }
        View B3 = B3();
        if (B3 != null) {
            B3.setVisibility(0);
        }
        if (!effectiveAnimationView.isAnimating()) {
            effectiveAnimationView.playAnimation();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean F2() {
        return true;
    }

    public final COUICompProgressIndicator F3(EditShortcutLoadingType editShortcutLoadingType) {
        COUICompProgressIndicator cOUICompProgressIndicator;
        View B3 = B3();
        if (B3 != null) {
            cOUICompProgressIndicator = (COUICompProgressIndicator) B3.findViewById(R$id.loadingView);
        } else {
            cOUICompProgressIndicator = null;
        }
        if (cOUICompProgressIndicator == null) {
            return null;
        }
        if (this.m0 != editShortcutLoadingType) {
            this.m0 = editShortcutLoadingType;
            int i = a.f13433a[editShortcutLoadingType.ordinal()];
            if (i == 1) {
                cOUICompProgressIndicator.setLoadingTips(R$string.common_msg_loading);
                Context context = getContext();
                if (context != null) {
                    cOUICompProgressIndicator.setBackgroundColor(context.getColor(R$color.common_transparent));
                }
            } else if (i == 2) {
                cOUICompProgressIndicator.setLoadingTips(R$string.common_msg_saving);
                Context context2 = getContext();
                if (context2 != null) {
                    cOUICompProgressIndicator.setBackgroundColor(COUIThemeUtils.getThemeAttrColor(context2, R$attr.couiColorBackgroundElevated));
                }
            }
        }
        return cOUICompProgressIndicator;
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x01c4  */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void W1(android.view.View r11, android.os.Bundle r12) {
        /*
        // Method dump skipped, instructions count: 506
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment.W1(android.view.View, android.os.Bundle):void");
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Insets d2 = qol.d(windowInsetsCompat, true);
        int B = B(true);
        int i = 0;
        if (this.O) {
            B = 0;
        }
        if (W()) {
            i = d2.bottom;
        }
        I0(d2.left, B, d2.right, i);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_album_tips;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.main_tab_album_set_edit_fragment;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        l99 l99;
        zfj zfj;
        boolean z;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        if (bVar.f14055a.b()) {
            int S2 = S2();
            EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.d0;
            GridLayoutManager gridLayoutManager = null;
            if (editShortcutAlbumSetViewModel != null) {
                if (ogj.q(S2) <= 600) {
                    zfj = new qxi();
                } else {
                    zfj = new dkb();
                }
                zfj zfj2 = editShortcutAlbumSetViewModel.n;
                if (zfj2 == null || zfj2.a() != zfj.a()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    editShortcutAlbumSetViewModel.n = zfj;
                    r56 r56 = (r56) editShortcutAlbumSetViewModel.getModel();
                    if (r56 != null) {
                        ConcurrentHashMap<EditGroupType, CopyOnWriteArrayList<AlbumViewData>> concurrentHashMap = r56.d;
                        EditGroupType editGroupType = EditGroupType.MediaType;
                        editShortcutAlbumSetViewModel.L(concurrentHashMap.get(editGroupType), editGroupType);
                        EditGroupType editGroupType2 = EditGroupType.More;
                        editShortcutAlbumSetViewModel.L(concurrentHashMap.get(editGroupType2), editGroupType2);
                        ArrayList H = editShortcutAlbumSetViewModel.H(r56);
                        editShortcutAlbumSetViewModel.postUIData(null, H, H.size());
                    }
                }
            }
            kg8.c("EditShortcutAlbumSetFragment", 3, new d(S2, this));
            this.j0 = r76.b(S2, getContext());
            if (getContext() != null) {
                AlbumRecycleView albumRecycleView = this.f0;
                if (albumRecycleView == null) {
                    kg8.c("EditShortcutAlbumSetFragment", 3, e46.INSTANCE);
                    return;
                }
                y2n y2n = this.j0;
                if (y2n != null) {
                    l99 = new l99();
                    l99.c = y2n.f12383a;
                } else {
                    l99 = null;
                }
                if (l99 != null) {
                    D3(albumRecycleView);
                    RecyclerView.LayoutManager layoutManager = albumRecycleView.getLayoutManager();
                    if (layoutManager instanceof GridLayoutManager) {
                        gridLayoutManager = (GridLayoutManager) layoutManager;
                    }
                    if (gridLayoutManager != null) {
                        gridLayoutManager.setSpanCount(l99.c);
                    }
                    FoldableAdapter<AlbumViewData> foldableAdapter = this.i0;
                    if (foldableAdapter != null) {
                        foldableAdapter.notifyDataSetChanged();
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean i3() {
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean z = q9j.f8880a;
        l7a l7a = (l7a) this.n0.getValue();
        Intrinsics.checkNotNullParameter(l7a, "safeBoxSwitchChangeListener");
        bq4.j("show_safe_box_album", l7a);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        boolean z = q9j.f8880a;
        l7a l7a = (l7a) this.n0.getValue();
        Intrinsics.checkNotNullParameter(l7a, "safeBoxSwitchChangeListener");
        bq4.k("show_safe_box_album", l7a);
        ItemDragHelper itemDragHelper = this.k0;
        if (itemDragHelper != null) {
            itemDragHelper.c(false);
        }
        this.k0 = null;
        this.f0 = null;
        this.i0 = null;
        this.g0 = null;
        this.h0 = null;
        this.l0 = null;
        EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.d0;
        if (editShortcutAlbumSetViewModel != null) {
            editShortcutAlbumSetViewModel.onDestroy();
        }
        this.o0 = null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ArrayList arrayList = m8l.f7084a;
        Intrinsics.checkNotNullParameter(this, "listener");
        ArrayList arrayList2 = m8l.f7084a;
        if (arrayList2.contains(this)) {
            arrayList2.remove(this);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ArrayList arrayList = m8l.f7084a;
        Intrinsics.checkNotNullParameter(this, "listener");
        ArrayList arrayList2 = m8l.f7084a;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
        }
        View view = this.o0;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    public final void onStatusBarClicked() {
        int i;
        AlbumRecycleView albumRecycleView = this.f0;
        if (albumRecycleView != null) {
            RecyclerView.LayoutManager layoutManager = albumRecycleView.getLayoutManager();
            if (layoutManager != null) {
                Intrinsics.checkNotNull(layoutManager);
                i = qmi.a(layoutManager);
            } else {
                i = 0;
            }
            albumRecycleView.scrollToPosition(RangesKt.coerceAtMost(i, albumRecycleView.getChildCount()));
            albumRecycleView.post(new b31(albumRecycleView, 3));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        View view = this.o0;
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
