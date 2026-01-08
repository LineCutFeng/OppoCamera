package com.oplus.gallery.videoeditorpage.video.business.caption.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecoration;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecorationItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecorationViewHolder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextDecorationAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/TextDecorationAdapter;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/BaseAdapter;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/TextDecorationItem;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/TextDecorationViewHolder;", "b", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTextDecorationAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDecorationAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/adapter/TextDecorationAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n1864#2,3:79\n*S KotlinDebug\n*F\n+ 1 TextDecorationAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/adapter/TextDecorationAdapter\n*L\n53#1:79,3\n*E\n"})
/* loaded from: classes11.dex */
public final class TextDecorationAdapter extends BaseAdapter<TextDecorationItem, TextDecorationViewHolder> {
    public final boolean g = true;

    /* compiled from: TextDecorationAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function2<ViewGroup, Integer, BaseAdapter.BaseVH<TextDecorationItem>> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        public final BaseAdapter.BaseVH<TextDecorationItem> invoke(ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            return new TextDecorationViewHolder(viewGroup);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ BaseAdapter.BaseVH<TextDecorationItem> invoke(ViewGroup viewGroup, Integer num) {
            return invoke(viewGroup, num.intValue());
        }
    }

    /* compiled from: TextDecorationAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class b extends BaseAdapter.DiffCallback<TextDecorationItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areContentsTheSame(int i, int i2) {
            if (((TextDecorationItem) this.f15719a.get(i)).getTextDecoration() == ((TextDecorationItem) this.b.get(i2)).getTextDecoration()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: TextDecorationAdapter.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15720a;

        static {
            int[] iArr = new int[TextDecoration.values().length];
            try {
                iArr[TextDecoration.ITALIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextDecoration.BOLD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextDecoration.UNDERLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TextDecoration.LINE_THROUGH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15720a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TextDecorationAdapter(RecyclerView recyclerView) {
        super(recyclerView, a.INSTANCE);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.d = new b();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter
    public final boolean z() {
        return this.g;
    }
}
