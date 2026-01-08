package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.lifecycle.LiveData;
import com.oplus.aiunit.vision.vnb;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.cshot_page.ui.section.CShotMenuSection;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.R$style;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CShotMenuActionExportCShotRule.kt */
@SourceDebugExtension({"SMAP\nCShotMenuActionExportCShotRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotMenuActionExportCShotRule.kt\ncom/oplus/gallery/cshot_page/viewmodel/menucontrol/menuactionrules/CShotMenuActionExportCShotRule\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,280:1\n1855#2,2:281\n1002#2,2:283\n*S KotlinDebug\n*F\n+ 1 CShotMenuActionExportCShotRule.kt\ncom/oplus/gallery/cshot_page/viewmodel/menucontrol/menuactionrules/CShotMenuActionExportCShotRule\n*L\n223#1:281,2\n230#1:283,2\n*E\n"})
/* loaded from: classes8.dex */
public final class xo2 extends ip2 {
    public final int e;
    public final BaseFragment f;
    public final Lazy g = LazyKt.lazy(new cp2(this));
    public final Lazy h = LazyKt.lazy(new wo2(this));
    public jkd i;

    /* compiled from: CShotMenuActionExportCShotRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $cShotId;
        final /* synthetic */ int $selectionCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, int i) {
            super(0);
            this.$cShotId = j;
            this.$selectionCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[execute] selectionCount or cShotId is invalid, cShotId = " + this.$cShotId + ", selectionCount = " + this.$selectionCount;
        }
    }

    /* compiled from: CShotMenuActionExportCShotRule.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[execute] context is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xo2(@IdRes int i, CShotViewModel cShotViewModel, CShotMenuSection.a aVar, BaseFragment baseFragment) {
        super("CShotMenuActionExportCShotRule", i, cShotViewModel, aVar);
        Intrinsics.checkNotNullParameter(cShotViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(aVar, "menuScope");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.e = i;
        this.f = baseFragment;
    }

    @Override // com.oplus.aiunit.vision.ip2
    public final void c(vbb vbb, qlc qlc) {
        int i;
        Intrinsics.checkNotNullParameter(vbb, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        BaseFragment baseFragment = this.f;
        Context context = baseFragment.getContext();
        View view = null;
        if (context == null) {
            kg8.s("CShotMenuActionExportCShotRule", 3, null, b.INSTANCE, 4);
            return;
        }
        this.i = new jkd(context, null, 0, 6);
        CShotViewModel cShotViewModel = this.c;
        Integer value = cShotViewModel.Y().f.d.getValue();
        if (value == null) {
            value = -1;
        }
        int intValue = value.intValue();
        long n = qlc.n();
        if (intValue <= -1 || !m65.I(n)) {
            kg8.s("CShotMenuActionExportCShotRule", 3, null, new a(n, intValue), 4);
            a();
            return;
        }
        Boolean bool = (Boolean) ((LiveData) cShotViewModel.Y().i.getValue()).getValue();
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        boolean booleanValue = bool.booleanValue();
        if (baseFragment.k().e.f14056a.intValue() == 2) {
            i = R$style.COUIAlertDialog_Center_PhotoPage;
        } else {
            i = com.support.dialog.R$style.COUIAlertDialog_Bottom;
        }
        int i2 = this.e;
        if (intValue == 0) {
            kg8.c("CShotMenuActionExportCShotRule", 5, dp2.INSTANCE);
            vnb.a aVar = new vnb.a(context, i);
            aVar.l(R$string.picture3d_cshot_select_cancel, null);
            aVar.f8573a.setPositiveButton(com.oplus.gallery.basebiz.R$string.base_export_all, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(n, booleanValue) { // from class: com.oplus.aiunit.vision.uo2
                public final /* synthetic */ long b;
                public final /* synthetic */ boolean c;

                {
                    this.b = r2;
                    this.c = r4;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    xo2 xo2 = xo2.this;
                    Intrinsics.checkNotNullParameter(xo2, "this$0");
                    xo2.d(this.b, true, this.c);
                }
            });
            View view2 = baseFragment.getView();
            if (view2 != null) {
                view = view2.findViewById(i2);
            }
            aVar.k(view);
            aVar.i(com.oplus.gallery.basebiz.R$string.base_export_selected_all_photo_message);
            ((vnb) aVar.a()).k();
            return;
        }
        String string = context.getResources().getString(R$string.photopage_cshot_export_all_photos);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String quantityString = context.getResources().getQuantityString(R$plurals.base_export_selected_cshot, intValue, Integer.valueOf(intValue));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        CharSequence[] charSequenceArr = {string, quantityString};
        vnb.a aVar2 = new vnb.a(context, i);
        aVar2.l(R$string.picture3d_cshot_select_cancel, null);
        aVar2.f8573a.setItems(charSequenceArr, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(n, booleanValue) { // from class: com.oplus.aiunit.vision.vo2
            public final /* synthetic */ long b;
            public final /* synthetic */ boolean c;

            {
                this.b = r2;
                this.c = r4;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                xo2 xo2 = xo2.this;
                Intrinsics.checkNotNullParameter(xo2, "this$0");
                long j = this.b;
                boolean z = this.c;
                if (i3 == 0) {
                    xo2.d(j, true, z);
                } else if (i3 != 1) {
                    kg8.s("CShotMenuActionExportCShotRule", 3, null, new ep2(i3), 4);
                } else {
                    xo2.d(j, false, z);
                }
            }
        });
        View view3 = baseFragment.getView();
        if (view3 != null) {
            view = view3.findViewById(i2);
        }
        aVar2.k(view);
        aVar2.i(com.oplus.gallery.basebiz.R$string.base_export_cshot_photos);
        ((vnb) aVar2.a()).k();
    }

    public final void d(long j, boolean z, boolean z2) {
        ArrayList arrayList;
        Object obj;
        Collection collection;
        List<fue> list;
        jkd jkd = this.i;
        if (jkd != null) {
            jkd.e(500);
        }
        CShotViewModel cShotViewModel = this.c;
        if (z) {
            com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = cShotViewModel.n;
            if (aVar == null || (list = aVar.getAllPath()) == null) {
                list = new ArrayList<>();
            }
            arrayList = list;
        } else {
            qla<fue> qla = cShotViewModel.Y().f.g;
            if (qla == null || (collection = qla.getSelectedItems()) == null) {
                collection = SetsKt.emptySet();
            }
            arrayList = new ArrayList(collection);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = arrayList.iterator();
        while (true) {
            qlc qlc = null;
            if (!it.hasNext()) {
                break;
            }
            qlc i = fwb.i((fue) it.next(), false, false);
            if (i != null) {
                qlc = vlc.B(i);
            }
            if (qlc != null) {
                int F = qlc.F();
                String w = qlc.w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                arrayList2.add(new lrj(F, w, qlc.Q()));
            }
        }
        if (arrayList2.size() > 1) {
            CollectionsKt.sortWith(arrayList2, new yo2());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            lrj lrj = (lrj) it2.next();
            if (kr7.f(lrj.c, lrj.b)) {
                arrayList3.add(Integer.valueOf(lrj.f6889a));
            }
        }
        if (arrayList3.isEmpty()) {
            kg8.H("CShotMenuActionExportCShotRule", 3, ap2.INSTANCE);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.c, tfj.h(Dispatchers.INSTANCE), null, new bp2(this, arrayList3, System.currentTimeMillis(), null), 2, null);
        }
        try {
            Result.Companion companion = Result.Companion;
            ah7 ah7 = new ah7();
            ah7.d = Integer.valueOf(((Number) this.h.getValue()).intValue());
            ah7.e = Long.valueOf(j);
            Intrinsics.checkNotNullParameter(arrayList, "paths");
            ah7.f = arrayList;
            ah7.g = Boolean.valueOf(z2);
            String str = (String) this.g.getValue();
            Intrinsics.checkNotNullParameter(str, "originSetPath");
            ah7.h = str;
            ah7.f8198a = new TrackCallerEntry("picture_fragment", null, null, null, null, 30, null);
            obj = Result.m99constructorimpl(jxc.f(40, ah7.a(), new fp2(this), 8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("CShotMenuActionExportCShotRule", 3, null, new gp2(r0), 4);
        }
    }
}
