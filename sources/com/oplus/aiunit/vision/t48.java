package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.FontsAdapter;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData;
import com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FontSelector.kt */
/* loaded from: classes11.dex */
public final class t48 extends bu5 {
    public final ResourceManager i;
    public FontsAdapter j;

    /* compiled from: FontSelector.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<List<? extends DownloadItem>, Unit> {
        final /* synthetic */ t48 this$0;

        /* compiled from: FontSelector.kt */
        /* renamed from: com.oplus.aiunit.vision.t48$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C0470a extends Lambda implements Function3<View, Integer, FontViewData, Unit> {
            final /* synthetic */ t48 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0470a(t48 t48) {
                super(3);
                this.this$0 = t48;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num, FontViewData fontViewData) {
                invoke(view, num.intValue(), fontViewData);
                return Unit.INSTANCE;
            }

            public final void invoke(View view, int i, FontViewData fontViewData) {
                t48 t48;
                m03 m03;
                if (!(fontViewData == null || (m03 = (t48 = this.this$0).c) == null)) {
                    m03.t(t48.f7342a, fontViewData, i);
                }
                this.this$0.getClass();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t48 t48) {
            super(1);
            this.this$0 = t48;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends DownloadItem> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends DownloadItem> list) {
            Intrinsics.checkNotNullParameter(list, "fontItems");
            t48 t48 = this.this$0;
            FontsAdapter fontsAdapter = t48.j;
            if (fontsAdapter != null) {
                fontsAdapter.A(list);
                String str = t48.f;
                Intrinsics.checkNotNullParameter(str, "fontId");
                Iterator it = fontsAdapter.c.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(str, ((FontViewData) next).getResourceId())) {
                        fontsAdapter.B(i);
                    }
                    i = i2;
                }
                if (fontsAdapter.f == -1) {
                    fontsAdapter.B(0);
                }
                fontsAdapter.f15718a.post(new x4i(fontsAdapter, 9));
                m03 m03 = t48.c;
                if (m03 != null) {
                    m03.t(t48.f7342a, (FontViewData) list.get(fontsAdapter.f), fontsAdapter.f);
                }
                fontsAdapter.e = new C0470a(t48);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t48(boolean z, int i, ResourceManager resourceManager, PageType pageType) {
        super(z, i, pageType);
        Intrinsics.checkNotNullParameter(resourceManager, "resManager");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.i = resourceManager;
    }

    @Override // com.oplus.aiunit.vision.mv1
    public final void e() {
        FontsAdapter fontsAdapter = this.j;
        if (fontsAdapter != null) {
            fontsAdapter.d = null;
            fontsAdapter.e = null;
            fontsAdapter.c.clear();
        }
        this.j = null;
        this.c = null;
    }

    @Override // com.oplus.aiunit.vision.mv1
    public final void f() {
        this.i.fetchFontsData(new a(this));
    }

    @Override // com.oplus.aiunit.vision.bu5
    public final void j() {
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            FontsAdapter fontsAdapter = new FontsAdapter(recyclerView);
            this.j = fontsAdapter;
            recyclerView.setAdapter(fontsAdapter);
        }
    }
}
