package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photopager.PhotoPager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: DetailOverlayManger.kt */
@SourceDebugExtension({"SMAP\nDetailOverlayManger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailOverlayManger.kt\ncom/oplus/gallery/photo_page/ui/section/details/overlay/DetailOverlayManger\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,341:1\n127#2:342\n1855#3,2:343\n1855#3,2:345\n1855#3,2:347\n1855#3,2:349\n1045#3:351\n*S KotlinDebug\n*F\n+ 1 DetailOverlayManger.kt\ncom/oplus/gallery/photo_page/ui/section/details/overlay/DetailOverlayManger\n*L\n39#1:342\n129#1:343,2\n133#1:345,2\n261#1:347,2\n274#1:349,2\n284#1:351\n*E\n"})
/* loaded from: classes9.dex */
public final class re5 {
    public static final IntRange h = new IntRange(0, -1);

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f9392a;
    public final Lazy b = LazyKt.lazy(new f(this));
    public List<Integer> c = new ArrayList();
    public final Lazy d = LazyKt.lazy(new e(this));
    public final Lazy e = LazyKt.lazy(d.INSTANCE);
    public final Lazy f = LazyKt.lazy(new h(this));
    public final g g = new g();

    /* compiled from: DetailOverlayManger.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes9.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a LOW = new a("LOW", 0);
        public static final a MEDIUM = new a("MEDIUM", 1);
        public static final a HIGH = new a("HIGH", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{LOW, MEDIUM, HIGH};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: DetailOverlayManger.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[findOverlayByPosition] slot#"), this.$slot, ". should be only one PhotoDetailsOverlay, check code now !");
        }
    }

    /* compiled from: DetailOverlayManger.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[findOverlayBySlot] is null. slot = " + this.$slot;
        }
    }

    /* compiled from: DetailOverlayManger.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<pe5> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final pe5 invoke() {
            return new pe5(0);
        }
    }

    /* compiled from: DetailOverlayManger.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<j9c> {
        final /* synthetic */ re5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(re5 re5) {
            super(0);
            this.this$0 = re5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j9c invoke() {
            re5 re5 = this.this$0;
            IntRange intRange = re5.h;
            return new j9c(e7j.j(re5.f9392a.B0().H()));
        }
    }

    /* compiled from: DetailOverlayManger.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<une<lpf>> {
        final /* synthetic */ re5 this$0;

        /* compiled from: DetailOverlayManger.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<lpf> {
            final /* synthetic */ re5 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(re5 re5) {
                super(0);
                this.this$0 = re5;
            }

            @Override // kotlin.jvm.functions.Function0
            public final lpf invoke() {
                re5 re5 = this.this$0;
                return new lpf(re5.f9392a, (pe5) re5.e.getValue(), (ioe) this.this$0.f.getValue());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(re5 re5) {
            super(0);
            this.this$0 = re5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final une<lpf> invoke() {
            return new une<>(new a(this.this$0));
        }
    }

    /* compiled from: DetailOverlayManger.kt */
    /* loaded from: classes9.dex */
    public static final class g {
    }

    /* compiled from: DetailOverlayManger.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<ioe> {
        final /* synthetic */ re5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(re5 re5) {
            super(0);
            this.this$0 = re5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ioe invoke() {
            re5 re5 = this.this$0;
            return new ioe(re5.f9392a, re5.c() + 1);
        }
    }

    public re5(cla<PhotoFragment, PhotoViewModel> cla) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.f9392a = cla;
    }

    public static IntRange e(int i, int i2, int i3) {
        IntRange intRange = h;
        if (i2 < 0) {
            return intRange;
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(i3, 0);
        int i4 = i - coerceAtLeast;
        int i5 = i + coerceAtLeast;
        if (i4 <= i2 && i5 >= 0) {
            return new IntRange(RangesKt.coerceAtLeast(i4, 0), RangesKt.coerceAtMost(i5, i2));
        }
        return intRange;
    }

    public final lpf a(int i) {
        com.oplus.gallery.photopager.d e0;
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) this.f9392a.w1().getSections().a(PhotoPagerSection.class);
        if (!(photoPagerSection == null || (e0 = photoPagerSection.e0(i)) == null)) {
            Intrinsics.checkNotNullParameter(lpf.class, "clazz");
            List filterIsInstance = CollectionsKt.filterIsInstance(e0.o, lpf.class);
            if (filterIsInstance != null) {
                if (filterIsInstance.size() > 1) {
                    kg8.s("DetailOverlayManger", 3, null, new b(i), 4);
                }
                lpf lpf = (lpf) CollectionsKt.getOrNull(filterIsInstance, 0);
                if (lpf != null) {
                    return lpf;
                }
            }
        }
        kg8.c("DetailOverlayManger", 3, new c(i));
        return null;
    }

    public final int b() {
        return e7j.g(this.f9392a.B0().H());
    }

    public final int c() {
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) this.f9392a.w1().getSections().a(PhotoPagerSection.class);
        if (photoPagerSection == null) {
            return 7;
        }
        if (!photoPagerSection.k0()) {
            return photoPagerSection.T;
        }
        PhotoPager photoPager = photoPagerSection.d;
        if (photoPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager = null;
        }
        return photoPager.getLoadingStrategy().h();
    }

    public final void d(int i, Function1<? super lpf, Unit> function1) {
        for (Number number : CollectionsKt.sortedWith(e(i, e7j.j(this.f9392a.B0().H()), c() / 2), new af5(this))) {
            lpf a2 = a(number.intValue());
            if (a2 != null) {
                function1.invoke(a2);
            }
        }
    }
}
