package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pools;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.q3m;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.r3m;
import com.oplus.aiunit.vision.v3m;
import com.oplus.aiunit.vision.w3m;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;

/* compiled from: ThumbLineLayoutManager.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u000b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "AlignMode", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "e", "f", "g", "h", "i", "j", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nThumbLineLayoutManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineLayoutManager.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineLayoutManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1847:1\n1#2:1848\n526#3:1849\n511#3,6:1850\n215#4,2:1856\n215#4,2:1860\n1855#5,2:1858\n1855#5,2:1862\n1855#5,2:1864\n*S KotlinDebug\n*F\n+ 1 ThumbLineLayoutManager.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineLayoutManager\n*L\n744#1:1849\n744#1:1850,6\n750#1:1856,2\n807#1:1860,2\n773#1:1858,2\n965#1:1862,2\n1041#1:1864,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ThumbLineLayoutManager extends LinearLayoutManager {

    /* renamed from: a  reason: collision with root package name */
    public g f14516a;
    public final f b;
    public boolean d;
    public boolean e;
    public b g;
    public d h;
    public a i;
    public RecyclerView.Recycler j;
    public View o;
    public int c = -1;
    public AlignMode f = AlignMode.ItemCenter;
    public final i k = new i();
    public final Lazy l = LazyKt.lazy(new c0(this));
    public final Lazy m = LazyKt.lazy(z.INSTANCE);
    public int n = -1;
    public final ArrayList p = new ArrayList();
    public final Lazy q = LazyKt.lazy(new d0(this));

    /* compiled from: ThumbLineLayoutManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineLayoutManager$AlignMode;", "", "(Ljava/lang/String;I)V", "ItemCenter", "ItemSizeRange", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class AlignMode extends Enum<AlignMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AlignMode[] $VALUES;
        public static final AlignMode ItemCenter = new AlignMode("ItemCenter", 0);
        public static final AlignMode ItemSizeRange = new AlignMode("ItemSizeRange", 1);

        private static final /* synthetic */ AlignMode[] $values() {
            return new AlignMode[]{ItemCenter, ItemSizeRange};
        }

        static {
            AlignMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AlignMode(String str, int i) {
        }

        public static EnumEntries<AlignMode> getEntries() {
            return $ENTRIES;
        }

        public static AlignMode valueOf(String str) {
            return (AlignMode) Enum.valueOf(AlignMode.class, str);
        }

        public static AlignMode[] values() {
            return (AlignMode[]) $VALUES.clone();
        }
    }

    /* compiled from: ThumbLineLayoutManager.kt */
    @SourceDebugExtension({"SMAP\nThumbLineLayoutManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineLayoutManager.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineLayoutManager$AnchorLayoutInfo\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1847:1\n526#2:1848\n511#2,6:1849\n215#3,2:1855\n215#3,2:1857\n*S KotlinDebug\n*F\n+ 1 ThumbLineLayoutManager.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineLayoutManager$AnchorLayoutInfo\n*L\n1284#1:1848\n1284#1:1849,6\n1290#1:1855,2\n1393#1:1857,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {
        public static final Pools.SimplePool<a> f = new Pools.SimplePool<>(3);

        /* renamed from: a  reason: collision with root package name */
        public Map<Integer, g> f14517a;
        public int b;
        public int c;
        public c d;
        public int e;

        /* compiled from: ThumbLineLayoutManager.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0856a {
            public static a a(Map map, int i, int i2) {
                Intrinsics.checkNotNullParameter(map, "layoutInfoMap");
                a acquire = a.f.acquire();
                if (acquire != null) {
                    Intrinsics.checkNotNullParameter(map, "<set-?>");
                    acquire.f14517a = map;
                    acquire.b = i;
                    acquire.c = i2;
                } else {
                    acquire = null;
                }
                if (acquire == null) {
                    return new a(map, i, i2);
                }
                return acquire;
            }
        }

        /* compiled from: ThumbLineLayoutManager.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ String $message;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(0);
                this.$message = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.$message;
            }
        }

        public a() {
            throw null;
        }

        public a(Map map, int i, int i2) {
            this.f14517a = map;
            this.b = i;
            this.c = i2;
        }

        public final g a(int i, g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "defaultLayoutInfo");
            Pools.SimplePool<g> simplePool = g.f;
            g gVar2 = this.f14517a.get(Integer.valueOf(i));
            if (gVar2 != null) {
                gVar = gVar2;
            }
            return g.a.a(gVar);
        }

        public final float b(int i) {
            c cVar = this.d;
            if (cVar != null) {
                Map<Integer, g> map = this.f14517a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<Map.Entry<Integer, g>> it = map.entrySet().iterator();
                while (true) {
                    boolean z = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<Integer, g> next = it.next();
                    if (next.getKey().intValue() < i) {
                        z = true;
                    }
                    if (z) {
                        linkedHashMap.put(next.getKey(), next.getValue());
                    }
                }
                float a2 = cVar.a().a() * ((float) RangesKt.coerceAtLeast(i - linkedHashMap.size(), 0));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    a2 += ((g) entry.getValue()).a();
                }
                return a2;
            }
            kg8.u("ThumbLineLayoutManager", null, new b("[getOffsetOfLayoutInfo], layoutPropertyGetter should not be null"), 2);
            return 0.0f;
        }

        public final void c() {
            c cVar = this.d;
            if (cVar != null) {
                g a2 = a(this.b, cVar.a());
                this.e = -((int) (((((a2.f14518a / ((float) 2)) + b(this.b)) + a2.d) - ((float) this.c)) - ((float) (cVar.getWidth() / 2))));
                return;
            }
            kg8.u("ThumbLineLayoutManager", null, new x("[updateOffsetChildHorizontal], layoutPropertyGetter should not be null"), 2);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("anchorPosition:");
            sb.append(this.b);
            sb.append(", anchorOffsetToRVCenter:");
            StringBuilder sb2 = new StringBuilder(cic.a(sb, this.c, ", layoutInfoMap: "));
            for (Map.Entry<Integer, g> entry : this.f14517a.entrySet()) {
                StringBuilder a2 = be8.a("[position:", entry.getKey().intValue(), ", width:");
                a2.append(entry.getValue().f14518a);
                a2.append("];");
                sb2.append(a2.toString());
            }
            String sb3 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
            return sb3;
        }
    }

    /* compiled from: ThumbLineLayoutManager.kt */
    /* loaded from: classes9.dex */
    public interface b {
        a a(int i);
    }

    /* compiled from: ThumbLineLayoutManager.kt */
    /* loaded from: classes9.dex */
    public interface c {
        g a();

        int getItemCount();

        int getSelection();

        int getWidth();
    }

    /* compiled from: ThumbLineLayoutManager.kt */
    /* loaded from: classes9.dex */
    public interface d {
        void a(int i);
    }

    /* compiled from: ThumbLineLayoutManager.kt */
    /* loaded from: classes9.dex */
    public interface e {
        void onSelectionChanged(int i);
    }

    /* compiled from: ThumbLineLayoutManager.kt */
    /* loaded from: classes9.dex */
    public interface f {
        int a();

        View b(float f, float f2);

        boolean c();
    }

    /* compiled from: ThumbLineLayoutManager.kt */
    /* loaded from: classes9.dex */
    public static final class g {
        public static final Pools.SimplePool<g> f = new Pools.SimplePool<>(3);

        /* renamed from: a  reason: collision with root package name */
        public float f14518a;
        public float b;
        public float c;
        public float d;
        public float e;

        /* compiled from: ThumbLineLayoutManager.kt */
        @SourceDebugExtension({"SMAP\nThumbLineLayoutManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineLayoutManager.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineLayoutManager$ItemLayoutInfo$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1847:1\n1#2:1848\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class a {
            public static g a(g gVar) {
                g gVar2 = null;
                if (gVar != null) {
                    Pools.SimplePool<g> simplePool = g.f;
                    g a2 = a(null);
                    a2.f14518a = gVar.f14518a;
                    a2.b = gVar.b;
                    a2.c = gVar.c;
                    a2.d = gVar.d;
                    a2.e = gVar.e;
                    return a2;
                }
                g acquire = g.f.acquire();
                if (acquire != null) {
                    acquire.f14518a = 0.0f;
                    acquire.b = 0.0f;
                    acquire.c = 0.0f;
                    acquire.d = 0.0f;
                    acquire.e = 0.0f;
                    gVar2 = acquire;
                }
                if (gVar2 == null) {
                    return new g();
                }
                return gVar2;
            }
        }

        static {
            new a();
        }

        public final float a() {
            return this.f14518a + this.d + this.e;
        }
    }

    /* compiled from: ThumbLineLayoutManager.kt */
    /* loaded from: classes9.dex */
    public static final class h {

        /* renamed from: a  reason: collision with root package name */
        public a f14519a;
        public final LinkedHashMap b = new LinkedHashMap();
        public View c;
    }

    /* compiled from: ThumbLineLayoutManager.kt */
    /* loaded from: classes9.dex */
    public static final class i {

        /* renamed from: a  reason: collision with root package name */
        public boolean f14520a;
        public boolean b;
        public Pair<Integer, Integer> c;
        public a d;
        public int e = 1;
    }

    /* compiled from: ThumbLineLayoutManager.kt */
    /* loaded from: classes9.dex */
    public static final class j implements c {

        /* renamed from: a  reason: collision with root package name */
        public final ThumbLineLayoutManager f14521a;

        public j(ThumbLineLayoutManager thumbLineLayoutManager) {
            Intrinsics.checkNotNullParameter(thumbLineLayoutManager, "layoutManager");
            this.f14521a = thumbLineLayoutManager;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.c
        public final g a() {
            return this.f14521a.f14516a;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.c
        public final int getItemCount() {
            return this.f14521a.getItemCount();
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.c
        public final int getSelection() {
            return this.f14521a.c;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.c
        public final int getWidth() {
            return this.f14521a.getWidth();
        }
    }

    /* compiled from: ThumbLineLayoutManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class k {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14522a;

        static {
            int[] iArr = new int[AlignMode.values().length];
            try {
                iArr[AlignMode.ItemCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlignMode.ItemSizeRange.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14522a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbLineLayoutManager(Context context, g gVar, PhotoThumbLineSection.b bVar) {
        super(context, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gVar, "normalItemLayoutInfo");
        Intrinsics.checkNotNullParameter(bVar, "recyclerViewProxy");
        this.f14516a = gVar;
        this.b = bVar;
    }

    public static boolean f(Pair pair) {
        if (((Number) pair.getSecond()).intValue() >= ((Number) pair.getFirst()).intValue()) {
            return true;
        }
        return false;
    }

    public static int g(View view) {
        RecyclerView.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 instanceof RecyclerView.LayoutParams) {
            layoutParams = (RecyclerView.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            return layoutParams.getViewLayoutPosition();
        }
        return -1;
    }

    public static Pair i(Pair pair, RecyclerView.State state) {
        return new Pair(Integer.valueOf(RangesKt.coerceAtLeast(((Number) pair.getFirst()).intValue(), 0)), Integer.valueOf(RangesKt.coerceAtMost(((Number) pair.getSecond()).intValue(), state.getItemCount() - 1)));
    }

    public final g a(int i2) {
        a aVar = this.i;
        g gVar = this.f14516a;
        if (aVar != null) {
            return aVar.a(i2, gVar);
        }
        return gVar;
    }

    public final h b() {
        return (h) this.m.getValue();
    }

    public final int c(int i2) {
        View findViewByPosition = findViewByPosition(i2);
        if (findViewByPosition == null) {
            a aVar = this.i;
            if (aVar == null) {
                return 0;
            }
            g a2 = aVar.a(i2, this.f14516a);
            return (int) (((a2.f14518a / ((float) 2)) + ((aVar.b(i2) + ((float) aVar.e)) + a2.d)) - (((float) getWidth()) / 2.0f));
        } else if (isLayoutRTL()) {
            return (getWidth() / 2) - ((findViewByPosition.getRight() + findViewByPosition.getLeft()) / 2);
        } else {
            return ((findViewByPosition.getRight() + findViewByPosition.getLeft()) / 2) - (getWidth() / 2);
        }
    }

    public final OrientationHelper d() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (OrientationHelper) value;
    }

    public final int e() {
        if (this.d) {
            return this.c;
        }
        View b2 = this.b.b(((float) getWidth()) / 2.0f, ((float) ((getHeight() - getPaddingTop()) - getPaddingBottom())) / 2.0f);
        if (b2 != null) {
            return RangesKt.coerceAtMost(getPosition(b2), getItemCount() - 1);
        }
        return -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:111:0x02be  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02ca  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0104  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void fill(androidx.recyclerview.widget.RecyclerView.Recycler r20, androidx.recyclerview.widget.RecyclerView.State r21) {
        /*
        // Method dump skipped, instructions count: 1222
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.fill(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    public final float h(View view, g gVar, float f2, Integer num) {
        i iVar = this.k;
        if (num == null) {
            if (iVar.e == 1) {
                addView(view);
            } else {
                addView(view, 0);
            }
        } else if (num.intValue() == Integer.MAX_VALUE) {
            addView(view);
        } else {
            addView(view, num.intValue());
        }
        if (iVar.e == 1) {
            float f3 = gVar.c;
            float f4 = f2 + gVar.d;
            layoutDecorated(view, (int) f4, (int) f3, (int) (gVar.f14518a + f4), (int) (gVar.b + f3));
        } else {
            float f5 = gVar.c;
            float f6 = f2 - gVar.d;
            layoutDecorated(view, (int) (f6 - gVar.f14518a), (int) f5, (int) f6, (int) (gVar.b + f5));
        }
        return gVar.d + gVar.f14518a + gVar.e;
    }

    public final void j(int i2, String str, boolean z) {
        boolean z2;
        View findViewByPosition = findViewByPosition(i2);
        if (i2 != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            if (bi8.x()) {
                kg8.z("ThumbLineLayoutManager", null, v3m.INSTANCE);
            }
        } else if (z || i2 != this.c || !Intrinsics.areEqual(findViewByPosition, this.o)) {
            if (bi8.x()) {
                kg8.z("ThumbLineLayoutManager", null, new w3m(this, i2, findViewByPosition, z, str));
            }
            this.c = i2;
            this.o = findViewByPosition;
            qi8.b("updateAndDispatchSelectionChanged", new e0(this, i2));
        }
    }

    public final void k(boolean z, a aVar) {
        int i2;
        this.i = aVar;
        if (aVar != null) {
            aVar.d = (j) this.l.getValue();
        }
        if (z && !this.b.c() && this.j != null) {
            i iVar = this.k;
            iVar.f14520a = true;
            if (!isLayoutRTL()) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            iVar.e = i2;
            qi8.d("ThumbLineLayoutManager.layout");
            RecyclerView.Recycler recycler = this.j;
            if (recycler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recycler");
                recycler = null;
            }
            fill(recycler, null);
            qi8.g();
            iVar.f14520a = false;
            iVar.b = false;
            iVar.c = null;
            iVar.d = null;
            iVar.e = 1;
        }
    }

    public final void l(boolean z, Function3<? super Map<Integer, g>, ? super Integer, ? super Integer, a> function3) {
        Map<Integer, g> map;
        Integer num;
        Intrinsics.checkNotNullParameter(function3, "updater");
        a aVar = this.i;
        Integer num2 = null;
        if (aVar != null) {
            map = aVar.f14517a;
        } else {
            map = null;
        }
        if (aVar != null) {
            num = Integer.valueOf(aVar.b);
        } else {
            num = null;
        }
        a aVar2 = this.i;
        if (aVar2 != null) {
            num2 = Integer.valueOf(aVar2.c);
        }
        k(z, function3.invoke(map, num, num2));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2;
        int i3;
        Pair<Integer, Integer> pair;
        a aVar;
        a aVar2;
        Map<Integer, g> map;
        g gVar;
        int g2;
        a a2;
        int i4;
        boolean z;
        Iterable iterable;
        Object obj;
        boolean z2;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        this.j = recycler;
        i iVar = this.k;
        iVar.f14520a = false;
        if (!isLayoutRTL()) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        iVar.e = i2;
        iVar.b = state.isPreLayout();
        if (state.isPreLayout()) {
            int itemCount = getItemCount();
            IntRange until = RangesKt.until(0, itemCount);
            if (until.isEmpty()) {
                i3 = -1;
            } else {
                View view = this.o;
                if (view != null) {
                    i4 = g(view);
                } else {
                    View view2 = b().c;
                    if (view2 != null) {
                        i4 = g(view2);
                    } else {
                        i4 = RangesKt.coerceIn(this.c, (ClosedRange<Integer>) until);
                    }
                }
                if (i4 != -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i3 = RangesKt.coerceIn(this.c, (ClosedRange<Integer>) until);
                } else {
                    int i5 = getStackFromEnd() ? 0 : itemCount - 1;
                    IntRange until2 = RangesKt.until(0, state.getItemCount());
                    if (!until2.isEmpty()) {
                        if (getStackFromEnd()) {
                            iterable = RangesKt.downTo(i4, 0);
                        } else {
                            iterable = RangesKt.until(i4, itemCount);
                        }
                        Iterator it = SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(iterable), new q3m(until2)), new r3m(recycler)).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            if (((Number) obj).intValue() != -1) {
                                z2 = true;
                                continue;
                            } else {
                                z2 = false;
                                continue;
                            }
                            if (z2) {
                                break;
                            }
                        }
                        Integer num = (Integer) obj;
                        if (num != null) {
                            i3 = num.intValue();
                        }
                    }
                    i3 = i5;
                }
            }
            this.n = i3;
            b bVar = this.g;
            if (!(bVar == null || (a2 = bVar.a(i3)) == null)) {
                k(false, a2);
            }
            if (!isLayoutRTL()) {
                pair = new Pair<>(Integer.valueOf(findFirstVisibleItemPosition()), Integer.valueOf(findLastVisibleItemPosition()));
            } else {
                pair = new Pair<>(Integer.valueOf(findLastVisibleItemPosition()), Integer.valueOf(findFirstVisibleItemPosition()));
            }
            iVar.c = pair;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : b().b.entrySet()) {
                int intValue = ((Number) entry.getKey()).intValue();
                View view3 = (View) entry.getValue();
                a aVar3 = b().f14519a;
                if (!(aVar3 == null || (map = aVar3.f14517a) == null || (gVar = map.get(Integer.valueOf(intValue))) == null || (g2 = g(view3)) == -1)) {
                    linkedHashMap.put(Integer.valueOf(g2), gVar);
                }
            }
            a aVar4 = b().f14519a;
            if (aVar4 != null) {
                Pools.SimplePool<a> simplePool = a.f;
                aVar = a.C0856a.a(aVar4.f14517a, aVar4.b, aVar4.c);
                aVar.d = aVar4.d;
            } else {
                aVar = null;
            }
            iVar.d = aVar;
            View view4 = b().c;
            if (!(view4 == null || (aVar2 = iVar.d) == null)) {
                aVar2.b = g(view4);
            }
            a aVar5 = iVar.d;
            if (aVar5 != null) {
                Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
                aVar5.f14517a = linkedHashMap;
            }
        }
        qi8.d("ThumbLineLayoutManager.onLayoutChildren");
        fill(recycler, state);
        qi8.g();
        iVar.f14520a = false;
        iVar.b = false;
        iVar.c = null;
        iVar.d = null;
        iVar.e = 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        boolean z;
        super.onLayoutCompleted(state);
        int i2 = this.n;
        if (i2 != -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.n = -1;
            j(i2, "pendingSelection", true);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00a5, code lost:
        if (r9 >= 0) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00ae, code lost:
        if (r9 <= 0) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00b0, code lost:
        r8 = r19 + r9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x01f0  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0253  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x025f  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0141  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int scrollHorizontallyBy(int r19, androidx.recyclerview.widget.RecyclerView.Recycler r20, androidx.recyclerview.widget.RecyclerView.State r21) {
        /*
        // Method dump skipped, instructions count: 622
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.scrollHorizontallyBy(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }
}
