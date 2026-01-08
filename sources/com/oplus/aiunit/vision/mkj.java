package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchRecommendFragment;
import com.oplus.gallery.searchpage.ui.SearchView;
import java.util.ArrayList;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class mkj implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchRecommendFragment.SearchRecommendRecyclerViewAdapter.a f7216a;
    public final /* synthetic */ int b;

    public /* synthetic */ mkj(SearchRecommendFragment.SearchRecommendRecyclerViewAdapter.a aVar, int i) {
        this.f7216a = aVar;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SearchRecommendFragment.SearchRecommendRecyclerViewAdapter.a aVar = this.f7216a;
        tij tij = SearchRecommendFragment.this.D;
        if (tij != null) {
            String str = aVar.c.get(this.b).b;
            SearchActivity searchActivity = (SearchActivity) tij;
            kg8.e("SearchActivity", "onHistoricalRecordClicked record = " + str, null);
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - searchActivity.U) >= 500) {
                if (searchActivity.P != null) {
                    zjj.e(str);
                    searchActivity.W = 3;
                    searchActivity.P.j(str, true);
                    SearchView searchView = searchActivity.P;
                    LinearLayout linearLayout = searchView.h;
                    if (linearLayout != null && !TextUtils.isEmpty(str.trim())) {
                        boolean z = false;
                        int i = 0;
                        while (true) {
                            if (i < linearLayout.getChildCount()) {
                                TextView textView = (TextView) linearLayout.getChildAt(i);
                                if (textView != null && str.equalsIgnoreCase(textView.getText().toString())) {
                                    z = true;
                                    break;
                                }
                                i++;
                            } else {
                                break;
                            }
                        }
                        if (!z) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(str);
                            searchView.a(arrayList);
                            searchActivity.b0 = true;
                        }
                    }
                    kg8.o("SearchView", "addWordLayout--mSearchWordLayout: " + searchView.f15382a + " word: " + str, null);
                    searchActivity.b0 = true;
                }
                searchActivity.U = currentTimeMillis;
                umj.c("2006004001", new gmj(str, umj.f10885a));
            }
        }
    }
}
