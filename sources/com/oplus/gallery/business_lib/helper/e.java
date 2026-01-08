package com.oplus.gallery.business_lib.helper;

import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.g9d;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.z1n;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ fue $albumPath;
    final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
    final /* synthetic */ BaseFragment $fragment;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ ArrayList<fue> $paths;
        final /* synthetic */ BottomMenuHelper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper, ArrayList<fue> arrayList, BottomMenuHelper bottomMenuHelper) {
            super(2);
            this.$callbackWrapper = lifecycleCallbackWrapper;
            this.$paths = arrayList;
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
            Intrinsics.checkNotNullParameter(str, "result");
            if (Intrinsics.areEqual(str, "result_cancel")) {
                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
                if (lifecycleCallbackWrapper != null) {
                    lifecycleCallbackWrapper.b(this.$paths, 3);
                    return;
                }
                return;
            }
            WeakReference<nrj> weakReference = this.this$0.b;
            if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
                nrj.exitSelectionMode();
            }
            BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper2 = this.$callbackWrapper;
            if (lifecycleCallbackWrapper2 != null) {
                lifecycleCallbackWrapper2.b(this.$paths, 2);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, fue fue, TrackCallerEntry trackCallerEntry, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        super(1);
        this.this$0 = bottomMenuHelper;
        this.$fragment = baseFragment;
        this.$albumPath = fue;
        this.$trackCallerEntry = trackCallerEntry;
        this.$callbackWrapper = lifecycleCallbackWrapper;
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
        if (weakReference != null && (nrj = weakReference.get()) != null && nrj.getSelectedItems() != null) {
            BaseFragment baseFragment = this.$fragment;
            fue fue = this.$albumPath;
            TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
            BottomMenuHelper bottomMenuHelper = this.this$0;
            BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
            ArrayList arrayList = new ArrayList(set);
            int c = z1n.c(arrayList);
            g9d g9d = new g9d();
            Intrinsics.checkNotNullParameter(arrayList, "paths");
            g9d.d = arrayList;
            g9d.e(baseFragment);
            g9d.g = c;
            String fue2 = fue.toString();
            Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
            Intrinsics.checkNotNullParameter(fue2, "albumSetPath");
            g9d.f = fue2;
            g9d.f8198a = trackCallerEntry;
            g9d.c(bottomMenuHelper.j);
            g9d.d(baseFragment.getLifecycle());
            jxc.f(44, g9d.a(), new a(lifecycleCallbackWrapper, arrayList, bottomMenuHelper), 8);
        }
    }
}
