package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment;
import com.oplus.gallery.explorepage.ExplorerTabFragment;
import com.oplus.gallery.explorepage.ExplorerViewModel;
import com.oplus.gallery.explorepage.view.ExplorerCardLayout;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ExplorerTabFragment.kt */
/* loaded from: classes8.dex */
public final class ag7 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ExplorerCardLayout $this_apply;
    final /* synthetic */ ExplorerTabFragment this$0;

    /* compiled from: ExplorerTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.IntRef $labelId;
        final /* synthetic */ String $title;
        final /* synthetic */ AlbumViewData $viewData;
        final /* synthetic */ ExplorerTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ExplorerTabFragment explorerTabFragment, Ref.IntRef intRef, String str, AlbumViewData albumViewData) {
            super(1);
            this.this$0 = explorerTabFragment;
            this.$labelId = intRef;
            this.$title = str;
            this.$viewData = albumViewData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke(str);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            pkh pkh = new pkh("router://main/time_node_fragment");
            int[] iArr = BaseFragment.B;
            Bundle bundle = new Bundle();
            Ref.IntRef intRef = this.$labelId;
            String str2 = this.$title;
            bundle.putString("gallery-id-list", str);
            bundle.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "label_album");
            bundle.putInt("key_label_id", intRef.element);
            bundle.putString("key_label_name", str2);
            TimeNodeFragment timeNodeFragment = (TimeNodeFragment) BaseFragment.D2(this.this$0, null, 0, pkh, null, null, bundle, iArr, 27);
            if (timeNodeFragment != null) {
                AlbumViewData albumViewData = this.$viewData;
                albumViewData.setModelType("/Local/TimelineAlbum");
                timeNodeFragment.L4(albumViewData);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ag7(ExplorerTabFragment explorerTabFragment, ExplorerCardLayout explorerCardLayout) {
        super(1);
        this.this$0 = explorerTabFragment;
        this.$this_apply = explorerCardLayout;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ExplorerViewModel explorerViewModel;
        AlbumViewData albumViewData;
        Object obj;
        FragmentActivity activity = this.this$0.getActivity();
        if (activity != null && (explorerViewModel = this.this$0.f0) != null && (albumViewData = (AlbumViewData) ArraysKt.getOrNull(explorerViewModel.j, i)) != null) {
            this.this$0.g2("2006002");
            fn0.d("recommend_page", albumViewData.getId(), albumViewData.getTitle(), "label_album");
            fn0.c(null, null, albumViewData.getTitle(), null, null, null, null, null, String.valueOf(albumViewData.getTotalCount()), 763);
            String title = albumViewData.getTitle();
            if (title != null) {
                ExplorerTabFragment explorerTabFragment = this.this$0;
                Ref.IntRef intRef = new Ref.IntRef();
                int i2 = -1;
                intRef.element = -1;
                try {
                    Result.Companion companion = Result.Companion;
                    String e = jyl.e(albumViewData.getId());
                    if (e != null) {
                        Intrinsics.checkNotNull(e);
                        i2 = Integer.parseInt(e);
                    }
                    intRef.element = i2;
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    kg8.o("ExplorerTabFragment", "onItemClick id=" + albumViewData.getId() + " error: ", r0);
                }
                ExplorerViewModel explorerViewModel2 = explorerTabFragment.f0;
                if (explorerViewModel2 != null) {
                    Context applicationContext = activity.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    explorerViewModel2.loadLabelGalleryIdList(applicationContext, title, intRef.element, new a(explorerTabFragment, intRef, title, albumViewData));
                }
            }
        }
    }
}
