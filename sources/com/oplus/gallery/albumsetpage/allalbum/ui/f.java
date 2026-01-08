package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.b4d;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.dj0;
import com.oplus.aiunit.vision.e65;
import com.oplus.aiunit.vision.hlc;
import com.oplus.aiunit.vision.ilc;
import com.oplus.aiunit.vision.j4c;
import com.oplus.aiunit.vision.jkk;
import com.oplus.aiunit.vision.k4c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l4c;
import com.oplus.aiunit.vision.lk;
import com.oplus.aiunit.vision.ltk;
import com.oplus.aiunit.vision.m3c;
import com.oplus.aiunit.vision.n3c;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.pwc;
import com.oplus.aiunit.vision.qkk;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.ti0;
import com.oplus.aiunit.vision.v5h;
import com.oplus.aiunit.vision.vfd;
import com.oplus.aiunit.vision.x5h;
import com.oplus.aiunit.vision.xfd;
import com.oplus.aiunit.vision.z3d;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;

/* compiled from: MainTabAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class f extends lk {
    public final ArrayList b;

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, MainTabAlbumSetFragment.class, "stopScrollIfNeed", "stopScrollIfNeed()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            RecyclerView recyclerView = ((MainTabAlbumSetFragment) this.receiver).f0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Integer> {
        public b(Object obj) {
            super(0, obj, MainTabAlbumSetFragment.class, "getContentWidth", "getContentWidth()I", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i = MainTabAlbumSetFragment.I0;
            return Integer.valueOf(((MainTabAlbumSetFragment) this.receiver).S2());
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Integer> {
        public c(Object obj) {
            super(0, obj, MainTabAlbumSetFragment.class, "getContentWidth", "getContentWidth()I", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i = MainTabAlbumSetFragment.I0;
            return Integer.valueOf(((MainTabAlbumSetFragment) this.receiver).S2());
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<LiveData<pwc>> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LiveData<pwc> invoke() {
            MainTabAlbumSetFragment mainTabAlbumSetFragment = this.this$0;
            int i = MainTabAlbumSetFragment.I0;
            return (LiveData) ((ti0) mainTabAlbumSetFragment.s0.getValue()).g.getValue();
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            MainTabAlbumSetFragment mainTabAlbumSetFragment = this.this$0;
            int i = MainTabAlbumSetFragment.I0;
            mainTabAlbumSetFragment.getClass();
            kg8.c("MainTabAlbumSetFragment", 3, k4c.INSTANCE);
            FragmentActivity activity = mainTabAlbumSetFragment.getActivity();
            if (activity != null) {
                RecyclerView recyclerView = mainTabAlbumSetFragment.f0;
                if (recyclerView != null) {
                    qmi.c(recyclerView);
                }
                int c = e65.c(activity);
                pkh pkh = new pkh("router://main/edit_shortcut_album_set_fragment");
                int[] iArr = ltk.k;
                Bundle bundle = new Bundle();
                bundle.putBoolean("hide_internal_toolbar", true);
                BaseFragment.D2(mainTabAlbumSetFragment, null, c, pkh, null, null, bundle, iArr, 25);
            }
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<dj0> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dj0 invoke() {
            return this.this$0.y0;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<dj0> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dj0 invoke() {
            return this.this$0.y0;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Integer> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            MainTabAlbumSetFragment mainTabAlbumSetFragment = this.this$0;
            int i = MainTabAlbumSetFragment.I0;
            return Integer.valueOf(mainTabAlbumSetFragment.S2());
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<MainTabAlbumSetFragment> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MainTabAlbumSetFragment invoke() {
            return this.this$0;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function0<Integer> {
        public k(Object obj) {
            super(0, obj, MainTabAlbumSetFragment.class, "getContentWidth", "getContentWidth()I", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i = MainTabAlbumSetFragment.I0;
            return Integer.valueOf(((MainTabAlbumSetFragment) this.receiver).S2());
        }
    }

    public f(Context context, MainTabAlbumSetFragment mainTabAlbumSetFragment) {
        j4c j4c;
        j4c j4c2;
        ArrayList arrayList = new ArrayList();
        j jVar = new j(mainTabAlbumSetFragment);
        jkk jkk = new jkk(context, new n3c(jVar, jVar, new c(mainTabAlbumSetFragment), new d(mainTabAlbumSetFragment), new e(mainTabAlbumSetFragment), new C0623f(mainTabAlbumSetFragment), new g(mainTabAlbumSetFragment)), (MainTabAlbumSetFragment.b.a) mainTabAlbumSetFragment.z0.getValue());
        mainTabAlbumSetFragment.h0 = jkk;
        j4c j4c3 = null;
        if (mainTabAlbumSetFragment.g3()) {
            j4c = new PropertyReference0Impl(mainTabAlbumSetFragment) { // from class: com.oplus.aiunit.vision.j4c
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    int i2 = MainTabAlbumSetFragment.I0;
                    return ((MainTabAlbumSetFragment) this.receiver).Z2();
                }
            };
        } else {
            j4c = null;
        }
        jkk.l = j4c;
        Unit unit = Unit.INSTANCE;
        arrayList.add(new dbb(qkk.class, jkk));
        m3c m3c = new m3c(context, mainTabAlbumSetFragment.getActivity(), jVar, jVar);
        h hVar = new h(mainTabAlbumSetFragment);
        Lazy lazy = mainTabAlbumSetFragment.z0;
        xfd xfd = new xfd(m3c, hVar, (MainTabAlbumSetFragment.b.a) lazy.getValue());
        mainTabAlbumSetFragment.i0 = xfd;
        arrayList.add(new dbb(vfd.class, xfd));
        x5h x5h = new x5h(context, mainTabAlbumSetFragment.getActivity(), mainTabAlbumSetFragment, jVar, jVar, new i(mainTabAlbumSetFragment), new a(mainTabAlbumSetFragment));
        mainTabAlbumSetFragment.l0 = x5h;
        arrayList.add(new dbb(v5h.class, x5h));
        ilc ilc = new ilc(context, jVar, jVar, (MainTabAlbumSetFragment.b.a) lazy.getValue(), new b(mainTabAlbumSetFragment));
        mainTabAlbumSetFragment.k0 = ilc;
        if (mainTabAlbumSetFragment.g3()) {
            j4c2 = new PropertyReference0Impl(mainTabAlbumSetFragment) { // from class: com.oplus.aiunit.vision.j4c
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    int i2 = MainTabAlbumSetFragment.I0;
                    return ((MainTabAlbumSetFragment) this.receiver).Z2();
                }
            };
        } else {
            j4c2 = null;
        }
        ilc.v = j4c2;
        arrayList.add(new dbb(hlc.class, ilc));
        b4d b4d = new b4d(context, jVar, jVar, (MainTabAlbumSetFragment.b.a) lazy.getValue(), new k(mainTabAlbumSetFragment));
        mainTabAlbumSetFragment.j0 = b4d;
        MediatorLiveData mediatorLiveData = b4d.s;
        if (mediatorLiveData != null) {
            mediatorLiveData.observe(mainTabAlbumSetFragment, new MainTabAlbumSetFragment.q(new l4c(mainTabAlbumSetFragment)));
        }
        b4d.v = mainTabAlbumSetFragment.g3() ? new PropertyReference0Impl(mainTabAlbumSetFragment) { // from class: com.oplus.aiunit.vision.j4c
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                int i2 = MainTabAlbumSetFragment.I0;
                return ((MainTabAlbumSetFragment) this.receiver).Z2();
            }
        } : j4c3;
        arrayList.add(new dbb(z3d.class, b4d));
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* renamed from: com.oplus.gallery.albumsetpage.allalbum.ui.f$f  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0623f extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0623f(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(1);
            this.this$0 = mainTabAlbumSetFragment;
        }

        public final void invoke(boolean z) {
            MainTabAlbumSetViewModel mainTabAlbumSetViewModel = this.this$0.g0;
            if (mainTabAlbumSetViewModel != null) {
                mainTabAlbumSetViewModel.D(z);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }
}
