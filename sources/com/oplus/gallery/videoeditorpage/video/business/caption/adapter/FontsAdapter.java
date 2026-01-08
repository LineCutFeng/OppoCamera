package com.oplus.gallery.videoeditorpage.video.business.caption.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewHolder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FontsAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/FontsAdapter;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/BaseAdapter;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewData;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewHolder;", "b", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFontsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontsAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/adapter/FontsAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1864#2,3:102\n1864#2,3:105\n*S KotlinDebug\n*F\n+ 1 FontsAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/adapter/FontsAdapter\n*L\n46#1:102,3\n67#1:105,3\n*E\n"})
/* loaded from: classes11.dex */
public final class FontsAdapter extends BaseAdapter<FontViewData, FontViewHolder> {

    /* compiled from: FontsAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function2<ViewGroup, Integer, BaseAdapter.BaseVH<FontViewData>> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        public final BaseAdapter.BaseVH<FontViewData> invoke(ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            return new FontViewHolder(viewGroup);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ BaseAdapter.BaseVH<FontViewData> invoke(ViewGroup viewGroup, Integer num) {
            return invoke(viewGroup, num.intValue());
        }
    }

    /* compiled from: FontsAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class b extends BaseAdapter.DiffCallback<FontViewData> {
        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areContentsTheSame(int i, int i2) {
            FontViewData fontViewData = (FontViewData) this.f15719a.get(i);
            FontViewData fontViewData2 = (FontViewData) this.b.get(i2);
            if (!Intrinsics.areEqual(fontViewData.getIconUrl(), fontViewData2.getIconUrl()) || !Intrinsics.areEqual(fontViewData.getLocalPath(), fontViewData2.getLocalPath())) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FontsAdapter(RecyclerView recyclerView) {
        super(recyclerView, a.INSTANCE);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.d = new b();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter
    public final boolean z() {
        return false;
    }
}
