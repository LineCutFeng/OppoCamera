package com.oplus.gallery.business_lib.helper;

import android.os.Bundle;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cxc;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nrj;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class k extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ fue $albumPath;
    final /* synthetic */ int $anchorItemId;
    final /* synthetic */ BottomNavigationView $bottomNavigationBar;
    final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
    final /* synthetic */ String $currentPage;
    final /* synthetic */ BaseFragment $fragment;
    final /* synthetic */ Ref.IntRef $imageCount;
    final /* synthetic */ ArrayList<cxc> $menuList;
    final /* synthetic */ Ref.IntRef $oliveCount;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ Ref.IntRef $videoCount;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    @SourceDebugExtension({"SMAP\nBottomMenuHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomMenuHelper.kt\ncom/oplus/gallery/business_lib/helper/BottomMenuHelper$doMoreMenuAction$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5189:1\n1#2:5190\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ fue $albumPath;
        final /* synthetic */ int $anchorItemId;
        final /* synthetic */ BottomNavigationView $bottomNavigationBar;
        final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ String $currentPage;
        final /* synthetic */ BaseFragment $fragment;
        final /* synthetic */ Ref.IntRef $imageCount;
        final /* synthetic */ ArrayList<cxc> $menuList;
        final /* synthetic */ Ref.IntRef $oliveCount;
        final /* synthetic */ Set<fue> $set;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ Ref.IntRef $videoCount;
        final /* synthetic */ BottomMenuHelper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, ArrayList<cxc> arrayList, BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, String str, BottomNavigationView bottomNavigationView, Set<fue> set, fue fue, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper, TrackCallerEntry trackCallerEntry, int i) {
            super(1);
            this.$imageCount = intRef;
            this.$videoCount = intRef2;
            this.$oliveCount = intRef3;
            this.$menuList = arrayList;
            this.this$0 = bottomMenuHelper;
            this.$fragment = baseFragment;
            this.$currentPage = str;
            this.$bottomNavigationBar = bottomNavigationView;
            this.$set = set;
            this.$albumPath = fue;
            this.$callbackWrapper = lifecycleCallbackWrapper;
            this.$trackCallerEntry = trackCallerEntry;
            this.$anchorItemId = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Object obj;
            int i;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.$imageCount.element = bundle.getInt("key_image_count", 0);
            this.$videoCount.element = bundle.getInt("key_video_count", 0);
            this.$oliveCount.element = bundle.getInt("key_olive_image_count", 0);
            if (!bq4.e("feature_is_support_save_olive", false, 4) || this.$videoCount.element > 0 || (i = this.$oliveCount.element) == 0 || this.$imageCount.element > i) {
                Iterator<T> it = this.$menuList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual((cxc) obj, new cxc(R$string.base_export_video, false, 6))) {
                        break;
                    }
                }
                cxc cxc = (cxc) obj;
                if (cxc != null) {
                    this.$menuList.remove(cxc);
                }
            }
            BottomMenuHelper bottomMenuHelper = this.this$0;
            BaseFragment baseFragment = this.$fragment;
            int i2 = this.$imageCount.element;
            int i3 = this.$videoCount.element;
            String str = this.$currentPage;
            BottomNavigationView bottomNavigationView = this.$bottomNavigationBar;
            Set<fue> set = this.$set;
            fue fue = this.$albumPath;
            BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
            TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
            int i4 = this.$anchorItemId;
            ArrayList<cxc> arrayList = this.$menuList;
            int i5 = this.$oliveCount.element;
            Lazy<Integer> lazy = BottomMenuHelper.o;
            bottomMenuHelper.getClass();
            kg8.b("BottomMenuHelper", 3, "doMoreMenu: imageCount: " + i2 + ", videoCount: " + i3 + ", path set: " + set);
            if (i4 == 0) {
                kg8.l("BottomMenuHelper", 3, "doMoreMenu, moreMenuId is invalid", null);
            } else if (bottomNavigationView != null) {
                bottomNavigationView.b(i4, new i(arrayList), new j(bottomMenuHelper, fue, trackCallerEntry, str, i2, i3, i5, baseFragment, lifecycleCallbackWrapper));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(BottomMenuHelper bottomMenuHelper, Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, ArrayList<cxc> arrayList, BaseFragment baseFragment, String str, BottomNavigationView bottomNavigationView, fue fue, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper, TrackCallerEntry trackCallerEntry, int i) {
        super(1);
        this.this$0 = bottomMenuHelper;
        this.$imageCount = intRef;
        this.$videoCount = intRef2;
        this.$oliveCount = intRef3;
        this.$menuList = arrayList;
        this.$fragment = baseFragment;
        this.$currentPage = str;
        this.$bottomNavigationBar = bottomNavigationView;
        this.$albumPath = fue;
        this.$callbackWrapper = lifecycleCallbackWrapper;
        this.$trackCallerEntry = trackCallerEntry;
        this.$anchorItemId = i;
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
            nrj.getSelectedItemImageAndVideoCount(new a(this.$imageCount, this.$videoCount, this.$oliveCount, this.$menuList, this.this$0, this.$fragment, this.$currentPage, this.$bottomNavigationBar, set, this.$albumPath, this.$callbackWrapper, this.$trackCallerEntry, this.$anchorItemId));
        }
    }
}
