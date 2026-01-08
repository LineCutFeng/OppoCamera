package com.oplus.gallery.business_lib.helper;

import android.os.Bundle;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.qa2;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class l extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ String $albumNavigationTrackPageInfo;
    final /* synthetic */ BottomNavigationView $bottomNavigationBar;
    final /* synthetic */ Function1<BottomMenuHelper.b, Unit> $checkFailureCallback;
    final /* synthetic */ String $currentPage;
    final /* synthetic */ BaseFragment $fragment;
    final /* synthetic */ Ref.IntRef $imageCount;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ Ref.IntRef $videoCount;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ String $albumNavigationTrackPageInfo;
        final /* synthetic */ BottomNavigationView $bottomNavigationBar;
        final /* synthetic */ Function1<BottomMenuHelper.b, Unit> $checkFailureCallback;
        final /* synthetic */ String $currentPage;
        final /* synthetic */ BaseFragment $fragment;
        final /* synthetic */ Ref.IntRef $imageCount;
        final /* synthetic */ Set<fue> $set;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ Ref.IntRef $videoCount;
        final /* synthetic */ BottomMenuHelper this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.helper.BottomMenuHelper$b, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, Ref.IntRef intRef2, BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, BottomNavigationView bottomNavigationView, Set<fue> set, String str, TrackCallerEntry trackCallerEntry, String str2, Function1<? super BottomMenuHelper.b, Unit> function1) {
            super(1);
            this.$imageCount = intRef;
            this.$videoCount = intRef2;
            this.this$0 = bottomMenuHelper;
            this.$fragment = baseFragment;
            this.$bottomNavigationBar = bottomNavigationView;
            this.$set = set;
            this.$currentPage = str;
            this.$trackCallerEntry = trackCallerEntry;
            this.$albumNavigationTrackPageInfo = str2;
            this.$checkFailureCallback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.$imageCount.element = bundle.getInt("key_image_count", 0);
            this.$videoCount.element = bundle.getInt("key_video_count", 0);
            if (bundle.getIntegerArrayList("key_olive_image_duration") == null) {
                CollectionsKt.emptyList();
            }
            int i = bundle.getInt("key_olive_image_count", 0);
            BottomMenuHelper bottomMenuHelper = this.this$0;
            BaseFragment baseFragment = this.$fragment;
            int i2 = this.$imageCount.element;
            int i3 = this.$videoCount.element;
            BottomNavigationView bottomNavigationView = this.$bottomNavigationBar;
            Set<fue> set = this.$set;
            String str = this.$currentPage;
            TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
            String str2 = this.$albumNavigationTrackPageInfo;
            Function1<BottomMenuHelper.b, Unit> function1 = this.$checkFailureCallback;
            Lazy<Integer> lazy = BottomMenuHelper.o;
            bottomMenuHelper.getClass();
            kg8.b("BottomMenuHelper", 3, "photoCreation: imageCount: " + i2 + ", videoCount: " + i3 + ", path set: " + set);
            if (bottomNavigationView != null) {
                bottomNavigationView.b(R$id.action_photo_creation, qa2.INSTANCE, new z(bottomMenuHelper, i2, i3, str2, baseFragment, set, str, i, trackCallerEntry, function1));
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.helper.BottomMenuHelper$b, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(BottomMenuHelper bottomMenuHelper, Ref.IntRef intRef, Ref.IntRef intRef2, BaseFragment baseFragment, BottomNavigationView bottomNavigationView, String str, TrackCallerEntry trackCallerEntry, String str2, Function1<? super BottomMenuHelper.b, Unit> function1) {
        super(1);
        this.this$0 = bottomMenuHelper;
        this.$imageCount = intRef;
        this.$videoCount = intRef2;
        this.$fragment = baseFragment;
        this.$bottomNavigationBar = bottomNavigationView;
        this.$currentPage = str;
        this.$trackCallerEntry = trackCallerEntry;
        this.$albumNavigationTrackPageInfo = str2;
        this.$checkFailureCallback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
        invoke((Set<fue>) set);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<fue> set) {
        nrj nrj;
        Intrinsics.checkNotNullParameter(set, "set");
        WeakReference<nrj> weakReference = this.this$0.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            nrj.getSelectedItemSpecifiedInfo(CollectionsKt.listOf((Object[]) new String[]{"key_image_count", "key_video_count", "key_olive_image_count", "key_olive_image_duration"}), new a(this.$imageCount, this.$videoCount, this.this$0, this.$fragment, this.$bottomNavigationBar, set, this.$currentPage, this.$trackCallerEntry, this.$albumNavigationTrackPageInfo, this.$checkFailureCallback));
        }
    }
}
