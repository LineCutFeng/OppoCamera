package com.oplus.gallery.business_lib.helper;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.cxc;
import com.oplus.aiunit.vision.ey4;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class g extends Lambda implements Function2<Integer, cxc, Unit> {
    final /* synthetic */ Function1<BottomMenuHelper.b, Unit> $checkFailureCallback;
    final /* synthetic */ String $currentPage;
    final /* synthetic */ BaseFragment $fragment;
    final /* synthetic */ int $imageCount;
    final /* synthetic */ List<Integer> $oliveImageDurations;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ int $videoCount;
    final /* synthetic */ BottomMenuHelper this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.helper.BottomMenuHelper$b, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, String str, int i, int i2, TrackCallerEntry trackCallerEntry, List<Integer> list, Function1<? super BottomMenuHelper.b, Unit> function1) {
        super(2);
        this.this$0 = bottomMenuHelper;
        this.$fragment = baseFragment;
        this.$currentPage = str;
        this.$imageCount = i;
        this.$videoCount = i2;
        this.$trackCallerEntry = trackCallerEntry;
        this.$oliveImageDurations = list;
        this.$checkFailureCallback = function1;
    }

    public final void invoke(int i, cxc cxc) {
        int i2;
        Intrinsics.checkNotNullParameter(cxc, MapController.ITEM_LAYER_TAG);
        int i3 = cxc.f3034a;
        if (i3 == R$string.collage_static_puzzle) {
            BottomMenuHelper bottomMenuHelper = this.this$0;
            BaseFragment baseFragment = this.$fragment;
            String str = this.$currentPage;
            int i4 = this.$imageCount;
            int i5 = this.$videoCount;
            TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
            List<Integer> list = this.$oliveImageDurations;
            Function1<BottomMenuHelper.b, Unit> function1 = this.$checkFailureCallback;
            Lazy<Integer> lazy = BottomMenuHelper.o;
            bottomMenuHelper.t(baseFragment, str, i4, i5, false, trackCallerEntry, list, false, function1);
        } else if (i3 == R$string.collage_live_puzzle) {
            BottomMenuHelper bottomMenuHelper2 = this.this$0;
            BaseFragment baseFragment2 = this.$fragment;
            String str2 = this.$currentPage;
            int i6 = this.$imageCount;
            int i7 = this.$videoCount;
            TrackCallerEntry trackCallerEntry2 = this.$trackCallerEntry;
            List<Integer> list2 = this.$oliveImageDurations;
            Function1<BottomMenuHelper.b, Unit> function12 = this.$checkFailureCallback;
            Lazy<Integer> lazy2 = BottomMenuHelper.o;
            bottomMenuHelper2.t(baseFragment2, str2, i6, i7, true, trackCallerEntry2, list2, true, function12);
        }
        BottomMenuHelper bottomMenuHelper3 = this.this$0;
        Lazy<Integer> lazy3 = BottomMenuHelper.o;
        bottomMenuHelper3.getClass();
        int i8 = R$string.gif_synthesis_item_gif_composition;
        int i9 = -1;
        int i10 = cxc.f3034a;
        if (i10 == i8) {
            i2 = 0;
        } else if (i10 == R$string.base_jigsaw_item) {
            i2 = 1;
        } else {
            i2 = i10 == R$string.base_trim_item ? 2 : -1;
        }
        BottomMenuHelper bottomMenuHelper4 = this.this$0;
        BaseFragment baseFragment3 = this.$fragment;
        bottomMenuHelper4.getClass();
        if (baseFragment3 instanceof BaseAlbumFragment) {
            i9 = 0;
        } else if (baseFragment3 instanceof BaseTimeNodeFragment) {
            i9 = 1;
        }
        ynm.c(kom.b, "2006011007", "2006011", null, false, new ey4(i2, 0, i9), 12);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, cxc cxc) {
        invoke(num.intValue(), cxc);
        return Unit.INSTANCE;
    }
}
