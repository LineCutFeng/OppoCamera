package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.coloros.gallery3d.C1084R$drawable;
import com.coloros.gallery3d.C1085R$id;
import com.coloros.gallery3d.C1086R$layout;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SidePaneHeaderViewDataBinding.kt */
/* loaded from: classes5.dex */
public final class dmk extends bob<uln> {
    public final gei f;
    public RelativeLayout g;
    public RelativeLayout h;
    public COUIHintRedDot i;
    public RelativeLayout j;
    public View k;
    public Function0<Unit> l;
    public Function1<? super Integer, Unit> m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dmk(Context context, gei gei) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gei, "rvDragSortAnimationHelper");
        this.f = gei;
        View inflate = LayoutInflater.from(context).inflate(C1086R$layout.app_side_pane_header, (ViewGroup) null, false);
        this.i = (COUIHintRedDot) inflate.findViewById(2131429741);
        RelativeLayout relativeLayout = (RelativeLayout) inflate.findViewById(C1085R$id.timeline);
        relativeLayout.setOnClickListener(new zlk(this, 0));
        this.g = relativeLayout;
        RelativeLayout relativeLayout2 = (RelativeLayout) inflate.findViewById(C1085R$id.all_album);
        relativeLayout2.setOnClickListener(new amk(this, 0));
        this.h = relativeLayout2;
        if (bq4.e("feature_is_support_safe_box_album", false, 6)) {
            RelativeLayout relativeLayout3 = this.g;
            if (relativeLayout3 != null) {
                relativeLayout3.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.cmk
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        Activity activity;
                        Unit unit;
                        dmk dmk = dmk.this;
                        Intrinsics.checkNotNullParameter(dmk, "this$0");
                        dmk.getClass();
                        if (!bq4.e("feature_is_support_user_custom_safe_box", false, 6)) {
                            kim.g(R$string.base_feature_is_disabled_tip);
                            return true;
                        } else if (rmn.b(dmk.h())) {
                            return true;
                        } else {
                            Context context2 = dmk.f4837a;
                            if (context2 instanceof Activity) {
                                activity = (Activity) context2;
                            } else {
                                activity = null;
                            }
                            if (activity != null) {
                                q9j.e(activity, "bottom_tab");
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            if (unit != null) {
                                return true;
                            }
                            kg8.e("SidePaneHeaderViewDataBinding", "OnLongClick, context is not activity", null);
                            return true;
                        }
                    }
                });
            }
            RelativeLayout relativeLayout4 = this.h;
            if (relativeLayout4 != null) {
                relativeLayout4.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.cmk
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        Activity activity;
                        Unit unit;
                        dmk dmk = dmk.this;
                        Intrinsics.checkNotNullParameter(dmk, "this$0");
                        dmk.getClass();
                        if (!bq4.e("feature_is_support_user_custom_safe_box", false, 6)) {
                            kim.g(R$string.base_feature_is_disabled_tip);
                            return true;
                        } else if (rmn.b(dmk.h())) {
                            return true;
                        } else {
                            Context context2 = dmk.f4837a;
                            if (context2 instanceof Activity) {
                                activity = (Activity) context2;
                            } else {
                                activity = null;
                            }
                            if (activity != null) {
                                q9j.e(activity, "bottom_tab");
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            if (unit != null) {
                                return true;
                            }
                            kg8.e("SidePaneHeaderViewDataBinding", "OnLongClick, context is not activity", null);
                            return true;
                        }
                    }
                });
            }
        }
        this.k = inflate.findViewById(C1085R$id.unfold_image);
        RelativeLayout relativeLayout5 = (RelativeLayout) inflate.findViewById(C1085R$id.unfold_album);
        relativeLayout5.setOnClickListener(new bmk(this, 0));
        this.j = relativeLayout5;
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        Intrinsics.checkNotNullParameter(inflate, "<set-?>");
        this.c = inflate;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        float f;
        Intrinsics.checkNotNullParameter((BaseListViewHolder) baseViewHolder, "itemViewHolder");
        i().setTag(uln);
        q();
        r();
        boolean b = rmn.b(h());
        if (b) {
            f = 0.3f;
        } else {
            f = 1.0f;
        }
        RelativeLayout relativeLayout = this.g;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(!b);
            relativeLayout.setAlpha(f);
        }
        RelativeLayout relativeLayout2 = this.h;
        if (relativeLayout2 != null) {
            relativeLayout2.setEnabled(!b);
            relativeLayout2.setAlpha(f);
        }
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        return i();
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q() {
        /*
            r4 = this;
            android.view.View r0 = r4.i()
            java.lang.Object r0 = r0.getTag()
            boolean r1 = r0 instanceof com.oplus.gallery.basebiz.uikit.AlbumViewData
            r2 = 0
            if (r1 == 0) goto L_0x0010
            com.oplus.gallery.basebiz.uikit.AlbumViewData r0 = (com.oplus.gallery.basebiz.uikit.AlbumViewData) r0
            goto L_0x0011
        L_0x0010:
            r0 = r2
        L_0x0011:
            if (r0 == 0) goto L_0x0026
            android.widget.RelativeLayout r1 = r4.g
            if (r1 == 0) goto L_0x001b
            r3 = -1
            r4.s(r3, r1, r0)
        L_0x001b:
            android.widget.RelativeLayout r1 = r4.h
            if (r1 == 0) goto L_0x0026
            r3 = -2
            r4.s(r3, r1, r0)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            goto L_0x0027
        L_0x0026:
            r4 = r2
        L_0x0027:
            if (r4 != 0) goto L_0x0030
            java.lang.String r4 = "SidePaneHeaderViewDataBinding"
            java.lang.String r0 = "refreshBackground, viewData is not AlbumViewData"
            com.oplus.aiunit.vision.kg8.o(r4, r0, r2)
        L_0x0030:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dmk.q():void");
    }

    public final void r() {
        AlbumViewData albumViewData;
        Unit unit;
        boolean z;
        Object tag = i().getTag();
        if (tag instanceof AlbumViewData) {
            albumViewData = (AlbumViewData) tag;
        } else {
            albumViewData = null;
        }
        if (albumViewData != null) {
            Bundle supportedAbilities = albumViewData.getSupportedAbilities();
            int i = 0;
            if (supportedAbilities != null) {
                z = Intrinsics.areEqual(supportedAbilities.get(AlbumViewData.SUPPORT_SHOW_RED_DOT), Boolean.TRUE);
            } else {
                z = false;
            }
            COUIHintRedDot cOUIHintRedDot = this.i;
            if (cOUIHintRedDot != null) {
                if (!z) {
                    i = 8;
                }
                cOUIHintRedDot.setVisibility(i);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("SidePaneHeaderViewDataBinding", "refreshSafeBoxRedDot, viewData is not AlbumViewData", null);
        }
    }

    public final void s(int i, RelativeLayout relativeLayout, AlbumViewData albumViewData) {
        int i2;
        int i3 = 0;
        if (!rmn.b(h())) {
            Bundle supportedAbilities = albumViewData.getSupportedAbilities();
            if (supportedAbilities != null) {
                i2 = supportedAbilities.getInt("isSelected", 0);
            } else {
                i2 = 0;
            }
            if (i2 == i) {
                i3 = C1084R$drawable.app_slide_select_item_bg;
            }
        }
        relativeLayout.setBackgroundResource(i3);
    }
}
