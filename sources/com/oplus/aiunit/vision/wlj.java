package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleKt;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.framework.abilities.search.entry.SearchResultEntry;
import com.oplus.gallery.searchpage.R$id;
import com.oplus.gallery.searchpage.R$layout;
import com.oplus.gallery.searchpage.R$string;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchResultFragment;
import com.oplus.gallery.searchpage.ui.ColorExpandableListView;
import com.oplus.gallery.searchpage.ui.GallerySearchLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SearchResultRecommendAdapter.java */
/* loaded from: classes10.dex */
public final class wlj extends BaseExpandableListAdapter {
    public static final int[] k = {R$id.result_content1, R$id.result_content2, R$id.result_content3};
    public static final int[] l = {R$id.image_avatar1, R$id.image_avatar2, R$id.image_avatar3};
    public static final int[] m = {R$id.result_name1, R$id.result_name2, R$id.result_name3};
    public static final int[] n = {R$id.result_count1, R$id.result_count2, R$id.result_count3};
    public static final int[] o = {R$id.item_divider1, R$id.item_divider2, R$id.item_divider3};

    /* renamed from: a  reason: collision with root package name */
    public Boolean f11753a;
    public final String b;
    public final String c;
    public List<xlj> d = new ArrayList();
    public LayoutInflater e;
    public ColorExpandableListView f;
    public tij g;
    public Context h;
    public Handler i;
    public final Drawable j;

    /* compiled from: SearchResultRecommendAdapter.java */
    /* loaded from: classes10.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final View f11754a;
        public final View b;
        public final TextView c;
        public final TextView d;
        public final ImageView e;
        public final ImageView f;

        public a(View view) {
            View findViewById = view.findViewById(R$id.result_content);
            this.f11754a = findViewById;
            this.f = (ImageView) findViewById.findViewById(R$id.status_icon);
            this.c = (TextView) findViewById.findViewById(R$id.result_name);
            this.d = (TextView) findViewById.findViewById(R$id.result_count);
            this.e = (ImageView) findViewById.findViewById(R$id.image_avatar);
            this.b = findViewById.findViewById(com.oplus.gallery.basebiz.R$id.item_divider);
        }
    }

    public wlj(Context context, ColorExpandableListView colorExpandableListView, tij tij, SearchResultFragment.a aVar, igl igl, Boolean bool) {
        this.f11753a = Boolean.FALSE;
        this.e = (LayoutInflater) context.getSystemService("layout_inflater");
        this.h = context;
        this.f = colorExpandableListView;
        this.i = aVar;
        this.g = tij;
        this.b = context.getResources().getString(R$string.search_result_show_all_title);
        this.c = this.h.getResources().getString(R$string.search_result_retract_show_all_title);
        this.f11753a = bool;
        this.j = new ggl(igl.getStyle(StyleType.TYPE_THUMB_STYLE)).b(new ColorDrawable(context.getColor(R$color.base_placeholder_color)), 0, null);
    }

    public final xlj a(int i) {
        if (i < this.d.size()) {
            return this.d.get(i);
        }
        return null;
    }

    public final void b(int i, int i2) {
        String str;
        ylj ylj = (ylj) getChild(i, i2);
        if (ylj == null) {
            kg8.I("MyExpandableListAdapter", "onGirdItemClicked, itemEntry is null!");
            return;
        }
        int i3 = ylj.e;
        if (i3 == 2 || i3 == 1024) {
            str = String.valueOf(ylj.f12605a);
        } else {
            str = ylj.c;
        }
        tij tij = this.g;
        if (tij != null) {
            ArrayList arrayList = new ArrayList();
            List<SearchResultEntry> list = ylj.l;
            if (list != null) {
                for (SearchResultEntry searchResultEntry : list) {
                    String str2 = searchResultEntry.name;
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                }
            }
            SearchActivity searchActivity = (SearchActivity) tij;
            searchActivity.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - searchActivity.U) >= 500) {
                GallerySearchLayout gallerySearchLayout = searchActivity.O;
                boolean z = false;
                if (gallerySearchLayout != null) {
                    gallerySearchLayout.b(false);
                }
                boolean isEmpty = arrayList.isEmpty();
                String str3 = ylj.b;
                if (isEmpty) {
                    arrayList = new ArrayList();
                    arrayList.add(str3);
                }
                ArrayList<CharSequence> d = zjj.d(arrayList);
                StringBuilder a2 = be8.a("onSearchResultClicked type = ", i3, ", albumType = ");
                int i4 = ylj.j;
                y8b.a(a2, i4, ", name = ", str3, ", nameList = ");
                a2.append(arrayList);
                a2.append(", newKeyword = ");
                a2.append(d);
                a2.append(", getKeywords = ");
                a2.append(zjj.b());
                kg8.d("SearchActivity", a2.toString());
                zjj.f(d);
                Iterator<CharSequence> it = d.iterator();
                while (it.hasNext()) {
                    CharSequence next = it.next();
                    if (!TextUtils.isEmpty(next)) {
                        searchActivity.F0(next.toString());
                    }
                }
                searchActivity.P.clearFocus();
                String str4 = ylj.d;
                if (i3 != 1) {
                    if (i3 == 2) {
                        searchActivity.U = currentTimeMillis;
                        searchActivity.w0((long) Integer.parseInt(str), str3);
                        return;
                    } else if (i3 == 4) {
                        searchActivity.U = currentTimeMillis;
                        if (i4 == 4) {
                            BuildersKt.launch(LifecycleKt.getCoroutineScope(searchActivity.getLifecycle()), Dispatchers.getIO(), CoroutineStart.DEFAULT, new eq3(searchActivity, str3, 1));
                            return;
                        } else if (SearchActivity.z0()) {
                            searchActivity.v0(str3, str, str4);
                            return;
                        } else {
                            if (i4 != 6) {
                                z = true;
                            }
                            searchActivity.u0(i3, str3, str, z);
                            return;
                        }
                    } else if (!(i3 == 8 || i3 == 16 || i3 == 32 || i3 == 64 || i3 == 256 || i3 == 512)) {
                        if (i3 == 1024) {
                            searchActivity.U = currentTimeMillis;
                            try {
                                fue c = t1l.N0.c(Integer.parseInt(str));
                                Bundle bundle = new Bundle();
                                bundle.putString("media-path", c.toString());
                                bundle.putString("album_title", str3);
                                bundle.putBoolean("hide_internal_toolbar", false);
                                bundle.putBoolean("from_search_activity", true);
                                searchActivity.G0(bundle, "router://main/memories_detail_fragment");
                                return;
                            } catch (Exception e) {
                                kg8.d("SearchActivity", "goToMemoriesAlbumSetPage, Exception = " + e);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
                searchActivity.U = currentTimeMillis;
                if (SearchActivity.z0()) {
                    searchActivity.v0(str3, str, str4);
                } else {
                    searchActivity.t0(i3, str3, str);
                }
            }
        }
    }

    public final void c(List<xlj> list) {
        kg8.B("MyExpandableListAdapter", "setGroupInfoList, group size = " + list.size() + ", recommendGroupEntries = " + list);
        this.d = list;
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getChild(int i, int i2) {
        xlj a2 = a(i);
        if (a2 == null) {
            return null;
        }
        List<ylj> list = a2.d;
        if (list.isEmpty() || i2 >= list.size()) {
            return null;
        }
        return list.get(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public final long getChildId(int i, int i2) {
        return (long) i2;
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.HeterogeneousExpandableList
    public final int getChildType(int i, int i2) {
        return 0;
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.HeterogeneousExpandableList
    public final int getChildTypeCount() {
        return 1;
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        a aVar;
        xlj a2 = a(i);
        if (a2 == null) {
            kg8.o("MyExpandableListAdapter", cfi.a("getChildView groupInfo is null, groupPos = ", i, ", childPos = ", i2), null);
            return view;
        }
        if (view == null) {
            view = this.e.inflate(R$layout.search_result_expand_child, viewGroup, false);
            aVar = new a(view);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        int i3 = i2 + 3;
        aVar.f11754a.setOnClickListener(new View.OnClickListener(i, i3) { // from class: com.oplus.aiunit.vision.vlj
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                wlj.this.b(this.b, this.c);
            }
        });
        List<ylj> list = a2.d;
        COUICardListHelper.setItemCardBackground(view, COUICardListHelper.getPositionInGroup(list.size(), i3));
        ylj ylj = list.get(i3);
        String str = ylj.b;
        if (!TextUtils.isEmpty(str)) {
            aVar.c.setText(str);
        }
        String valueOf = String.valueOf(ylj.f);
        boolean isEmpty = TextUtils.isEmpty(valueOf);
        TextView textView = aVar.d;
        if (!isEmpty) {
            textView.setText(valueOf);
        }
        boolean booleanValue = this.f11753a.booleanValue();
        ImageView imageView = aVar.f;
        if (!booleanValue || this.h == null || ylj.j != 4) {
            imageView.setVisibility(8);
            textView.setVisibility(0);
        } else {
            imageView.setVisibility(0);
            textView.setVisibility(8);
        }
        View view2 = aVar.b;
        if (z) {
            view2.setVisibility(8);
        } else {
            view2.setVisibility(0);
        }
        ((SearchActivity) this.g).D.h(new vkj(this.h, this.i, ylj.g, ylj.h, ylj.i, ylj.e, ylj.j, ylj.k, aVar.e));
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getChildrenCount(int i) {
        xlj a2 = a(i);
        if (a2 == null) {
            return 0;
        }
        List<ylj> list = a2.d;
        if (!list.isEmpty()) {
            return list.size() - 3;
        }
        return 0;
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getGroup(int i) {
        return a(i);
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getGroupCount() {
        List<xlj> list = this.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.ExpandableListAdapter
    public final long getGroupId(int i) {
        return (long) i;
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.HeterogeneousExpandableList
    public final int getGroupType(int i) {
        return 0;
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.HeterogeneousExpandableList
    public final int getGroupTypeCount() {
        return 1;
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        View view2;
        String str;
        View view3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        wlj wlj = this;
        int i7 = i;
        boolean z2 = z;
        xlj a2 = a(i);
        if (a2 != null) {
            List<ylj> list = a2.d;
            if (!list.isEmpty()) {
                if (list.isEmpty()) {
                    kg8.o("MyExpandableListAdapter", "getGroupView, itemList is null or empty, groupInfo = " + a2, null);
                    return null;
                }
                int i8 = 0;
                if (view == null) {
                    view2 = wlj.e.inflate(R$layout.search_result_expand_group, viewGroup, false);
                } else {
                    view2 = view;
                }
                TextView textView = (TextView) view2.findViewById(R$id.group_name);
                String str2 = a2.b;
                if (!str2.isEmpty()) {
                    textView.setText(str2);
                } else {
                    kg8.o("MyExpandableListAdapter", "getGroupView, groupName is empty!", null);
                }
                TextView textView2 = (TextView) view2.findViewById(R$id.group_expand_name);
                if (wlj.f.isGroupExpanded(i7)) {
                    str = wlj.c;
                } else {
                    str = wlj.b;
                }
                textView2.setText(str);
                int i9 = 8;
                int i10 = 3;
                if (list.size() <= 3) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    textView2.setSelected(z2);
                }
                textView2.setOnClickListener(new View.OnClickListener(i7, a2) { // from class: com.oplus.aiunit.vision.tlj
                    public final /* synthetic */ int b;
                    public final /* synthetic */ xlj c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        wlj wlj2 = wlj.this;
                        if (wlj2.f != null) {
                            StringBuilder sb = new StringBuilder("onGroupClick, mGroupTypes = ");
                            xlj xlj = this.c;
                            sb.append(xlj.f12177a);
                            sb.append(", groupInfo = ");
                            sb.append(xlj);
                            kg8.e("MyExpandableListAdapter", sb.toString(), null);
                            ColorExpandableListView colorExpandableListView = wlj2.f;
                            int i11 = this.b;
                            if (colorExpandableListView.isGroupExpanded(i11)) {
                                xlj.c = false;
                                wlj2.f.collapseGroup(i11);
                                return;
                            }
                            xlj.c = true;
                            wlj2.f.expandGroup(i11);
                        }
                    }
                });
                textView2.setTag(a2);
                int size = list.size();
                int i11 = 0;
                while (i8 < i10) {
                    View findViewById = view2.findViewById(k[i8]);
                    findViewById.setVisibility(i9);
                    if (i8 < size) {
                        View findViewById2 = view2.findViewById(o[i8]);
                        if (i8 == size - 1 || (!z2 && i8 == 2)) {
                            i3 = 1;
                        } else {
                            i3 = i11;
                        }
                        if (i3 != 0) {
                            i4 = i9;
                        } else {
                            i4 = i11;
                        }
                        findViewById2.setVisibility(i4);
                        ylj ylj = list.get(i8);
                        findViewById.setVisibility(i11);
                        findViewById.setOnClickListener(new View.OnClickListener(i7, i8) { // from class: com.oplus.aiunit.vision.ulj
                            public final /* synthetic */ int b;
                            public final /* synthetic */ int c;

                            {
                                this.b = r2;
                                this.c = r3;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                wlj.this.b(this.b, this.c);
                            }
                        });
                        ((TextView) view2.findViewById(m[i8])).setText(ylj.b);
                        TextView textView3 = (TextView) view2.findViewById(n[i8]);
                        textView3.setText(xxb.b(Integer.valueOf(ylj.f)));
                        if (wlj.h != null && ylj.j == 4) {
                            if (wlj.f11753a.booleanValue()) {
                                textView3.setVisibility(i9);
                                ((ImageView) view2.findViewById(R$id.status_icon)).setVisibility(i11);
                            } else {
                                textView3.setVisibility(i11);
                                ((ImageView) view2.findViewById(R$id.status_icon)).setVisibility(i9);
                            }
                        }
                        ImageView imageView = (ImageView) view2.findViewById(l[i8]);
                        imageView.setImageDrawable(wlj.j);
                        i2 = size;
                        view3 = view2;
                        ((SearchActivity) wlj.g).D.h(new vkj(wlj.h, wlj.i, ylj.g, ylj.h, ylj.i, ylj.e, ylj.j, ylj.k, imageView));
                        if (a2.c) {
                            i6 = COUICardListHelper.getPositionInGroup(list.size(), i8);
                            i5 = 3;
                        } else {
                            i5 = 3;
                            i6 = COUICardListHelper.getPositionInGroup(Math.min(list.size(), 3), i8);
                        }
                        COUICardListHelper.setItemCardBackground(findViewById, i6);
                        i10 = i5;
                    } else {
                        i2 = size;
                        view3 = view2;
                    }
                    i8++;
                    i11 = 0;
                    i9 = 8;
                    wlj = this;
                    i7 = i;
                    z2 = z;
                    size = i2;
                    view2 = view3;
                }
                return view2;
            }
        }
        bm9.a("getGroupView, groupInfo is null or empty, groupPosition = ", i, "MyExpandableListAdapter", null);
        return null;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean isChildSelectable(int i, int i2) {
        return true;
    }
}
