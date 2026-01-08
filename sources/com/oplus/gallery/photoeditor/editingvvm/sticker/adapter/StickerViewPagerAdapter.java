package com.oplus.gallery.photoeditor.editingvvm.sticker.adapter;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GalleryGridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.iae;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.sal;
import com.oplus.aiunit.vision.ts7;
import com.oplus.aiunit.vision.vzl;
import com.oplus.aiunit.vision.z63;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerViewPagerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.FilenameUtils;

/* compiled from: StickerViewPagerAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerViewPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerViewPagerAdapter$ViewPagerHolder;", com.baidu.mapauto.auth.net.a.b, "ViewPagerHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerViewPagerAdapter extends RecyclerView.Adapter<ViewPagerHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15025a;
    public final iae b;
    public final CoroutineScope c;
    public List<List<StickerItem>> d = new ArrayList();
    public final kw6.b e = new kw6.b(0);
    public sal f = new sal(0);
    public final LinkedHashMap g = new LinkedHashMap();
    public final Lazy h = LazyKt.lazy(new b(this));

    /* compiled from: StickerViewPagerAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerViewPagerAdapter$ViewPagerHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nStickerViewPagerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerViewPagerAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerViewPagerAdapter$ViewPagerHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
    /* loaded from: classes10.dex */
    public final class ViewPagerHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int c = 0;

        /* renamed from: a  reason: collision with root package name */
        public final View f15026a;
        public final /* synthetic */ StickerViewPagerAdapter b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ViewPagerHolder(StickerViewPagerAdapter stickerViewPagerAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.b = stickerViewPagerAdapter;
            this.f15026a = view;
        }

        public static final void D(EditorLinearListView editorLinearListView, ViewPagerHolder viewPagerHolder, List<StickerItem> list, SuitableSizeTextView suitableSizeTextView, LinearLayout linearLayout, TextView textView, StickerViewPagerAdapter stickerViewPagerAdapter) {
            editorLinearListView.setVisibility(8);
            viewPagerHolder.getClass();
            if (list.isEmpty()) {
                suitableSizeTextView.setVisibility(0);
                linearLayout.setVisibility(8);
                return;
            }
            suitableSizeTextView.setVisibility(8);
            linearLayout.setVisibility(0);
            textView.setOnClickListener(new ts7(stickerViewPagerAdapter, 6));
        }
    }

    /* compiled from: StickerViewPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public final class a extends GestureDetector.SimpleOnGestureListener {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            StickerViewPagerAdapter.this.b.W(null, "exit_manage_state", null);
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* compiled from: StickerViewPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<GestureDetector> {
        final /* synthetic */ StickerViewPagerAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(StickerViewPagerAdapter stickerViewPagerAdapter) {
            super(0);
            this.this$0 = stickerViewPagerAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GestureDetector invoke() {
            return new GestureDetector(this.this$0.f15025a, new a());
        }
    }

    /* compiled from: StickerViewPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateData] sticker list no change.";
        }
    }

    /* compiled from: StickerViewPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return kj1.a(new StringBuilder("[updateData] should notify item changed, position: "), this.$position, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: StickerViewPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateData] stickerAdapter is null.";
        }
    }

    public StickerViewPagerAdapter(Context context, iae iae, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iae, "onItemClickListener");
        Intrinsics.checkNotNullParameter(coroutineScope, "lifecycleScope");
        this.f15025a = context;
        this.b = iae;
        this.c = coroutineScope;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(ViewPagerHolder viewPagerHolder, int i) {
        EditorLinearListView editorLinearListView;
        boolean z;
        ViewPagerHolder viewPagerHolder2 = viewPagerHolder;
        Intrinsics.checkNotNullParameter(viewPagerHolder2, "holder");
        List<StickerItem> list = this.d.get(i);
        viewPagerHolder2.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        int i2 = R$id.picture_lib_recyclerview;
        View view = viewPagerHolder2.f15026a;
        EditorLinearListView editorLinearListView2 = (EditorLinearListView) view.findViewById(i2);
        SuitableSizeTextView suitableSizeTextView = (SuitableSizeTextView) view.findViewById(R$id.picture_lib_suitablesizetextview);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.custom_sticker_empty_view);
        TextView textView = (TextView) view.findViewById(R$id.tv_add_sticker);
        StickerViewPagerAdapter stickerViewPagerAdapter = viewPagerHolder2.b;
        textView.setTextColor(vzl.b(stickerViewPagerAdapter.f15025a));
        boolean z2 = false;
        if (list.isEmpty()) {
            ViewPagerHolder.D(editorLinearListView2, viewPagerHolder2, list, suitableSizeTextView, linearLayout, textView, viewPagerHolder2.b);
        } else {
            if (!list.isEmpty()) {
                if (list.size() != 1 || !Intrinsics.areEqual(list.get(0).getName(), "sticker-enter-custom")) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    editorLinearListView2.setVisibility(0);
                    editorLinearListView2.setItemChangeAnimationEnable(false);
                    suitableSizeTextView.setVisibility(8);
                    linearLayout.setVisibility(8);
                }
            }
            ViewPagerHolder.D(editorLinearListView2, viewPagerHolder2, list, suitableSizeTextView, linearLayout, textView, viewPagerHolder2.b);
        }
        int i3 = stickerViewPagerAdapter.f.e;
        int g = i3 - (kw6.g(i3) * 2);
        kw6.b bVar = stickerViewPagerAdapter.e;
        sal sal = stickerViewPagerAdapter.f;
        bVar.a(g, 0, sal.d, sal.b, sal.c, sal.f9827a);
        l99.a aVar = new l99.a();
        kw6.b bVar2 = stickerViewPagerAdapter.e;
        aVar.g(bVar2.b);
        aVar.f(stickerViewPagerAdapter.f.e);
        aVar.e(bVar2.e);
        aVar.d = 0;
        l99 a2 = aVar.a();
        a2.h = bVar2.c;
        a2.g.bottom = (float) bVar2.d;
        Intrinsics.checkNotNull(editorLinearListView2);
        editorLinearListView2.setLongPressAsClick(false);
        int g2 = kw6.g(stickerViewPagerAdapter.f.e);
        editorLinearListView2.setPadding(g2, editorLinearListView2.getPaddingTop(), g2, editorLinearListView2.getPaddingBottom());
        GalleryGridLayoutManager galleryGridLayoutManager = new GalleryGridLayoutManager(editorLinearListView2, a2);
        LinkedHashMap linkedHashMap = stickerViewPagerAdapter.g;
        StickerAdapter stickerAdapter = (StickerAdapter) linkedHashMap.get(Integer.valueOf(viewPagerHolder2.getLayoutPosition()));
        if (stickerAdapter == null) {
            stickerAdapter = new StickerAdapter(stickerViewPagerAdapter.f15025a, viewPagerHolder2.getLayoutPosition(), stickerViewPagerAdapter.b, bVar2.c, stickerViewPagerAdapter.c);
        }
        if (linkedHashMap.get(Integer.valueOf(viewPagerHolder2.getLayoutPosition())) == null) {
            linkedHashMap.put(Integer.valueOf(viewPagerHolder2.getLayoutPosition()), stickerAdapter);
        }
        if (editorLinearListView2.getItemDecorationCount() > 0) {
            z2 = true;
        }
        if (z2) {
            editorLinearListView = editorLinearListView2;
        } else {
            editorLinearListView = null;
        }
        if (editorLinearListView != null) {
            for (int itemDecorationCount = editorLinearListView.getItemDecorationCount() - 1; -1 < itemDecorationCount; itemDecorationCount--) {
                editorLinearListView.removeItemDecoration(editorLinearListView.getItemDecorationAt(itemDecorationCount));
            }
        }
        editorLinearListView2.addItemDecoration(new GridItemGapDecoration(a2));
        editorLinearListView2.setLayoutManager(galleryGridLayoutManager);
        editorLinearListView2.setAdapter(stickerAdapter);
        editorLinearListView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener(viewPagerHolder2, galleryGridLayoutManager, a2) { // from class: com.oplus.aiunit.vision.fcl
            public final /* synthetic */ StickerViewPagerAdapter.ViewPagerHolder b;
            public final /* synthetic */ GalleryGridLayoutManager c;
            public final /* synthetic */ l99 d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:5:0x0052, code lost:
                if ((((float) r2.getMeasuredHeight()) - (((r1 - ((float) 1)) * ((float) r3.e.e)) + (((float) r0.h) * r1))) < 0.0f) goto L_0x0056;
             */
            @Override // android.view.View.OnLayoutChangeListener
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                /*
                    r0 = this;
                    int r1 = com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerViewPagerAdapter.ViewPagerHolder.c
                    java.lang.String r1 = "$recyclerView"
                    com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r2 = com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.this
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                    java.lang.String r1 = "this$0"
                    com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerViewPagerAdapter$ViewPagerHolder r3 = r0.b
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
                    java.lang.String r1 = "$gridLayoutManager"
                    androidx.recyclerview.widget.GalleryGridLayoutManager r4 = r0.c
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
                    java.lang.String r1 = "$gridLayoutDetail"
                    com.oplus.aiunit.vision.l99 r0 = r0.d
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                    r3.getClass()
                    int r1 = r4.getItemCount()
                    if (r1 > 0) goto L_0x0028
                    goto L_0x0055
                L_0x0028:
                    int r1 = r4.getItemCount()
                    float r1 = (float) r1
                    com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerViewPagerAdapter r3 = r3.b
                    com.oplus.aiunit.vision.kw6$b r4 = r3.e
                    int r4 = r4.b
                    float r4 = (float) r4
                    float r1 = r1 / r4
                    double r4 = (double) r1
                    double r4 = java.lang.Math.ceil(r4)
                    float r1 = (float) r4
                    int r0 = r0.h
                    float r0 = (float) r0
                    float r0 = r0 * r1
                    r4 = 1
                    float r5 = (float) r4
                    float r1 = r1 - r5
                    com.oplus.aiunit.vision.kw6$b r3 = r3.e
                    int r3 = r3.e
                    float r3 = (float) r3
                    float r1 = r1 * r3
                    float r1 = r1 + r0
                    int r0 = r2.getMeasuredHeight()
                    float r0 = (float) r0
                    float r0 = r0 - r1
                    r1 = 0
                    int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                    if (r0 >= 0) goto L_0x0055
                    goto L_0x0056
                L_0x0055:
                    r4 = 0
                L_0x0056:
                    r2.setOverScrollEnable(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fcl.onLayoutChange(android.view.View, int, int, int, int, int, int, int, int):void");
            }
        });
        stickerAdapter.submitList(list);
        editorLinearListView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.gcl
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int i4 = StickerViewPagerAdapter.ViewPagerHolder.c;
                StickerViewPagerAdapter stickerViewPagerAdapter2 = StickerViewPagerAdapter.this;
                Intrinsics.checkNotNullParameter(stickerViewPagerAdapter2, "this$0");
                if (view2 instanceof EditorLinearListView) {
                    return ((GestureDetector) stickerViewPagerAdapter2.h.getValue()).onTouchEvent(motionEvent);
                }
                return false;
            }
        });
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final ViewPagerHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.picture3d_editor_sticker_grid_view, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new ViewPagerHolder(this, inflate);
    }

    public final void z(int i, List<StickerItem> list) {
        Unit unit;
        Intrinsics.checkNotNullParameter(list, "stickerList");
        if (this.d.size() > i) {
            List<StickerItem> list2 = this.d.get(i);
            if (Intrinsics.areEqual(list, list2)) {
                kg8.c("StickerViewPagerAdapter", 3, c.INSTANCE);
                return;
            }
            int size = list.size();
            int size2 = list2.size();
            this.d.set(i, CollectionsKt.toMutableList((Collection) list));
            boolean z = true;
            if (!((size == 0 && i == 0) || ((size == 1 && i == 1) || ((size2 == 0 && i == 0) || (size2 == 1 && i == 1))))) {
                z = false;
            }
            if (z) {
                kg8.c("StickerViewPagerAdapter", 3, new d(i));
                notifyItemChanged(i);
                return;
            }
            StickerAdapter stickerAdapter = (StickerAdapter) this.g.get(Integer.valueOf(i));
            if (stickerAdapter != null) {
                stickerAdapter.submitList(this.d.get(i));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.c("StickerViewPagerAdapter", 3, e.INSTANCE);
            }
        }
    }
}
