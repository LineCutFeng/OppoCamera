package com.oplus.gallery.searchpage.locationsuggestion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.chip.COUIChip;
import com.oplus.aiunit.vision.anj;
import com.oplus.aiunit.vision.f86;
import com.oplus.aiunit.vision.kyb;
import com.oplus.aiunit.vision.tij;
import com.oplus.aiunit.vision.z63;
import com.oplus.aiunit.vision.zyb;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.searchpage.R$dimen;
import com.oplus.gallery.searchpage.R$id;
import com.oplus.gallery.searchpage.R$layout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LocationSuggestionFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "searchpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class LocationSuggestionFragment extends BaseFragment {
    public static final /* synthetic */ int G = 0;
    public LocationSuggestionViewModel C;
    public COUIRecyclerView D;
    public a E;
    public tij F;

    /* compiled from: LocationSuggestionFragment.kt */
    @SourceDebugExtension({"SMAP\nLocationSuggestionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationSuggestionFragment.kt\ncom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionFragment$LocationAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,196:1\n68#2,4:197\n40#2:201\n56#2:202\n75#2:203\n*S KotlinDebug\n*F\n+ 1 LocationSuggestionFragment.kt\ncom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionFragment$LocationAdapter\n*L\n139#1:197,4\n139#1:201\n139#1:202\n139#1:203\n*E\n"})
    /* loaded from: classes10.dex */
    public final class a extends RecyclerView.Adapter<b> {

        /* renamed from: a  reason: collision with root package name */
        public List<kyb> f15372a;
        public final f86 b;
        public final /* synthetic */ LocationSuggestionFragment c;

        /* compiled from: View.kt */
        @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 LocationSuggestionFragment.kt\ncom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionFragment$LocationAdapter\n*L\n1#1,432:1\n72#2:433\n73#2:440\n140#3,6:434\n*E\n"})
        /* renamed from: com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class View$OnLayoutChangeListenerC0994a implements View.OnLayoutChangeListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f15373a;
            public final /* synthetic */ int b;
            public final /* synthetic */ View c;

            public View$OnLayoutChangeListenerC0994a(int i, int i2, View view) {
                this.f15373a = i;
                this.b = i2;
                this.c = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                view.removeOnLayoutChangeListener(this);
                int i9 = this.f15373a;
                int paddingLeft = view.getPaddingLeft();
                View view2 = this.c;
                if (i9 < paddingLeft || this.b > view.getRight() - view.getPaddingRight()) {
                    view2.setVisibility(4);
                } else {
                    view2.setVisibility(0);
                }
            }
        }

        public a(LocationSuggestionFragment locationSuggestionFragment, List<kyb> list) {
            Intrinsics.checkNotNullParameter(list, "locationInfoList");
            this.c = locationSuggestionFragment;
            this.f15372a = list;
            this.b = new f86(locationSuggestionFragment, 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f15372a.size();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(b bVar, int i) {
            b bVar2 = bVar;
            Intrinsics.checkNotNullParameter(bVar2, "holder");
            bVar2.f15374a.setText(this.f15372a.get(i).f6534a);
            bVar2.itemView.setOnClickListener(new zyb(this, i));
            bVar2.itemView.addOnLayoutChangeListener(this.b);
        }

        /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final b onCreateViewHolder(ViewGroup viewGroup, int i) {
            View inflate = z63.a(viewGroup, "parent").inflate(R$layout.search_location_detail_item, viewGroup, false);
            Intrinsics.checkNotNull(inflate);
            return new b(inflate);
        }
    }

    /* compiled from: LocationSuggestionFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final COUIChip f15374a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View findViewById = view.findViewById(R$id.button_recommend_item);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.f15374a = (COUIChip) findViewById;
        }
    }

    /* compiled from: LocationSuggestionFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ LocationSuggestionFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(LocationSuggestionFragment locationSuggestionFragment) {
            super(1);
            this.this$0 = locationSuggestionFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            LocationSuggestionFragment locationSuggestionFragment = this.this$0;
            int i = LocationSuggestionFragment.G;
            View view = locationSuggestionFragment.v;
            if (view != null) {
                Intrinsics.checkNotNull(bool);
                view.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        }
    }

    /* compiled from: LocationSuggestionFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<List<kyb>, Unit> {
        final /* synthetic */ LocationSuggestionFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(LocationSuggestionFragment locationSuggestionFragment) {
            super(1);
            this.this$0 = locationSuggestionFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<kyb> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<kyb> list) {
            LocationSuggestionFragment locationSuggestionFragment = this.this$0;
            a aVar = locationSuggestionFragment.E;
            if (aVar != null) {
                Intrinsics.checkNotNull(list);
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                aVar.f15372a = list;
                aVar.notifyDataSetChanged();
                COUIRecyclerView cOUIRecyclerView = locationSuggestionFragment.D;
                if (cOUIRecyclerView != null) {
                    cOUIRecyclerView.scrollToPosition(0);
                }
            }
        }
    }

    /* compiled from: LocationSuggestionFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15375a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15375a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15375a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15375a;
        }

        public final int hashCode() {
            return this.f15375a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15375a.invoke(obj);
        }
    }

    public final LocationSuggestionViewModel G2() {
        if (isDetached()) {
            return null;
        }
        return this.C;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    @SuppressLint({"NotifyDataSetChanged"})
    public final void W1(View view, Bundle bundle) {
        List<kyb> list;
        MutableLiveData<List<kyb>> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<List<kyb>> mutableLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.C = (LocationSuggestionViewModel) new ViewModelProvider(this).get(LocationSuggestionViewModel.class);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) view.findViewById(R$id.location_list);
        this.D = cOUIRecyclerView;
        cOUIRecyclerView.setHasFixedSize(true);
        Context context = cOUIRecyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GalleryLinearLayoutManager galleryLinearLayoutManager = new GalleryLinearLayoutManager(context, 0, false);
        galleryLinearLayoutManager.setScrollHorizontalEnabled(false);
        cOUIRecyclerView.setLayoutManager(galleryLinearLayoutManager);
        LocationSuggestionViewModel G2 = G2();
        if (G2 == null || (mutableLiveData3 = G2.c) == null) {
            list = null;
        } else {
            list = mutableLiveData3.getValue();
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        a aVar = new a(this, list);
        this.E = aVar;
        cOUIRecyclerView.setAdapter(aVar);
        LocationSuggestionViewModel G22 = G2();
        if (!(G22 == null || (mutableLiveData2 = G22.f15377a) == null)) {
            mutableLiveData2.observe(this, new e(new c(this)));
        }
        LocationSuggestionViewModel G23 = G2();
        if (!(G23 == null || (mutableLiveData = G23.c) == null)) {
            mutableLiveData.observe(this, new e(new d(this)));
        }
        view.findViewById(R$id.img_arrow).setOnClickListener(new anj(this, 4));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.location_suggestion_layout;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        COUIRecyclerView cOUIRecyclerView;
        View findViewById;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        if (bVar.b.b() || bVar.f14055a.b()) {
            View view = getView();
            if (!(view == null || (findViewById = view.findViewById(R$id.title_container)) == null)) {
                findViewById.setPaddingRelative(findViewById.getResources().getDimensionPixelSize(R$dimen.search_location_suggestion_title_group_padding_start), findViewById.getPaddingTop(), findViewById.getResources().getDimensionPixelSize(R$dimen.search_location_suggestion_title_group_padding_end), findViewById.getPaddingBottom());
            }
            View view2 = getView();
            if (view2 != null && (cOUIRecyclerView = (COUIRecyclerView) view2.findViewById(R$id.location_list)) != null) {
                Resources resources = cOUIRecyclerView.getResources();
                int i = R$dimen.search_location_suggestion_list_padding_horizontal;
                cOUIRecyclerView.setPaddingRelative(resources.getDimensionPixelSize(i), cOUIRecyclerView.getPaddingTop(), cOUIRecyclerView.getResources().getDimensionPixelSize(i), cOUIRecyclerView.getPaddingBottom());
                cOUIRecyclerView.scrollToPosition(0);
            }
        }
    }
}
