package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.sla;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPreviewViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoPreviewViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPreviewViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/preview/PhotoPreviewViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,292:1\n1#2:293\n*E\n"})
/* loaded from: classes8.dex */
public final class atg extends lyg {
    public final PhotoViewModel c;
    public final MutableLiveData<Integer> d = new MutableLiveData<>();
    public final Lazy e = LazyKt.lazy(k.INSTANCE);
    public final Lazy f = LazyKt.lazy(f.INSTANCE);
    public final j g = new j(this);
    public final zsg h = new zsg(this, 0);

    /* compiled from: PhotoPreviewViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2076a;

        static {
            int[] iArr = new int[SelectLimitType.values().length];
            try {
                iArr[SelectLimitType.LIMIT_MAX_COUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectLimitType.LIMIT_MAX_SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectLimitType.LIMIT_SINGLE_IMAGE_SIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SelectLimitType.LIMIT_SINGLE_VIDEO_SIZE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SelectLimitType.LIMIT_MIN_VIDEO_DURATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SelectLimitType.LIMIT_MAX_OLIVE_DURATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f2076a = iArr;
        }
    }

    /* compiled from: PhotoPreviewViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $this_getItemSelectionPath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qlc qlc) {
            super(0);
            this.$this_getItemSelectionPath = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSelectionItemPath] mediaItem:" + this.$this_getItemSelectionPath + " toOriginalItem is null, so return null";
        }
    }

    /* compiled from: PhotoPreviewViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initSelectionModel] inputArguments.dataSource.selectionLimitConfig is null, can not setSelectLimitRules";
        }
    }

    /* compiled from: PhotoPreviewViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ fue $path;
        final /* synthetic */ boolean $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(fue fue, boolean z) {
            super(0);
            this.$path = fue;
            this.$this_apply = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isItemChecked] path:" + this.$path + " isItemSelected;" + this.$this_apply;
        }
    }

    /* compiled from: PhotoPreviewViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isItemChecked] mediaItem:" + this.$mediaItem + " path is null, can not check item";
        }
    }

    /* compiled from: PhotoPreviewViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<List<? extends SelectLimitType>> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends SelectLimitType> invoke() {
            return CollectionsKt.listOf((Object[]) new SelectLimitType[]{SelectLimitType.LIMIT_MAX_COUNT, SelectLimitType.LIMIT_MAX_SIZE, SelectLimitType.LIMIT_SINGLE_IMAGE_SIZE, SelectLimitType.LIMIT_SINGLE_VIDEO_SIZE, SelectLimitType.LIMIT_MIN_VIDEO_DURATION, SelectLimitType.LIMIT_MAX_OLIVE_DURATION});
        }
    }

    /* compiled from: PhotoPreviewViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ fue $path;
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, fue fue) {
            super(0);
            this.$position = i;
            this.$path = fue;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[selectItem] position:" + this.$position + " path:" + this.$path;
        }
    }

    /* compiled from: PhotoPreviewViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ atg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, atg atg) {
            super(0);
            this.$position = i;
            this.this$0 = atg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[selectItem] is error, position" + this.$position + " can not be selected, there are selected " + this.this$0.d + " items";
        }
    }

    /* compiled from: PhotoPreviewViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[selectOriginItem] position:"), this.$position, " path is null, can not select item");
        }
    }

    /* compiled from: PhotoPreviewViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j implements hbe<fue> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ atg f2077a;

        /* compiled from: PhotoPreviewViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $position;
            final /* synthetic */ boolean $selected;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, boolean z) {
                super(0);
                this.$position = i;
                this.$selected = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSelectItemChange] position:" + this.$position + " selected:" + this.$selected;
            }
        }

        public j(atg atg) {
            this.f2077a = atg;
        }

        @Override // com.oplus.aiunit.vision.hbe
        public final void onSelectItemChange(int i, boolean z) {
            kg8.i("PhotoPreviewViewModel", new a(i, z), 2);
            atg atg = this.f2077a;
            bd2.f(atg.d, Integer.valueOf(sla.a.b(atg.i(), 0, false, 3)));
        }

        @Override // com.oplus.aiunit.vision.hbe
        public final void onSelectItemsChange(Set<Integer> set, boolean z) {
            Intrinsics.checkNotNullParameter(set, "positions");
        }

        @Override // com.oplus.aiunit.vision.fbe
        public final void onSelectionChange(Object obj, NotifyState notifyState) {
            Intrinsics.checkNotNullParameter(notifyState, "state");
            kg8.i("PhotoPreviewViewModel", new dtg((fue) obj, notifyState), 2);
        }
    }

    /* compiled from: PhotoPreviewViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<sue> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final sue invoke() {
            return new sue();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public atg(PhotoViewModel photoViewModel) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.c = photoViewModel;
    }

    public static fue h(qlc qlc) {
        fue fue;
        qlc B = vlc.B(qlc);
        if (B != null && (fue = B.b) != null) {
            return fue;
        }
        kg8.u("PhotoPreviewViewModel", null, new b(qlc), 2);
        return null;
    }

    public static final String q(atg atg, int i2, String str) {
        String string = atg.c.getContext().getString(i2, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final sla<fue> i() {
        return (sla) this.e.getValue();
    }

    public final void j(int i2) {
        PhotoInputArgumentsViewModel.g gVar;
        sla<fue> i3 = i();
        i3.y(i2);
        i3.h(this.g);
        PhotoInputArgumentsViewModel.DataSource value = this.c.J().f.getValue();
        if (value == null || (gVar = value.i) == null) {
            kg8.u("PhotoPreviewViewModel", null, c.INSTANCE, 2);
            return;
        }
        sla<fue> i4 = i();
        Map createMapBuilder = MapsKt.createMapBuilder();
        createMapBuilder.put(SelectLimitType.LIMIT_MAX_COUNT, new btk((long) gVar.f14610a));
        createMapBuilder.put(SelectLimitType.LIMIT_MAX_SIZE, new btk(gVar.b));
        createMapBuilder.put(SelectLimitType.LIMIT_SINGLE_VIDEO_SIZE, new btk(gVar.d));
        createMapBuilder.put(SelectLimitType.LIMIT_SINGLE_IMAGE_SIZE, new btk(gVar.c));
        createMapBuilder.put(SelectLimitType.LIMIT_MIN_VIDEO_DURATION, new u0d(gVar.e));
        createMapBuilder.put(SelectLimitType.LIMIT_MAX_OLIVE_DURATION, new hhc(gVar.g));
        i4.u(MapsKt.build(createMapBuilder));
    }

    public final boolean m(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        fue h2 = h(qlc);
        if (h2 == null) {
            kg8.u("PhotoPreviewViewModel", null, new e(qlc), 2);
            return false;
        }
        boolean i2 = i().i(h2);
        kg8.i("PhotoPreviewViewModel", new d(h2, i2), 2);
        return i2;
    }

    public final boolean n() {
        Integer num;
        PhotoInputArgumentsViewModel.c value = this.c.J().n.getValue();
        if (value != null) {
            num = Integer.valueOf(value.D);
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void o(int i2, fue fue) {
        Pair pair;
        PhotoInputArgumentsViewModel.g gVar;
        String str;
        String string;
        kg8.c("PhotoPreviewViewModel", 3, new g(i2, fue));
        SelectLimitType o = i().o(fue);
        boolean contains = ((List) this.f.getValue()).contains(o);
        boolean z = true;
        PhotoViewModel photoViewModel = this.c;
        if (contains) {
            PhotoInputArgumentsViewModel.DataSource value = photoViewModel.J().f.getValue();
            Integer num = null;
            if (value != null && (gVar = value.i) != null) {
                switch (a.f2076a[o.ordinal()]) {
                    case 1:
                        str = photoViewModel.getContext().getString(R$string.base_select_max_count_limit_toast, Integer.valueOf(gVar.f14610a));
                        Intrinsics.checkNotNull(str);
                        pair = new Pair(Boolean.FALSE, str);
                        break;
                    case 2:
                        int i3 = R$string.base_select_max_size_limit_toast;
                        String A = com.oplus.gallery.standard_lib.file.utils.a.A(gVar.b, photoViewModel.getContext());
                        Intrinsics.checkNotNullExpressionValue(A, "getUnitValue(...)");
                        str = q(this, i3, A);
                        Intrinsics.checkNotNull(str);
                        pair = new Pair(Boolean.FALSE, str);
                        break;
                    case 3:
                        int i4 = R$string.base_select_image_size_limit_toast;
                        String A2 = com.oplus.gallery.standard_lib.file.utils.a.A(gVar.c, photoViewModel.getContext());
                        Intrinsics.checkNotNullExpressionValue(A2, "getUnitValue(...)");
                        str = q(this, i4, A2);
                        Intrinsics.checkNotNull(str);
                        pair = new Pair(Boolean.FALSE, str);
                        break;
                    case 4:
                        int i5 = R$string.base_select_video_size_limit_toast;
                        String A3 = com.oplus.gallery.standard_lib.file.utils.a.A(gVar.d, photoViewModel.getContext());
                        Intrinsics.checkNotNullExpressionValue(A3, "getUnitValue(...)");
                        str = q(this, i5, A3);
                        Intrinsics.checkNotNull(str);
                        pair = new Pair(Boolean.FALSE, str);
                        break;
                    case 5:
                        Integer valueOf = Integer.valueOf(gVar.f);
                        if (valueOf.intValue() == 0) {
                            z = false;
                        }
                        if (z) {
                            num = valueOf;
                        }
                        if (num == null || (string = photoViewModel.getContext().getString(num.intValue())) == null) {
                            str = photoViewModel.getContext().getString(R$string.base_select_min_video_duration_limit_toast, Integer.valueOf((int) (gVar.e / ((long) 1000))));
                            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                        } else {
                            str = string;
                        }
                        Intrinsics.checkNotNull(str);
                        pair = new Pair(Boolean.FALSE, str);
                        break;
                    case 6:
                        str = photoViewModel.getContext().getString(R$string.collage_only_support_live_photo_under_limited_seconds_v2);
                        Intrinsics.checkNotNull(str);
                        pair = new Pair(Boolean.FALSE, str);
                        break;
                    default:
                        kg8.i("PhotoPreviewViewModel", new ftg(o), 2);
                        pair = new Pair(Boolean.TRUE, "");
                        break;
                }
            } else {
                kg8.z("PhotoPreviewViewModel", null, etg.INSTANCE);
                pair = new Pair(Boolean.TRUE, "");
            }
        } else {
            i().n(i2, fue, true);
            pair = new Pair(Boolean.TRUE, "");
        }
        if (!((Boolean) pair.getFirst()).booleanValue()) {
            photoViewModel.S().N((String) pair.getSecond());
            kg8.c("PhotoPreviewViewModel", 3, new h(i2, this));
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        Unit unit;
        if (n()) {
            PhotoViewModel photoViewModel = this.c;
            PhotoInputArgumentsViewModel.DataSource value = photoViewModel.J().f.getValue();
            if (value != null) {
                j(value.h);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                photoViewModel.J().f.observeForever(this.h);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        if (n()) {
            i().w(this.g);
            this.c.J().f.removeObserver(this.h);
        }
    }

    public final void p(int i2, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        fue h2 = h(qlc);
        if (h2 == null) {
            kg8.s("PhotoPreviewViewModel", 3, null, new i(i2), 4);
        } else {
            o(i2, h2);
        }
    }
}
