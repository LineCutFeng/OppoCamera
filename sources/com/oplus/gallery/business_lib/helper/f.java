package com.oplus.gallery.business_lib.helper;

import androidx.fragment.app.Fragment;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nj7;
import com.oplus.aiunit.vision.nrj;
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
public final class f extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ fue $albumPath;
    final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
    final /* synthetic */ Fragment $fragment;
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
            kg8.G(3, "BottomMenuHelper", "result=" + str);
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
    public f(Fragment fragment, fue fue, TrackCallerEntry trackCallerEntry, BottomMenuHelper bottomMenuHelper, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        super(1);
        this.$fragment = fragment;
        this.$albumPath = fue;
        this.$trackCallerEntry = trackCallerEntry;
        this.this$0 = bottomMenuHelper;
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
        Intrinsics.checkNotNullParameter(set, "set");
        ArrayList arrayList = new ArrayList(set);
        nj7 nj7 = new nj7();
        Intrinsics.checkNotNullParameter(arrayList, "paths");
        nj7.d = arrayList;
        Fragment fragment = this.$fragment;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        nj7.e = new WeakReference<>(fragment);
        String fue = this.$albumPath.toString();
        Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
        Intrinsics.checkNotNullParameter(fue, "albumSetPath");
        nj7.f = fue;
        nj7.f8198a = this.$trackCallerEntry;
        nj7.c(this.this$0.j);
        nj7.d(this.$fragment.getLifecycle());
        jxc.f(45, nj7.a(), new a(this.$callbackWrapper, arrayList, this.this$0), 8);
    }
}
