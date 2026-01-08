package com.oplus.gallery.searchpage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleKt;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.oplus.aiunit.vision.alj;
import com.oplus.aiunit.vision.amj;
import com.oplus.aiunit.vision.azb;
import com.oplus.aiunit.vision.bbm;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bgi;
import com.oplus.aiunit.vision.blj;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cjj;
import com.oplus.aiunit.vision.clj;
import com.oplus.aiunit.vision.co7;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.ctc;
import com.oplus.aiunit.vision.dlj;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.ecb;
import com.oplus.aiunit.vision.elj;
import com.oplus.aiunit.vision.exk;
import com.oplus.aiunit.vision.fcb;
import com.oplus.aiunit.vision.fgc;
import com.oplus.aiunit.vision.fmj;
import com.oplus.aiunit.vision.fo7;
import com.oplus.aiunit.vision.fq3;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.ggl;
import com.oplus.aiunit.vision.gjb;
import com.oplus.aiunit.vision.hoc;
import com.oplus.aiunit.vision.hx2;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.igl;
import com.oplus.aiunit.vision.iyi;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.j60;
import com.oplus.aiunit.vision.kec;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lec;
import com.oplus.aiunit.vision.lk8;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.lxb;
import com.oplus.aiunit.vision.m5m;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.mw;
import com.oplus.aiunit.vision.ofh;
import com.oplus.aiunit.vision.ohb;
import com.oplus.aiunit.vision.olj;
import com.oplus.aiunit.vision.pfh;
import com.oplus.aiunit.vision.plj;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qlj;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.qxi;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.r6o;
import com.oplus.aiunit.vision.ria;
import com.oplus.aiunit.vision.rim;
import com.oplus.aiunit.vision.rlj;
import com.oplus.aiunit.vision.sd3;
import com.oplus.aiunit.vision.slj;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tfh;
import com.oplus.aiunit.vision.tij;
import com.oplus.aiunit.vision.umj;
import com.oplus.aiunit.vision.utc;
import com.oplus.aiunit.vision.uvb;
import com.oplus.aiunit.vision.vkj;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.w2n;
import com.oplus.aiunit.vision.wlj;
import com.oplus.aiunit.vision.x5n;
import com.oplus.aiunit.vision.xij;
import com.oplus.aiunit.vision.xlj;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.y8b;
import com.oplus.aiunit.vision.yge;
import com.oplus.aiunit.vision.ykj;
import com.oplus.aiunit.vision.ylj;
import com.oplus.aiunit.vision.zjj;
import com.oplus.aiunit.vision.zkj;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.timeline.Level;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.search.entry.KeywordEntry;
import com.oplus.gallery.framework.abilities.search.entry.SearchResultEntry;
import com.oplus.gallery.framework.datatmp.R$bool;
import com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionFragment;
import com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionViewModel;
import com.oplus.gallery.searchpage.ui.ColorExpandableListView;
import com.oplus.gallery.searchpage.ui.CustomGridLayoutManager;
import com.oplus.gallery.searchpage.ui.GallerySearchLayout;
import com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes10.dex */
public class SearchResultFragment extends BaseFragment implements ria {
    public static final /* synthetic */ int E0 = 0;
    public TextView X;
    public LinearLayout Y;
    public View Z;
    public List<h> e0;
    public SearchResultGridAdapter k0;
    public float q0;
    public int u0;
    public int v0;
    public int w0;
    public final String C = Integer.toString(hashCode());
    public final k D = new k();
    public final igl E = new igl();
    public tij F = null;
    public String G = null;
    public View H = null;
    public COUIEmptyStateView O = null;
    public View P = null;
    public ViewGroup Q = null;
    public ViewGroup R = null;
    public LinearLayout S = null;
    public RecyclerView T = null;
    public RecyclerView U = null;
    public CustomGridLayoutManager V = null;
    public ColorExpandableListView W = null;
    public j a0 = null;
    public HandlerThread b0 = null;
    public b c0 = null;
    public blj d0 = null;
    public String f0 = null;
    public String g0 = null;
    public String h0 = null;
    public String[] i0 = null;
    public qlj j0 = null;
    public KeywordEntry l0 = null;
    public GridItemGapDecoration m0 = null;
    public int n0 = 3;
    public int o0 = 4;
    public int p0 = 0;
    public int r0 = m6m.d(0);
    public int s0 = 0;
    public int t0 = 0;
    public LocationSuggestionFragment x0 = null;
    public final Boolean y0 = Boolean.TRUE;
    public boolean z0 = false;
    public slj A0 = null;
    public AIAskContainer B0 = null;
    public mw C0 = new mw(this);
    public final a D0 = new a(Looper.getMainLooper());

    /* loaded from: classes10.dex */
    public class SearchResultGridAdapter extends RecyclerView.Adapter<GridItem> {
        public final Drawable e;
        public d h;

        /* renamed from: a  reason: collision with root package name */
        public final boolean f15350a = e01.j().e();
        public final ArrayList b = new ArrayList();
        public String c = null;
        public String d = null;
        public boolean f = true;
        public volatile boolean g = false;

        /* loaded from: classes10.dex */
        public class GridItem extends RecyclerView.ViewHolder {

            /* renamed from: a  reason: collision with root package name */
            public final SlotView f15351a;

            public GridItem(View view) {
                super(view);
                this.f15351a = (SlotView) view.findViewById(R$id.search_grid_item_img);
            }
        }

        public SearchResultGridAdapter(Context context, igl igl) {
            int i = SearchResultFragment.E0;
            SearchResultFragment.this.getClass();
            this.e = new ggl(igl.getStyle(StyleType.TYPE_RECT_THUMB_STYLE)).b(new ColorDrawable(context.getColor(R$color.base_placeholder_color)), 0, null);
        }

        public final void A(List<rlj> list, boolean z) {
            this.b.clear();
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            int size = list.size();
            SearchResultFragment searchResultFragment = SearchResultFragment.this;
            int min = Math.min(size, searchResultFragment.n0 * searchResultFragment.o0);
            for (int i = 0; i < min; i++) {
                rlj rlj = list.get(i);
                this.b.add(rlj);
                sb.append(rlj.f9530a);
                sb.append(",");
                sb2.append(rlj.b);
                sb2.append(",");
            }
            if (-1 != sb.lastIndexOf(",")) {
                sb.deleteCharAt(sb.lastIndexOf(","));
            }
            if (-1 != sb2.lastIndexOf(",")) {
                sb2.deleteCharAt(sb2.lastIndexOf(","));
            }
            this.c = sb.toString().trim();
            this.d = sb2.toString().trim();
            this.g = z;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.b.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final long getItemId(int i) {
            return (long) ((rlj) this.b.get(z(i))).hashCode();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            return ((rlj) this.b.get(z(i))).f9530a;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(GridItem gridItem, int i) {
            boolean z;
            boolean z2;
            boolean z3;
            GridItem gridItem2 = gridItem;
            Context context = gridItem2.itemView.getContext();
            rlj rlj = (rlj) this.b.get(z(i));
            SlotView slotView = gridItem2.f15351a;
            ViewGroup.LayoutParams layoutParams = slotView.getLayoutParams();
            SearchResultFragment searchResultFragment = SearchResultFragment.this;
            int i2 = searchResultFragment.p0;
            layoutParams.height = i2;
            layoutParams.width = i2;
            slotView.setLayoutParams(layoutParams);
            boolean z4 = true;
            if (rlj.f != 0) {
                z = true;
            } else {
                z = false;
            }
            slotView.setShowTypeIcon(z);
            if (z) {
                String[] strArr = exk.f3887a;
                long j = rlj.f;
                slotView.setTypeIconDrawable(exk.b(j, context));
                if (j == 15) {
                    slotView.setTypeIconWithCircleBg(false);
                    slotView.setTypeIconWidth(searchResultFragment.u0);
                    slotView.setTypeIconHeight(searchResultFragment.u0);
                    slotView.setTagRectHeight(searchResultFragment.u0);
                    slotView.setTagRectMarginStart(searchResultFragment.v0);
                    slotView.setTagRectMarginBottom(searchResultFragment.w0);
                    slotView.setTagRectPaddingStart(0);
                    slotView.setTagRectPaddingTop(0);
                }
            }
            boolean z5 = rlj.h;
            slotView.setShowRightTopMarkIcon(z5);
            if (z5) {
                slotView.setRightTopMarkIconDrawable(ContextCompat.getDrawable(context, R$drawable.base_icon_albumfavorite_small));
            }
            int i3 = rlj.c;
            if (i3 == 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            slotView.setShowTimeText(z2);
            if (z2) {
                slotView.setDurationText(rlj.e);
            }
            String[] strArr2 = exk.f3887a;
            if (rlj.j == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            slotView.setCloudIconShow(z3);
            boolean z6 = rlj.i;
            if (!z6 || z3) {
                z4 = false;
            }
            slotView.setShowDrmIcon(z4);
            if (z6 && !z3) {
                slotView.setDrmIconDrawable(ContextCompat.getDrawable(context, R$drawable.base_icon_drm));
            }
            if (z3) {
                slotView.setCloudIconDrawable(ContextCompat.getDrawable(context, R$drawable.base_icon_cloud));
            }
            slotView.setBackground(this.e);
            ((SearchActivity) searchResultFragment.F).D.h(new l(rlj.f9530a, i3, slotView));
            if (i == 0 && this.f && this.h != null) {
                int i4 = a.d;
                bgi.a("SearchFullLink");
                bgi.a("SpecialTypeSearchFullLink");
                this.f = false;
            }
            slotView.setOnClickListener(new elj(this, i, rlj));
        }

        /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final GridItem onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new GridItem(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.search_result_grid_item, viewGroup, false));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewRecycled(@NonNull GridItem gridItem) {
            GridItem gridItem2 = gridItem;
            gridItem2.f15351a.setImageDrawable(null);
            super.onViewRecycled(gridItem2);
        }

        public final int z(int i) {
            if (this.g || !this.f15350a) {
                return i;
            }
            return (getItemCount() - 1) - i;
        }
    }

    /* loaded from: classes10.dex */
    public class SearchResultGuideAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f15352a;
        public List<slj> b = null;
        public Boolean c;

        public SearchResultGuideAdapter(Context context, boolean z) {
            this.f15352a = null;
            this.c = Boolean.FALSE;
            this.f15352a = context;
            this.c = Boolean.valueOf(z);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            List<slj> list = this.b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* JADX WARNING: Removed duplicated region for block: B:116:0x0223  */
        /* JADX WARNING: Removed duplicated region for block: B:119:0x022a  */
        /* JADX WARNING: Removed duplicated region for block: B:122:0x0246  */
        /* JADX WARNING: Removed duplicated region for block: B:123:0x025f  */
        /* JADX WARNING: Removed duplicated region for block: B:126:0x0281  */
        /* JADX WARNING: Removed duplicated region for block: B:127:0x0286  */
        /* JADX WARNING: Removed duplicated region for block: B:130:0x028e A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:87:0x01da  */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onBindViewHolder(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.ViewHolder r21, int r22) {
            /*
            // Method dump skipped, instructions count: 693
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.SearchResultFragment.SearchResultGuideAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new f(LayoutInflater.from(this.f15352a).inflate(R$layout.search_list_item_result, viewGroup, false));
        }
    }

    /* loaded from: classes10.dex */
    public class a extends Handler {
        public static final /* synthetic */ int d = 0;

        /* renamed from: a  reason: collision with root package name */
        public wlj f15353a;
        public SearchResultGuideAdapter b;

        public a(Looper looper) {
            super(looper);
        }

        public final void a() {
            wlj wlj = this.f15353a;
            if (wlj != null && this.b != null) {
                SearchResultFragment searchResultFragment = SearchResultFragment.this;
                if (searchResultFragment.k0 != null) {
                    List<xlj> list = wlj.d;
                    if (list != null && !list.isEmpty()) {
                        wlj.d.clear();
                        wlj.notifyDataSetChanged();
                    }
                    SearchResultGuideAdapter searchResultGuideAdapter = this.b;
                    List<slj> list2 = searchResultGuideAdapter.b;
                    if (list2 != null && !list2.isEmpty()) {
                        searchResultGuideAdapter.b.clear();
                        searchResultGuideAdapter.notifyDataSetChanged();
                    }
                    SearchResultGridAdapter searchResultGridAdapter = searchResultFragment.k0;
                    ArrayList arrayList = searchResultGridAdapter.b;
                    if (!arrayList.isEmpty()) {
                        arrayList.clear();
                        searchResultGridAdapter.notifyDataSetChanged();
                    }
                }
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Context context;
            ViewGroup viewGroup;
            StyleData styleData;
            SearchResultGuideAdapter searchResultGuideAdapter;
            SearchResultFragment searchResultFragment = SearchResultFragment.this;
            if (searchResultFragment.getContext() != null) {
                int i = message.what;
                slj slj = null;
                igl igl = searchResultFragment.E;
                int i2 = 4;
                int i3 = 1;
                boolean z = false;
                int i4 = 0;
                switch (i) {
                    case 1:
                        if (message.obj instanceof List) {
                            a();
                            searchResultFragment.Q.removeAllViews();
                            List<String> list = (List) message.obj;
                            if (list != null && list.size() > 0) {
                                for (String str : list) {
                                    if (!(str == null || str.trim().isEmpty() || (context = searchResultFragment.getContext()) == null || (viewGroup = searchResultFragment.Q) == null)) {
                                        View inflate = LayoutInflater.from(context).inflate(R$layout.search_auto_recommend_text, viewGroup, false);
                                        TextView textView = (TextView) inflate.findViewById(R$id.button_recommend_item);
                                        textView.setTag(str);
                                        textView.setText(str);
                                        textView.setOnClickListener(searchResultFragment.d0);
                                        inflate.setTag(str);
                                        searchResultFragment.Q.addView(inflate);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        a();
                        return;
                    case 2:
                        Object obj = message.obj;
                        if (obj instanceof x5n) {
                            x5n x5n = (x5n) obj;
                            ImageView imageView = x5n.f11987a;
                            if (x5n.c == 2) {
                                styleData = igl.getStyle(StyleType.TYPE_CIRCLE_THUMB_STYLE);
                            } else {
                                styleData = igl.getStyle(StyleType.TYPE_THUMB_STYLE);
                            }
                            imageView.setImageDrawable(new ggl(styleData).a(x5n.b, 0, null));
                            imageView.setForceDarkAllowed(false);
                            return;
                        }
                        return;
                    case 3:
                        searchResultFragment.g0 = null;
                        searchResultFragment.i0 = null;
                        a();
                        searchResultFragment.l0 = null;
                        searchResultFragment.T2();
                        tij tij = searchResultFragment.F;
                        if (tij != null) {
                            ((SearchActivity) tij).E0(4);
                            return;
                        }
                        return;
                    case 4:
                        RecyclerView recyclerView = searchResultFragment.T;
                        if (!(recyclerView == null || (searchResultGuideAdapter = (SearchResultGuideAdapter) recyclerView.getAdapter()) == null || searchResultGuideAdapter.getItemCount() != 1)) {
                            List<slj> list2 = searchResultGuideAdapter.b;
                            if (list2 != null) {
                                slj = list2.get(0);
                            }
                            SearchResultFragment.G2(searchResultFragment, slj);
                            return;
                        }
                        return;
                    case 5:
                        Object obj2 = message.obj;
                        if (obj2 instanceof qlj) {
                            qlj qlj = (qlj) obj2;
                            int i5 = qlj.e;
                            String quantityString = searchResultFragment.getResources().getQuantityString(R$plurals.search_result_image_count, i5, Integer.valueOf(i5));
                            int i6 = qlj.f;
                            if (i5 == i6 && i5 > 0) {
                                quantityString = searchResultFragment.getResources().getQuantityString(R$plurals.base_timer_shaft_only_have_video, i6, Integer.valueOf(i6));
                            }
                            boolean z2 = qlj.i;
                            if (!z2) {
                                searchResultFragment.X.setText(quantityString);
                            } else if (fo7.h("debug.multimodal.result.display", false)) {
                                searchResultFragment.X.setText(quantityString + "(多模态结果)");
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(searchResultFragment.X.getText().toString());
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), quantityString.length(), searchResultFragment.X.getText().length(), 33);
                                searchResultFragment.X.setText(spannableStringBuilder);
                            } else {
                                searchResultFragment.X.setText(quantityString);
                            }
                            searchResultFragment.j0 = qlj;
                            if (i5 > 0) {
                                z = true;
                            }
                            searchResultFragment.S2(z);
                            RecyclerView recyclerView2 = searchResultFragment.U;
                            List<rlj> list3 = qlj.g;
                            if (recyclerView2 == null || recyclerView2.getAdapter() != null) {
                                SearchResultGridAdapter searchResultGridAdapter = searchResultFragment.k0;
                                if (searchResultGridAdapter != null) {
                                    searchResultGridAdapter.A(list3, z2);
                                    searchResultFragment.k0.notifyDataSetChanged();
                                    return;
                                }
                                return;
                            }
                            SearchResultGridAdapter searchResultGridAdapter2 = new SearchResultGridAdapter(searchResultFragment.getContext(), igl);
                            searchResultFragment.k0 = searchResultGridAdapter2;
                            searchResultGridAdapter2.h = new hx2();
                            searchResultGridAdapter2.setHasStableIds(true);
                            searchResultFragment.k0.A(list3, z2);
                            searchResultFragment.U.setAdapter(searchResultFragment.k0);
                            return;
                        }
                        return;
                    case 6:
                        Object obj3 = message.obj;
                        if (obj3 instanceof List) {
                            List<slj> list4 = (List) obj3;
                            Bundle data = message.getData();
                            boolean z3 = data.getBoolean("is_only_fuzzy_search_result", false);
                            int i7 = data.getInt("multi_modal_result_count", 0);
                            if (z3) {
                                list4.clear();
                            }
                            if (searchResultFragment.T.getAdapter() == null) {
                                SearchResultGuideAdapter searchResultGuideAdapter2 = new SearchResultGuideAdapter(searchResultFragment.getContext(), searchResultFragment.z0);
                                this.b = searchResultGuideAdapter2;
                                searchResultGuideAdapter2.b = list4;
                                searchResultFragment.T.setAdapter(searchResultGuideAdapter2);
                            } else {
                                this.b.c = Boolean.valueOf(searchResultFragment.z0);
                                SearchResultGuideAdapter searchResultGuideAdapter3 = this.b;
                                searchResultGuideAdapter3.b = list4;
                                searchResultGuideAdapter3.notifyDataSetChanged();
                            }
                            int dimensionPixelOffset = searchResultFragment.getResources().getDimensionPixelOffset(R$dimen.search_result_guide_layout_margin_top);
                            if (!z3 || i7 <= 0) {
                                i4 = dimensionPixelOffset;
                            }
                            kg8.c("SearchResultFragment", 3, new zkj(i7, list4, z3));
                            ViewGroup.LayoutParams layoutParams = searchResultFragment.T.getLayoutParams();
                            if (layoutParams instanceof LinearLayout.LayoutParams) {
                                ((LinearLayout.LayoutParams) layoutParams).topMargin = i4;
                                searchResultFragment.T.setLayoutParams(layoutParams);
                                return;
                            }
                            return;
                        }
                        return;
                    case 7:
                        Object obj4 = message.obj;
                        if (obj4 instanceof List) {
                            List<xlj> list5 = (List) obj4;
                            Bundle data2 = message.getData();
                            boolean z4 = data2.getBoolean("need_new_adapter");
                            if (data2.getBoolean("is_only_fuzzy_search_result")) {
                                list5.clear();
                            }
                            if (z4 || searchResultFragment.W.getAdapter() == null) {
                                wlj wlj = this.f15353a;
                                if (wlj != null) {
                                    wlj.e = null;
                                    wlj.h = null;
                                    wlj.f = null;
                                    wlj.i = null;
                                    wlj.g = null;
                                    wlj.d.clear();
                                    wlj.d = null;
                                    this.f15353a = null;
                                }
                                Context context2 = searchResultFragment.getContext();
                                if (context2 == null) {
                                    kg8.K("SearchResultFragment", "handleSearchRecommendResult, context is null", null);
                                    return;
                                }
                                wlj wlj2 = new wlj(context2, searchResultFragment.W, searchResultFragment.F, searchResultFragment.D0, searchResultFragment.E, Boolean.valueOf(searchResultFragment.z0));
                                this.f15353a = wlj2;
                                wlj2.c(list5);
                                searchResultFragment.W.setAdapter(this.f15353a);
                                return;
                            }
                            this.f15353a.f11753a = Boolean.valueOf(searchResultFragment.z0);
                            this.f15353a.c(list5);
                            this.f15353a.notifyDataSetChanged();
                            kg8.c("SearchResultFragment", 3, new ykj());
                            return;
                        }
                        return;
                    case 8:
                        Object obj5 = message.obj;
                        if (obj5 instanceof x5n) {
                            x5n x5n2 = (x5n) obj5;
                            ImageView imageView2 = x5n2.f11987a;
                            imageView2.setImageDrawable(new ggl(igl.getStyle(StyleType.TYPE_RECT_THUMB_STYLE)).a(x5n2.b, 0, null));
                            imageView2.setForceDarkAllowed(false);
                            return;
                        }
                        return;
                    case 9:
                        ColorExpandableListView colorExpandableListView = searchResultFragment.W;
                        LinearLayout linearLayout = searchResultFragment.S;
                        ViewGroup viewGroup2 = searchResultFragment.R;
                        colorExpandableListView.getClass();
                        if (linearLayout == null) {
                            kg8.e("ColorExpandableListView", "scrollToLayoutGridContent, layoutGuide is null", null);
                            return;
                        }
                        int max = Math.max(0, linearLayout.getTop() + linearLayout.getHeight());
                        kg8.e("ColorExpandableListView", "scrollToLayoutGridContent,distance: " + max, null);
                        if (viewGroup2.getTop() > 0) {
                            colorExpandableListView.postDelayed(new iyi(max, 2, colorExpandableListView), 5);
                            return;
                        }
                        return;
                    case 10:
                        SearchResultGuideAdapter searchResultGuideAdapter4 = this.b;
                        if (searchResultGuideAdapter4 != null) {
                            searchResultGuideAdapter4.c = Boolean.valueOf(searchResultFragment.z0);
                            this.b.notifyDataSetChanged();
                            kg8.c("SearchResultFragment", 3, new ctc(2));
                        }
                        wlj wlj3 = this.f15353a;
                        if (wlj3 != null) {
                            wlj3.f11753a = Boolean.valueOf(searchResultFragment.z0);
                            this.f15353a.notifyDataSetChanged();
                            kg8.c("SearchResultFragment", 3, new alj());
                            return;
                        }
                        return;
                    case 11:
                        Bundle data3 = message.getData();
                        if (data3.getInt("suggest_labels_size") > 0) {
                            i3 = 3;
                        } else if (data3.getBoolean("has_search_result", false)) {
                            i3 = 2;
                        }
                        if (!TextUtils.isEmpty(searchResultFragment.g0)) {
                            i2 = i3;
                        }
                        tij tij2 = searchResultFragment.F;
                        if (tij2 != null) {
                            ((SearchActivity) tij2).E0(i2);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* loaded from: classes10.dex */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            r0m.b bVar;
            SearchResultFragment.this.D.getClass();
            if (message.what == 1 && (bVar = (r0m.b) message.obj) != null) {
                bVar.a(new r0m.d());
            }
        }
    }

    /* loaded from: classes10.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SearchResultFragment.this.W.smoothScrollToPosition(0);
        }
    }

    /* loaded from: classes10.dex */
    public interface d {
    }

    /* loaded from: classes10.dex */
    public static class e implements Comparator<slj> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(slj slj, slj slj2) {
            slj slj3 = slj;
            slj slj4 = slj2;
            if (slj3 == null && slj4 == null) {
                return 0;
            }
            if (slj3 != null) {
                if (slj4 != null) {
                    int i = slj4.e;
                    int i2 = slj3.e;
                    if (i - i2 <= 0) {
                        if (i2 - i <= 0) {
                            return 0;
                        }
                    }
                }
                return -1;
            }
            return 1;
        }
    }

    /* loaded from: classes10.dex */
    public class f extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public WeakReference<slj> f15356a = null;
        public final ImageView b;
        public final TextView c;
        public final TextView d;
        public final View e;
        public final ImageView f;
        public final int g;

        public f(View view) {
            super(view);
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = 0;
            this.b = (ImageView) view.findViewById(R$id.image_avatar);
            this.c = (TextView) view.findViewById(R$id.result_name);
            this.d = (TextView) view.findViewById(R$id.result_count);
            this.e = view.findViewById(R$id.item_divider);
            this.g = view.getContext().getResources().getColor(R$color.search_result_item_text_height_light_color, null);
            this.f = (ImageView) view.findViewById(R$id.status_icon);
            view.setOnClickListener(new sd3(this, 3));
        }

        public final SpannableString D(String str, String str2) {
            int length = str.length();
            int indexOf = str2.indexOf("%s");
            if (indexOf == -1) {
                return new SpannableString(str);
            }
            SpannableString spannableString = new SpannableString(String.format(str2, str));
            spannableString.setSpan(new ForegroundColorSpan(this.g), indexOf, length + indexOf, 17);
            return spannableString;
        }
    }

    /* loaded from: classes10.dex */
    public static class g implements Comparator<xlj> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(xlj xlj, xlj xlj2) {
            xlj xlj3 = xlj;
            xlj xlj4 = xlj2;
            if (xlj3 == null && xlj4 == null) {
                return 0;
            }
            if (xlj3 != null) {
                if (xlj4 != null) {
                    int i = xlj4.e;
                    int i2 = xlj3.e;
                    if (i - i2 <= 0) {
                        if (i2 - i <= 0) {
                            return 0;
                        }
                    }
                }
                return 1;
            }
            return -1;
        }
    }

    /* loaded from: classes10.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        public int f15357a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;

        public final boolean equals(Object obj) {
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (this.d == hVar.d && this.b == hVar.b && this.c == hVar.c && this.f15357a == hVar.f15357a && this.e == hVar.e && this.f == hVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return ((((((((this.b + 31) * 31) + this.c) * 31) + this.d) * 31) + this.f15357a) * 31) + this.e;
        }
    }

    /* loaded from: classes10.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public String f15359a;
        public String b;
    }

    /* loaded from: classes10.dex */
    public class k {
    }

    /* loaded from: classes10.dex */
    public class l implements ecb<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<ImageView> f15360a;
        public final int b;
        public final int c;

        public l(int i, int i2, SlotView slotView) {
            this.f15360a = null;
            this.b = 0;
            this.c = 0;
            this.b = i;
            this.f15360a = new WeakReference<>(slotView);
            this.c = i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ecb
        public final Bitmap e(fcb fcb) {
            int i;
            SearchResultFragment searchResultFragment = SearchResultFragment.this;
            Context context = searchResultFragment.getContext();
            ImageView imageView = this.f15360a.get();
            if (context == null || imageView == null) {
                return null;
            }
            fue fue = uvb.q0;
            int i2 = this.b;
            fue c = fue.c(i2);
            fue c2 = lxb.n0.c(i2);
            if (this.c != 3) {
                c2 = c;
            }
            qlc i3 = fwb.i(c2, false, false);
            if (i3 == null) {
                c.i();
                return null;
            } else if (searchResultFragment.F == null) {
                return null;
            } else {
                if (co7.class.getName().equals(i3.g())) {
                    i = 8;
                } else {
                    i = searchResultFragment.r0;
                }
                Bitmap a2 = new m5m(context, i3, i).e(fcb);
                if (a2 == null) {
                    return null;
                }
                int g = vlc.g(i3);
                if (g % 360 != 0) {
                    a2 = xij.c(a2, g);
                }
                searchResultFragment.D0.obtainMessage(8, new x5n(imageView, a2, 0)).sendToTarget();
                return null;
            }
        }
    }

    public static void G2(SearchResultFragment searchResultFragment, slj slj) {
        String str;
        String str2;
        int i2;
        int i3;
        if (!(searchResultFragment.F == null || slj == null)) {
            KeywordEntry keywordEntry = slj.l;
            int i4 = 8;
            int i5 = slj.d;
            if (keywordEntry != null && !keywordEntry.isMultiSearch) {
                searchResultFragment.l0 = keywordEntry;
                if (keywordEntry.type != 8 || TextUtils.isEmpty(keywordEntry.name)) {
                    searchResultFragment.l0.type = i5;
                } else {
                    KeywordEntry keywordEntry2 = searchResultFragment.l0;
                    if (keywordEntry.name.equalsIgnoreCase(searchResultFragment.g0)) {
                        i3 = 8;
                    } else {
                        i3 = 64;
                    }
                    keywordEntry2.type = i3;
                }
            }
            SearchActivity searchActivity = (SearchActivity) searchResultFragment.F;
            searchActivity.getClass();
            bgi.b("SpecialTypeSearch");
            bgi.b("SpecialTypeSearchFullLink");
            searchActivity.S.A0 = slj;
            String str3 = slj.b;
            int i6 = slj.d;
            ArrayList arrayList = new ArrayList();
            List<SearchResultEntry> list = slj.k;
            if (list != null) {
                for (SearchResultEntry searchResultEntry : list) {
                    String str4 = searchResultEntry.name;
                    if (str4 != null) {
                        arrayList.add(str4);
                    }
                }
            }
            if (Math.abs(System.currentTimeMillis() - searchActivity.U) >= 500) {
                GallerySearchLayout gallerySearchLayout = searchActivity.O;
                if (gallerySearchLayout != null) {
                    gallerySearchLayout.b(false);
                }
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                    arrayList.add(str3);
                }
                ArrayList<CharSequence> d2 = zjj.d(arrayList);
                StringBuilder a2 = be8.a("onSearchGuideCLicked type = ", i5, ", albumType = ");
                y8b.a(a2, slj.i, ", name = ", str3, ", nameList = ");
                a2.append(arrayList);
                a2.append(", new_Keywords = ");
                a2.append(d2);
                a2.append(", getKeywords = ");
                a2.append(zjj.b());
                kg8.e("SearchActivity", a2.toString(), null);
                zjj.f(d2);
                Iterator<CharSequence> it = d2.iterator();
                while (it.hasNext()) {
                    CharSequence next = it.next();
                    if (!TextUtils.isEmpty(next)) {
                        searchActivity.F0(next.toString());
                    }
                }
                searchActivity.b0 = true;
                searchActivity.P.clearFocus();
                kg8.e("SearchActivity", "onSearchGuideCLicked updateSuggestionResult", null);
                searchActivity.S.U2(str3, 0, true, true, i6, slj);
                searchActivity.P.a(d2);
            }
            j jVar = searchResultFragment.a0;
            if (jVar != null) {
                String str5 = jVar.f15359a;
                int i7 = 4;
                if (i5 == 1) {
                    str = "search_ocr";
                } else if (i5 == 2) {
                    str = "search_person";
                } else if (i5 == 4) {
                    str = "search_album";
                } else if (i5 == 8) {
                    str = "search_label";
                } else if (i5 == 16) {
                    str = "search_date";
                } else if (i5 == 32) {
                    str = "search_location";
                } else if (i5 == 128) {
                    str = "search_guide_label";
                } else if (i5 == 1024) {
                    str = "search_memory";
                } else if (i5 != 16384) {
                    str = "default";
                } else {
                    str = "search_filename";
                }
                if (TextUtils.isEmpty(jVar.b)) {
                    str2 = "0";
                } else {
                    str2 = "1";
                }
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 4) {
                            if (i5 != 8) {
                                if (i5 == 16) {
                                    i4 = 6;
                                } else if (i5 == 32) {
                                    i4 = 7;
                                } else if (i5 != 128) {
                                    if (i5 != 1024) {
                                        if (i5 != 16384) {
                                            i7 = 0;
                                        }
                                    }
                                }
                            }
                            String str6 = umj.f10885a;
                            String str7 = slj.b;
                            Intrinsics.checkNotNullParameter(str7, "word");
                            int a3 = umj.a(str7);
                            if (a3 == 0) {
                                i2 = 9;
                            } else if (a3 == 1) {
                                i2 = 11;
                            } else if (a3 != 2) {
                                i4 = 10;
                                if (a3 != 5) {
                                    if (a3 != 10) {
                                        i4 = 0;
                                    } else {
                                        i2 = 13;
                                    }
                                }
                            } else {
                                i2 = 12;
                            }
                        }
                        String str8 = umj.f10885a;
                        Intrinsics.checkNotNullParameter(str, "searchResultType");
                        umj.c("2006004001", new fmj(str5, str2, str, umj.f10885a, i7));
                    }
                    i2 = 3;
                    i4 = i2;
                } else {
                    i4 = 5;
                }
                i7 = i4;
                String str8 = umj.f10885a;
                Intrinsics.checkNotNullParameter(str, "searchResultType");
                umj.c("2006004001", new fmj(str5, str2, str, umj.f10885a, i7));
            }
        }
    }

    public static boolean H2(SearchResultFragment searchResultFragment, int i2) {
        searchResultFragment.getClass();
        return !CollectionsKt.listOf((Object[]) new Integer[]{-1, 1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536, 131072, 262144, 524288}).contains(Integer.valueOf(i2));
    }

    public static String J2(int i2) {
        if (i2 == 1) {
            return "ocr";
        }
        if (i2 == 2) {
            return "person";
        }
        if (i2 == 4) {
            return FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM;
        }
        if (i2 == 8) {
            return "label";
        }
        if (i2 == 16) {
            return FFmpegMediaMetadataRetriever.METADATA_KEY_DATE;
        }
        if (i2 == 32) {
            return "location";
        }
        if (i2 == 64) {
            return "child_label";
        }
        if (i2 == 128) {
            return "guide_label";
        }
        if (i2 == 512) {
            return "special";
        }
        if (i2 == 1024) {
            return "memory";
        }
        if (i2 != 16384) {
            return "unknown";
        }
        return "file_name";
    }

    public static boolean L2() {
        if (!M2() || !csd.b(26)) {
            return false;
        }
        return true;
    }

    public static boolean M2() {
        return bq4.d("feature_is_support_andes_search", false, false);
    }

    @Override // com.oplus.aiunit.vision.ria
    public final int A(fue fue) {
        String str;
        String str2;
        SearchResultGridAdapter searchResultGridAdapter = this.k0;
        if (searchResultGridAdapter == null) {
            return -1;
        }
        searchResultGridAdapter.getClass();
        if (fue == null || (str = fue.b) == null || (str2 = searchResultGridAdapter.c) == null || str2.isEmpty()) {
            return -1;
        }
        String[] split = searchResultGridAdapter.c.split(",");
        for (int i2 = 0; i2 < split.length; i2++) {
            if (str.equals(split[i2])) {
                return searchResultGridAdapter.z(i2);
            }
        }
        return -1;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean F2() {
        return true;
    }

    public final float I2(AppUiResponder.b bVar) {
        return (getResources().getDimension(R$dimen.search_result_grid_view_padding_horizontal) * 2.0f) + w2n.b((float) bVar.f14055a.f14056a.intValue(), getResources().getDimension(R$dimen.search_result_grid_edge), getResources().getDimension(R$dimen.search_result_grid_gap), getResources().getInteger(R$integer.search_result_all_grid), getResources().getInteger(R$integer.search_result_require_grid));
    }

    public final boolean K2() {
        SearchResultGuideAdapter searchResultGuideAdapter;
        RecyclerView recyclerView = this.T;
        if (recyclerView == null || (searchResultGuideAdapter = (SearchResultGuideAdapter) recyclerView.getAdapter()) == null || searchResultGuideAdapter.getItemCount() <= 0) {
            return false;
        }
        return true;
    }

    public final void N2() {
        Context context = getContext();
        if (context == null) {
            kg8.I("SearchResultFragment", "onSetupViewStyle, context is null, do not refresh style");
            return;
        }
        Resources resources = context.getResources();
        StyleData styleData = new StyleData();
        styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(resources.getDimension(R$dimen.common_round_drawable_frame_stroke_width)));
        styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(resources.getColor(R$color.common_round_drawable_frame_stroke_color, null)));
        styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(lm5.a(resources.getColor(R$color.standard_default_bg_color_for_transparent, null), context)));
        StyleData copy = styleData.copy();
        copy.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
        copy.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(resources.getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_small_item_cover_image_corner_radius)));
        StyleData copy2 = copy.copy();
        copy2.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 1);
        StyleType styleType = StyleType.TYPE_RECT_THUMB_STYLE;
        igl igl = this.E;
        igl.addStyle(styleType, styleData);
        igl.addStyle(StyleType.TYPE_THUMB_STYLE, copy);
        igl.addStyle(StyleType.TYPE_CIRCLE_THUMB_STYLE, copy2);
        this.u0 = resources.getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.base_list_slot_view_type_icon_live_photo_wh);
        this.v0 = resources.getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.base_list_slot_view_type_icon_live_photo_margin_start);
        this.w0 = resources.getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.base_list_slot_view_type_icon_live_photo_tag_rect_margin_bottom);
    }

    public final void O2(AppUiResponder.b bVar) {
        if (this.Z != null) {
            kg8.c("SearchResultFragment", 3, new pfh(4));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Z.getLayoutParams();
            if (marginLayoutParams != null) {
                Resources resources = getResources();
                int i2 = R$dimen.search_result_grid_view_padding_horizontal;
                marginLayoutParams.setMarginStart(resources.getDimensionPixelSize(i2));
                marginLayoutParams.setMarginEnd(getResources().getDimensionPixelSize(i2));
                this.Z.setLayoutParams(marginLayoutParams);
            }
            this.Z.setPaddingRelative(getResources().getDimensionPixelSize(R$dimen.search_result_grid_title_padding_start), this.Z.getPaddingTop(), getResources().getDimensionPixelSize(R$dimen.search_result_grid_title_padding_end), this.Z.getPaddingBottom());
        }
        float I2 = I2(bVar);
        if (I2 > ((float) bVar.b.f14056a.intValue())) {
            this.n0 = 2;
        } else {
            this.n0 = 3;
        }
        Resources resources2 = getResources();
        int i3 = R$dimen.search_result_grid_view_padding_horizontal;
        float dimension = (resources2.getDimension(i3) * 2.0f) + ((float) (this.s0 + this.t0));
        int i4 = this.o0;
        int i5 = this.p0;
        int i6 = (int) I2;
        int e2 = bbm.e(Level.DAY, i6);
        float f2 = this.q0;
        int i7 = (int) ((((I2 - dimension) + f2) / ((float) e2)) - f2);
        this.o0 = e2;
        this.p0 = i7;
        if (i4 != e2 || i5 != i7) {
            this.r0 = m6m.d(i7);
            RecyclerView recyclerView = this.U;
            if (recyclerView != null) {
                RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
                if (itemAnimator != null) {
                    itemAnimator.endAnimations();
                }
                this.U.stopScroll();
                if (this.U.getLayoutManager() == null) {
                    CustomGridLayoutManager customGridLayoutManager = new CustomGridLayoutManager(getContext(), this.o0);
                    this.V = customGridLayoutManager;
                    customGridLayoutManager.f15380a = false;
                    this.U.setLayoutManager(customGridLayoutManager);
                } else {
                    CustomGridLayoutManager customGridLayoutManager2 = this.V;
                    if (customGridLayoutManager2 != null) {
                        customGridLayoutManager2.setSpanCount(this.o0);
                    }
                }
                GridItemGapDecoration gridItemGapDecoration = this.m0;
                if (gridItemGapDecoration != null) {
                    this.U.removeItemDecoration(gridItemGapDecoration);
                }
                int i8 = this.o0;
                l99.a aVar = new l99.a();
                aVar.g(i8);
                aVar.e((int) this.q0);
                aVar.d = getResources().getDimensionPixelSize(i3);
                aVar.f(i6);
                l99 a2 = aVar.a();
                a2.g.bottom = this.q0;
                GridItemGapDecoration gridItemGapDecoration2 = new GridItemGapDecoration(a2);
                this.m0 = gridItemGapDecoration2;
                this.U.addItemDecoration(gridItemGapDecoration2);
                this.D0.obtainMessage(5, this.j0).sendToTarget();
            }
        }
    }

    public final void P2() {
        if (getContext() != null) {
            getContext().getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_list_min_item_width);
            getContext().getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_list_max_item_width);
            this.q0 = getContext().getResources().getDimension(R$dimen.search_result_grid_item_gap);
        }
    }

    public final void Q2(AppUiResponder.b bVar) {
        int intValue = (int) ((((float) bVar.f14055a.f14056a.intValue()) - I2(bVar)) / 2.0f);
        ColorExpandableListView colorExpandableListView = this.W;
        colorExpandableListView.setPadding(intValue, colorExpandableListView.getPaddingTop(), intValue, this.W.getPaddingBottom());
    }

    public final void R2(int i2, boolean z, boolean z2, boolean z3) {
        int i3;
        int i4;
        int i5;
        COUIEmptyStateView cOUIEmptyStateView = this.O;
        if (cOUIEmptyStateView != null) {
            if ((cOUIEmptyStateView.getVisibility() == 8 || this.O.getVisibility() == 4) && i2 == 0) {
                this.O.playAnimation();
            }
            this.O.setVisibility(i2);
        }
        if (i2 == 0 && this.Z != null) {
            S2(false);
        }
        View view = this.P;
        if (view != null) {
            if (z2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            view.setVisibility(i5);
        }
        if (!z) {
            this.f0 = null;
            this.e0 = null;
        }
        ColorExpandableListView colorExpandableListView = this.W;
        if (colorExpandableListView != null) {
            colorExpandableListView.setVisibility(0);
            if (getContext() == null || !z) {
                i3 = 0;
            } else {
                i3 = getResources().getDimensionPixelSize(R$dimen.search_result_recommend_padding_bottom);
            }
            ColorExpandableListView colorExpandableListView2 = this.W;
            colorExpandableListView2.setPadding(colorExpandableListView2.getPaddingLeft(), this.W.getPaddingTop(), this.W.getPaddingRight(), i3);
            ViewGroup.LayoutParams layoutParams = this.W.getLayoutParams();
            if (z) {
                i4 = -1;
            } else {
                i4 = -2;
            }
            layoutParams.height = i4;
            this.W.setLayoutParams(layoutParams);
        }
        if (this.S == null) {
            return;
        }
        if (z3) {
            this.T.setVisibility(0);
            this.S.setVisibility(0);
            return;
        }
        this.T.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void S2(boolean z) {
        int i2;
        int i3;
        ViewGroup.LayoutParams layoutParams;
        int i4;
        int i5 = 0;
        if (z) {
            i2 = getResources().getDimensionPixelOffset(R$dimen.search_result_grid_margin_top);
        } else {
            i2 = 0;
        }
        View view = this.Z;
        if (!(view == null || (layoutParams = view.getLayoutParams()) == null)) {
            if (z) {
                i4 = -2;
            } else {
                i4 = 0;
            }
            layoutParams.height = i4;
            this.Z.setLayoutParams(layoutParams);
        }
        LinearLayout linearLayout = this.Y;
        if (linearLayout != null) {
            linearLayout.setPadding(linearLayout.getPaddingLeft(), i2, this.Y.getPaddingRight(), this.Y.getPaddingBottom());
            LinearLayout linearLayout2 = this.Y;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
        }
        RecyclerView recyclerView = this.U;
        if (recyclerView != null) {
            if (!z) {
                i5 = 8;
            }
            recyclerView.setVisibility(i5);
        }
        if (!z && this.k0 != null) {
            RecyclerView recyclerView2 = this.U;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(null);
            }
            SearchResultGridAdapter searchResultGridAdapter = this.k0;
            ArrayList arrayList = searchResultGridAdapter.b;
            if (!arrayList.isEmpty()) {
                arrayList.clear();
                searchResultGridAdapter.notifyDataSetChanged();
            }
            this.k0 = null;
            kg8.c("SearchResultFragment", 3, new ofh(2));
        }
    }

    public final void T2() {
        if (!L2() || this.B0 == null) {
            kg8.c("SearchResultFragment", 3, new tfh(2));
            return;
        }
        this.D0.post(new rim(this, 7));
        this.G = null;
    }

    public final void U2(String str, int i2, boolean z, boolean z2, int i3, slj slj) {
        if (!TextUtils.isEmpty(str)) {
            this.g0 = str;
            this.i0 = null;
            a aVar = this.D0;
            if (aVar != null) {
                aVar.removeMessages(3);
            }
            b bVar = this.c0;
            if (bVar != null) {
                bgi.b("Search");
                bgi.b("SearchFullLink");
                bVar.removeMessages(1);
                bVar.obtainMessage(1, new i(str, i2, z, z2, i3, slj)).sendToTarget();
            }
            LocationSuggestionFragment locationSuggestionFragment = this.x0;
            if (locationSuggestionFragment != null) {
                Intrinsics.checkNotNullParameter(str, "keyword");
                LocationSuggestionViewModel G2 = locationSuggestionFragment.G2();
                if (G2 != null) {
                    Intrinsics.checkNotNullParameter(str, "keyword");
                    Job unused = BuildersKt__Builders_commonKt.launch$default(G2, G2.getReloadTask(Dispatchers.INSTANCE), null, new azb(G2, str, null), 2, null);
                }
            }
        }
    }

    public final void V2(String str, String[] strArr, int i2) {
        if (strArr.length > 0) {
            this.g0 = str;
            this.i0 = strArr;
            b bVar = this.c0;
            if (bVar != null) {
                bVar.removeMessages(1);
                kg8.c("SearchResultFragment", 3, new gjb(2));
                bVar.obtainMessage(1, new i(null, str, strArr, i2, false)).sendToTarget();
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        super.W1(view, bundle);
        HandlerThread handlerThread = new HandlerThread("TaskQueueHandlerThread");
        this.b0 = handlerThread;
        handlerThread.start();
        this.c0 = new b(this.b0.getLooper());
        View view2 = this.v;
        this.H = view2;
        this.d0 = new blj(this);
        this.O = (COUIEmptyStateView) view2.findViewById(R$id.empty_page_view);
        ColorExpandableListView colorExpandableListView = (ColorExpandableListView) view2.findViewById(R$id.list_view_search_results);
        this.W = colorExpandableListView;
        colorExpandableListView.setGroupIndicator(null);
        this.W.setOnScrollListener(new clj(this));
        if (!L2() || this.B0 != null) {
            kg8.c("SearchResultFragment", 3, new lk8(1));
        } else {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(R$layout.search_ai_ask_container, (ViewGroup) null, false);
            this.B0 = (AIAskContainer) frameLayout.findViewById(R$id.ai_ask_container);
            this.W.addHeaderView(frameLayout);
            this.B0.r(this.C0);
        }
        if (qxi.e(R$bool.search_filter_country_and_province, getContext())) {
            this.W.addHeaderView(LayoutInflater.from(getContext()).inflate(R$layout.search_location_suggestion_container, (ViewGroup) this.W, false));
            LocationSuggestionFragment locationSuggestionFragment = new LocationSuggestionFragment();
            this.x0 = locationSuggestionFragment;
            locationSuggestionFragment.F = this.F;
            getChildFragmentManager().beginTransaction().replace(R$id.location_suggestion_container, this.x0).commitAllowingStateLoss();
        }
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getContext()).inflate(R$layout.search_result_guide_view, (ViewGroup) this.W, false);
        this.S = linearLayout;
        this.T = (RecyclerView) linearLayout.findViewById(R$id.recyclerView_search_results);
        dlj dlj = new dlj(getContext());
        dlj.setScrollVerticalEnabled(false);
        this.T.setLayoutManager(dlj);
        this.W.addHeaderView(this.S);
        P2();
        LinearLayout linearLayout2 = (LinearLayout) LayoutInflater.from(getContext()).inflate(R$layout.search_list_item_result_grid, (ViewGroup) this.W, false);
        this.Y = linearLayout2;
        this.Z = linearLayout2.findViewById(R$id.layout_grid_content_text_child_view);
        this.X = (TextView) this.Y.findViewById(R$id.picture_number);
        ((TextView) this.Y.findViewById(R$id.view_all_text)).setOnClickListener(new j60(this, 3));
        this.U = (RecyclerView) this.Y.findViewById(R$id.grid_recycler_view);
        this.R = (ViewGroup) this.Y.findViewById(R$id.layout_grid_content);
        this.W.addHeaderView(this.Y);
        Q2(k());
        O2(k());
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.searchpage_suggest_search, (ViewGroup) null, false);
        this.P = inflate.findViewById(R$id.layout_search_guide);
        this.Q = (ViewGroup) inflate.findViewById(R$id.layout_guide_content);
        this.W.addHeaderView(inflate);
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        if (this.H != null) {
            Insets d2 = qol.d(windowInsetsCompat, true);
            this.s0 = d2.left;
            this.t0 = d2.right;
        }
        O2(k());
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.search_result_fragment;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        super.a(bVar);
        if (bVar.b.b() || bVar.f14055a.b()) {
            P2();
            Q2(bVar);
            O2(bVar);
        }
    }

    @Override // com.oplus.aiunit.vision.ria
    public final Rect n1(int i2, boolean z) {
        Rect rect = new Rect();
        View findViewByPosition = this.V.findViewByPosition(i2);
        if (!(i2 == -1 || findViewByPosition == null)) {
            findViewByPosition.getGlobalVisibleRect(rect);
        }
        return rect;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        N2();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e01.e().b(this.C, this);
        N2();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        tij tij = this.F;
        if (tij != null) {
            ((SearchActivity) tij).D.g(vkj.class);
        }
        e01.e().g(this.C);
        this.D0.removeCallbacksAndMessages(null);
        this.E.a();
        this.C0 = null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.b0.quitSafely();
        this.b0 = null;
        this.c0 = null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        b bVar;
        super.onResume();
        q(!COUIDarkModeUtil.isNightMode(requireContext()));
        if (this.y0.booleanValue()) {
            R1();
            Q1();
        } else {
            t();
            this.d.f14017a.a();
        }
        BuildersKt.launch(LifecycleKt.getCoroutineScope(getLifecycle()), Dispatchers.getIO(), CoroutineStart.DEFAULT, new ohb(this, 2));
        String str = this.g0;
        if (str != null && !str.trim().isEmpty() && (bVar = this.c0) != null) {
            bVar.removeMessages(1);
            kg8.b("SearchResultFragment", 3, "onResume SearchResultLoader send");
            this.c0.obtainMessage(1, new i(this.A0, this.g0, this.i0, 0, true)).sendToTarget();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    public final void onStatusBarClicked() {
        this.W.post(new c());
    }

    /* loaded from: classes10.dex */
    public class i implements r0m.b<Void> {

        /* renamed from: a  reason: collision with root package name */
        public int f15358a;
        public final boolean b;
        public final String c;
        public final String[] d;
        public int e;
        public int f;
        public int g;
        public int h;
        public final boolean i;
        public final boolean j;

        public i(String str, int i, boolean z, boolean z2, int i2, slj slj) {
            this.f15358a = -1;
            this.b = false;
            this.c = null;
            this.d = null;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = false;
            this.j = false;
            int i3 = SearchResultFragment.E0;
            SearchResultFragment.this.getClass();
            if (!SearchResultFragment.M2()) {
                this.f15358a = i2;
            } else if (slj != null) {
                m(slj.d, slj);
            }
            this.c = str;
            this.b = false;
            this.i = z;
            this.j = z2;
        }

        public static void b(FragmentActivity fragmentActivity, ArrayList arrayList, ylj ylj) {
            h hVar = new h();
            hVar.b = ylj.g;
            int i = ylj.h;
            hVar.c = i;
            int i2 = ylj.i;
            hVar.d = i2;
            hVar.f15357a = ylj.f;
            qlc qlc = null;
            int i3 = ylj.j;
            int i4 = 0;
            if (ylj.e == 1024) {
                List<qlc> d = utc.d(i, t1l.N0.c(i));
                if (d != null && !d.isEmpty()) {
                    qlc = d.get(0);
                }
                if (qlc != null) {
                    i4 = qlc.K();
                }
            } else if (i3 != 4 && ylj.k == 1) {
                fue c = uvb.q0.c(i2);
                try {
                    Uri uri = j45.f5743a;
                    Intrinsics.checkNotNullParameter(c, "path");
                    uvb uvb = (uvb) c.f();
                    if (uvb == null) {
                        uvb = new uvb(fragmentActivity, c, false);
                    }
                    i4 = uvb.q;
                } catch (Exception e) {
                    r6o.a("getRotationFromMediaId, Exception = ", e, "SearchResultFragment", null);
                }
            }
            hVar.e = i4;
            hVar.f = i3;
            arrayList.add(hVar);
        }

        public static void c(HashMap hashMap, ylj ylj) {
            int i = ylj.e;
            if (i != 256 && i != 16384 && i != 65536 && i != 524288) {
                List list = (List) hashMap.get(Integer.valueOf(i));
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ylj);
                    hashMap.put(Integer.valueOf(i), arrayList);
                    return;
                }
                list.add(ylj);
            }
        }

        public static void h(Cursor cursor, slj slj, ylj ylj) {
            int hashCode = ylj.hashCode();
            ArrayList parcelableArrayList = cursor.getExtras().getParcelableArrayList(amj.k0 + hashCode);
            kg8.c("SearchResultFragment", 3, new hoc(parcelableArrayList, 1));
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                slj.k = parcelableArrayList;
                ylj.l = parcelableArrayList;
                kg8.c("SearchResultFragment", 3, new fq3(parcelableArrayList, 1));
            }
        }

        public static rlj i(qlc qlc) {
            int F = qlc.F();
            int z = qlc.z();
            int G = qlc.G();
            long q = qlc.q();
            String[] strArr = exk.f3887a;
            return new rlj(z, F, G, q, exk.c((long) qlc.t()), exk.a(qlc), vlc.g(qlc), qlc.U(), qlc.T(), qlc.D(), qlc.x());
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Multi-variable search result rejected for r15v14, resolved type: java.lang.String */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:137:0x03e1 A[Catch: Exception -> 0x0567, all -> 0x0562, TryCatch #9 {Exception -> 0x0567, all -> 0x0562, blocks: (B:121:0x03a4, B:123:0x03b8, B:125:0x03be, B:127:0x03c8, B:137:0x03e1, B:143:0x03f3, B:144:0x0417, B:146:0x041d, B:147:0x042a, B:149:0x046d), top: B:264:0x03a4 }] */
        /* JADX WARNING: Removed duplicated region for block: B:140:0x03e8  */
        /* JADX WARNING: Removed duplicated region for block: B:141:0x03ed  */
        /* JADX WARNING: Removed duplicated region for block: B:143:0x03f3 A[Catch: Exception -> 0x0567, all -> 0x0562, TryCatch #9 {Exception -> 0x0567, all -> 0x0562, blocks: (B:121:0x03a4, B:123:0x03b8, B:125:0x03be, B:127:0x03c8, B:137:0x03e1, B:143:0x03f3, B:144:0x0417, B:146:0x041d, B:147:0x042a, B:149:0x046d), top: B:264:0x03a4 }] */
        /* JADX WARNING: Removed duplicated region for block: B:144:0x0417 A[Catch: Exception -> 0x0567, all -> 0x0562, TryCatch #9 {Exception -> 0x0567, all -> 0x0562, blocks: (B:121:0x03a4, B:123:0x03b8, B:125:0x03be, B:127:0x03c8, B:137:0x03e1, B:143:0x03f3, B:144:0x0417, B:146:0x041d, B:147:0x042a, B:149:0x046d), top: B:264:0x03a4 }] */
        /* JADX WARNING: Removed duplicated region for block: B:172:0x04c8  */
        /* JADX WARNING: Removed duplicated region for block: B:173:0x04cb A[Catch: Exception -> 0x04b3, all -> 0x06cf, TryCatch #5 {Exception -> 0x04b3, blocks: (B:154:0x0494, B:158:0x04a2, B:160:0x04a8, B:173:0x04cb, B:175:0x04d3, B:187:0x04ff, B:188:0x0510, B:194:0x056c, B:198:0x0592, B:200:0x05a8, B:201:0x05b4, B:202:0x05bf, B:204:0x05c9, B:206:0x05d0, B:207:0x05d7, B:209:0x05eb, B:213:0x05f4, B:215:0x0601, B:217:0x0607, B:219:0x060d, B:221:0x0611, B:226:0x061c, B:227:0x0628, B:229:0x0649, B:230:0x064c, B:233:0x0675, B:234:0x0679, B:236:0x0684, B:238:0x068a, B:242:0x0692, B:245:0x06b2), top: B:263:0x0284 }] */
        /* JADX WARNING: Removed duplicated region for block: B:187:0x04ff A[Catch: Exception -> 0x04b3, all -> 0x06cf, TryCatch #5 {Exception -> 0x04b3, blocks: (B:154:0x0494, B:158:0x04a2, B:160:0x04a8, B:173:0x04cb, B:175:0x04d3, B:187:0x04ff, B:188:0x0510, B:194:0x056c, B:198:0x0592, B:200:0x05a8, B:201:0x05b4, B:202:0x05bf, B:204:0x05c9, B:206:0x05d0, B:207:0x05d7, B:209:0x05eb, B:213:0x05f4, B:215:0x0601, B:217:0x0607, B:219:0x060d, B:221:0x0611, B:226:0x061c, B:227:0x0628, B:229:0x0649, B:230:0x064c, B:233:0x0675, B:234:0x0679, B:236:0x0684, B:238:0x068a, B:242:0x0692, B:245:0x06b2), top: B:263:0x0284 }] */
        @Override // com.oplus.aiunit.vision.r0m.b
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Void a(com.oplus.aiunit.vision.r0m.c r64) {
            /*
            // Method dump skipped, instructions count: 1752
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.SearchResultFragment.i.a(com.oplus.aiunit.vision.r0m$c):java.lang.Object");
        }

        public final boolean d(Cursor cursor, String str, int i, int i2, int i3, slj slj) {
            ArrayList parcelableArrayList = cursor.getExtras().getParcelableArrayList(amj.s0);
            if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                return false;
            }
            KeywordEntry keywordEntry = (KeywordEntry) parcelableArrayList.get(cursor.getPosition());
            SearchResultFragment searchResultFragment = SearchResultFragment.this;
            if ((!((SearchActivity) searchResultFragment.F).P.C || keywordEntry.isMultiSearch || keywordEntry.type == 1) && searchResultFragment.l0 != null) {
                if (SearchResultFragment.M2()) {
                    if (!keywordEntry.contains(searchResultFragment.l0)) {
                        kg8.K("SearchResultFragment", yge.a(xr4.b("filterSearchResult, generateResult, keywordEntry isNotSameTo guideClickedKeyWordEntry, name:", str, ", type:", i2, ", id:"), i, ", albumType:", i3), null);
                        return true;
                    }
                } else if (!(keywordEntry == null || keywordEntry.equals(searchResultFragment.l0) || searchResultFragment.l0.type == 64)) {
                    kg8.K("SearchResultFragment", yge.a(xr4.b("filterSearchResult, generateResult, keywordEntry isNotSameTo guideClickedKeyWordEntry, name:", str, ", type:", i2, ", id:"), i, ", albumType:", i3), null);
                    return true;
                }
            }
            slj.l = keywordEntry;
            return false;
        }

        public final qlj e(StringBuilder sb, String[] strArr, boolean z) {
            int i;
            int i2;
            Cursor cursor;
            String trim = sb.toString().trim();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (trim.isEmpty()) {
                return new qlj(strArr[0], trim, 0, 0, arrayList, arrayList2, z);
            }
            String[] split = trim.split(",");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Collections.addAll(linkedHashSet, split);
            String join = String.join(",", linkedHashSet);
            String[] strArr2 = (String[]) linkedHashSet.toArray(new String[0]);
            if (z) {
                i = strArr2.length;
            } else {
                i = 30;
            }
            ArrayList g = cjj.g(i, "_id", join);
            if (z) {
                Arrays.stream(strArr2).map(new lec(2)).forEach(new plj(this, (Map) g.stream().collect(Collectors.toMap(new fgc(2), new kec(3))), arrayList));
            } else {
                Iterator it = g.iterator();
                while (it.hasNext()) {
                    arrayList.add(i((qlc) it.next()));
                }
            }
            arrayList2.addAll(Arrays.asList(strArr));
            HashSet hashSet = new HashSet(Arrays.asList(split));
            String a2 = if3.a("_id IN (", join, ") AND media_type = 3");
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new String[]{"count(_id)"};
            aVar.i = "media_type";
            aVar.g = a2;
            aVar.m = new e93();
            try {
                cursor = (Cursor) j35.b.c(new ebi(aVar));
            } catch (Exception e) {
                kg8.l("SearchDBHelper", 3, "queryCountFromIdList Exception:", e);
            }
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("count(_id)");
                if (cursor.moveToNext()) {
                    int i3 = cursor.getInt(columnIndex);
                    cursor.close();
                    i2 = i3;
                    return new qlj(strArr[0], join, hashSet.size(), i2, arrayList, arrayList2, z);
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            i2 = 0;
            return new qlj(strArr[0], join, hashSet.size(), i2, arrayList, arrayList2, z);
        }

        /* JADX WARNING: Removed duplicated region for block: B:40:0x00da  */
        /* JADX WARNING: Removed duplicated region for block: B:58:0x00fe  */
        /* JADX WARNING: Removed duplicated region for block: B:63:0x0116  */
        /* JADX WARNING: Removed duplicated region for block: B:76:0x0140 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:77:0x0138 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void f(java.util.ArrayList r17, java.util.HashMap r18) {
            /*
            // Method dump skipped, instructions count: 345
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.SearchResultFragment.i.f(java.util.ArrayList, java.util.HashMap):void");
        }

        public final String[] g(boolean z) {
            String string = SearchResultFragment.this.requireContext().getResources().getString(R$string.search_recommend_recently_added);
            String str = this.c;
            if (string.contains(str) || !z) {
                return new String[]{str};
            }
            return str.split(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        }

        public final boolean j(ArrayList arrayList, qlj qlj) {
            qlj qlj2;
            SearchResultFragment searchResultFragment = SearchResultFragment.this;
            List<h> list = searchResultFragment.e0;
            if (!(list == null || list.size() != arrayList.size() || (qlj2 = searchResultFragment.j0) == null)) {
                int size = qlj2.g.size();
                List<rlj> list2 = qlj.g;
                if (size == list2.size() && arrayList.containsAll(searchResultFragment.e0) && list2.containsAll(searchResultFragment.j0.g)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean k() {
            if (this.j) {
                return true;
            }
            SearchResultFragment searchResultFragment = SearchResultFragment.this;
            String str = searchResultFragment.g0;
            boolean z = false;
            if (str == null) {
                if (searchResultFragment.f0 == null) {
                    z = true;
                }
                if (!z) {
                    searchResultFragment.f0 = null;
                }
                return !z;
            } else if (str.equals(searchResultFragment.f0)) {
                return false;
            } else {
                searchResultFragment.f0 = searchResultFragment.g0;
                return true;
            }
        }

        public final void l(ArrayList arrayList, qlj qlj, ArrayList arrayList2, boolean z) {
            int size = qlj.g.size();
            kg8.c("SearchResultFragment", 3, new olj(size, arrayList, arrayList2));
            SearchResultFragment searchResultFragment = SearchResultFragment.this;
            Message obtainMessage = searchResultFragment.D0.obtainMessage(6, arrayList);
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_only_fuzzy_search_result", z);
            bundle.putInt("multi_modal_result_count", size);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
            a aVar = searchResultFragment.D0;
            aVar.obtainMessage(5, qlj).sendToTarget();
            Message obtain = Message.obtain();
            obtain.what = 7;
            obtain.obj = arrayList2;
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("need_new_adapter", this.i);
            bundle2.putBoolean("is_only_fuzzy_search_result", z);
            obtain.setData(bundle2);
            aVar.sendMessage(obtain);
        }

        public final void m(int i, slj slj) {
            if (slj != null) {
                this.f15358a = slj.d;
                int i2 = slj.f9979a;
                if (i == 2) {
                    this.e = i2;
                } else if (i == 4) {
                    this.f = i2;
                } else if (i == 1024) {
                    this.g = slj.g;
                } else if (i != 8) {
                } else {
                    if (i2 > 0) {
                        this.h = i2;
                    } else {
                        this.h = -1;
                    }
                }
            }
        }

        public final void n(ArrayList arrayList) {
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, new e());
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList.iterator();
                String str = null;
                while (it.hasNext()) {
                    slj slj = (slj) it.next();
                    int i = slj.d;
                    String str2 = slj.b;
                    if (!TextUtils.isEmpty(str2) && str2.equalsIgnoreCase(SearchResultFragment.this.g0)) {
                        arrayList3.add(slj);
                        it.remove();
                        if (i == 8) {
                            str = str2;
                        }
                    }
                    if (i == 64) {
                        arrayList2.add(slj);
                    }
                }
                arrayList.addAll(0, arrayList3);
                if (!(TextUtils.isEmpty(str) || arrayList2.isEmpty())) {
                    arrayList.removeAll(arrayList2);
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        slj slj2 = (slj) arrayList.get(i2);
                        String str3 = slj2.b;
                        if (slj2.d == 8 && str.equalsIgnoreCase(str3)) {
                            arrayList.addAll(i2 + 1, arrayList2);
                            return;
                        }
                    }
                }
            }
        }

        public i(slj slj, String str, String[] strArr, int i, boolean z) {
            this.f15358a = -1;
            this.b = false;
            this.c = null;
            this.d = null;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = false;
            this.j = false;
            int i2 = SearchResultFragment.E0;
            SearchResultFragment.this.getClass();
            if (SearchResultFragment.M2() && slj != null) {
                m(slj.d, slj);
            }
            this.c = str;
            this.d = strArr;
            this.b = z;
        }
    }

    @Override // com.oplus.aiunit.vision.ria
    public final void B1(int i2) {
    }

    @Override // com.oplus.aiunit.vision.ria
    public final void w0(int i2) {
    }

    @Override // com.oplus.aiunit.vision.ria
    public final void G(int i2, boolean z) {
    }
}
