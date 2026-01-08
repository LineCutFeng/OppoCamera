package com.oplus.gallery.photo_page.ui.section.castingsection;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.lzj;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.t5a;
import com.oplus.aiunit.vision.vaf;
import com.oplus.aiunit.vision.waf;
import com.oplus.aiunit.vision.xpk;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.yn;
import com.oplus.gallery.framework.abilities.cast.CastType;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: PhotoCastingDeviceListAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", com.baidu.mapauto.auth.net.a.b, "b", "c", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoCastingDeviceListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCastingDeviceListAdapter.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,341:1\n1855#2,2:342\n*S KotlinDebug\n*F\n+ 1 PhotoCastingDeviceListAdapter.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListAdapter\n*L\n316#1:342,2\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoCastingDeviceListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14337a;
    public Function1<? super c, Unit> b;
    public List<c> c = new ArrayList();
    public int d = -1;
    public RecyclerView e;
    public RecyclerView.LayoutManager f;

    /* compiled from: PhotoCastingDeviceListAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class a extends DiffUtil.Callback {

        /* renamed from: a  reason: collision with root package name */
        public final List<c> f14338a;
        public final List<c> b;

        public a(List list, ArrayList arrayList) {
            this.f14338a = list;
            this.b = arrayList;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areContentsTheSame(int i, int i2) {
            return true;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areItemsTheSame(int i, int i2) {
            String str;
            c cVar;
            t5a t5a;
            c cVar2;
            t5a t5a2;
            String str2 = null;
            List<c> list = this.f14338a;
            if (list == null || (cVar2 = list.get(i)) == null || (t5a2 = cVar2.b) == null) {
                str = null;
            } else {
                str = t5a2.b();
            }
            List<c> list2 = this.b;
            if (!(list2 == null || (cVar = list2.get(i2)) == null || (t5a = cVar.b) == null)) {
                str2 = t5a.b();
            }
            return Intrinsics.areEqual(str, str2);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getNewListSize() {
            List<c> list = this.b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getOldListSize() {
            List<c> list = this.f14338a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
    }

    /* compiled from: PhotoCastingDeviceListAdapter.kt */
    @SourceDebugExtension({"SMAP\nPhotoCastingDeviceListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCastingDeviceListAdapter.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListAdapter$CastViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,341:1\n1#2:342\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int g = 0;

        /* renamed from: a  reason: collision with root package name */
        public final ImageView f14339a;
        public final LinearLayout b;
        public final TextView c;
        public final TextView d;
        public final TextView e;
        public final waf f = new waf(this, 0);

        /* compiled from: PhotoCastingDeviceListAdapter.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $infoLayoutWidth;
            final /* synthetic */ float $measureTextWidth;
            final /* synthetic */ int $recommendWidth;
            final /* synthetic */ c $viewData;
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar, int i, int i2, b bVar, float f) {
                super(0);
                this.$viewData = cVar;
                this.$infoLayoutWidth = i;
                this.$recommendWidth = i2;
                this.this$0 = bVar;
                this.$measureTextWidth = f;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "resetStateNameTextViewWidth " + this.$viewData.f14340a + " infoLayoutWidth=" + this.$infoLayoutWidth + " recommendWidth=" + this.$recommendWidth + " stateNameTextView.width=" + this.this$0.c.getWidth() + " measureTextWidth=" + this.$measureTextWidth;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View findViewById = view.findViewById(R$id.cast_list_item_img_tv);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.f14339a = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.cast_list_item_device_state_info_layout);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.b = (LinearLayout) findViewById2;
            View findViewById3 = view.findViewById(R$id.cast_list_item_state_name);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.c = (TextView) findViewById3;
            View findViewById4 = view.findViewById(R$id.cast_list_item_state_description);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.d = (TextView) findViewById4;
            View findViewById5 = view.findViewById(R$id.cast_list_item_state_recommend);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
            this.e = (TextView) findViewById5;
        }

        public final void D(c cVar) {
            int i;
            ViewGroup.LayoutParams layoutParams;
            Intrinsics.checkNotNullParameter(cVar, "viewData");
            TextView textView = this.c;
            float measureText = textView.getPaint().measureText(cVar.f14340a);
            int width = this.b.getWidth();
            int width2 = this.e.getWidth();
            int width3 = textView.getWidth();
            kg8.i("CastListAdapter", new a(cVar, width, width2, this, measureText), 2);
            if (width != 0) {
                if (cVar.h != width3 || cVar.i != width) {
                    if (((float) width) <= ((float) width2) + measureText) {
                        i = width - width2;
                    } else {
                        i = -2;
                    }
                    cVar.h = textView.getWidth();
                    cVar.i = width;
                    if (i != width3 && (layoutParams = textView.getLayoutParams()) != null) {
                        layoutParams.width = i;
                        textView.post(new xpk(3, this, layoutParams));
                    }
                }
            }
        }
    }

    /* compiled from: PhotoCastingDeviceListAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f14340a;
        public final t5a b;
        public String c = null;
        public float d = 1.0f;
        public float e = 1.0f;
        public float f = 1.0f;
        public boolean g = true;
        public int h;
        public int i;

        public c(String str, t5a t5a) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(t5a, "castDevice");
            this.f14340a = str;
            this.b = t5a;
        }

        public final boolean equals(Object obj) {
            boolean z;
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!Intrinsics.areEqual(cVar.f14340a, this.f14340a) || !Intrinsics.areEqual(cVar.b, this.b) || !Intrinsics.areEqual(cVar.c, this.c)) {
                return false;
            }
            if (cVar.d == this.d) {
                z = true;
            } else {
                z = false;
            }
            if (!z || cVar.g != this.g) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            int i;
            int hashCode = (this.b.hashCode() + (this.f14340a.hashCode() * 31)) * 31;
            String str = this.c;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            return Boolean.hashCode(this.g) + ym4.a(this.d, (hashCode + i) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ViewData(name=");
            sb.append(this.f14340a);
            sb.append(", castDevice=");
            sb.append(this.b);
            sb.append(", description=");
            sb.append(this.c);
            sb.append(", tvIconAlpha=");
            sb.append(this.d);
            sb.append(", nameTextViewAlpha=");
            sb.append(this.e);
            sb.append(", descriptionTextViewAlpha=");
            sb.append(this.f);
            sb.append(", clickable=");
            return lg2.c(sb, this.g, ')');
        }
    }

    public PhotoCastingDeviceListAdapter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14337a = context;
    }

    public final void A(RecyclerView.ViewHolder viewHolder, c cVar, String str) {
        b bVar;
        Unit unit;
        if (viewHolder instanceof b) {
            bVar = (b) viewHolder;
        } else {
            bVar = null;
        }
        if (bVar != null) {
            kg8.e("CastListAdapter", "resetViewHolder viewData=" + cVar + " from=" + str + " itemView.tag=" + bVar.itemView.getTag(), null);
            bVar.f14339a.setAlpha(cVar.d);
            CastType c2 = cVar.b.c();
            CastType castType = CastType.HEY_CAST_OAF;
            TextView textView = bVar.e;
            if (c2 != castType) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
            String str2 = cVar.f14340a;
            TextView textView2 = bVar.c;
            textView2.setText(str2);
            textView2.setAlpha(cVar.e);
            String str3 = cVar.c;
            TextView textView3 = bVar.d;
            if (str3 != null) {
                textView3.setText(str3);
                textView3.setAlpha(cVar.f);
                textView3.setVisibility(0);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                textView3.setVisibility(8);
            }
            bVar.itemView.post(new lzj(bVar, 6));
            bVar.D(cVar);
            if (cVar.g) {
                bVar.itemView.setOnClickListener(new vaf(0, this, cVar));
            } else {
                bVar.itemView.setOnClickListener(null);
            }
            bVar.itemView.setClickable(cVar.g);
            bVar.itemView.setTag(cVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<c> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.e = recyclerView;
        this.f = recyclerView.getLayoutManager();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        Intrinsics.checkNotNullParameter(list, "payloads");
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f14337a).inflate(R$layout.cast_list_item_layout, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        b bVar = new b(inflate);
        kg8.e("CastListAdapter", "onCreateViewHolder holder=" + bVar, null);
        bVar.itemView.addOnLayoutChangeListener(bVar.f);
        return bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        b bVar = null;
        kg8.e("CastListAdapter", "onViewRecycled holder=" + viewHolder, null);
        if (viewHolder instanceof b) {
            bVar = (b) viewHolder;
        }
        if (bVar != null) {
            bVar.itemView.removeOnLayoutChangeListener(bVar.f);
        }
        super.onViewRecycled(viewHolder);
    }

    public final void z(String str) {
        Integer num;
        int i;
        b bVar;
        c cVar;
        RecyclerView.LayoutManager layoutManager = this.f;
        if (layoutManager != null) {
            int a2 = qmi.a(layoutManager);
            int b2 = qmi.b(layoutManager);
            StringBuilder a3 = bl2.a("refreshViewHolders first=", a2, " last=", b2, " data?.size=");
            List<c> list = this.c;
            if (list != null) {
                num = Integer.valueOf(list.size());
            } else {
                num = null;
            }
            yn.c(a3, num, "CastListAdapter", null);
            if (a2 >= 0 && b2 >= 0) {
                List<c> list2 = this.c;
                if (list2 != null) {
                    i = list2.size();
                } else {
                    i = 0;
                }
                Iterator<Integer> it = new IntRange(a2, RangesKt.coerceAtMost(b2, i - 1)).iterator();
                while (it.hasNext()) {
                    int nextInt = ((IntIterator) it).nextInt();
                    RecyclerView recyclerView = this.e;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        recyclerView = null;
                    }
                    RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(nextInt);
                    if (findViewHolderForAdapterPosition instanceof b) {
                        bVar = (b) findViewHolderForAdapterPosition;
                    } else {
                        bVar = null;
                    }
                    kg8.e("CastListAdapter", "refreshViewHolders findViewHolderForAdapterPosition=" + findViewHolderForAdapterPosition, null);
                    if (bVar != null) {
                        List<c> list3 = this.c;
                        if (list3 != null) {
                            cVar = list3.get(nextInt);
                        } else {
                            cVar = null;
                        }
                        if (cVar != null) {
                            A(bVar, cVar, str);
                            kg8.e("CastListAdapter", "refreshViewHolders viewData=" + cVar, null);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        c cVar;
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        kg8.e("CastListAdapter", "onBindViewHolder holder=" + viewHolder + " position=" + i, null);
        List<c> list = this.c;
        if (list != null && (cVar = list.get(i)) != null) {
            A(viewHolder, cVar, "bind");
        }
    }
}
