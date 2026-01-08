package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.StylesAdapter;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData;
import com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: StyleSelector.kt */
/* loaded from: classes11.dex */
public final class jgl extends bu5 {
    public final ResourceManager i;
    public StylesAdapter j;

    /* compiled from: StyleSelector.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<List<? extends DownloadItem>, Unit> {
        final /* synthetic */ jgl this$0;

        /* compiled from: StyleSelector.kt */
        /* renamed from: com.oplus.aiunit.vision.jgl$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C0271a extends Lambda implements Function0<String> {
            final /* synthetic */ List<DownloadItem> $resourceItems;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0271a(List<? extends DownloadItem> list) {
                super(0);
                this.$resourceItems = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return dic.a(this.$resourceItems, new StringBuilder("initData: fetchStylesData callback triggered, count = "));
            }
        }

        /* compiled from: StyleSelector.kt */
        /* loaded from: classes11.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ StylesAdapter $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(StylesAdapter stylesAdapter) {
                super(0);
                this.$it = stylesAdapter;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "initData: data source set, selected position = " + this.$it.f;
            }
        }

        /* compiled from: StyleSelector.kt */
        /* loaded from: classes11.dex */
        public static final class c extends Lambda implements Function3<View, Integer, StyleViewData, Unit> {
            final /* synthetic */ jgl this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(jgl jgl) {
                super(3);
                this.this$0 = jgl;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num, StyleViewData styleViewData) {
                invoke(view, num.intValue(), styleViewData);
                return Unit.INSTANCE;
            }

            public final void invoke(View view, int i, StyleViewData styleViewData) {
                jgl jgl;
                m03 m03;
                if (!(styleViewData == null || (m03 = (jgl = this.this$0).c) == null)) {
                    m03.g(jgl.f7342a, styleViewData, i);
                }
                this.this$0.getClass();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jgl jgl) {
            super(1);
            this.this$0 = jgl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends DownloadItem> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends DownloadItem> list) {
            Intrinsics.checkNotNullParameter(list, "resourceItems");
            kg8.c("StyleSelector", 3, new C0271a(list));
            jgl jgl = this.this$0;
            StylesAdapter stylesAdapter = jgl.j;
            if (stylesAdapter != null) {
                stylesAdapter.A(list);
                String str = jgl.f;
                Intrinsics.checkNotNullParameter(str, "styleId");
                stylesAdapter.B(-1);
                Iterator it = stylesAdapter.c.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(str, ((StyleViewData) next).getResourceId())) {
                        stylesAdapter.B(i);
                    }
                    i = i2;
                }
                if (stylesAdapter.f == -1) {
                    stylesAdapter.B(0);
                }
                stylesAdapter.f15718a.post(new x4i(stylesAdapter, 9));
                kg8.c("StyleSelector", 3, new b(stylesAdapter));
                m03 m03 = jgl.c;
                if (m03 != null) {
                    m03.g(jgl.f7342a, (StyleViewData) list.get(stylesAdapter.f), stylesAdapter.f);
                }
                stylesAdapter.e = new c(jgl);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jgl(boolean z, int i, ResourceManager resourceManager, PageType pageType) {
        super(z, i, pageType);
        Intrinsics.checkNotNullParameter(resourceManager, "resManager");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.i = resourceManager;
    }

    @Override // com.oplus.aiunit.vision.mv1
    public final void e() {
        StylesAdapter stylesAdapter = this.j;
        if (stylesAdapter != null) {
            stylesAdapter.d = null;
            stylesAdapter.e = null;
            stylesAdapter.c.clear();
        }
        this.c = null;
    }

    @Override // com.oplus.aiunit.vision.mv1
    public final void f() {
        this.i.fetchStylesData(new a(this));
    }

    @Override // com.oplus.aiunit.vision.bu5
    public final void j() {
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            StylesAdapter stylesAdapter = new StylesAdapter(recyclerView);
            this.j = stylesAdapter;
            recyclerView.setAdapter(stylesAdapter);
        }
    }
}
