package com.oplus.gallery.photoeditor;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.a82;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.awa;
import com.oplus.aiunit.vision.b4i;
import com.oplus.aiunit.vision.b65;
import com.oplus.aiunit.vision.bbl;
import com.oplus.aiunit.vision.bla;
import com.oplus.aiunit.vision.d9;
import com.oplus.aiunit.vision.dan;
import com.oplus.aiunit.vision.dla;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.dw;
import com.oplus.aiunit.vision.e9;
import com.oplus.aiunit.vision.e9a;
import com.oplus.aiunit.vision.ean;
import com.oplus.aiunit.vision.ewa;
import com.oplus.aiunit.vision.f4i;
import com.oplus.aiunit.vision.fa6;
import com.oplus.aiunit.vision.g7a;
import com.oplus.aiunit.vision.ga6;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.h9;
import com.oplus.aiunit.vision.ha6;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.ia6;
import com.oplus.aiunit.vision.ian;
import com.oplus.aiunit.vision.irm;
import com.oplus.aiunit.vision.j02;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.j9;
import com.oplus.aiunit.vision.ja6;
import com.oplus.aiunit.vision.jrm;
import com.oplus.aiunit.vision.k3e;
import com.oplus.aiunit.vision.k6;
import com.oplus.aiunit.vision.k96;
import com.oplus.aiunit.vision.ka6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l6;
import com.oplus.aiunit.vision.l9;
import com.oplus.aiunit.vision.m9;
import com.oplus.aiunit.vision.mb;
import com.oplus.aiunit.vision.mp6;
import com.oplus.aiunit.vision.mpn;
import com.oplus.aiunit.vision.mti;
import com.oplus.aiunit.vision.mzn;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.n6b;
import com.oplus.aiunit.vision.nb;
import com.oplus.aiunit.vision.ng;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.nxn;
import com.oplus.aiunit.vision.nz;
import com.oplus.aiunit.vision.o9;
import com.oplus.aiunit.vision.o92;
import com.oplus.aiunit.vision.oeh;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.q9;
import com.oplus.aiunit.vision.qnj;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.rr5;
import com.oplus.aiunit.vision.sh6;
import com.oplus.aiunit.vision.snj;
import com.oplus.aiunit.vision.sw;
import com.oplus.aiunit.vision.t08;
import com.oplus.aiunit.vision.t2c;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tjh;
import com.oplus.aiunit.vision.tpe;
import com.oplus.aiunit.vision.tzn;
import com.oplus.aiunit.vision.ujh;
import com.oplus.aiunit.vision.upe;
import com.oplus.aiunit.vision.ute;
import com.oplus.aiunit.vision.v70;
import com.oplus.aiunit.vision.vd;
import com.oplus.aiunit.vision.vpe;
import com.oplus.aiunit.vision.w6d;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.w86;
import com.oplus.aiunit.vision.wh1;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.wtn;
import com.oplus.aiunit.vision.wxl;
import com.oplus.aiunit.vision.x70;
import com.oplus.aiunit.vision.x86;
import com.oplus.aiunit.vision.xpa;
import com.oplus.aiunit.vision.xpe;
import com.oplus.aiunit.vision.y86;
import com.oplus.aiunit.vision.ya0;
import com.oplus.aiunit.vision.yva;
import com.oplus.aiunit.vision.zf2;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.archv2.PageLaunchException;
import com.oplus.gallery.foundation.archv2.PageNoFoundException;
import com.oplus.gallery.foundation.archv2.lifecycle.SectionLifecycleDispatcher;
import com.oplus.gallery.foundation.archv2.lifecycle.SectionLifecycleOwner;
import com.oplus.gallery.foundation.archv2.lifecycle.VMLifecycleDispatcher;
import com.oplus.gallery.foundation.archv2.section.Section;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.editing.editor.EditorRequestResult;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.BackType;
import com.oplus.gallery.photoeditor.track.EditErrorCode;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditingFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "<init>", "()V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditingFragment extends TemplateFragment implements ala<EditingFragment, EditingVM> {
    public static final /* synthetic */ int s0 = 0;
    public gmd<Unit> d0;
    public final ean j0;
    public final ian l0;
    public final ian r0;
    public final d e0 = new d(this);
    public final a f0 = new a(this);
    public final h g0 = new h(this);
    public final Map<Integer, e9a> h0 = MapsKt.mapOf(new Pair(Integer.valueOf(R$id.strategy_ai_assistant), new sw()), new Pair(Integer.valueOf(R$id.strategy_editing_page), new k96()), new Pair(Integer.valueOf(R$id.strategy_beauty), new j02()), new Pair(Integer.valueOf(R$id.strategy_portrait_blur), new ujh()), new Pair(Integer.valueOf(R$id.strategy_specific_portrait_blur), new tjh()), new Pair(Integer.valueOf(R$id.strategy_rm_specific_image_quality_enhance), new ya0()), new Pair(Integer.valueOf(R$id.strategy_rm_ai_scenery), new ng()), new Pair(Integer.valueOf(R$id.strategy_mosaic), new w6d()), new Pair(Integer.valueOf(R$id.strategy_adjustment), new dw()), new Pair(Integer.valueOf(R$id.strategy_olive), new k3e()), new Pair(Integer.valueOf(R$id.strategy_specific_olive_slow_motion), new k3e.a()), new Pair(Integer.valueOf(R$id.strategy_filter), new t08()), new Pair(Integer.valueOf(R$id.strategy_watermark), new mzn()), new Pair(Integer.valueOf(R$id.strategy_watermark_master), new wtn()), new Pair(Integer.valueOf(R$id.strategy_watermark_camera), new mpn()), new Pair(Integer.valueOf(R$id.strategy_transform), new jrm()), new Pair(Integer.valueOf(R$id.strategy_specific_transform), new irm()), new Pair(Integer.valueOf(R$id.strategy_image_quality_enhance), new awa()), new Pair(Integer.valueOf(R$id.strategy_specific_image_quality_enhance), new yva()), new Pair(Integer.valueOf(R$id.strategy_image_quality_enhance_transform_entry), new ewa()), new Pair(Integer.valueOf(R$id.strategy_ai_deblur), new e9()), new Pair(Integer.valueOf(R$id.strategy_specific_ai_deblur), new d9()), new Pair(Integer.valueOf(R$id.strategy_ai_dereflection), new q9()), new Pair(Integer.valueOf(R$id.strategy_specific_ai_dereflection), new o9()), new Pair(Integer.valueOf(R$id.strategy_specific_ai_lighting), new v70()), new Pair(Integer.valueOf(R$id.strategy_text), new wxl()), new Pair(Integer.valueOf(R$id.strategy_blur), new a82()), new Pair(Integer.valueOf(R$id.strategy_sticker), new bbl()), new Pair(Integer.valueOf(R$id.strategy_doodle), new rr5()), new Pair(Integer.valueOf(R$id.strategy_border), new o92()), new Pair(Integer.valueOf(R$id.strategy_ai_eliminate), new nb()), new Pair(Integer.valueOf(R$id.strategy_specific_passerby_eliminate), new ute()), new Pair(Integer.valueOf(R$id.strategy_specific_ai_eliminate), new mb()), new Pair(Integer.valueOf(R$id.strategy_eliminate_pen), new t2c()), new Pair(Integer.valueOf(R$id.strategy_pm_sticker), new oeh()), new Pair(Integer.valueOf(R$id.strategy_privacy_watermark), new f4i()), new Pair(Integer.valueOf(R$id.strategy_privacy_watermark_master), new b4i()), new Pair(Integer.valueOf(R$id.strategy_repair), new mti()), new Pair(Integer.valueOf(R$id.strategy_watermark_personalized_edit), new nxn()), new Pair(Integer.valueOf(R$id.strategy_ai_graffiti), new vd()), new Pair(Integer.valueOf(R$id.strategy_ai_composition), new nz()), new Pair(Integer.valueOf(R$id.strategy_ai_best_take), new l6()), new Pair(Integer.valueOf(R$id.strategy_specific_ai_best_take), new k6()), new Pair(Integer.valueOf(R$id.strategy_specific_ai_composition), new nz.a()), new Pair(Integer.valueOf(R$id.strategy_ai_lighting), new x70()), new Pair(Integer.valueOf(R$id.strategy_ai_deglare), new m9()), new Pair(Integer.valueOf(R$id.strategy_specific_ai_deglare), new l9()), new Pair(Integer.valueOf(R$id.strategy_ai_defog), new j9()), new Pair(Integer.valueOf(R$id.strategy_specific_ai_defog), new h9()));
    public final Lazy i0 = LazyKt.lazy(new k(this));
    public final Lazy k0 = LazyKt.lazy(new b(this));
    public final Lazy m0 = LazyKt.lazy(l.INSTANCE);
    public final Lazy n0 = LazyKt.lazy(j.INSTANCE);
    public final EditingFragment o0 = this;
    public final Lazy p0 = LazyKt.lazy(new i(this));
    public final Lazy q0 = LazyKt.lazy(new e(this));

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<BackType, Unit> {
        final /* synthetic */ EditingFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditingFragment editingFragment) {
            super(1);
            this.this$0 = editingFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BackType backType) {
            invoke(backType);
            return Unit.INSTANCE;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: com.oplus.aiunit.vision.dla<java.lang.Class<? extends com.oplus.gallery.foundation.archv2.section.Section>, com.oplus.gallery.foundation.archv2.section.Section> */
        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(BackType backType) {
            List<doj> list;
            Intrinsics.checkNotNullParameter(backType, "it");
            EditingFragment editingFragment = this.this$0;
            int i = EditingFragment.s0;
            qnj qnj = (qnj) editingFragment.i0.getValue();
            w86 w86 = new w86(editingFragment);
            x86 x86 = new x86(backType, editingFragment);
            qnj.getClass();
            Intrinsics.checkNotNullParameter(w86, TtmlNode.RUBY_BEFORE);
            Intrinsics.checkNotNullParameter(x86, TtmlNode.RUBY_AFTER);
            tpe tpe = qnj.f9076a;
            tpe.getClass();
            Intrinsics.checkNotNullParameter(w86, TtmlNode.RUBY_BEFORE);
            Intrinsics.checkNotNullParameter(x86, TtmlNode.RUBY_AFTER);
            if (tpe.e.isEmpty()) {
                kg8.H("PageNavigatorImpl", 3, upe.INSTANCE);
                return;
            }
            synchronized (tpe.f) {
                try {
                    Result.Companion companion = Result.Companion;
                    Object r0 = Result.m99constructorimpl(tpe.e.pop());
                    if (Result.m105isFailureimpl(r0)) {
                        r0 = null;
                    }
                    tpe.a aVar = (tpe.a) r0;
                    if (aVar != null) {
                        tpe.a c = tpe.c();
                        w86.invoke((w86) Integer.valueOf(c != null ? c.f10458a : -1));
                        tpe.b().b(aVar);
                        if (c != null) {
                            tpe.b().a(c);
                        }
                        tpe.a();
                        for (doj doj : CollectionsKt___CollectionsKt.subtract(aVar.b, CollectionsKt.toSet((c == null || (list = c.b) == null) ? SetsKt.emptySet() : list))) {
                            Section b = tpe.c.b(doj.f3367a);
                            dla<Class<? extends Section>, Section> dla = b.f13955a;
                            if (dla != 0) {
                                dla.a(b.getClass(), b);
                            }
                            b.f13955a = null;
                        }
                        tpe.d(x86);
                    }
                }
            }
        }
    }

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<ColorSpace> {
        final /* synthetic */ EditingFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditingFragment editingFragment) {
            super(0);
            this.this$0 = editingFragment;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:7:0x0015, code lost:
            if (r1.isWideColorGamut() == true) goto L_0x0019;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final android.graphics.ColorSpace invoke() {
            /*
                r1 = this;
                com.oplus.gallery.photoeditor.EditingFragment r1 = r1.this$0
                int r0 = com.oplus.gallery.photoeditor.EditingFragment.s0
                androidx.fragment.app.FragmentActivity r1 = r1.getActivity()
                if (r1 == 0) goto L_0x0018
                android.view.Window r1 = r1.getWindow()
                if (r1 == 0) goto L_0x0018
                boolean r1 = r1.isWideColorGamut()
                r0 = 1
                if (r1 != r0) goto L_0x0018
                goto L_0x0019
            L_0x0018:
                r0 = 0
            L_0x0019:
                if (r0 == 0) goto L_0x0020
                android.graphics.ColorSpace r1 = com.oplus.aiunit.vision.yk4.c()
                goto L_0x0024
            L_0x0020:
                android.graphics.ColorSpace r1 = com.oplus.aiunit.vision.yk4.j()
            L_0x0024:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.EditingFragment.b.invoke():android.graphics.ColorSpace");
        }
    }

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends y86 {
        public final /* synthetic */ EditingFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditingFragment editingFragment) {
            super(editingFragment);
            this.b = editingFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            if (z) {
                Fragment fragment = this.f7440a;
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.oplus.gallery.foundation.ui.systembar.IFragmentSystemBarController");
                com.oplus.gallery.foundation.ui.systembar.b bVar = (com.oplus.gallery.foundation.ui.systembar.b) fragment;
                bVar.q(false);
                bVar.y(0);
            }
            EditingFragment editingFragment = this.b;
            if (editingFragment.k().i.f14056a.booleanValue()) {
                Insets d = qol.d(windowInsetsCompat, true);
                editingFragment.I0(d.left, 0, d.right, 0);
                return;
            }
            editingFragment.I0(0, 0, 0, 0);
        }
    }

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ EditingFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditingFragment editingFragment) {
            super(1);
            this.this$0 = editingFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            tpe.a aVar;
            List<doj> list;
            Set<doj> set;
            EditingFragment editingFragment = this.this$0;
            int i2 = EditingFragment.s0;
            tpe tpe = ((qnj) editingFragment.i0.getValue()).f9076a;
            int i3 = -1;
            if (i == -1) {
                tpe.getClass();
                kg8.e("PageNavigatorImpl", "launch: Invalid id, can not launch an invalid page.", null);
                return;
            }
            tpe.a c = tpe.c();
            if (c != null && c.f10458a == i) {
                kg8.e("PageNavigatorImpl", "launch: The strategyID is same as current one, can not launch same page twice.", null);
                return;
            }
            g7a g7a = tpe.b.get(Integer.valueOf(i));
            if (g7a != null) {
                tpe.a aVar2 = new tpe.a(g7a.e(), g7a.k(), g7a.u());
                if (c != null) {
                    i3 = c.c;
                }
                int i4 = aVar2.c;
                if (i3 < i4) {
                    if (c != null) {
                        tpe.b().b(c);
                    }
                    tpe.b().a(aVar2);
                    tpe.a();
                    tpe.d(xpe.INSTANCE);
                    synchronized (tpe.f) {
                        tpe.e.push(aVar2);
                    }
                } else if (i3 == i4) {
                    synchronized (tpe.f) {
                        try {
                            Result.Companion companion = Result.Companion;
                            Object r2 = Result.m99constructorimpl(tpe.e.pop());
                            if (Result.m105isFailureimpl(r2)) {
                                r2 = null;
                            }
                            aVar = (tpe.a) r2;
                        }
                    }
                    if (aVar != null) {
                        tpe.b().b(aVar);
                    } else {
                        kg8.K("PageNavigatorImpl", "[replacePage] do not exist old page.", null);
                    }
                    tpe.b().a(aVar2);
                    tpe.a();
                    if (!(aVar == null || (list = aVar.b) == null || (set = CollectionsKt___CollectionsKt.subtract(list, CollectionsKt.toSet(aVar2.b))) == null)) {
                        for (doj doj : set) {
                            tpe.c.b(doj.f3367a).recycle();
                        }
                    }
                    tpe.d(xpe.INSTANCE);
                    synchronized (tpe.f) {
                        tpe.e.push(aVar2);
                    }
                } else {
                    throw new PageLaunchException(nx9.a("Going to a page which level :", i4, " is smaller than current page : ", i3, ", make sure launch a page with larger level."));
                }
            } else {
                throw new PageNoFoundException(onb.a("Does not match any strategy : ", i, " , make sure it's exists."));
            }
        }
    }

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<EditingVM> {
        final /* synthetic */ EditingFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EditingFragment editingFragment) {
            super(0);
            this.this$0 = editingFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditingVM invoke() {
            ViewModel viewModel = new ViewModelProvider(this.this$0).get(EditingVM.class);
            EditingFragment editingFragment = this.this$0;
            EditingVM editingVM = (EditingVM) viewModel;
            Map<Integer, e9a> map = editingFragment.h0;
            editingVM.getClass();
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            editingVM.p = map;
            xpa xpa = editingVM.x;
            ian ian = editingFragment.l0;
            if (!Intrinsics.areEqual(xpa, ian)) {
                editingVM.x = ian;
                if (ian != null) {
                    ian.r(editingVM.w);
                }
            }
            VMLifecycleDispatcher vMLifecycleDispatcher = (VMLifecycleDispatcher) editingFragment.m0.getValue();
            if (!Intrinsics.areEqual(editingVM.v, vMLifecycleDispatcher)) {
                editingVM.v = vMLifecycleDispatcher;
                if (vMLifecycleDispatcher != null) {
                    Intrinsics.checkNotNullParameter(editingVM, "observer");
                    vMLifecycleDispatcher.b(editingVM);
                    vMLifecycleDispatcher.d(SetsKt.setOf(editingVM));
                }
            }
            return editingVM;
        }
    }

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroy.";
        }
    }

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroyView.";
        }
    }

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<View> {
        final /* synthetic */ EditingFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(EditingFragment editingFragment) {
            super(0);
            this.this$0 = editingFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.requireView().findViewById(R$id.gallery_root);
        }
    }

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<SectionLifecycleDispatcher> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SectionLifecycleDispatcher invoke() {
            return new SectionLifecycleDispatcher();
        }
    }

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<qnj> {
        final /* synthetic */ EditingFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(EditingFragment editingFragment) {
            super(0);
            this.this$0 = editingFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final qnj invoke() {
            EditingFragment editingFragment = this.this$0;
            return new qnj(editingFragment, editingFragment.h0);
        }
    }

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<VMLifecycleDispatcher> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final VMLifecycleDispatcher invoke() {
            return new VMLifecycleDispatcher();
        }
    }

    public EditingFragment() {
        ean ean = new ean(this);
        Intrinsics.checkNotNullParameter(new zf2(false), "config");
        this.j0 = ean;
        ian ian = new ian(ean, ean.f3606a);
        ean.b.add(ian);
        this.l0 = ian;
        this.r0 = ian;
    }

    public static final void B3(EditingFragment editingFragment) {
        boolean z;
        FragmentActivity activity;
        if (editingFragment.getActivity() != null) {
            FragmentActivity activity2 = editingFragment.getActivity();
            if (activity2 == null || !activity2.isFinishing()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                xpa xpa = editingFragment.X().x;
                if (xpa != null) {
                    AppUiResponder.b k2 = editingFragment.k();
                    n6b n6b = (n6b) han.d(xpa, "OutputVM/CollectIntentResult", new Size(k2.f14055a.f14056a.intValue(), k2.b.f14056a.intValue()));
                    if (!(n6b == null || (activity = editingFragment.getActivity()) == null)) {
                        activity.setResult(n6b.f7455a, n6b.b);
                    }
                }
                tpe tpe = ((qnj) editingFragment.i0.getValue()).f9076a;
                tpe.getClass();
                kg8.c("PageNavigatorImpl", 3, vpe.INSTANCE);
                tpe.f10457a.f();
                snj snj = tpe.c;
                snj.b.clear();
                snj.c.clear();
                snj.e.clear();
                snj.d.clear();
                snj.g.clear();
                snj.i = null;
                snj.f = true;
                FragmentActivity activity3 = editingFragment.getActivity();
                if (activity3 != null) {
                    activity3.finish();
                    return;
                }
                return;
            }
        }
        kg8.b("EditingFragment", 3, "[finish] return cause activity is null or isFinishing");
    }

    /* renamed from: C3 */
    public final EditingVM X() {
        return (EditingVM) this.q0.getValue();
    }

    public final SectionLifecycleDispatcher D3() {
        return (SectionLifecycleDispatcher) this.n0.getValue();
    }

    @Override // com.oplus.aiunit.vision.ala
    public final ian K() {
        return this.r0;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intent intent;
        String str;
        xpa xpa;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        getLifecycle().addObserver(D3());
        getLifecycle().addObserver((VMLifecycleDispatcher) this.m0.getValue());
        EditingVM C3 = X();
        xpa xpa2 = C3.x;
        if (xpa2 != null) {
            this.d0 = han.h(xpa2, "PageManagementVM/StrategyID", this.e0);
            han.l(xpa2, "OperatingVM/BackType", this.f0);
            han.l(xpa2, "Pipeline/EditorResultState", this.g0);
        }
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null) {
            intent = p7b.f8370a;
        }
        Intrinsics.checkNotNull(intent);
        Intrinsics.checkNotNullParameter(requireActivity, "activity");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        gmd<Unit> gmd = C3.j;
        if (gmd != null) {
            gmd.a(requireActivity, intent);
        }
        xpa xpa3 = C3.x;
        if (xpa3 != null) {
            str = (String) han.b(xpa3, "InputArgumentsVM/EditType");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, PhotoEditorType.WATERMARK_CAMERA.getTag()) && ((xpa = C3.x) == null || ((Bitmap) han.b(xpa, "InputArgumentsVM/Thumbnail")) == null)) {
            kg8.c("EditingVM", 3, ha6.INSTANCE);
            gmd<Unit> gmd2 = C3.k;
            if (gmd2 != null) {
                gmd2.a(new NotificationAction.f(null, false, true, 0, 0, null, null, null, false, 4079));
            }
            xpa xpa4 = C3.x;
            if (xpa4 != null) {
                han.m(xpa4, "Pipeline/MainTexture", true, new ia6(C3));
                Unit unit = Unit.INSTANCE;
            }
        }
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        Job unused = BuildersKt__Builders_commonKt.launch$default(C3, tfj.d(dispatchers), null, new fa6(C3, null), 2, null);
        int i2 = wp4.b.d;
        com.oplus.gallery.framework.abilities.editing.sink.e eVar = new com.oplus.gallery.framework.abilities.editing.sink.e(new wh1(i2, i2), new ja6(C3));
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(C3, tfj.d(dispatchers), null, new ka6(C3, eVar, null), 2, null);
        C3.n = eVar;
        tzn a2 = tzn.h.a();
        if (!a2.g) {
            a2.b(true);
            a2.b(false);
            a2.g = true;
        }
    }

    @Override // com.oplus.aiunit.vision.ala
    public final EditingFragment Y() {
        return this.o0;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        a(k());
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.picture_fragment_photo_editor;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        SectionLifecycleDispatcher D3 = D3();
        D3.getClass();
        Intrinsics.checkNotNullParameter(bVar, "config");
        kg8.e("SectionLifecycleDispatcher", "notifyAppUiStateChanged: config = " + bVar, null);
        HashSet<SectionLifecycleOwner> hashSet = D3.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
        for (SectionLifecycleOwner sectionLifecycleOwner : hashSet) {
            arrayList.add((bla) sectionLifecycleOwner.f13953a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((bla) it.next()).a(bVar);
        }
    }

    @Override // com.oplus.aiunit.vision.ala
    public final View e() {
        Object value = this.p0.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new c(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        kg8.c("EditingFragment", 3, f.INSTANCE);
        Iterator<dan> it = this.j0.b.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        D3().f();
        ((VMLifecycleDispatcher) this.m0.getValue()).f();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        kg8.c("EditingFragment", 3, g.INSTANCE);
        EditingVM C3 = X();
        C3.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(C3, tfj.d(Dispatchers.INSTANCE), null, new ga6(C3, null), 2, null);
        xpa xpa = X().x;
        if (xpa != null) {
            han.q(xpa, "PageManagementVM/StrategyID", this.d0, this.e0);
            xpa.h("OperatingVM/BackType", this.f0);
            xpa.h("Pipeline/EditorResultState", this.g0);
        }
        getLifecycle().removeObserver(D3());
        getLifecycle().removeObserver((VMLifecycleDispatcher) this.m0.getValue());
        tzn a2 = tzn.h.a();
        a2.e.clear();
        a2.f.clear();
        a2.g = false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Iterator<dan> it = this.j0.b.iterator();
        while (it.hasNext()) {
            it.next().pause();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Iterator<dan> it = this.j0.b.iterator();
        while (it.hasNext()) {
            it.next().resume();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        SectionLifecycleDispatcher D3 = D3();
        D3.getClass();
        kg8.e("SectionLifecycleDispatcher", "notifyBackPressed: isBackHandled = false", null);
        HashSet<SectionLifecycleOwner> hashSet = D3.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
        for (SectionLifecycleOwner sectionLifecycleOwner : hashSet) {
            arrayList.add((bla) sectionLifecycleOwner.f13953a);
        }
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((bla) it.next()).o(z)) {
                z = true;
            }
        }
        return !z;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void q3(boolean z) {
        SectionLifecycleDispatcher D3 = D3();
        D3.getClass();
        kg8.e("SectionLifecycleDispatcher", "notifyWindowFocusChanged: hasFocus = " + z, null);
        HashSet<SectionLifecycleOwner> hashSet = D3.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
        for (SectionLifecycleOwner sectionLifecycleOwner : hashSet) {
            arrayList.add((bla) sectionLifecycleOwner.f13953a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((bla) it.next()).onWindowFocusChanged(z);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean r2(int i2) {
        SectionLifecycleDispatcher D3 = D3();
        D3.getClass();
        kg8.e("SectionLifecycleDispatcher", "notifyKeyDown: keyCode = " + i2, null);
        HashSet<SectionLifecycleOwner> hashSet = D3.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
        for (SectionLifecycleOwner sectionLifecycleOwner : hashSet) {
            arrayList.add((bla) sectionLifecycleOwner.f13953a);
        }
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((bla) it.next()).Z(i2)) {
                z = true;
            }
        }
        return z;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean s2(int i2) {
        SectionLifecycleDispatcher D3 = D3();
        D3.getClass();
        kg8.e("SectionLifecycleDispatcher", "notifyKeyLongPress: keyCode = " + i2, null);
        HashSet<SectionLifecycleOwner> hashSet = D3.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
        for (SectionLifecycleOwner sectionLifecycleOwner : hashSet) {
            arrayList.add((bla) sectionLifecycleOwner.f13953a);
        }
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((bla) it.next()).y(i2)) {
                z = true;
            }
        }
        return z;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean t2(int i2, int i3) {
        SectionLifecycleDispatcher D3 = D3();
        D3.getClass();
        kg8.e("SectionLifecycleDispatcher", "notifyKeyMultiple: keyCode = " + i2, null);
        HashSet<SectionLifecycleOwner> hashSet = D3.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
        for (SectionLifecycleOwner sectionLifecycleOwner : hashSet) {
            arrayList.add((bla) sectionLifecycleOwner.f13953a);
        }
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((bla) it.next()).T(i2, i3)) {
                z = true;
            }
        }
        return z;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean u2(int i2) {
        SectionLifecycleDispatcher D3 = D3();
        D3.getClass();
        kg8.e("SectionLifecycleDispatcher", "notifyKeyUp: keyCode = " + i2, null);
        HashSet<SectionLifecycleOwner> hashSet = D3.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
        for (SectionLifecycleOwner sectionLifecycleOwner : hashSet) {
            arrayList.add((bla) sectionLifecycleOwner.f13953a);
        }
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((bla) it.next()).D(i2)) {
                z = true;
            }
        }
        return z;
    }

    /* compiled from: EditingFragment.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ EditingFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(EditingFragment editingFragment) {
            super(1);
            this.this$0 = editingFragment;
        }

        public final void invoke(mp6 mp6) {
            Uri uri;
            Intrinsics.checkNotNullParameter(mp6, "it");
            if (mp6.b == EditorRequestResult.RESULT_FAILURE_BY_NOT_SUPPORT_ASSET) {
                xpa xpa = this.this$0.X().x;
                qwb qwb = null;
                if (xpa != null) {
                    han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Integer.valueOf(R$string.common_loading_failure), null, null, 6));
                }
                ian ian = this.this$0.l0;
                Integer num = (Integer) han.b(ian, "PageManagementVM/StrategyID");
                int intValue = num != null ? num.intValue() : -1;
                b65 b65 = (b65) han.b(ian, "InputArgumentsVM/DataSource");
                if (!(b65 == null || (uri = b65.f2226a) == null)) {
                    MediaObject f = j45.f(uri);
                    if (f instanceof qwb) {
                        qwb = (qwb) f;
                    }
                    if (qwb != null) {
                        sh6.a(EditExceptionType.PHOTO_EXCEPTION.ordinal(), EditErrorCode.DECODING_EXCEPTION.ordinal(), mp6.b.getResultMsg(), intValue, qwb);
                    }
                }
                EditingFragment.B3(this.this$0);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
            invoke(mp6);
            return Unit.INSTANCE;
        }
    }
}
