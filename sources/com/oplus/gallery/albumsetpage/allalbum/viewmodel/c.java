package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseFooterAlbumSetViewModel.kt */
@SourceDebugExtension({"SMAP\nBaseFooterAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFooterAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/BaseFooterAlbumSetViewModel$refresh$task$1$onRunning$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,296:1\n1549#2:297\n1620#2,3:298\n*S KotlinDebug\n*F\n+ 1 BaseFooterAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/BaseFooterAlbumSetViewModel$refresh$task$1$onRunning$2\n*L\n174#1:297\n174#1:298,3\n*E\n"})
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0 {
    final /* synthetic */ BaseFooterAlbumSetViewModel<com.oplus.gallery.framework.abilities.data.model.a<wmc>> this$0;

    /* compiled from: BaseFooterAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<wmc> $albumList;
        final /* synthetic */ List<MediaAlbumViewData> $albumViewDataList;
        final /* synthetic */ int $count;
        final /* synthetic */ BaseFooterAlbumSetViewModel<com.oplus.gallery.framework.abilities.data.model.a<wmc>> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.wmc> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseFooterAlbumSetViewModel<com.oplus.gallery.framework.abilities.data.model.a<wmc>> baseFooterAlbumSetViewModel, int i, List<? extends wmc> list, List<MediaAlbumViewData> list2) {
            super(0);
            this.this$0 = baseFooterAlbumSetViewModel;
            this.$count = i;
            this.$albumList = list;
            this.$albumViewDataList = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("refresh,onRunning model=");
            sb.append(this.this$0.getModel());
            sb.append(" model.count:");
            sb.append(this.$count);
            sb.append("==(");
            nd5.a(this.$albumList, sb, "->");
            sb.append(this.$albumViewDataList.size());
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(BaseFooterAlbumSetViewModel<com.oplus.gallery.framework.abilities.data.model.a<wmc>> baseFooterAlbumSetViewModel) {
        super(0);
        this.this$0 = baseFooterAlbumSetViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Void invoke() {
        List<wmc> list;
        com.oplus.gallery.framework.abilities.data.model.a<wmc> model = this.this$0.getModel();
        if (model != null) {
            model.reload();
        }
        com.oplus.gallery.framework.abilities.data.model.a<wmc> model2 = this.this$0.getModel();
        int count = model2 != null ? model2.getCount() : 0;
        com.oplus.gallery.framework.abilities.data.model.a<wmc> model3 = this.this$0.getModel();
        if (model3 == null || (list = model3.getItems(0, count)) == null) {
            list = CollectionsKt.emptyList();
        }
        List<wmc> list2 = list;
        BaseFooterAlbumSetViewModel<com.oplus.gallery.framework.abilities.data.model.a<wmc>> baseFooterAlbumSetViewModel = this.this$0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (wmc wmc : list2) {
            arrayList.add(baseFooterAlbumSetViewModel.onCreateViewData(wmc));
        }
        this.this$0.postAlbumViewData(arrayList);
        ((BaseFooterAlbumSetViewModel) this.this$0).isContentChange = false;
        kg8.c(this.this$0.getTag(), 3, new a(this.this$0, count, list, arrayList));
        return null;
    }
}
