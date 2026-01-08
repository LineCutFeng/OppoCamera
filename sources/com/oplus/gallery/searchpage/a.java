package com.oplus.gallery.searchpage;

import android.content.ContentResolver;
import android.os.Handler;
import com.oplus.aiunit.vision.ecb;
import com.oplus.aiunit.vision.vid;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.c;

/* compiled from: SearchActivity.java */
/* loaded from: classes10.dex */
public final class a implements c.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchActivity f15361a;

    public a(SearchActivity searchActivity) {
        this.f15361a = searchActivity;
    }

    public final void a(boolean z) {
        SearchActivity searchActivity = this.f15361a;
        if (z) {
            int[] iArr = SearchActivity.o0;
            searchActivity.getClass();
            vid.h(true);
            searchActivity.D.h(new ecb() { // from class: com.oplus.aiunit.vision.cij
                @Override // com.oplus.aiunit.vision.ecb
                public final Object e(fcb fcb) {
                    int[] iArr2 = SearchActivity.o0;
                    SearchActivity searchActivity2 = SearchActivity.this;
                    ContentResolver contentResolver = searchActivity2.getContentResolver();
                    Handler handler = CTAHelper.f13463a;
                    contentResolver.notifyChange(hh2.b(), null);
                    hw8.d(searchActivity2);
                    return null;
                }
            });
        }
        searchActivity.R.H2();
    }
}
