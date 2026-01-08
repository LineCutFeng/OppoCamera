package com.oplus.gallery.explorepage.memories;

import android.app.Application;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.kdd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qvc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.vm0;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.graphics.GridDrawableType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MemoriesAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/explorepage/memories/MemoriesAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MemoriesAlbumSetViewModel extends AlbumSetViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13929a = LazyKt.lazy(new a(this));
    public final String b = "MemoriesAlbumSet";
    public final String c = "MemoriesAlbumSetLoad";
    public fu1<wmc, AlbumViewData> d = new fu1<>(new AlbumViewData[20], new obb[512], -1, -1, 32, 64, 16, new vei(-1, -1), new vei(-1, -1), new vei(-1, -1), -1);
    public final sue e;

    /* compiled from: MemoriesAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ MemoriesAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MemoriesAlbumSetViewModel memoriesAlbumSetViewModel) {
            super(0);
            this.this$0 = memoriesAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getStyle(StyleType.TYPE_THUMB_STYLE).getInt(StyleData.KEY_THUMB_SIZE_WIDTH, this.this$0.getContext().getResources().getDimensionPixelSize(R$dimen.memories_album_set_fragment_item_background_bitmap_size)));
        }
    }

    /* compiled from: MemoriesAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createThumbnailTask] coverItems is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        sue sue = new sue();
        sue.m(gtj.c("/Memories/MemoriesAlbumSet"));
        this.e = sue;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final String getAlbumsetTaskName() {
        return this.c;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.b;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final fu1<wmc, AlbumViewData> getReloadInfo() {
        return this.d;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla<fue> getSelectionModel() {
        return this.e;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "MemoriesAlbumSetViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final void onPrepareMediaSet(wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        wmc.s();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public final boolean selectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setReloadInfo(fu1<wmc, AlbumViewData> fu1) {
        Intrinsics.checkNotNullParameter(fu1, "<set-?>");
        this.d = fu1;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public final boolean unselectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: com.oplus.aiunit.vision.qvc */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final ax1 createThumbnailTask(wmc wmc, AlbumViewData albumViewData, StyleData styleData) {
        kdd kdd;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        if (wmc == null) {
            return null;
        }
        List<qlc> s = wmc.s();
        if (s != null) {
            Intrinsics.checkNotNull(s);
            int size = s.size();
            Lazy lazy = this.f13929a;
            if (size < 5) {
                qlc qlc = (qlc) CollectionsKt.firstOrNull((List<? extends Object>) s);
                if (qlc != null) {
                    int intValue = ((Number) lazy.getValue()).intValue();
                    qvc qvc = new qvc(getContext(), qlc, styleData);
                    qvc.m = true;
                    qvc.n = intValue;
                    kdd = qvc;
                } else {
                    kdd = null;
                }
            } else {
                List take = CollectionsKt.take(s, 5);
                vm0 thumbnailDispatcher = getThumbnailDispatcher();
                StyleData style = getStyle(StyleType.TYPE_MEMORIES_THUMB_STYLE);
                int intValue2 = ((Number) lazy.getValue()).intValue();
                iwh subDecodeSession = getSubDecodeSession();
                thumbnailDispatcher.getClass();
                Intrinsics.checkNotNullParameter(take, "mediaItemList");
                Intrinsics.checkNotNullParameter(style, "thumbStyle");
                Intrinsics.checkNotNullParameter(subDecodeSession, "subDecodeSession");
                kdd kdd2 = new kdd(thumbnailDispatcher.m, take, MapsKt.emptyMap(), style, GridDrawableType.FIVE_GRID, subDecodeSession);
                kdd2.p = true;
                kdd2.q = intValue2;
                kdd = kdd2;
            }
            if (kdd != null) {
                return kdd;
            }
        }
        kg8.H("MemoriesAlbumSetViewModel", 3, b.INSTANCE);
        return null;
    }
}
