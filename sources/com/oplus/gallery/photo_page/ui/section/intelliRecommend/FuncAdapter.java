package com.oplus.gallery.photo_page.ui.section.intelliRecommend;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.yn1;
import com.oplus.gallery.basebiz.widget.WindowFocusAwareLinearLayout;
import com.oplus.gallery.photo_page.R$color;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncAdapter;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FuncAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/intelliRecommend/FuncAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photo_page/ui/section/intelliRecommend/FuncAdapter$FuncViewHolder;", com.baidu.mapauto.auth.net.a.b, "FuncViewHolder", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FuncAdapter extends RecyclerView.Adapter<FuncViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14383a;
    public final boolean b;
    public RecyclerView d;
    public FuncLayoutManager e;
    public final ArrayList c = new ArrayList();
    public final LinkedHashMap f = new LinkedHashMap();
    public final boolean g = bq4.e("feature_is_support_local_hdr_only", false, 6);

    /* compiled from: FuncAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/intelliRecommend/FuncAdapter$FuncViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes9.dex */
    public static final class FuncViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int e = 0;

        /* renamed from: a  reason: collision with root package name */
        public final AutoEndMarqueeTextView f14384a;
        public final ImageView b;
        public final WindowFocusAwareLinearLayout c;
        public ColorStateList d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public FuncViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View findViewById = view.findViewById(R$id.tv_func);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.f14384a = (AutoEndMarqueeTextView) findViewById;
            View findViewById2 = view.findViewById(R$id.iv_func);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.b = (ImageView) findViewById2;
            View findViewById3 = view.findViewById(R$id.wl_func);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.c = (WindowFocusAwareLinearLayout) findViewById3;
            ColorStateList valueOf = ColorStateList.valueOf(ContextCompat.getColor(view.getContext(), R$color.photopage_intelli_func_item_bg_pressed));
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            this.d = valueOf;
        }
    }

    /* compiled from: FuncAdapter.kt */
    /* loaded from: classes9.dex */
    public final class a extends DiffUtil.Callback {

        /* renamed from: a  reason: collision with root package name */
        public final List<c> f14385a;
        public final List<c> b;

        public a(List list, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(list, "oldList");
            Intrinsics.checkNotNullParameter(arrayList, "newList");
            this.f14385a = list;
            this.b = arrayList;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areContentsTheSame(int i, int i2) {
            return Intrinsics.areEqual(this.f14385a.get(i).getClass(), this.b.get(i2).getClass());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areItemsTheSame(int i, int i2) {
            if (i == i2) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getNewListSize() {
            return this.b.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getOldListSize() {
            return this.f14385a.size();
        }
    }

    public FuncAdapter(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14383a = context;
        this.b = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        FuncLayoutManager funcLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.d = recyclerView;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        FuncLayoutManager funcLayoutManager2 = null;
        if (layoutManager instanceof FuncLayoutManager) {
            funcLayoutManager = (FuncLayoutManager) layoutManager;
        } else {
            funcLayoutManager = null;
        }
        if (funcLayoutManager == null) {
            kg8.l("FuncAdapter", 3, "onAttachedToRecyclerView, layoutManager must is CollapsedLayoutManager", null);
        } else {
            funcLayoutManager2 = funcLayoutManager;
        }
        this.e = funcLayoutManager2;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(FuncViewHolder funcViewHolder, int i) {
        boolean z;
        Drawable drawable;
        int i2;
        FuncViewHolder funcViewHolder2 = funcViewHolder;
        Intrinsics.checkNotNullParameter(funcViewHolder2, "holder");
        if (this.g || COUIDarkModeUtil.isNightMode(this.f14383a)) {
            z = true;
        } else {
            z = false;
        }
        c cVar = (c) this.c.get(i);
        LinkedHashMap linkedHashMap = this.f;
        funcViewHolder2.getClass();
        Intrinsics.checkNotNullParameter(cVar, "funcPresent");
        Intrinsics.checkNotNullParameter(linkedHashMap, "scrollCountMap");
        Pair<Drawable, Drawable> c = cVar.c();
        if (z) {
            drawable = c.getSecond();
        } else {
            drawable = c.getFirst();
        }
        funcViewHolder2.b.setImageDrawable(drawable);
        boolean z2 = this.b;
        AutoEndMarqueeTextView autoEndMarqueeTextView = funcViewHolder2.f14384a;
        if (z2) {
            autoEndMarqueeTextView.setTextSize(0, (float) autoEndMarqueeTextView.getContext().getResources().getDimensionPixelOffset(R$dimen.photopage_intelli_func_guide_title_size));
        }
        autoEndMarqueeTextView.setText(cVar.e());
        funcViewHolder2.itemView.setOnClickListener(new yn1(1, funcViewHolder2, cVar));
        Integer num = (Integer) linkedHashMap.get(cVar.d());
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = 0;
        }
        if (i2 >= 2) {
            autoEndMarqueeTextView.setEllipsize(TextUtils.TruncateAt.END);
            autoEndMarqueeTextView.setSelected(false);
        } else {
            autoEndMarqueeTextView.b(2 - ((Number) linkedHashMap.getOrDefault(cVar.d(), 0)).intValue(), new a(linkedHashMap, cVar));
        }
        funcViewHolder2.itemView.setOutlineProvider(new b(funcViewHolder2));
        WindowFocusAwareLinearLayout windowFocusAwareLinearLayout = funcViewHolder2.c;
        if (z) {
            View view = funcViewHolder2.itemView;
            view.setBackground(ContextCompat.getDrawable(view.getContext(), R$drawable.photopage_bg_intelli_func_item_single_night));
            autoEndMarqueeTextView.setTextColor(ContextCompat.getColor(funcViewHolder2.itemView.getContext(), R$color.photopage_intelli_func_item_text_color_night));
            ColorStateList valueOf = ColorStateList.valueOf(ContextCompat.getColor(funcViewHolder2.itemView.getContext(), R$color.photopage_intelli_func_item_bg_pressed_night));
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            funcViewHolder2.d = valueOf;
            windowFocusAwareLinearLayout.setBackground(new RippleDrawable(funcViewHolder2.d, null, null));
            return;
        }
        View view2 = funcViewHolder2.itemView;
        view2.setBackground(ContextCompat.getDrawable(view2.getContext(), R$drawable.photopage_bg_intelli_func_item_single));
        autoEndMarqueeTextView.setTextColor(ContextCompat.getColor(funcViewHolder2.itemView.getContext(), R$color.photopage_intelli_func_item_text_color));
        ColorStateList valueOf2 = ColorStateList.valueOf(ContextCompat.getColor(funcViewHolder2.itemView.getContext(), R$color.photopage_intelli_func_item_bg_pressed));
        Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
        funcViewHolder2.d = valueOf2;
        windowFocusAwareLinearLayout.setBackground(new RippleDrawable(funcViewHolder2.d, null, null));
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final FuncViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f14383a).inflate(R$layout.item_intelli_func_normal, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new FuncViewHolder(inflate);
    }

    public final void z(List<? extends c> list, boolean z) {
        FuncLayoutManager funcLayoutManager;
        ArrayList a2 = k90.a(list, "funcItems");
        a2.addAll(this.c);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null && (funcLayoutManager = this.e) != null) {
            recyclerView.post(new Runnable(list, funcLayoutManager, recyclerView, a2, z) { // from class: com.oplus.aiunit.vision.pc8
                public final /* synthetic */ List b;
                public final /* synthetic */ FuncLayoutManager c;
                public final /* synthetic */ RecyclerView d;
                public final /* synthetic */ List e;
                public final /* synthetic */ boolean f;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    List list2;
                    boolean z2;
                    FuncAdapter funcAdapter = FuncAdapter.this;
                    Intrinsics.checkNotNullParameter(funcAdapter, "this$0");
                    List list3 = this.b;
                    Intrinsics.checkNotNullParameter(list3, "$newItems");
                    FuncLayoutManager funcLayoutManager2 = this.c;
                    Intrinsics.checkNotNullParameter(funcLayoutManager2, "$layoutManager");
                    RecyclerView recyclerView2 = this.d;
                    Intrinsics.checkNotNullParameter(recyclerView2, "$recyclerView");
                    List list4 = this.e;
                    Intrinsics.checkNotNullParameter(list4, "$oldItems");
                    funcAdapter.c.clear();
                    ArrayList arrayList = funcAdapter.c;
                    arrayList.addAll(list3);
                    funcLayoutManager2.getClass();
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    RecyclerView.Adapter adapter = recyclerView2.getAdapter();
                    int i = 0;
                    if (adapter == null) {
                        list2 = CollectionsKt.emptyList();
                    } else {
                        int itemCount = adapter.getItemCount();
                        if (itemCount == 0) {
                            list2 = CollectionsKt.emptyList();
                        } else if (itemCount == 1) {
                            int itemViewType = adapter.getItemViewType(0);
                            RecyclerView.ViewHolder recycledView = recyclerView2.getRecycledViewPool().getRecycledView(itemViewType);
                            if (recycledView == null) {
                                recycledView = adapter.createViewHolder(recyclerView2, itemViewType);
                            }
                            Intrinsics.checkNotNull(recycledView);
                            adapter.bindViewHolder(recycledView, 0);
                            funcLayoutManager2.measureChildWithMargins(recycledView.itemView, 0, 0);
                            list2 = CollectionsKt.listOf(recycledView);
                        } else {
                            int measuredHeight = (recyclerView2.getMeasuredHeight() - recyclerView2.getPaddingTop()) - recyclerView2.getPaddingBottom();
                            if (measuredHeight <= 0) {
                                kg8.c("FuncLayoutManager", 3, new wc8(measuredHeight));
                                list2 = CollectionsKt.emptyList();
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = 0;
                                int i3 = 0;
                                while (true) {
                                    if (i2 >= itemCount) {
                                        Iterator it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            recyclerView2.getRecycledViewPool().putRecycledView((RecyclerView.ViewHolder) it.next());
                                        }
                                        z2 = true;
                                    } else {
                                        int itemViewType2 = adapter.getItemViewType(i2);
                                        RecyclerView.ViewHolder recycledView2 = recyclerView2.getRecycledViewPool().getRecycledView(itemViewType2);
                                        if (recycledView2 == null) {
                                            recycledView2 = adapter.createViewHolder(recyclerView2, itemViewType2);
                                        }
                                        Intrinsics.checkNotNull(recycledView2);
                                        adapter.bindViewHolder(recycledView2, i2);
                                        funcLayoutManager2.measureChildWithMargins(recycledView2.itemView, i, i);
                                        int decoratedMeasurement = ((OrientationHelper) funcLayoutManager2.f14387a.getValue()).getDecoratedMeasurement(recycledView2.itemView) + i3;
                                        if (decoratedMeasurement > measuredHeight) {
                                            z2 = false;
                                            break;
                                        }
                                        arrayList2.add(recycledView2);
                                        i2++;
                                        i3 = decoratedMeasurement;
                                        i = 0;
                                    }
                                }
                                if (!z2) {
                                    list2 = CollectionsKt.emptyList();
                                } else {
                                    kg8.c("FuncLayoutManager", 3, new xc8(recyclerView2, arrayList2));
                                    list2 = arrayList2;
                                }
                            }
                        }
                    }
                    if (list2.size() < list3.size()) {
                        arrayList.clear();
                        arrayList.addAll(list3.subList(0, list2.size()));
                    }
                    recyclerView2.post(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x012e: INVOKE  
                          (r4v1 'recyclerView2' androidx.recyclerview.widget.RecyclerView)
                          (wrap: com.oplus.aiunit.vision.qc8 : 0x012b: CONSTRUCTOR  (r2v2 com.oplus.aiunit.vision.qc8 A[REMOVE]) = 
                          (r1v0 'funcAdapter' com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncAdapter)
                          (r5v1 'list4' java.util.List)
                          (wrap: boolean : 0x0129: IGET  (r0v1 boolean A[REMOVE]) = (r17v0 'this' com.oplus.aiunit.vision.pc8 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.pc8.f boolean)
                         call: com.oplus.aiunit.vision.qc8.<init>(com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncAdapter, java.util.List, boolean):void type: CONSTRUCTOR)
                         type: VIRTUAL call: android.view.View.post(java.lang.Runnable):boolean in method: com.oplus.aiunit.vision.pc8.run():void, file: classes9.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.qc8, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                        	... 15 more
                        */
                    /*
                    // Method dump skipped, instructions count: 306
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pc8.run():void");
                }
            });
        }
    }
}
