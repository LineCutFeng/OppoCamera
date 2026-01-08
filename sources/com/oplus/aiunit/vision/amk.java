package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.statement.COUIIndividualStatementDialog;
import com.oplus.aiunit.vision.ofi;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.ui.dialog.SpringFestivalWatermarkGuidePanelDialog;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class amk implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1994a;
    public final /* synthetic */ Object b;

    public /* synthetic */ amk(Object obj, int i) {
        this.f1994a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1994a) {
            case 0:
                dmk dmk = (dmk) this.b;
                Intrinsics.checkNotNullParameter(dmk, "this$0");
                Function1<? super Integer, Unit> function1 = dmk.m;
                if (function1 != null) {
                    function1.invoke(1);
                    return;
                }
                return;
            case 1:
                COUIIndividualStatementDialog.initView$lambda$6$lambda$5((COUIIndividualStatementDialog) this.b, view);
                return;
            case 2:
                tki tki = (tki) this.b;
                Intrinsics.checkNotNullParameter(tki, "this$0");
                tki.b.b();
                return;
            case 3:
                SpringFestivalWatermarkGuidePanelDialog springFestivalWatermarkGuidePanelDialog = (SpringFestivalWatermarkGuidePanelDialog) this.b;
                int i = SpringFestivalWatermarkGuidePanelDialog.s;
                Intrinsics.checkNotNullParameter(springFestivalWatermarkGuidePanelDialog, "this$0");
                String str = springFestivalWatermarkGuidePanelDialog.r;
                if (str != null) {
                    FragmentKt.setFragmentResult(springFestivalWatermarkGuidePanelDialog, str, BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, -1)));
                    springFestivalWatermarkGuidePanelDialog.dismiss();
                    return;
                }
                return;
            case 4:
                AIGraffitiSection aIGraffitiSection = (AIGraffitiSection) this.b;
                doj doj = AIGraffitiSection.e0;
                Intrinsics.checkNotNullParameter(aIGraffitiSection, "this$0");
                if (!e8k.g()) {
                    aIGraffitiSection.Q = false;
                    if (NetworkMonitor.d) {
                        if (aIGraffitiSection.R) {
                            PaintView paintView = aIGraffitiSection.r;
                            if (paintView != null) {
                                paintView.updateContent(aIGraffitiSection.A, aIGraffitiSection.B, 0.01f);
                            }
                            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGraffitiSection), Dispatchers.getMain(), null, new pd(aIGraffitiSection, false, aIGraffitiSection.A, aIGraffitiSection.B, 0.01f, null), 2, null);
                            Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGraffitiSection), Dispatchers.getMain(), null, new nd(aIGraffitiSection, null), 2, null);
                        }
                        if (aIGraffitiSection.Y >= aIGraffitiSection.Z) {
                            aIGraffitiSection.I0();
                            return;
                        } else {
                            han.e(aIGraffitiSection.j, "AIGraffitiVM/Generate", new Object[0]);
                            return;
                        }
                    } else {
                        kim.c(R$string.common_network_disconnected);
                        return;
                    }
                } else {
                    return;
                }
            case 5:
                COUICheckBox cOUICheckBox = (COUICheckBox) this.b;
                cOUICheckBox.setChecked(!cOUICheckBox.isChecked());
                return;
            case 6:
                fm6 fm6 = (fm6) this.b;
                fm6.getClass();
                kg8.e("EditorMosaicUIController", "[checkAutoMosaicModelStatus]", null);
                if (dg1.g.f) {
                    kg8.K("EditorMosaicUIController", "[checkAutoMosaicModelStatus] return,because model is downloading", null);
                    return;
                } else if (fm6.r0 == 102) {
                    ofi.a aVar = new ofi.a();
                    Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
                    wn0 wn0 = new wn0(aVar);
                    boolean D0 = fm6.D0();
                    Context context = fm6.c;
                    if (D0) {
                        wn0.a(new jg1(context));
                        wn0.a(new wwh(context, "authorize_request_server_update_and_download", com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_auto_mosaic_statement, null));
                        wn0.a(new bid(context, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_auto_mosaic_no_network_tips_content, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_no_network_tips_title, null));
                        wn0.a(new n4d(context));
                    }
                    wn0.a(new bg1(context));
                    wn0.c(fm6.B);
                    wn0.b(fm6.A);
                    return;
                } else {
                    fm6.z0();
                    return;
                }
            default:
                BaseSharedAlbumTabListFragment baseSharedAlbumTabListFragment = (BaseSharedAlbumTabListFragment) this.b;
                int i2 = BaseSharedAlbumTabListFragment.T;
                Intrinsics.checkNotNullParameter(baseSharedAlbumTabListFragment, "this$0");
                if (bc3.a()) {
                    baseSharedAlbumTabListFragment.R2();
                    return;
                }
                return;
        }
    }
}
