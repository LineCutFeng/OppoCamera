package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchRecommendFragment;
import com.oplus.gallery.searchpage.ui.GallerySearchLayout;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class oxh implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8267a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oxh(SearchRecommendFragment.d dVar, String str, int i) {
        this.d = dVar;
        this.b = str;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8267a) {
            case 0:
                pxh.a(this.c, this.b, (String) this.d);
                return;
            default:
                SearchRecommendFragment.d dVar = (SearchRecommendFragment.d) this.d;
                String str = this.b;
                SearchRecommendFragment.c cVar = dVar.d;
                String str2 = dVar.b;
                int i = dVar.f15349a;
                pbb pbb = dVar.c;
                SearchActivity searchActivity = (SearchActivity) cVar;
                if (str == null) {
                    searchActivity.E0(1);
                    searchActivity.V = false;
                    return;
                }
                searchActivity.getClass();
                zjj.e(str2);
                if (i != 2) {
                    if (i != 8) {
                        if (i == 16) {
                            searchActivity.t0(i, str2, str);
                            umj.c("2006004001", new bmj(str2, umj.f10885a));
                        } else if (i == 32) {
                            searchActivity.t0(i, str2, str);
                            umj.c("2006004001", new cmj(str2, umj.f10885a));
                        } else if (i != 128) {
                            if (i == 2048) {
                                searchActivity.t0(i, str2, str);
                                umj.c("2006004001", new emj(null, true, umj.f10885a));
                            }
                        }
                    }
                    searchActivity.t0(i, str2, str);
                    umj.c("2006004001", new hmj(str2, umj.f10885a));
                } else {
                    String str3 = pbb.b;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = searchActivity.getResources().getString(R$string.base_back_title_with_no_name);
                        int parseInt = Integer.parseInt(str2);
                        synchronized (zjj.class) {
                            zjj.b = parseInt;
                        }
                    }
                    zjj.e(str3);
                    searchActivity.w0((long) Integer.parseInt(str), pbb.b);
                    umj.c("2006004001", new dmj(null, umj.f10885a));
                }
                GallerySearchLayout gallerySearchLayout = searchActivity.O;
                if (gallerySearchLayout != null) {
                    gallerySearchLayout.b(false);
                }
                searchActivity.P.clearFocus();
                searchActivity.V = false;
                return;
        }
    }

    public /* synthetic */ oxh(String str, String str2, int i) {
        this.b = str;
        this.d = str2;
        this.c = i;
    }
}
