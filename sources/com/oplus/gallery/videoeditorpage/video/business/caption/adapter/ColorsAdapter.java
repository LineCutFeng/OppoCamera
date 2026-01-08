package com.oplus.gallery.videoeditorpage.video.business.caption.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.ColorItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.ColorViewHolder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ColorsAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/ColorsAdapter;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/BaseAdapter;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/ColorItem;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/ColorViewHolder;", "b", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nColorsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorsAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/adapter/ColorsAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1864#2,3:122\n*S KotlinDebug\n*F\n+ 1 ColorsAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/adapter/ColorsAdapter\n*L\n50#1:122,3\n*E\n"})
/* loaded from: classes11.dex */
public final class ColorsAdapter extends BaseAdapter<ColorItem, ColorViewHolder> {
    public final RecyclerView g;

    /* compiled from: ColorsAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function2<ViewGroup, Integer, BaseAdapter.BaseVH<ColorItem>> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        public final BaseAdapter.BaseVH<ColorItem> invoke(ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            return new ColorViewHolder(viewGroup);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ BaseAdapter.BaseVH<ColorItem> invoke(ViewGroup viewGroup, Integer num) {
            return invoke(viewGroup, num.intValue());
        }
    }

    /* compiled from: ColorsAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class b extends BaseAdapter.DiffCallback<ColorItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areContentsTheSame(int i, int i2) {
            return Intrinsics.areEqual(((ColorItem) this.f15719a.get(i)).getColor(), ((ColorItem) this.b.get(i2)).getColor());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ColorsAdapter(RecyclerView recyclerView) {
        super(recyclerView, a.INSTANCE);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.g = recyclerView;
        this.d = new b();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter
    public final boolean z() {
        return false;
    }
}
