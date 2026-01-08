package com.oplus.gallery.photoeditor.editingvvm.sticker;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.c7a;
import com.oplus.aiunit.vision.cna;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hbl;
import com.oplus.aiunit.vision.hm5;
import com.oplus.aiunit.vision.iae;
import com.oplus.aiunit.vision.j42;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.mbe;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.o9l;
import com.oplus.aiunit.vision.oal;
import com.oplus.aiunit.vision.pal;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.qal;
import com.oplus.aiunit.vision.sal;
import com.oplus.aiunit.vision.tal;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.val;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.wal;
import com.oplus.aiunit.vision.xal;
import com.oplus.aiunit.vision.yal;
import com.oplus.aiunit.vision.zal;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerCategoryAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerViewPagerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: StickerSection.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/StickerSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/iae;", "Lcom/oplus/aiunit/vision/cna;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStickerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,726:1\n1#2:727\n1855#3,2:728\n*S KotlinDebug\n*F\n+ 1 StickerSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerSection\n*L\n253#1:728,2\n*E\n"})
/* loaded from: classes10.dex */
public final class StickerSection extends BaseEditingSection implements iae, cna {
    public static final doj T = new doj(StickerSection.class);
    public final e A;
    public final Lazy B;
    public boolean C;
    public Function1<? super Boolean, Unit> D;
    public gmd<Unit> E;
    public gmd<Unit> F;
    public gmd<Unit> G;
    public gmd<Unit> H;
    public final h O;
    public final i P;
    public final g Q;
    public final j R;
    public final f S;
    public EditorLinearListView q;
    public StickerCategoryAdapter r;
    public ViewPager2 s;
    public StickerSection$initViewPager$2 t;
    public StickerViewPagerAdapter u;
    public StickerView v;
    public qal w;
    public final Lazy x;
    public final Lazy y;
    public final a z;

    /* compiled from: StickerSection.kt */
    /* loaded from: classes10.dex */
    public static final class a implements iae {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ StickerSection f15011a;

        public a(StickerSection stickerSection) {
            this.f15011a = stickerSection;
        }

        @Override // com.oplus.aiunit.vision.iae
        public final void M(StickerAdapter.a aVar, boolean z) {
            Intrinsics.checkNotNullParameter(aVar, "block");
        }

        @Override // com.oplus.aiunit.vision.iae
        public final void W(StickerItem stickerItem, String str, Integer num) {
            Intrinsics.checkNotNullParameter(str, "type");
            StickerSection stickerSection = this.f15011a;
            stickerSection.x0();
            if (num != null) {
                int intValue = num.intValue();
                ViewPager2 viewPager2 = stickerSection.s;
                if (viewPager2 != null) {
                    viewPager2.setCurrentItem(intValue, false);
                }
            }
        }
    }

    /* compiled from: StickerSection.kt */
    @SourceDebugExtension({"SMAP\nStickerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerSection$categoryLayoutChangeListener$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,726:1\n1#2:727\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<View.OnLayoutChangeListener> {
        final /* synthetic */ StickerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(StickerSection stickerSection) {
            super(0);
            this.this$0 = stickerSection;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$1(StickerSection stickerSection, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Integer num;
            Integer num2;
            List<o9l> currentList;
            Intrinsics.checkNotNullParameter(stickerSection, "this$0");
            doj doj = StickerSection.T;
            GalleryLinearLayoutManager galleryLinearLayoutManager = (GalleryLinearLayoutManager) stickerSection.x.getValue();
            Integer num3 = null;
            if (galleryLinearLayoutManager != null) {
                num = (Integer) han.d(stickerSection.j, "StickerVM/FindVisibleSize", galleryLinearLayoutManager);
            } else {
                num = null;
            }
            StickerCategoryAdapter stickerCategoryAdapter = stickerSection.r;
            if (stickerCategoryAdapter == null || (currentList = stickerCategoryAdapter.getCurrentList()) == null) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(currentList.size());
            }
            GalleryLinearLayoutManager galleryLinearLayoutManager2 = (GalleryLinearLayoutManager) stickerSection.x.getValue();
            if (galleryLinearLayoutManager2 != null) {
                if (num2 != null) {
                    num3 = Integer.valueOf(num2.intValue() - 1);
                }
                galleryLinearLayoutManager2.setScrollHorizontalEnabled(!Intrinsics.areEqual(num, num3));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final View.OnLayoutChangeListener invoke() {
            return new val(this.this$0);
        }
    }

    /* compiled from: StickerSection.kt */
    @SourceDebugExtension({"SMAP\nStickerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerSection$categoryLayoutManager$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,726:1\n1#2:727\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<GalleryLinearLayoutManager> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GalleryLinearLayoutManager invoke() {
            Context context = this.$sectionBus.Y().getContext();
            if (context != null) {
                return new GalleryLinearLayoutManager(context);
            }
            return null;
        }
    }

    /* compiled from: StickerSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Float> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf((float) this.$sectionBus.Y().getResources().getDimensionPixelSize(R$dimen.pciture3d_editor_default_sticker_size));
        }
    }

    /* compiled from: StickerSection.kt */
    @SourceDebugExtension({"SMAP\nStickerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerSection$onStickerSaveListener$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,726:1\n29#2:727\n81#3:728\n*S KotlinDebug\n*F\n+ 1 StickerSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerSection$onStickerSaveListener$1\n*L\n168#1:727\n168#1:728\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class e implements mbe {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ StickerSection f15012a;

        public e(StickerSection stickerSection) {
            this.f15012a = stickerSection;
        }

        @Override // com.oplus.aiunit.vision.mbe
        public final List<String> a() {
            StickerView stickerView = this.f15012a.v;
            if (stickerView != null) {
                return stickerView.getAllTags();
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.mbe
        public final Boolean b() {
            StickerView stickerView = this.f15012a.v;
            if (stickerView != null) {
                return Boolean.valueOf(stickerView.isDirty());
            }
            return null;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, android.graphics.Bitmap] */
        @Override // com.oplus.aiunit.vision.mbe
        public final Bitmap c() {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            doj doj = StickerSection.T;
            StickerSection stickerSection = this.f15012a;
            mth mth = (mth) han.b(stickerSection.j, "PreviewVM/PreviewAnimationProperties");
            th = 0;
            if (mth == null) {
                return th;
            }
            RectF rectF = mth.h;
            Bitmap createBitmap = Bitmap.createBitmap((int) rectF.width(), (int) rectF.height(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
            Context context = stickerSection.h;
            if (context != null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(c7a.class);
                } else {
                    autoCloseable = th;
                }
                c7a c7a = (c7a) autoCloseable;
                if (c7a != null) {
                    try {
                        w52.I(createBitmap, c7a.j(), "onSaveOverlayBitmap ini colorSpace");
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(c7a, th);
                        }
                    }
                }
            }
            StickerView stickerView = stickerSection.v;
            if (stickerView != null) {
                return stickerView.y(createBitmap);
            }
            return th;
        }
    }

    /* compiled from: StickerSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.f, Unit> {
        final /* synthetic */ StickerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(StickerSection stickerSection) {
            super(1);
            this.this$0 = stickerSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.f fVar) {
            invoke(fVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "it");
            if (fVar instanceof f.a) {
                StickerView stickerView = this.this$0.v;
                if (stickerView != null) {
                    stickerView.invalidate();
                    return;
                }
                return;
            }
            kg8.e("StickerSection", "[previewRenderObserver] " + fVar, null);
        }
    }

    /* compiled from: StickerSection.kt */
    @SourceDebugExtension({"SMAP\nStickerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerSection$removeStickerViewObserver$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,726:1\n1#2:727\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ StickerSection this$0;

        /* compiled from: StickerSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[removeStickerViewObserver] remove StickerView";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(StickerSection stickerSection) {
            super(1);
            this.this$0 = stickerSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            kg8.c("StickerSection", 3, a.INSTANCE);
            StickerSection stickerSection = this.this$0;
            StickerView stickerView = stickerSection.v;
            if (stickerView != null) {
                stickerSection.u0(stickerView);
            }
        }
    }

    /* compiled from: StickerSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<hbl, Unit> {
        final /* synthetic */ StickerSection this$0;

        /* compiled from: StickerSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ hbl $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(hbl hbl) {
                super(0);
                this.$it = hbl;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "stickerObserver, id: " + this.$it.f5008a;
            }
        }

        /* compiled from: StickerSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15013a;

            static {
                int[] iArr = new int[StickerUiEventId.values().length];
                try {
                    iArr[StickerUiEventId.INIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StickerUiEventId.ENTER_ADD_STICKER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StickerUiEventId.EXIT_CUSTOM_STICKER_BIN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StickerUiEventId.UPDATE_VIEWPAGER_CURRENT_POS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StickerUiEventId.CREATE_STICKER_FOCUS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[StickerUiEventId.UPDATE_STICKER_MANAGE_STATE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f15013a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(StickerSection stickerSection) {
            super(1);
            this.this$0 = stickerSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(hbl hbl) {
            invoke(hbl);
            return Unit.INSTANCE;
        }

        public final void invoke(hbl hbl) {
            ViewPager2 viewPager2;
            Set<Map.Entry<Integer, ? extends List<StickerItem>>> entrySet;
            StickerView stickerView;
            Intrinsics.checkNotNullParameter(hbl, "it");
            kg8.c("StickerSection", 3, new a(hbl));
            Integer num = null;
            switch (b.f15013a[hbl.f5008a.ordinal()]) {
                case 1:
                    StickerSection stickerSection = this.this$0;
                    doj doj = StickerSection.T;
                    hbl hbl2 = (hbl) han.b(stickerSection.j, "StickerVM/UiState");
                    if (hbl2 != null) {
                        int i = hbl2.d;
                        List<List<StickerItem>> list = hbl2.b;
                        if (list != null) {
                            StickerViewPagerAdapter stickerViewPagerAdapter = stickerSection.u;
                            if (stickerViewPagerAdapter != null) {
                                Intrinsics.checkNotNullParameter(list, "<set-?>");
                                stickerViewPagerAdapter.d = list;
                            }
                            if (!(i == -1 || (viewPager2 = stickerSection.s) == null)) {
                                viewPager2.setCurrentItem(1, false);
                            }
                            StickerViewPagerAdapter stickerViewPagerAdapter2 = stickerSection.u;
                            if (stickerViewPagerAdapter2 != null) {
                                stickerViewPagerAdapter2.notifyDataSetChanged();
                            }
                        }
                        List<o9l> list2 = hbl2.c;
                        if (list2 != null) {
                            StickerCategoryAdapter stickerCategoryAdapter = stickerSection.r;
                            if (stickerCategoryAdapter != null) {
                                stickerCategoryAdapter.submitList(list2);
                            }
                            ViewPager2 viewPager22 = stickerSection.s;
                            if (viewPager22 != null) {
                                viewPager22.setOffscreenPageLimit(list2.size());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                case 2:
                    StickerSection stickerSection2 = this.this$0;
                    doj doj2 = StickerSection.T;
                    stickerSection2.getClass();
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(stickerSection2), tfj.i(Dispatchers.INSTANCE), null, new xal(stickerSection2, null), 2, null);
                    return;
                case 3:
                    StickerSection stickerSection3 = this.this$0;
                    doj doj3 = StickerSection.T;
                    stickerSection3.getClass();
                    return;
                case 4:
                    StickerSection stickerSection4 = this.this$0;
                    Map<Integer, ? extends List<StickerItem>> map = hbl.e;
                    doj doj4 = StickerSection.T;
                    stickerSection4.getClass();
                    if (map != null && (entrySet = map.entrySet()) != null) {
                        Iterator<T> it = entrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            if ((((Number) entry.getKey()).intValue() == 0 && ((List) entry.getValue()).size() == 0) || (((Number) entry.getKey()).intValue() == 1 && ((List) entry.getValue()).size() == 1)) {
                                stickerSection4.x0();
                            }
                            StickerViewPagerAdapter stickerViewPagerAdapter3 = stickerSection4.u;
                            if (stickerViewPagerAdapter3 != null) {
                                stickerViewPagerAdapter3.z(((Number) entry.getKey()).intValue(), (List) entry.getValue());
                            }
                        }
                        return;
                    }
                    return;
                case 5:
                    StickerSection stickerSection5 = this.this$0;
                    doj doj5 = StickerSection.T;
                    vpa vpa = stickerSection5.j;
                    Drawable drawable = hbl.g;
                    StickerItem stickerItem = hbl.f;
                    if (!(drawable == null || (stickerView = stickerSection5.v) == null)) {
                        Float f = (Float) han.d(vpa, "StickerVM/CalculateRealSize", Float.valueOf(((Number) stickerSection5.B.getValue()).floatValue()));
                        stickerView.setDefaultStickerSize(f != null ? f.floatValue() : 0.0f);
                        hm5 hm5 = (hm5) han.b(vpa, "PreviewVM/DisplayRectWrapper");
                        RectF rectF = hm5 != null ? hm5.f5135a : null;
                        stickerView.t();
                        if (stickerItem != null) {
                            num = Integer.valueOf(stickerItem.getId());
                        }
                        stickerView.E(drawable, String.valueOf(num), rectF);
                    }
                    if (stickerItem != null) {
                        han.e(vpa, "StickerVM/UpdateStickerRequestTime", stickerItem);
                        return;
                    }
                    return;
                case 6:
                    StickerSection stickerSection6 = this.this$0;
                    boolean z = hbl.i;
                    stickerSection6.C = z;
                    Function1<? super Boolean, Unit> function1 = stickerSection6.D;
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(z));
                        return;
                    }
                    return;
                default:
                    StringBuilder sb = new StringBuilder("[stickerObserver] do nothing. id: ");
                    sb.append(hbl.f5008a);
                    kg8.K("StickerSection", sb.toString(), null);
                    return;
            }
        }
    }

    /* compiled from: StickerSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<tal, Unit> {
        final /* synthetic */ StickerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(StickerSection stickerSection) {
            super(1);
            this.this$0 = stickerSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tal tal) {
            invoke(tal);
            return Unit.INSTANCE;
        }

        public final void invoke(tal tal) {
            Intrinsics.checkNotNullParameter(tal, "it");
            StickerViewPagerAdapter stickerViewPagerAdapter = this.this$0.u;
            if (stickerViewPagerAdapter != null) {
                sal sal = tal.f10265a;
                Intrinsics.checkNotNullParameter(sal, "stickerRecyclerViewConfig");
                stickerViewPagerAdapter.f = sal;
                if (tal.b) {
                    stickerViewPagerAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StickerSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Lazy lazy = LazyKt.lazy(new c(ala));
        GalleryLinearLayoutManager galleryLinearLayoutManager = (GalleryLinearLayoutManager) lazy.getValue();
        if (galleryLinearLayoutManager != null) {
            galleryLinearLayoutManager.setOrientation(0);
        }
        this.x = lazy;
        this.y = LazyKt.lazy(new b(this));
        this.z = new a(this);
        this.A = new e(this);
        this.B = LazyKt.lazy(new d(ala));
        this.O = new h(this);
        this.P = new i(this);
        this.Q = new g(this);
        this.R = new j(this);
        this.S = new f(this);
    }

    @Override // com.oplus.aiunit.vision.cna
    public final void E() {
        zal zal = (zal) han.b(this.j, "Sticker/StickerSelectionUiState");
        if (zal == null) {
            zal = new zal(null, null, null, 255);
        }
        zal.a(StickerSelectionBeanId.DELETE_RECENT_STICKERS);
        gmd<Unit> gmd = this.H;
        if (gmd != null) {
            gmd.a(zal);
        }
    }

    @Override // com.oplus.aiunit.vision.iae
    public final void M(StickerAdapter.a aVar, boolean z) {
        Intrinsics.checkNotNullParameter(aVar, "block");
        this.C = z;
        this.D = aVar;
        gmd<Unit> gmd = this.E;
        if (gmd != null) {
            gmd.a(new hbl(StickerUiEventId.UPDATE_STICKER_MANAGE_STATE, 0, null, null, z, 254));
        }
    }

    @Override // com.oplus.aiunit.vision.cna
    public final void P(boolean z) {
        zal zal = (zal) han.b(this.j, "Sticker/StickerSelectionUiState");
        if (zal == null) {
            zal = new zal(null, null, null, 255);
        }
        zal.a(StickerSelectionBeanId.CLICK_RECENT_SELECT_ALL);
        zal.e = z;
        gmd<Unit> gmd = this.H;
        if (gmd != null) {
            gmd.a(zal);
        }
    }

    @Override // com.oplus.aiunit.vision.cna
    public final void U(oal oal) {
        Intrinsics.checkNotNullParameter(oal, Constants.METHOD_CALLBACK);
        oal.invoke((oal) ((zal) han.b(this.j, "Sticker/StickerSelectionUiState")));
    }

    @Override // com.oplus.aiunit.vision.iae
    public final void W(StickerItem stickerItem, String str, Integer num) {
        Stack<EditableDrawable> drawableStack;
        zal zal;
        Intrinsics.checkNotNullParameter(str, "type");
        Unit unit = null;
        boolean z = false;
        switch (str.hashCode()) {
            case -2099521352:
                if (str.equals("enter_add_sticker")) {
                    gmd<Unit> gmd = this.E;
                    if (gmd != null) {
                        gmd.a(new hbl(StickerUiEventId.ENTER_ADD_STICKER, 0, null, null, false, 510));
                        return;
                    }
                    return;
                }
                break;
            case -1649648983:
                if (str.equals("delete_sticker")) {
                    if (!e8k.g()) {
                        if (stickerItem != null) {
                            ViewPager2 viewPager2 = this.s;
                            if (viewPager2 != null && viewPager2.getCurrentItem() == 1) {
                                z = true;
                            }
                            if (z) {
                                zal = new zal(null, null, null, 255);
                                zal.a(StickerSelectionBeanId.DELETE_CUSTOM_STICKER);
                                zal.d = stickerItem;
                            } else {
                                zal = new zal(null, null, null, 255);
                                zal.a(StickerSelectionBeanId.DELETE_RECENT_STICKER);
                                zal.d = stickerItem;
                            }
                            gmd<Unit> gmd2 = this.H;
                            if (gmd2 != null) {
                                unit = gmd2.a(zal);
                            }
                        }
                        if (unit == null) {
                            kg8.H("StickerSection", 3, wal.INSTANCE);
                            return;
                        }
                        return;
                    }
                    return;
                }
                break;
            case 50511102:
                if (str.equals("category")) {
                    return;
                }
                break;
            case 1868519096:
                if (str.equals("exit_manage_state")) {
                    x0();
                    return;
                }
                break;
        }
        if (stickerItem == null) {
            return;
        }
        if (stickerItem.getId() == 1) {
            Context context = this.c.Y().getContext();
            if (context != null) {
                Intrinsics.checkNotNull(context);
                if (context instanceof Activity) {
                    if (this.w == null) {
                        this.w = new qal(context, LifecycleOwnerKt.getLifecycleScope(this), this);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    sal sal = (sal) han.d(this.j, "StickerVM/UpdateRecycleViewConfig", Integer.valueOf(y0()));
                    if (sal == null) {
                        sal = new sal(0);
                    }
                    qal qal = this.w;
                    if (qal != null) {
                        Intrinsics.checkNotNullParameter(sal, "stickerRecyclerViewConfig");
                        qal.g = sal;
                        COUIRecyclerView cOUIRecyclerView = qal.r;
                        if (cOUIRecyclerView != null) {
                            qal.d(cOUIRecyclerView.getWidth());
                        }
                    }
                    qal qal2 = this.w;
                    if (qal2 != null) {
                        qal2.show();
                        return;
                    }
                    return;
                }
                kg8.K("StickerSection", "enterStickerRecycleBin can not show stickerRecycleDialog!", null);
            }
        } else if (Intrinsics.areEqual(stickerItem.getName(), "sticker-enter-custom")) {
            x0();
            gmd<Unit> gmd3 = this.E;
            if (gmd3 != null) {
                gmd3.a(new hbl(StickerUiEventId.ENTER_ADD_STICKER, 0, null, null, false, 510));
            }
        } else {
            StickerView stickerView = this.v;
            if (!(stickerView == null || (drawableStack = stickerView.getDrawableStack()) == null || drawableStack.size() != 10)) {
                z = true;
            }
            if (z) {
                gmd<Unit> gmd4 = this.E;
                if (gmd4 != null) {
                    gmd4.a(new hbl(StickerUiEventId.CLICK_STICKER_ITEM, 0, null, null, false, 510));
                    return;
                }
                return;
            }
            gmd<Unit> gmd5 = this.E;
            if (gmd5 != null) {
                gmd5.a(new hbl(StickerUiEventId.CREATE_STICKER_FOCUS, 0, stickerItem, null, false, 478));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.cna
    public final void X(int i2) {
        zal zal = (zal) han.b(this.j, "Sticker/StickerSelectionUiState");
        if (zal == null) {
            zal = new zal(null, null, null, 255);
        }
        zal.a(StickerSelectionBeanId.CLICK_RECENT_STICKER_SINGLE);
        zal.f = i2;
        gmd<Unit> gmd = this.H;
        if (gmd != null) {
            gmd.a(zal);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        ViewGroup.LayoutParams layoutParams;
        boolean z;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        if (pd6.f8441a.b()) {
            AppUiResponder.b bVar = pd6.f8441a;
            ViewPager2 viewPager2 = this.s;
            if (viewPager2 != null) {
                layoutParams = viewPager2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            ala<EditingFragment, EditingVM> ala = this.c;
            int dimensionPixelOffset = ala.Y().getResources().getDimensionPixelOffset(R$dimen.picture3d_sticker_container_bar_height);
            if (kw6.t(bVar)) {
                dimensionPixelOffset = ala.Y().getResources().getDimensionPixelOffset(R$dimen.picture3d_sticker_bottom_container_bar_height_landscape);
            }
            if (layoutParams == null || layoutParams.height != dimensionPixelOffset) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                if (layoutParams != null) {
                    layoutParams.height = dimensionPixelOffset;
                }
                ViewPager2 viewPager22 = this.s;
                if (viewPager22 != null) {
                    viewPager22.setLayoutParams(layoutParams);
                }
            }
            gmd<Unit> gmd = this.F;
            if (gmd != null) {
                gmd.a(Integer.valueOf(y0()), Boolean.TRUE);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_sticker_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_gl_action_bar_menu_items_default_top_margin;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        StickerViewPagerAdapter stickerViewPagerAdapter;
        super.onCreate();
        vpa vpa = this.j;
        this.F = han.h(vpa, "StickerVM/UpdateRecycleViewConfig", this.P);
        ala<EditingFragment, EditingVM> ala = this.c;
        View e2 = ala.e();
        int i2 = R$id.title_bar_container;
        e2.findViewById(i2).setBackgroundResource(R$color.picture3d_editor_title_bar_background);
        EditorLinearListView editorLinearListView = (EditorLinearListView) ala.e().findViewById(R$id.sticker_category_list);
        this.q = editorLinearListView;
        if (editorLinearListView != null) {
            editorLinearListView.setVisibility(0);
            editorLinearListView.setItemChangeAnimationEnable(true);
            editorLinearListView.setOrientation(0);
            StickerCategoryAdapter stickerCategoryAdapter = new StickerCategoryAdapter();
            stickerCategoryAdapter.b = this.z;
            this.r = stickerCategoryAdapter;
            editorLinearListView.setLayoutManager((GalleryLinearLayoutManager) this.x.getValue());
            editorLinearListView.setAdapter(this.r);
            editorLinearListView.addOnLayoutChangeListener((View.OnLayoutChangeListener) this.y.getValue());
        }
        View inflate = n0().inflate(R$layout.picture3d_editor_sticker_view_pager_container_layout, (ViewGroup) ala.e().findViewById(R$id.photo_editor_ui_framework), false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        ViewPager2 viewPager2 = (ViewPager2) inflate;
        this.s = viewPager2;
        if (viewPager2 != null) {
            ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).addRule(2, i2);
            }
        }
        Context context = ala.Y().getContext();
        if (context != null) {
            stickerViewPagerAdapter = new StickerViewPagerAdapter(context, this, LifecycleOwnerKt.getLifecycleScope(this));
        } else {
            stickerViewPagerAdapter = null;
        }
        Intrinsics.checkNotNull(stickerViewPagerAdapter, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerViewPagerAdapter");
        this.u = stickerViewPagerAdapter;
        ViewPager2 viewPager22 = this.s;
        if (viewPager22 != null) {
            viewPager22.setAdapter(stickerViewPagerAdapter);
        }
        StickerSection$initViewPager$2 stickerSection$initViewPager$2 = new StickerSection$initViewPager$2(this);
        this.t = stickerSection$initViewPager$2;
        ViewPager2 viewPager23 = this.s;
        if (viewPager23 != null) {
            Intrinsics.checkNotNull(stickerSection$initViewPager$2, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback");
            viewPager23.registerOnPageChangeCallback(stickerSection$initViewPager$2);
        }
        gmd<Unit> gmd = this.F;
        if (gmd != null) {
            gmd.a(Integer.valueOf(y0()), Boolean.FALSE);
        }
        ViewPager2 viewPager24 = this.s;
        if (viewPager24 != null) {
            viewPager24.setBackgroundResource(R$color.picture3d_editor_watermark_title_bar_bg_color);
        }
        Context context2 = ala.Y().getContext();
        if (context2 == null) {
            kg8.o("StickerSection", "[initStickerView] can't init stickerView context from fragment is null", null);
        } else {
            StickerView stickerView = new StickerView(context2, ((Number) this.B.getValue()).floatValue());
            this.v = stickerView;
            stickerView.setForceDarkAllowed(false);
            stickerView.setAnimationProperties(i0());
            stickerView.setOnInvalid(new yal(this));
            j42 j42 = (j42) han.d(vpa, "StickerVM/CreateBitmapIconPack", new Object[0]);
            if (j42 != null) {
                stickerView.setDelIcon(j42.a());
                stickerView.setRotateIcon(j42.b());
                stickerView.setStretchIcon(j42.c());
                stickerView.setOpIconWidth((float) j42.a().getIntrinsicWidth());
                stickerView.D();
            }
        }
        StickerView stickerView2 = this.v;
        if (stickerView2 != null) {
            f0(stickerView2, ala.e().findViewById(R$id.compare_button));
        }
        ViewPager2 viewPager25 = this.s;
        if (viewPager25 != null) {
            f0(viewPager25, ala.e());
        }
        this.E = han.h(vpa, "StickerVM/UiState", this.O);
        this.H = han.h(vpa, "Sticker/StickerSelectionUiState", this.R);
        han.l(vpa, "PreviewVM/PreviewRenderState", this.S);
        this.G = han.h(vpa, "StickerVM/RemoveStickerView", this.Q);
        gmd<Unit> gmd2 = this.E;
        if (gmd2 != null) {
            gmd2.a(new hbl(StickerUiEventId.INIT, 0, null, null, false, 510));
        }
        han.e(vpa, "StickerVM/SetStickerSaveListener", this.A);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        qal qal;
        ViewPager2 viewPager2;
        this.c.e().findViewById(R$id.title_bar_container).setBackgroundResource(17170445);
        gmd<Unit> gmd = this.E;
        vpa vpa = this.j;
        han.q(vpa, "StickerVM/UiState", gmd, this.O);
        han.q(vpa, "StickerVM/UpdateRecycleViewConfig", this.F, this.P);
        han.q(vpa, "Sticker/StickerSelectionUiState", this.H, this.R);
        vpa.h("PreviewVM/PreviewRenderState", this.S);
        StickerSection$initViewPager$2 stickerSection$initViewPager$2 = this.t;
        if (!(stickerSection$initViewPager$2 == null || (viewPager2 = this.s) == null)) {
            viewPager2.unregisterOnPageChangeCallback(stickerSection$initViewPager$2);
        }
        EditorLinearListView editorLinearListView = this.q;
        if (editorLinearListView != null) {
            editorLinearListView.removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.y.getValue());
            StickerCategoryAdapter stickerCategoryAdapter = this.r;
            if (stickerCategoryAdapter != null) {
                stickerCategoryAdapter.b = null;
            }
            editorLinearListView.setVisibility(8);
        }
        gmd<Unit> gmd2 = this.G;
        boolean z = false;
        if (gmd2 != null) {
            gmd2.a(new Object[0]);
        }
        ViewPager2 viewPager22 = this.s;
        if (viewPager22 != null) {
            u0(viewPager22);
        }
        qal qal2 = this.w;
        if (qal2 != null && qal2.isShowing()) {
            z = true;
        }
        if (z && (qal = this.w) != null) {
            qal.dismiss();
        }
        StickerView stickerView = this.v;
        if (stickerView != null) {
            stickerView.setSimpleGestureListener(null);
        }
        EditorLinearListView editorLinearListView2 = this.q;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setVisibility(8);
        }
        han.q(vpa, "StickerVM/RemoveStickerView", this.G, this.Q);
        super.onDestroy();
    }

    @Override // com.oplus.aiunit.vision.cna
    public final void q() {
        gmd<Unit> gmd = this.H;
        if (gmd != null) {
            gmd.a(new zal(StickerSelectionBeanId.RECENT_STICKER_ITEMS, null, null, 254));
        }
    }

    @Override // com.oplus.aiunit.vision.cna
    public final void t(pal pal) {
        Intrinsics.checkNotNullParameter(pal, Constants.METHOD_CALLBACK);
        pal.invoke((pal) ((zal) han.b(this.j, "Sticker/StickerSelectionUiState")));
    }

    @Override // com.oplus.aiunit.vision.cna
    public final void v() {
        zal zal = (zal) han.b(this.j, "Sticker/StickerSelectionUiState");
        if (zal == null) {
            zal = new zal(null, null, null, 255);
        }
        zal.a(StickerSelectionBeanId.CLEAR_RECENT_SELECT_STATE);
        gmd<Unit> gmd = this.H;
        if (gmd != null) {
            gmd.a(zal);
        }
    }

    public final void x0() {
        gmd<Unit> gmd;
        if (this.C && (gmd = this.E) != null) {
            gmd.a(new hbl(StickerUiEventId.UPDATE_STICKER_MANAGE_STATE, 0, null, null, false, 254));
        }
    }

    public final int y0() {
        return this.c.Y().k().f14055a.f14056a.intValue();
    }

    /* compiled from: StickerSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<zal, Unit> {
        final /* synthetic */ StickerSection this$0;

        /* compiled from: StickerSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15015a;

            static {
                int[] iArr = new int[StickerSelectionBeanId.values().length];
                try {
                    iArr[StickerSelectionBeanId.CUSTOM_STICKER_ITEMS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StickerSelectionBeanId.RECENT_STICKER_ITEMS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f15015a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(StickerSection stickerSection) {
            super(1);
            this.this$0 = stickerSection;
        }

        public final void invoke(zal zal) {
            qal qal;
            Intrinsics.checkNotNullParameter(zal, "it");
            int i = a.f15015a[zal.f12912a.ordinal()];
            if (i == 1) {
                StickerSection stickerSection = this.this$0;
                doj doj = StickerSection.T;
                stickerSection.getClass();
            } else if (i == 2 && (qal = this.this$0.w) != null) {
                StickerManagementAdapter stickerManagementAdapter = qal.s;
                if (stickerManagementAdapter != null) {
                    stickerManagementAdapter.submitList(zal.b);
                }
                qal.y.U(new oal(qal));
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zal zal) {
            invoke(zal);
            return Unit.INSTANCE;
        }
    }
}
