package com.oplus.gallery.searchpage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.amj;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.ecb;
import com.oplus.aiunit.vision.gf2;
import com.oplus.aiunit.vision.ggl;
import com.oplus.aiunit.vision.hof;
import com.oplus.aiunit.vision.igl;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lkj;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.mkj;
import com.oplus.aiunit.vision.nkj;
import com.oplus.aiunit.vision.o5o;
import com.oplus.aiunit.vision.okj;
import com.oplus.aiunit.vision.pbb;
import com.oplus.aiunit.vision.pkj;
import com.oplus.aiunit.vision.qkj;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.rkj;
import com.oplus.aiunit.vision.stb;
import com.oplus.aiunit.vision.tb5;
import com.oplus.aiunit.vision.tij;
import com.oplus.aiunit.vision.wd8;
import com.oplus.aiunit.vision.zm7;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.searchpage.R$drawable;
import com.oplus.gallery.searchpage.SearchRecommendFragment;
import com.oplus.gallery.searchpage.animate.SearchRecommendItemAnimator;
import com.oplus.gallery.searchpage.f;
import com.oplus.gallery.searchpage.h;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.tblplayer.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes10.dex */
public class SearchRecommendFragment extends BaseFragment {
    public static final /* synthetic */ int U = 0;
    public final igl C = new igl();
    public tij D;
    public h E;
    public o5o F;
    public o5o G;
    public View H;
    public Handler O;
    public SearchRecommendRecyclerViewAdapter P;
    public COUIRecyclerView Q;
    public Deferred<Object> R;
    public Bitmap S;
    public iwh T;

    /* loaded from: classes10.dex */
    public class SearchRecommendRecyclerViewAdapter extends RecyclerView.Adapter<b> {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f15342a = new ArrayList();
        public final HashMap<Integer, h.b> b = new HashMap<>();
        public final HashMap<Integer, List<f.a>> c = new HashMap<>();
        public final HashMap<Integer, a> d = new HashMap<>();
        public final Context e;

        /* loaded from: classes10.dex */
        public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

            /* renamed from: a  reason: collision with root package name */
            public int f15343a;
            public h.b b;
            public List<pbb> c;

            /* renamed from: com.oplus.gallery.searchpage.SearchRecommendFragment$SearchRecommendRecyclerViewAdapter$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public class C0992a extends RecyclerView.ViewHolder {

                /* renamed from: a  reason: collision with root package name */
                public final TextView f15344a;
                public final ImageView b;

                public C0992a(@NonNull View view) {
                    super(view);
                    this.f15344a = null;
                    this.b = null;
                    ImageView imageView = (ImageView) view.findViewById(R$id.grid_item_img);
                    this.b = imageView;
                    this.f15344a = (TextView) view.findViewById(R$id.grid_item_title);
                    COUIPressFeedbackHelper cOUIPressFeedbackHelper = new COUIPressFeedbackHelper(imageView, 2);
                    Intrinsics.checkNotNullParameter(cOUIPressFeedbackHelper, "<this>");
                    bt7.a(null, imageView, cOUIPressFeedbackHelper);
                }
            }

            /* loaded from: classes10.dex */
            public class b extends RecyclerView.ViewHolder {

                /* renamed from: a  reason: collision with root package name */
                public final COUIChip f15345a;

                public b(@NonNull View view) {
                    super(view);
                    this.f15345a = null;
                    this.f15345a = (COUIChip) view.findViewById(R$id.button_recommend_item);
                }
            }

            public a(h.b bVar) {
                this.f15343a = bVar.f15371a;
                this.b = bVar;
                this.c = bVar.d;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.c.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
                Bitmap z;
                Bitmap z2;
                int i2 = this.f15343a;
                SearchRecommendRecyclerViewAdapter searchRecommendRecyclerViewAdapter = SearchRecommendRecyclerViewAdapter.this;
                if (i2 == 2) {
                    C0992a aVar = (C0992a) viewHolder;
                    aVar.f15344a.setVisibility(8);
                    ImageView imageView = aVar.b;
                    if (imageView != null && (z = SearchRecommendRecyclerViewAdapter.z(searchRecommendRecyclerViewAdapter, this.f15343a, i)) != null) {
                        imageView.setImageDrawable(new ggl(SearchRecommendFragment.this.C.getStyle(StyleType.TYPE_CIRCLE_THUMB_STYLE)).a(z, 0, null));
                        if (TextUtils.isEmpty(this.c.get(i).b)) {
                            imageView.setContentDescription(SearchRecommendFragment.this.getResources().getString(R$string.base_back_title_with_no_name));
                        } else {
                            imageView.setContentDescription(String.valueOf(this.c.get(i).b));
                        }
                        imageView.setOnClickListener(new qkj(this, i));
                    }
                } else if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 == 32) {
                            b bVar = (b) viewHolder;
                            bVar.f15345a.setText(this.c.get(i).b);
                            bVar.itemView.setOnClickListener(new rkj(this, i));
                        } else if (i2 == 4096 && (viewHolder instanceof b)) {
                            b bVar2 = (b) viewHolder;
                            bVar2.f15345a.setText(this.c.get(i).b);
                            COUIChip cOUIChip = bVar2.f15345a;
                            cOUIChip.onChipDrawableSizeChange();
                            cOUIChip.setOnClickListener(new mkj(this, i));
                        }
                    } else if (viewHolder instanceof C0992a) {
                        C0992a aVar2 = (C0992a) viewHolder;
                        aVar2.f15344a.setText(this.c.get(i).b);
                        TextView textView = aVar2.f15344a;
                        textView.setVisibility(0);
                        textView.setOnClickListener(new okj(this, i));
                        ImageView imageView2 = aVar2.b;
                        if (imageView2 != null && (z2 = SearchRecommendRecyclerViewAdapter.z(searchRecommendRecyclerViewAdapter, this.f15343a, i)) != null) {
                            imageView2.setImageDrawable(new ggl(SearchRecommendFragment.this.C.getStyle(StyleType.TYPE_THUMB_STYLE)).a(z2, 0, null));
                            imageView2.setContentDescription(this.c.get(i).b);
                            imageView2.setOnClickListener(new pkj(this, i));
                        }
                    }
                } else if (viewHolder instanceof b) {
                    b bVar3 = (b) viewHolder;
                    bVar3.f15345a.setText(this.c.get(i).b);
                    bVar3.f15345a.setOnClickListener(new nkj(this, i));
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            @NonNull
            public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
                int i2 = this.f15343a;
                if (i2 != 2) {
                    if (i2 == 8) {
                        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.search_label_detail_item, viewGroup, false));
                    }
                    if (i2 != 16) {
                        if (i2 == 32) {
                            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.search_location_detail_item, viewGroup, false));
                        }
                        if (i2 == 4096) {
                            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.search_record_detail_item, viewGroup, false));
                        }
                        kg8.o("SearchRecommendFragment", "onCreateViewHolder,do not have the type,GroupType = " + this.f15343a, null);
                        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.search_record_detail_item, viewGroup, false));
                    }
                }
                return new C0992a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.search_cover_detail_item, viewGroup, false));
            }

            public final void z(int i) {
                if (i >= this.c.size()) {
                    kg8.n("SearchRecommendFragment", "Index Out Of Bounds");
                    return;
                }
                pbb pbb = this.c.get(i);
                if (pbb == null) {
                    kg8.I("SearchRecommendFragment", "onItemClicked, itemInfo is null!");
                } else if (this.b == null) {
                    kg8.I("SearchRecommendFragment", "onItemClicked, groupInfo is null!");
                } else {
                    String str = pbb.b;
                    if (this.f15343a == 2) {
                        str = String.valueOf(pbb.f);
                    }
                    kg8.d("SearchRecommendFragment", "onItemClicked itemInfo = " + pbb + ", groupInfo = " + this.b);
                    tij tij = SearchRecommendFragment.this.D;
                    if (tij != null) {
                        ((SearchActivity) tij).D0(this.f15343a, str, pbb);
                    }
                }
            }
        }

        /* loaded from: classes10.dex */
        public class b extends RecyclerView.ViewHolder {
            public static final /* synthetic */ int e = 0;

            /* renamed from: a  reason: collision with root package name */
            public final TextView f15346a;
            public final ImageView b;
            public final COUIRecyclerView c;

            public b(View view) {
                super(view);
                this.f15346a = (TextView) view.findViewById(R$id.group_title);
                ImageView imageView = (ImageView) view.findViewById(R$id.clear_image);
                this.b = imageView;
                COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) view.findViewById(R$id.recommended_recycler_view);
                this.c = cOUIRecyclerView;
                cOUIRecyclerView.setHasFixedSize(true);
                cOUIRecyclerView.setLayoutManager(new GalleryLinearLayoutManager(SearchRecommendRecyclerViewAdapter.this.e, 0, false));
                ((SimpleItemAnimator) cOUIRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
                imageView.setOnClickListener(new hof(this, 3));
            }
        }

        public SearchRecommendRecyclerViewAdapter(Context context) {
            this.e = null;
            this.e = context;
        }

        public static Bitmap z(SearchRecommendRecyclerViewAdapter searchRecommendRecyclerViewAdapter, int i, int i2) {
            Bitmap bitmap;
            List<f.a> list = searchRecommendRecyclerViewAdapter.c.get(Integer.valueOf(i));
            if (list == null || list.isEmpty()) {
                kg8.I("SearchRecommendFragment", "getBitmapCover, albumEntries is null, groupType = " + i + ",position = " + i2);
                return SearchRecommendFragment.this.S;
            }
            f.a aVar = list.get(i2 % 88);
            if (aVar != null) {
                synchronized (aVar.f15367a) {
                    bitmap = aVar.d;
                }
            } else {
                bitmap = null;
            }
            if (bitmap != null) {
                return bitmap;
            }
            kg8.d("SearchRecommendFragment", "getBitmapCover,bitmap is null, groupType = " + i + ",position = " + i2);
            return SearchRecommendFragment.this.S;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f15342a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            return ((Integer) this.f15342a.get(i)).intValue();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(@NonNull b bVar, int i) {
            h.b bVar2;
            boolean z;
            float f;
            b bVar3 = bVar;
            ArrayList arrayList = this.f15342a;
            int size = arrayList.size();
            HashMap<Integer, h.b> hashMap = this.b;
            if (i < size) {
                bVar2 = hashMap.get(arrayList.get(i));
            } else {
                bVar2 = null;
            }
            HashMap<Integer, a> hashMap2 = this.d;
            if (bVar2 != null) {
                List<pbb> list = bVar2.d;
                if (list == null || list.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    int intValue = ((Integer) arrayList.get(i)).intValue();
                    bVar3.f15346a.setText(bVar2.b);
                    a aVar = hashMap2.get(Integer.valueOf(intValue));
                    if (intValue == 4096) {
                        boolean isEmpty = TextUtils.isEmpty(bVar2.c);
                        ImageView imageView = bVar3.b;
                        if (!isEmpty) {
                            imageView.setVisibility(0);
                        } else {
                            imageView.setVisibility(8);
                            kg8.K("SearchRecommendFragment", "onBindViewHolder, mGroupExpandName is empty, groupInfo = " + bVar2, null);
                        }
                    }
                    int i2 = bVar2.f15371a;
                    if (i2 == 16 || i2 == 2) {
                        f = 3.0f;
                    } else {
                        f = 4.0f;
                    }
                    COUIRecyclerView cOUIRecyclerView = bVar3.c;
                    cOUIRecyclerView.setIsUseNativeOverScroll(true);
                    cOUIRecyclerView.setHorizontalFlingFriction(ViewConfiguration.getScrollFriction() * f);
                    if (aVar == null) {
                        a aVar2 = new a(bVar2);
                        hashMap2.put(Integer.valueOf(i2), aVar2);
                        cOUIRecyclerView.setAdapter(aVar2);
                        return;
                    } else if (cOUIRecyclerView.getAdapter() == null) {
                        cOUIRecyclerView.setAdapter(aVar);
                        return;
                    } else {
                        aVar.notifyDataSetChanged();
                        return;
                    }
                }
            }
            hashMap.remove(arrayList.get(i));
            hashMap2.remove(arrayList.get(i));
            notifyItemRemoved(i);
            arrayList.remove(arrayList.get(i));
            gf2.a(new StringBuilder("onBindViewHolder, groupInfo is null or empty, groupPosition = "), i, "SearchRecommendFragment", null);
        }

        /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public final b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.search_recommend_group_item, viewGroup, false));
        }
    }

    /* loaded from: classes10.dex */
    public class a implements stb {
        public a() {
        }
    }

    /* loaded from: classes10.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SearchRecommendFragment.this.Q.smoothScrollToPosition(0);
        }
    }

    /* loaded from: classes10.dex */
    public interface c {
    }

    /* loaded from: classes10.dex */
    public class d implements r0m.b {

        /* renamed from: a  reason: collision with root package name */
        public final int f15349a;
        public final String b;
        public final pbb c;
        public final c d;

        public d(int i, String str, pbb pbb, c cVar) {
            this.f15349a = 0;
            this.b = null;
            this.c = null;
            this.d = null;
            this.f15349a = i;
            this.b = str;
            this.c = pbb;
            this.d = cVar;
        }

        @NonNull
        public static String b(@NonNull String str, String str2) {
            StringBuilder b = zm7.b(str, Constants.STRING_VALUE_UNSET);
            b.append(amj.T);
            b.append("=");
            b.append(Uri.encode(str2));
            return b.toString();
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(9:(2:130|94)|(3:124|96|(7:98|118|101|108|(0)|116|117))|100|118|101|108|(0)|116|117) */
        /* JADX WARNING: Code restructure failed: missing block: B:102:0x0258, code lost:
            r0 = e;
         */
        /* JADX WARNING: Removed duplicated region for block: B:113:0x0270  */
        @Override // com.oplus.aiunit.vision.r0m.b
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object a(com.oplus.aiunit.vision.r0m.c r17) {
            /*
            // Method dump skipped, instructions count: 642
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.SearchRecommendFragment.d.a(com.oplus.aiunit.vision.r0m$c):java.lang.Object");
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean F2() {
        return true;
    }

    public final void G2() {
        o5o o5o = this.G;
        if (o5o != null) {
            o5o.cancel(false);
        }
        tij tij = this.D;
        if (tij != null) {
            h hVar = this.E;
            hVar.getClass();
            this.G = ((SearchActivity) tij).D.h(new h.a(1));
        }
    }

    public final void H2() {
        boolean z;
        o5o o5o = this.F;
        boolean z2 = true;
        if (o5o == null || o5o.isDone() || this.F.isCancelled()) {
            z = false;
        } else {
            z = true;
        }
        o5o o5o2 = this.G;
        if (o5o2 == null || o5o2.isDone() || this.G.isCancelled()) {
            z2 = false;
        }
        if (!z && !z2) {
            iwh iwh = ((SearchActivity) this.D).D;
            h hVar = this.E;
            hVar.getClass();
            this.F = iwh.h(new h.a(0));
        }
    }

    public final void I2() {
        Context context = getContext();
        if (context == null) {
            kg8.I("SearchRecommendFragment", "onSetupViewStyle, context is null, do not refresh Style");
            return;
        }
        Resources resources = context.getResources();
        StyleData styleData = new StyleData();
        styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(resources.getDimension(R$dimen.common_round_drawable_frame_stroke_width)));
        styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(resources.getColor(R$color.common_round_drawable_frame_stroke_color, null)));
        styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(lm5.a(resources.getColor(R$color.standard_default_bg_color_for_transparent, null), context)));
        StyleData copy = styleData.copy();
        copy.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
        copy.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(resources.getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_item_cover_image_corner_radius)));
        StyleData copy2 = styleData.copy();
        copy2.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 1);
        StyleType styleType = StyleType.TYPE_THUMB_STYLE;
        igl igl = this.C;
        igl.addStyle(styleType, copy);
        igl.addStyle(StyleType.TYPE_CIRCLE_THUMB_STYLE, copy2);
    }

    public final void J2(boolean z) {
        int i;
        View view = this.H;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, @Nullable Bundle bundle) {
        super.W1(view, bundle);
        View view2 = this.v;
        this.H = view2;
        if (view2 != null) {
            this.Q = (COUIRecyclerView) view2.findViewById(R$id.recommend_outer_recycler_view);
            SearchRecommendRecyclerViewAdapter searchRecommendRecyclerViewAdapter = new SearchRecommendRecyclerViewAdapter(getContext());
            this.P = searchRecommendRecyclerViewAdapter;
            this.E.e = searchRecommendRecyclerViewAdapter;
            this.Q.setLayoutManager(new GalleryLinearLayoutManager(getContext(), 1, false));
            this.Q.setItemAnimator(new SearchRecommendItemAnimator());
            this.Q.setAdapter(this.P);
            this.Q.addOnScrollListener(new lkj(this));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.search_recommend_outer_recycler_view;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        I2();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getActivity() != null) {
            I2();
            this.T = tb5.f10271a.c(Integer.MAX_VALUE, "SearchRecommendFragment");
            this.O = new Handler();
            h hVar = new h(getActivity(), this.T);
            this.E = hVar;
            hVar.d = new a();
            this.T.i(new ecb() { // from class: com.oplus.aiunit.vision.jkj
                @Override // com.oplus.aiunit.vision.ecb
                public final Object e(fcb fcb) {
                    int i = SearchRecommendFragment.U;
                    Resources resources = SearchRecommendFragment.this.getResources();
                    int i2 = R$drawable.search_default_recommend_cover;
                    Bitmap.Config config = w85.f11599a;
                    try {
                        return new ksa(ImageDecoder.createSource(resources, i2)).a();
                    } catch (Exception e) {
                        kg8.o("DecodeUtils", "decode resId=" + i2 + " fail.", e);
                        return null;
                    }
                }
            }, new wd8() { // from class: com.oplus.aiunit.vision.kkj
                @Override // com.oplus.aiunit.vision.wd8
                public final void a(Future future) {
                    int i = SearchRecommendFragment.U;
                    SearchRecommendFragment searchRecommendFragment = SearchRecommendFragment.this;
                    searchRecommendFragment.getClass();
                    try {
                        searchRecommendFragment.S = (Bitmap) future.get();
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Deferred<Object> deferred = this.R;
        if (deferred != null && !deferred.isCancelled()) {
            this.R.cancel(new CancellationException("cancel mCurrentRecommendQueryTask"));
        }
        this.C.a();
        tij tij = this.D;
        if (tij != null) {
            ((SearchActivity) tij).D.g(d.class);
            ((SearchActivity) this.D).D.g(h.a.class);
        }
        h hVar = this.E;
        if (hVar != null) {
            f fVar = hVar.f;
            if (fVar != null) {
                int i = fVar.g;
                for (int i2 = fVar.f; i2 < i; i2++) {
                    fVar.b(i2);
                }
                fVar.i = null;
            }
            f fVar2 = hVar.g;
            if (fVar2 != null) {
                int i3 = fVar2.g;
                for (int i4 = fVar2.f; i4 < i3; i4++) {
                    fVar2.b(i4);
                }
                fVar2.i = null;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = hVar.h;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.clear();
            }
        }
        o5o o5o = this.F;
        if (o5o != null) {
            o5o.cancel(false);
        }
        o5o o5o2 = this.G;
        if (o5o2 != null) {
            o5o2.cancel(false);
        }
        if (this.P != null) {
            this.P = null;
        }
        this.T.k();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.T.l();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.T.m();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    public final void onStatusBarClicked() {
        this.Q.post(new b());
    }
}
