package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.drag.ItemDragHelper;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseListFragment.kt */
/* loaded from: classes8.dex */
public final class jr1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ BaseListFragment<MediaObject, uln> this$0;

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ BaseListFragment<MediaObject, uln> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseListFragment<MediaObject, uln> baseListFragment) {
            super(0);
            this.this$0 = baseListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setSelectLiveDataObserver] selectionMode not changed. isSelectionMode: " + this.this$0.n0;
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ BaseActivity $this_apply;
        final /* synthetic */ BaseListFragment<MediaObject, uln> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseActivity baseActivity, BaseListFragment<MediaObject, uln> baseListFragment) {
            super(0);
            this.$this_apply = baseActivity;
            this.this$0 = baseListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Fragment " + this.$this_apply + " isSelectionMode: " + this.this$0.n0;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jr1(BaseListFragment<MediaObject, uln> baseListFragment) {
        super(1);
        this.this$0 = baseListFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        BaseActivity baseActivity = null;
        if (this.this$0.getContext() == null) {
            String str = this.this$0.d0;
            kg8.o(str, "onEnterSelectionMode. Fragment " + this.this$0 + " not attached to a context.", null);
        } else if (Intrinsics.areEqual(Boolean.valueOf(this.this$0.n0), bool)) {
            BaseListFragment<MediaObject, uln> baseListFragment = this.this$0;
            kg8.H(baseListFragment.d0, 3, new a(baseListFragment));
        } else {
            BaseListFragment<MediaObject, uln> baseListFragment2 = this.this$0;
            Intrinsics.checkNotNull(bool);
            baseListFragment2.n0 = bool.booleanValue();
            ItemDragHelper itemDragHelper = this.this$0.t0;
            if (itemDragHelper != null) {
                itemDragHelper.k = bool.booleanValue();
            }
            BaseListFragment<MediaObject, uln> baseListFragment3 = this.this$0;
            mqk mqk = baseListFragment3.p0;
            if (mqk != null) {
                mqk.c = baseListFragment3.g0;
            }
            if (bool.booleanValue()) {
                BaseListFragment<MediaObject, uln> baseListFragment4 = this.this$0;
                mqk mqk2 = baseListFragment4.p0;
                if (mqk2 != null) {
                    mqk2.b = true;
                    mqk2.d = mqk2.c;
                }
                xqk xqk = baseListFragment4.o0;
                if (xqk != null) {
                    xqk.j(baseListFragment4.H3(), this.this$0.H3());
                }
                BaseListAdapter<uln> O3 = this.this$0.O3();
                boolean H3 = this.this$0.H3();
                BaseListFragment<MediaObject, uln> baseListFragment5 = this.this$0;
                boolean z = baseListFragment5.f0;
                boolean z2 = baseListFragment5.g0;
                Lazy lazy = rmn.f9540a;
                O3.m(((H3 ? 1 : 0) << 4) | 1 | ((z ? 1 : 0) << 8) | ((z2 ? 1 : 0) << 16));
                this.this$0.f4();
            } else {
                BaseListFragment<MediaObject, uln> baseListFragment6 = this.this$0;
                mqk mqk3 = baseListFragment6.p0;
                if (mqk3 != null) {
                    mqk3.b = false;
                    mqk3.d = false;
                }
                xqk xqk2 = baseListFragment6.o0;
                if (xqk2 != null) {
                    xqk2.k();
                }
                BaseListAdapter<uln> O32 = this.this$0.O3();
                boolean H32 = this.this$0.H3();
                BaseListFragment<MediaObject, uln> baseListFragment7 = this.this$0;
                boolean z3 = baseListFragment7.f0;
                boolean z4 = baseListFragment7.g0;
                Lazy lazy2 = rmn.f9540a;
                O32.m(((H32 ? 1 : 0) << 4) | 0 | ((z3 ? 1 : 0) << 8) | ((z4 ? 1 : 0) << 16));
                this.this$0.g4();
            }
            BaseListFragment<MediaObject, uln> baseListFragment8 = this.this$0;
            FragmentActivity activity = baseListFragment8.getActivity();
            if (activity instanceof BaseActivity) {
                baseActivity = (BaseActivity) activity;
            }
            if (baseActivity != null) {
                BaseListFragment<MediaObject, uln> baseListFragment9 = this.this$0;
                baseListFragment9.getClass();
                if ((baseListFragment9 instanceof SidePaneFragment) && baseActivity.j() <= 1) {
                    baseActivity.e0(baseListFragment9.n0);
                    baseActivity.v.put(baseListFragment8, Boolean.valueOf(baseListFragment9.n0));
                    kg8.c("BaseListFragment", 3, new b(baseActivity, baseListFragment9));
                }
            }
        }
    }
}
