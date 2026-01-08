package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.oplus.aiunit.vision.ai0;
import com.oplus.aiunit.vision.bi0;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.c9e;
import com.oplus.aiunit.vision.jm1;
import com.oplus.aiunit.vision.thc;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView;
import com.oplus.gallery.albumsetpage.allalbum.ui.BaseFooterItemViewHolder;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.SubItemType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/ui/AlbumSetFooterItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/oplus/gallery/albumsetpage/albumset/entry/MediaAlbumViewData;", "Lcom/oplus/gallery/albumsetpage/allalbum/ui/BaseFooterItemViewHolder;", "", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseAlbumSetFooterViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumSetFooterViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/AlbumSetFooterItemAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,560:1\n1855#2,2:561\n*S KotlinDebug\n*F\n+ 1 BaseAlbumSetFooterViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/AlbumSetFooterItemAdapter\n*L\n480#1:561,2\n*E\n"})
/* loaded from: classes8.dex */
public final class AlbumSetFooterItemAdapter extends ListAdapter<MediaAlbumViewData, BaseFooterItemViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final int f13311a;
    public final c9e<AlbumViewData> b;
    public final Function3<SubItemType, Integer, AlbumViewData, Unit> c;
    public final StringBuilder d;

    /* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ StringBuilder $logSb;
        final /* synthetic */ AlbumSetFooterItemAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AlbumSetFooterItemAdapter albumSetFooterItemAdapter, StringBuilder sb) {
            super(0);
            this.this$0 = albumSetFooterItemAdapter;
            this.$logSb = sb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCurrentListChanged:type=" + this.this$0.f13311a + " ," + ((Object) this.$logSb);
        }
    }

    public AlbumSetFooterItemAdapter() {
        throw null;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AlbumSetFooterItemAdapter(int r3, com.oplus.aiunit.vision.gm1 r4) {
        /*
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "diffLog"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetFooterItemAdapter$1 r1 = new com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetFooterItemAdapter$1
            r1.<init>(r0)
            r2.<init>(r1)
            r2.f13311a = r3
            r2.b = r4
            r3 = 0
            r2.c = r3
            r2.d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetFooterItemAdapter.<init>(int, com.oplus.aiunit.vision.gm1):void");
    }

    public static void z(StringBuilder sb, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaAlbumViewData mediaAlbumViewData = (MediaAlbumViewData) it.next();
            sb.append("[" + mediaAlbumViewData + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + mediaAlbumViewData.getMediaEntry() + "]; ");
        }
    }

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return super.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        thc thc;
        BaseFooterItemViewHolder baseFooterItemViewHolder = (BaseFooterItemViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(baseFooterItemViewHolder, "holder");
        MediaAlbumViewData item = getItem(i);
        jm1.a("AlbumSetFooterItemAdapter", new ai0(this, i, item));
        int i2 = this.f13311a;
        if (item != null) {
            baseFooterItemViewHolder.getClass();
            thc = item.getMediaEntry();
        } else {
            thc = null;
        }
        MediaAlbumItemView mediaAlbumItemView = baseFooterItemViewHolder.f13316a;
        if (thc == null) {
            mediaAlbumItemView.setVisibility(8);
            return;
        }
        mediaAlbumItemView.setTag(item);
        mediaAlbumItemView.setItemDividerVisibility(item.isShowItemDivider());
        COUICardListHelper.setItemCardBackground(mediaAlbumItemView, item.getPositionInGroup());
        mediaAlbumItemView.a(item.getMediaEntry());
        Function3<SubItemType, Integer, AlbumViewData, Unit> function3 = this.c;
        if (function3 != null) {
            mediaAlbumItemView.setActionStatusIconClickListener(new View.OnClickListener(i, item) { // from class: com.oplus.aiunit.vision.pp1
                public final /* synthetic */ int b;
                public final /* synthetic */ MediaAlbumViewData c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = BaseFooterItemViewHolder.b;
                    Function3 function32 = Function3.this;
                    Intrinsics.checkNotNullParameter(function32, "$callback");
                    if (!e8k.g()) {
                        function32.invoke(SubItemType.StateView, Integer.valueOf(this.b), this.c);
                    }
                }
            });
        }
        c9e<AlbumViewData> c9e = this.b;
        if (c9e != null) {
            mediaAlbumItemView.setOnClickListener(new View.OnClickListener(i, item, i2) { // from class: com.oplus.aiunit.vision.qp1
                public final /* synthetic */ int b;
                public final /* synthetic */ MediaAlbumViewData c;
                public final /* synthetic */ int d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = BaseFooterItemViewHolder.b;
                    c9e c9e2 = c9e.this;
                    Intrinsics.checkNotNullParameter(c9e2, "$listener");
                    c9e2.o(this.b, this.d, view, this.c);
                }
            });
            mediaAlbumItemView.setOnLongClickListener(new View.OnLongClickListener(i, baseFooterItemViewHolder, item, i2) { // from class: com.oplus.aiunit.vision.rp1
                public final /* synthetic */ int b;
                public final /* synthetic */ BaseFooterItemViewHolder c;
                public final /* synthetic */ MediaAlbumViewData d;
                public final /* synthetic */ int e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = BaseFooterItemViewHolder.b;
                    c9e c9e2 = c9e.this;
                    Intrinsics.checkNotNullParameter(c9e2, "$listener");
                    BaseFooterItemViewHolder baseFooterItemViewHolder2 = this.c;
                    Intrinsics.checkNotNullParameter(baseFooterItemViewHolder2, "this$0");
                    c9e2.p0(this.b, this.e, baseFooterItemViewHolder2.f13316a, this.d);
                    return true;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        jm1.a("AlbumSetFooterItemAdapter", new bi0(this, i));
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MediaAlbumItemView mediaAlbumItemView = new MediaAlbumItemView(context, null, 0, 14, 0);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        mediaAlbumItemView.setMarginHorizontal(0);
        mediaAlbumItemView.setLayoutParams(layoutParams);
        return new BaseFooterItemViewHolder(mediaAlbumItemView);
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public final void onCurrentListChanged(List<MediaAlbumViewData> list, List<MediaAlbumViewData> list2) {
        Intrinsics.checkNotNullParameter(list, "previousList");
        Intrinsics.checkNotNullParameter(list2, "currentList");
        super.onCurrentListChanged(list, list2);
        if (bi8.S()) {
            StringBuilder sb = new StringBuilder();
            z(sb, list);
            sb.append("->");
            z(sb, list2);
            jm1.a("AlbumSetFooterItemAdapter", new a(this, sb));
        }
    }
}
