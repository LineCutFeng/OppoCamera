package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.fyh;
import com.oplus.gallery.basebiz.helper.ailighting.AiLightingGuideDialogBuilder;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.searchpage.R$string;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchResultFragment;
import com.oplus.gallery.searchpage.ui.GallerySearchLayout;
import java.util.ArrayList;
import java.util.stream.Collectors;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class j60 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5766a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j60(Object obj, int i) {
        this.f5766a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        AlertDialog alertDialog = null;
        int i = this.f5766a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AiLightingGuideDialogBuilder aiLightingGuideDialogBuilder = (AiLightingGuideDialogBuilder) obj;
                int i2 = AiLightingGuideDialogBuilder.g;
                Intrinsics.checkNotNullParameter(aiLightingGuideDialogBuilder, "this$0");
                AlertDialog alertDialog2 = aiLightingGuideDialogBuilder.d;
                if (alertDialog2 != null) {
                    if (alertDialog2.isShowing()) {
                        alertDialog = alertDialog2;
                    }
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                PhotoDetailsTimeCardView photoDetailsTimeCardView = (PhotoDetailsTimeCardView) obj;
                int i3 = PhotoDetailsTimeCardView.P;
                Intrinsics.checkNotNullParameter(photoDetailsTimeCardView, "this$0");
                photoDetailsTimeCardView.getClass();
                return;
            case 2:
                PhotoFunctionalSection photoFunctionalSection = (PhotoFunctionalSection) obj;
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = PhotoFunctionalSection.p;
                Intrinsics.checkNotNullParameter(photoFunctionalSection, "this$0");
                PhotoMenuControlViewModel.v(photoFunctionalSection.D().L(), R$id.action_recycle, false, null, 6);
                return;
            case 3:
                SearchResultFragment searchResultFragment = (SearchResultFragment) obj;
                qlj qlj = searchResultFragment.j0;
                if (!(searchResultFragment.F == null || qlj == null)) {
                    String str3 = (String) qlj.g.stream().map(new idc(4)).collect(Collectors.joining(","));
                    ArrayList arrayList = (ArrayList) qlj.h;
                    SearchActivity searchActivity = (SearchActivity) searchResultFragment.F;
                    searchActivity.getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    if (Math.abs(currentTimeMillis - searchActivity.U) >= 500) {
                        GallerySearchLayout gallerySearchLayout = searchActivity.O;
                        if (gallerySearchLayout != null) {
                            gallerySearchLayout.b(false);
                        }
                        String str4 = qlj.f9050a;
                        if (arrayList == null || arrayList.isEmpty()) {
                            arrayList = new ArrayList();
                            arrayList.add(str4);
                        }
                        searchActivity.P.clearFocus();
                        int i4 = qlj.c;
                        if (i4 == 8192) {
                            boolean z = qlj.i;
                            String str5 = qlj.d;
                            if (z) {
                                StringBuilder sb = new StringBuilder();
                                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                                    sb.append((String) arrayList.get(i5));
                                }
                                str2 = sb.toString();
                                searchActivity.v0(str2, str5, str3);
                                searchActivity.F0(str2);
                                str = "search_multimodal";
                            } else {
                                if (arrayList.size() >= 2) {
                                    str4 = searchActivity.getResources().getString(R$string.search_result_album_title, arrayList.get(0), arrayList.get(1));
                                }
                                searchActivity.t0(i4, str4, str5);
                                str = "click_all";
                                str2 = str4;
                            }
                            searchActivity.U = currentTimeMillis;
                            String str6 = umj.f10885a;
                            Intrinsics.checkNotNullParameter(str, "searchResultType");
                            umj.c("2006004001", new jmj(str2, str, umj.f10885a));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                fyh.b.a((byh) obj, view);
                return;
        }
    }
}
