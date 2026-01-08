package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MyAlbumsViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nMyAlbumsViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumsViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewdata/MyAlbumsViewDataBinding$setLiveDataObserver$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,468:1\n262#2,2:469\n*S KotlinDebug\n*F\n+ 1 MyAlbumsViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewdata/MyAlbumsViewDataBinding$setLiveDataObserver$1\n*L\n336#1:469,2\n*E\n"})
/* loaded from: classes8.dex */
public final class igd extends Lambda implements Function1<ListViewModel<wmc, AlbumViewData>.a, Unit> {
    final /* synthetic */ xfd this$0;

    /* compiled from: MyAlbumsViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setLiveDataObserver data is not reloaded";
        }
    }

    /* compiled from: MyAlbumsViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ListViewModel<wmc, AlbumViewData>.a $activeDataInfo;
        final /* synthetic */ Integer $lastTotalCount;
        final /* synthetic */ int $totalCount;
        final /* synthetic */ xfd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Integer num, int i, xfd xfd, ListViewModel<wmc, AlbumViewData>.a aVar) {
            super(0);
            this.$lastTotalCount = num;
            this.$totalCount = i;
            this.this$0 = xfd;
            this.$activeDataInfo = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setLiveDataObserver.totalCount:" + this.$lastTotalCount + "->" + this.$totalCount + " first=" + this.this$0.o + FileHighlighter.PARAMS_DIVIDER + this.$activeDataInfo.b;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public igd(xfd xfd) {
        super(1);
        this.this$0 = xfd;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ListViewModel<wmc, AlbumViewData>.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:79:0x00f7, code lost:
        r10.p = r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<com.oplus.aiunit.vision.wmc, com.oplus.gallery.basebiz.uikit.AlbumViewData>.a r10) {
        /*
        // Method dump skipped, instructions count: 265
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.igd.invoke(com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$a):void");
    }
}
