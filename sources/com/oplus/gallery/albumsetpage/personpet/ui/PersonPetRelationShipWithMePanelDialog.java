package com.oplus.gallery.albumsetpage.personpet.ui;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.l58;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.uaa;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.base.StackEntry;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.support.appcompat.R$attr;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetRelationShipWithMePanelDialog.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/ui/PersonPetRelationShipWithMePanelDialog;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonPetRelationShipWithMePanelDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetRelationShipWithMePanelDialog.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetRelationShipWithMePanelDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonPetRelationShipWithMePanelDialog extends PanelDialog {
    public final Lazy r = LazyKt.lazy(new a(this));
    public String s = "";
    public l58 t;

    /* compiled from: PersonPetRelationShipWithMePanelDialog.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ PersonPetRelationShipWithMePanelDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PersonPetRelationShipWithMePanelDialog personPetRelationShipWithMePanelDialog) {
            super(0);
            this.this$0 = personPetRelationShipWithMePanelDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(COUIThemeUtils.getThemeAttrColor(this.this$0.getContext(), R$attr.couiColorBackgroundElevatedWithCard));
        }
    }

    public PersonPetRelationShipWithMePanelDialog() {
        setIsShowInMaxHeight(true);
    }

    public final void U1(int i, String str) {
        FragmentKt.setFragmentResult(this, this.s, BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, -1), TuplesKt.to("result_data", str), TuplesKt.to("result_relation_type", Integer.valueOf(i))));
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        String str2;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
        uaa uaa = (uaa) activity;
        String tag = getTag();
        Fragment fragment = null;
        if (tag != null) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            l58 l58 = new l58(parentFragmentManager, uaa.d());
            FragmentManager parentFragmentManager2 = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager2, "getParentFragmentManager(...)");
            i58.b(parentFragmentManager2, this, true, tag, uaa.c(0), null, l58);
            this.t = l58;
            StackEntry c = uaa.c(0);
            if (c != null) {
                str2 = c.getTag();
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, tag)) {
                uaa.s(new StackEntry(tag));
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("request_key");
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        this.s = str;
        Fragment a2 = i58.a(new pkh("router://main/person_pet_relationship_with_me_fragment"));
        if (a2 != null) {
            a2.setArguments(getArguments());
            fragment = a2;
        }
        Lazy lazy = this.r;
        Integer valueOf = Integer.valueOf(((Number) lazy.getValue()).intValue());
        Integer valueOf2 = Integer.valueOf(((Number) lazy.getValue()).intValue());
        String string = getResources().getString(R$string.relationship_with_me);
        int i = R$menu.common_menu_cancel_complete;
        PanelFragment panelFragment = new PanelFragment();
        panelFragment.setContentFragment(fragment);
        panelFragment.setToolbarEnable(true);
        panelFragment.setTitle(string);
        panelFragment.setPreventDismissEnable(false);
        panelFragment.setDefaultMenuEnable(false);
        panelFragment.setMenuLayoutId(i);
        panelFragment.setDragViewVisibility(4);
        panelFragment.setBackgroundColor(valueOf);
        panelFragment.setNavColor(valueOf2);
        S1(panelFragment);
        setFirstShowCollapsed(false);
        setSkipCollapsed(true);
        setFinalNavColorAfterDismiss(PanelFragment.getPanelFinalNavColor(getActivity(), false));
        setHasOptionsMenu(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        if (r0.isDestroyed() == true) goto L_0x0012;
     */
    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.Fragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDestroy() {
        /*
            r7 = this;
            super.onDestroy()
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            if (r0 == 0) goto L_0x0011
            boolean r0 = r0.isDestroyed()
            r1 = 1
            if (r0 != r1) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r1 = 0
        L_0x0012:
            if (r1 != 0) goto L_0x001b
            com.oplus.aiunit.vision.l58 r0 = r7.t
            if (r0 == 0) goto L_0x001b
            r0.b()
        L_0x001b:
            java.lang.String r2 = r7.getTag()
            if (r2 == 0) goto L_0x0036
            androidx.fragment.app.FragmentActivity r7 = r7.getActivity()
            java.lang.String r0 = "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)
            r1 = r7
            com.oplus.aiunit.vision.uaa r1 = (com.oplus.aiunit.vision.uaa) r1
            r3 = 0
            r4 = 1
            r5 = 0
            r6 = 10
            com.oplus.aiunit.vision.uaa.a.b(r1, r2, r3, r4, r5, r6)
        L_0x0036:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.personpet.ui.PersonPetRelationShipWithMePanelDialog.onDestroy():void");
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        String tag = getTag();
        if (tag != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
            uaa.a.b((uaa) activity, tag, 0, true, false, 10);
        }
        FragmentKt.setFragmentResult(this, this.s, BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, 0)));
        super.onDismiss(dialogInterface);
    }
}
