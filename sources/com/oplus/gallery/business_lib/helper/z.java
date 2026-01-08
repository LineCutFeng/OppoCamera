package com.oplus.gallery.business_lib.helper;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.cxc;
import com.oplus.aiunit.vision.ey4;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.ynm;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class z extends Lambda implements Function2<Integer, cxc, Unit> {
    final /* synthetic */ String $albumNavigationTrackPageInfo;
    final /* synthetic */ Function1<BottomMenuHelper.b, Unit> $checkFailureCallback;
    final /* synthetic */ String $currentPage;
    final /* synthetic */ BaseFragment $fragment;
    final /* synthetic */ int $imageCount;
    final /* synthetic */ int $oliveCount;
    final /* synthetic */ Set<fue> $set;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ int $videoCount;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ Function1<BottomMenuHelper.b, Unit> $checkFailureCallback;
        final /* synthetic */ BottomMenuHelper this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.helper.BottomMenuHelper$b, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super BottomMenuHelper.b, Unit> function1, BottomMenuHelper bottomMenuHelper) {
            super(2);
            this.$checkFailureCallback = function1;
            this.this$0 = bottomMenuHelper;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke(str, map);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Map<String, ? extends Object> map) {
            nrj nrj;
            Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
            if (Intrinsics.areEqual(str, "result_error_not_support_ratio")) {
                this.$checkFailureCallback.invoke(BottomMenuHelper.b.c.f13564a);
                return;
            }
            WeakReference<nrj> weakReference = this.this$0.b;
            if (weakReference != null && (nrj = weakReference.get()) != null) {
                nrj.exitSelectionMode();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.helper.BottomMenuHelper$b, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z(BottomMenuHelper bottomMenuHelper, int i, int i2, String str, BaseFragment baseFragment, Set<fue> set, String str2, int i3, TrackCallerEntry trackCallerEntry, Function1<? super BottomMenuHelper.b, Unit> function1) {
        super(2);
        this.this$0 = bottomMenuHelper;
        this.$imageCount = i;
        this.$videoCount = i2;
        this.$albumNavigationTrackPageInfo = str;
        this.$fragment = baseFragment;
        this.$set = set;
        this.$currentPage = str2;
        this.$oliveCount = i3;
        this.$trackCallerEntry = trackCallerEntry;
        this.$checkFailureCallback = function1;
    }

    public final void invoke(int i, cxc cxc) {
        BottomMenuHelper.b bVar;
        Intrinsics.checkNotNullParameter(cxc, MapController.ITEM_LAYER_TAG);
        if (cxc.f3034a == R$string.base_jigsaw_item) {
            BottomMenuHelper bottomMenuHelper = this.this$0;
            int i2 = this.$imageCount;
            int i3 = this.$videoCount;
            Lazy<Integer> lazy = BottomMenuHelper.o;
            bottomMenuHelper.getClass();
            if (i3 > 0) {
                bVar = BottomMenuHelper.b.a.f13562a;
            } else {
                if (!(2 <= i2 && i2 < 10)) {
                    bVar = BottomMenuHelper.b.C0650b.f13563a;
                } else {
                    bVar = BottomMenuHelper.b.e.f13566a;
                }
            }
            if (Intrinsics.areEqual(bVar, BottomMenuHelper.b.e.f13566a)) {
                rkb.b("4", this.$albumNavigationTrackPageInfo, this.$imageCount, this.$videoCount, null, 48);
                ynm.c(kom.b, "2006011007", "2006011", null, false, new ey4(1, 1, -1), 12);
                BottomMenuHelper bottomMenuHelper2 = this.this$0;
                BottomMenuHelper.g(bottomMenuHelper2, this.$fragment, this.$set, this.$currentPage, this.$oliveCount != 0, this.$trackCallerEntry, new a(this.$checkFailureCallback, bottomMenuHelper2));
                return;
            }
            this.$checkFailureCallback.invoke(bVar);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, cxc cxc) {
        invoke(num.intValue(), cxc);
        return Unit.INSTANCE;
    }
}
