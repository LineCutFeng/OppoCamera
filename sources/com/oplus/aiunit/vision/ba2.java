package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class ba2 extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ String $currentPage;
    final /* synthetic */ BaseFragment $fragment;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $currentPage;
        final /* synthetic */ BaseFragment $fragment;
        final /* synthetic */ Set<fue> $set;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.ba2$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0105a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
            final /* synthetic */ BottomMenuHelper this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0105a(BottomMenuHelper bottomMenuHelper) {
                super(2);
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
                Unit unit;
                String str2;
                Unit unit2;
                Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
                kg8.b("BottomMenuHelper", 3, "onGifClick on complete: resultCode:" + str + "resultMap:" + map);
                if (Intrinsics.areEqual(str, "result_invalid")) {
                    Object obj = map != null ? map.get("result") : null;
                    GifSynthesisSpecificationChecker.a aVar = obj instanceof GifSynthesisSpecificationChecker.a ? (GifSynthesisSpecificationChecker.a) obj : null;
                    if (aVar != null) {
                        BottomMenuHelper bottomMenuHelper = this.this$0;
                        Lazy<Integer> lazy = BottomMenuHelper.o;
                        bottomMenuHelper.getClass();
                        switch (BottomMenuHelper.j.f13568a[aVar.f13558a.ordinal()]) {
                            case 1:
                                Context context = zt4.f13129a;
                                if (context == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context = null;
                                }
                                str2 = context.getResources().getString(R$string.base_send_no_storage_space);
                                break;
                            case 2:
                                if (aVar.c.size() != 1) {
                                    Context context2 = zt4.f13129a;
                                    if (context2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("context");
                                        context2 = null;
                                    }
                                    str2 = context2.getResources().getQuantityString(R$plurals.gif_synthesis_enter_error_max_support_tip, 50, 50);
                                    break;
                                } else {
                                    Context context3 = zt4.f13129a;
                                    if (context3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("context");
                                        context3 = null;
                                    }
                                    str2 = context3.getResources().getQuantityString(R$plurals.gif_synthesis_enter_error_min_support_tip, 1, 1);
                                    break;
                                }
                            case 3:
                                Context context4 = zt4.f13129a;
                                if (context4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context4 = null;
                                }
                                str2 = context4.getResources().getQuantityString(R$plurals.gif_synthesis_delete_action_waring_tip, 2, 2);
                                break;
                            case 4:
                                Context context5 = zt4.f13129a;
                                if (context5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context5 = null;
                                }
                                str2 = context5.getResources().getString(R$string.base_synthesis_enter_error_has_video_tip);
                                break;
                            case 5:
                                Context context6 = zt4.f13129a;
                                if (context6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context6 = null;
                                }
                                str2 = context6.getResources().getString(R$string.gif_synthesis_over_resolution_error_tip);
                                break;
                            case 6:
                                Context context7 = zt4.f13129a;
                                if (context7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context7 = null;
                                }
                                str2 = context7.getResources().getString(R$string.gif_synthesis_enter_error_not_support_tip);
                                break;
                            default:
                                str2 = null;
                                break;
                        }
                        if (str2 != null) {
                            kim.f(str2);
                            unit2 = Unit.INSTANCE;
                        } else {
                            unit2 = null;
                        }
                        if (unit2 == null) {
                            kg8.b("BottomMenuHelper", 3, "getGifActionErrorString is null");
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.l("BottomMenuHelper", 3, "doGifAction checkResult is null , resultMap = " + map, null);
                        return;
                    }
                    return;
                }
                WeakReference<nrj> weakReference = this.this$0.b;
                if (weakReference != null && (nrj = weakReference.get()) != null) {
                    nrj.exitSelectionMode();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, Set<fue> set, String str, TrackCallerEntry trackCallerEntry) {
            super(0);
            this.this$0 = bottomMenuHelper;
            this.$fragment = baseFragment;
            this.$set = set;
            this.$currentPage = str;
            this.$trackCallerEntry = trackCallerEntry;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BottomMenuHelper bottomMenuHelper = this.this$0;
            BaseFragment baseFragment = this.$fragment;
            Set<fue> set = this.$set;
            String str = this.$currentPage;
            TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
            C0105a aVar = new C0105a(bottomMenuHelper);
            Lazy<Integer> lazy = BottomMenuHelper.o;
            bottomMenuHelper.getClass();
            s29 s29 = new s29();
            List<fue> list = CollectionsKt.toList(set);
            Intrinsics.checkNotNullParameter(list, "pathList");
            s29.j = list;
            Intrinsics.checkNotNullParameter(baseFragment, "fragment");
            s29.d = new WeakReference<>(baseFragment);
            s29.e = str;
            s29.f8198a = trackCallerEntry;
            s29.d(baseFragment.getLifecycle());
            bottomMenuHelper.e = jxc.f(41, s29.a(), new la2(aVar), 8);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ba2(BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, String str, TrackCallerEntry trackCallerEntry) {
        super(1);
        this.this$0 = bottomMenuHelper;
        this.$fragment = baseFragment;
        this.$currentPage = str;
        this.$trackCallerEntry = trackCallerEntry;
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
        Set<fue> selectedItems;
        Intrinsics.checkNotNullParameter(set, "set");
        WeakReference<nrj> weakReference = this.this$0.b;
        if (weakReference != null && (nrj = weakReference.get()) != null && (selectedItems = nrj.getSelectedItems()) != null) {
            BottomMenuHelper bottomMenuHelper = this.this$0;
            BaseFragment baseFragment = this.$fragment;
            String str = this.$currentPage;
            TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
            mdi mdi = bottomMenuHelper.m;
            Context context = baseFragment.getContext();
            a aVar = new a(bottomMenuHelper, baseFragment, set, str, trackCallerEntry);
            mdi.getClass();
            mdi.b(context, selectedItems, aVar);
        }
    }
}
