package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.bxk;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.cxk;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.i1m;
import com.oplus.aiunit.vision.i4m;
import com.oplus.aiunit.vision.k4m;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l4m;
import com.oplus.aiunit.vision.m4m;
import com.oplus.aiunit.vision.pbe;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.s4m;
import com.oplus.aiunit.vision.sxk;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tv2;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.z2c;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photopager.PhotoPager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* compiled from: ThumbLineWindowLoadingStrategy.kt */
@SourceDebugExtension({"SMAP\nThumbLineWindowLoadingStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineWindowLoadingStrategy.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineWindowLoadingStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,847:1\n1855#2,2:848\n1045#2:850\n1855#2,2:851\n1855#2,2:853\n1045#2:862\n526#3:855\n511#3,6:856\n*S KotlinDebug\n*F\n+ 1 ThumbLineWindowLoadingStrategy.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineWindowLoadingStrategy\n*L\n245#1:848,2\n325#1:850\n327#1:851,2\n336#1:853,2\n591#1:862\n580#1:855\n580#1:856,6\n*E\n"})
/* loaded from: classes9.dex */
public final class j0 implements cxk {

    /* renamed from: a  reason: collision with root package name */
    public int f14548a;
    public final d b;
    public final tv2<com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b> d;
    public boolean f;
    public final t c = new t(this);
    public final LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashSet g = new LinkedHashSet();

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public final class a implements tv2.b<com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.tv2.b
        public final void a(int i, com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar) {
            com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar2 = bVar;
            Intrinsics.checkNotNullParameter(bVar2, "slot");
            j0 j0Var = j0.this;
            j0Var.e.put(bVar2, f.DESTROYED);
            boolean w = j0Var.w(bVar2);
            d dVar = j0Var.b;
            if (w) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(dVar.b, tfj.i(Dispatchers.INSTANCE), null, new f0(i, j0Var, bVar2, null), 2, null);
            } else {
                j0Var.g.add(bVar2);
            }
            b bVar3 = dVar.d;
            if (bVar3 != null) {
                bVar3.b(i);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.tv2.b
        public final void b(int i, com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar) {
            PhotoItemViewData photoItemViewData;
            boolean z;
            PhotoItemViewData photoItemViewData2;
            com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar2 = bVar;
            Intrinsics.checkNotNullParameter(bVar2, "slot");
            j0 j0Var = j0.this;
            j0Var.e.put(bVar2, f.ATTACHED);
            qi8.d("onSlotAttached_" + i);
            i4m i4m = bVar2.l;
            if (i4m != null) {
                i4m.f5348a = i;
            }
            d dVar = j0Var.b;
            if (!(i4m == null || (photoItemViewData = i4m.b) == null)) {
                if (i < 0 || i >= e7j.j(dVar.b.H())) {
                    z = false;
                } else {
                    z = true;
                }
                String str = null;
                if (!z) {
                    kg8.u("ThumbLineWindowLoadingStrategy", null, new g0(i, j0Var), 2);
                } else {
                    v2h i2 = e7j.i(dVar.b.H());
                    if (i2 != null) {
                        photoItemViewData2 = i2.a(i);
                    } else {
                        photoItemViewData2 = null;
                    }
                    if (photoItemViewData2 != null) {
                        str = photoItemViewData2.c;
                    }
                    if (!Intrinsics.areEqual(photoItemViewData.c, str)) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(dVar.b, tfj.i(Dispatchers.INSTANCE), null, new h0(bVar2, j0.this, i, photoItemViewData, photoItemViewData2, null), 2, null);
                    } else if (!photoItemViewData.h(photoItemViewData2)) {
                        Job unused2 = BuildersKt__Builders_commonKt.launch$default(dVar.b, tfj.i(Dispatchers.INSTANCE), null, new i0(bVar2, j0.this, i, photoItemViewData, photoItemViewData2, null), 2, null);
                    } else {
                        i4m i4m2 = bVar2.l;
                        if (i4m2 != null) {
                            i4m2.b = photoItemViewData2;
                        }
                    }
                }
            }
            b bVar3 = dVar.d;
            if (bVar3 != null) {
                bVar3.c(i);
            }
            qi8.g();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.tv2.b
        public final com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b c(int i) {
            b.a aVar = com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.o;
            j0 j0Var = j0.this;
            com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.f fVar = j0Var.b.e;
            Intrinsics.checkNotNullParameter(fVar, "loadingProxy");
            com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b acquire = com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.p.acquire();
            if (acquire != null) {
                acquire.g();
                acquire.e = fVar;
            } else {
                acquire = null;
            }
            if (acquire == null) {
                acquire = new com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b(fVar);
            }
            i4m acquire2 = i4m.d.acquire();
            if (acquire2 == null) {
                acquire2 = new i4m();
            }
            acquire2.f5348a = -1;
            acquire2.b = null;
            acquire2.c = null;
            acquire.l = acquire2;
            j0Var.e.put(acquire, f.CREATED);
            b bVar = j0Var.b.d;
            if (bVar != null) {
                bVar.a();
            }
            return acquire;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.tv2.b
        public final void d(int i, com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar) {
            com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar2 = bVar;
            Intrinsics.checkNotNullParameter(bVar2, "slot");
            j0 j0Var = j0.this;
            j0Var.e.put(bVar2, f.DETACHED);
            b bVar3 = j0Var.b.d;
            if (bVar3 != null) {
                bVar3.e(i);
            }
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public interface b {
        void a();

        void b(int i);

        void c(int i);

        void d(int i, com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar);

        void e(int i);
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public interface c {
        sxk a(int i);
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f14550a;
        public final PhotoViewModel b;
        public LifecycleOwner c;
        public b d;
        public final com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.f e;

        public d(int i, PhotoViewModel photoViewModel, PhotoThumbLineSection photoThumbLineSection, s sVar) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.f14550a = i;
            this.b = photoViewModel;
            this.c = photoThumbLineSection;
            this.d = sVar;
            this.e = new com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.f(photoThumbLineSection, photoViewModel, new k0(this));
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14551a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.DESTROYED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14551a = iArr;
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes9.dex */
    public static final class f extends Enum<f> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ f[] $VALUES;
        public static final f UNKNOWN = new f("UNKNOWN", 0);
        public static final f CREATED = new f(DebugCoroutineInfoImplKt.CREATED, 1);
        public static final f DESTROYED = new f("DESTROYED", 2);
        public static final f ATTACHED = new f("ATTACHED", 3);
        public static final f DETACHED = new f("DETACHED", 4);

        private static final /* synthetic */ f[] $values() {
            return new f[]{UNKNOWN, CREATED, DESTROYED, ATTACHED, DETACHED};
        }

        static {
            f[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private f(String str, int i) {
        }

        public static EnumEntries<f> getEntries() {
            return $ENTRIES;
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) $VALUES.clone();
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function1<Integer, CharSequence> {
        final /* synthetic */ j0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(j0 j0Var) {
            super(1);
            this.this$0 = j0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final CharSequence invoke(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(": ");
            sb.append(this.this$0.d.get(Integer.valueOf(i)));
            sb.append(' ');
            sb.append(i == this.this$0.d.b ? "◀" : "");
            return sb.toString();
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyDataSetChanged]";
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyDataSetChanged], focusHint has not been initialized, should ignore";
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function1<Integer, sxk> {
        public static final j INSTANCE = new j();

        public j() {
            super(1);
        }

        public final sxk invoke(int i) {
            return sxk.c.b;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ sxk invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ Lifecycle.Event $lifecycleEvent;
        final /* synthetic */ Lifecycle.State $lifecycleState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Lifecycle.State state, Lifecycle.Event event) {
            super(0);
            this.$lifecycleState = state;
            this.$lifecycleEvent = event;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyLifeCycleChanged] lifecycleState = " + this.$lifecycleState + " , lifecycleEvent = " + this.$lifecycleEvent;
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i) {
            super(0);
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotChanged] slot = " + this.$slot;
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ int $focusSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i) {
            super(0);
            this.$focusSlot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[notifySlotFocusChanged] the focus:"), this.$focusSlot, " is equals with current, should ignore.");
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ int $focusSlot;
        final /* synthetic */ j0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i, j0 j0Var) {
            super(0);
            this.$focusSlot = i;
            this.this$0 = j0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotFocusChanged] focusSlot = " + this.$focusSlot + ", currentFocus:" + this.this$0.d.b;
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ IntRange $notifyRange;
        final /* synthetic */ int $slot;
        final /* synthetic */ j0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(int i, int i2, j0 j0Var, IntRange intRange) {
            super(0);
            this.$slot = i;
            this.$count = i2;
            this.this$0 = j0Var;
            this.$notifyRange = intRange;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotInvalidated] slot = " + this.$slot + " , count = " + this.$count + " , window = " + this.this$0.d.i() + " , notifyRange = " + this.$notifyRange;
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(int i, int i2) {
            super(0);
            this.$slot = i;
            this.$count = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotsInserted] slot = " + this.$slot + " , count = " + this.$count;
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ int $fromSlot;
        final /* synthetic */ int $toSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(int i, int i2) {
            super(0);
            this.$fromSlot = i;
            this.$toSlot = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotsMoved] fromSlot = " + this.$fromSlot + " , toSlot = " + this.$toSlot;
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(int i, int i2) {
            super(0);
            this.$slot = i;
            this.$count = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotsRemoved] slot = " + this.$slot + " , count = " + this.$count;
        }
    }

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class t implements c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ j0 f14552a;

        public t(j0 j0Var) {
            this.f14552a = j0Var;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.j0.c
        public final sxk a(int i) {
            if (Math.abs(i) <= Math.abs(this.f14552a.f14548a / 2)) {
                return sxk.f.b;
            }
            return sxk.b.b;
        }
    }

    public j0(int i2, d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "strategyCollaborator");
        this.f14548a = i2;
        this.b = dVar;
        this.d = new tv2<>(this.f14548a / 2, new a());
    }

    public static final boolean n(j0 j0Var, com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar) {
        int i2;
        int i3;
        String str;
        PhotoItemViewData photoItemViewData;
        i4m i4m;
        PhotoItemViewData photoItemViewData2;
        f fVar = (f) j0Var.e.get(bVar);
        if (fVar == null) {
            i2 = -1;
        } else {
            i2 = e.f14551a[fVar.ordinal()];
        }
        if (i2 == 1) {
            i3 = 1;
        } else {
            i3 = 2;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b> entry : j0Var.d.entrySet()) {
            com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b value = entry.getValue();
            String str2 = null;
            if (value == null || (i4m = value.l) == null || (photoItemViewData2 = i4m.b) == null) {
                str = null;
            } else {
                str = photoItemViewData2.c;
            }
            i4m i4m2 = bVar.l;
            if (!(i4m2 == null || (photoItemViewData = i4m2.b) == null)) {
                str2 = photoItemViewData.c;
            }
            if (Intrinsics.areEqual(str, str2)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.size() >= i3) {
            return true;
        }
        return false;
    }

    public static void q(j0 j0Var) {
        int j2 = e7j.j(j0Var.b.b.H()) - 1;
        tv2<com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b> tv2 = j0Var.d;
        if (j2 != tv2.f12735a) {
            tv2.c(j2);
        }
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void a(Lifecycle.State state, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(state, "lifecycleState");
        Intrinsics.checkNotNullParameter(event, "lifecycleEvent");
        kg8.i("ThumbLineWindowLoadingStrategy", new k(state, event), 2);
        p(this.c);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void b(int i2) {
        boolean z = this.f;
        tv2<com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b> tv2 = this.d;
        if (!z || tv2.b != i2) {
            kg8.i("ThumbLineWindowLoadingStrategy", new n(i2, this), 2);
            this.f = true;
            tv2.d(i2);
            q(this);
            p(this.c);
            return;
        }
        kg8.i("ThumbLineWindowLoadingStrategy", new m(i2), 2);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void c() {
        kg8.i("ThumbLineWindowLoadingStrategy", h.INSTANCE, 2);
        if (!this.f) {
            kg8.P("ThumbLineWindowLoadingStrategy", null, i.INSTANCE, 2);
            return;
        }
        q(this);
        j jVar = j.INSTANCE;
        tv2<com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b> tv2 = this.d;
        List<Integer> j2 = tv2.j();
        if (j2.isEmpty()) {
            kg8.i("ThumbLineWindowLoadingStrategy", l4m.INSTANCE, 2);
        } else {
            qi8.b("ThumbLineWindowLoadingStrategy.allFallOffToState.focus." + tv2.b, new m4m(j2, this, jVar));
        }
        p(this.c);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void d() {
        q(this);
        p(this.c);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void e(int i2, int i3) {
        kg8.i("ThumbLineWindowLoadingStrategy", new q(i2, i3), 2);
        this.d.o(i2, i3);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void f(int i2, int i3) {
        IntRange h2 = w65.h(this.d.i(), new IntRange(i2, (i2 + i3) - 1));
        kg8.i("ThumbLineWindowLoadingStrategy", new o(i2, i3, this, h2), 2);
        for (Number number : CollectionsKt.sortedWith(h2, new s4m(this))) {
            m(number.intValue());
        }
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void g(int i2) {
        kg8.i("ThumbLineWindowLoadingStrategy", new l(i2), 2);
        s(i2, sxk.c.b);
        r(i2, this.c.a(i2 - this.d.b));
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final int h() {
        return this.f14548a;
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void i(bxk bxk, PhotoPager.f fVar, PhotoPager.g gVar) {
        Intrinsics.checkNotNullParameter(bxk, "slotLoadingProxy");
        Intrinsics.checkNotNullParameter(fVar, "slotLookup");
        Intrinsics.checkNotNullParameter(gVar, "slotRefresh");
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void j(int i2, int i3) {
        kg8.i("ThumbLineWindowLoadingStrategy", new p(i2, i3), 2);
        this.d.m(i2, i3);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void k(int i2, int i3) {
        kg8.i("ThumbLineWindowLoadingStrategy", new r(i2, i3), 2);
        this.d.p(i2, i3);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final String l() {
        IntRange i2 = this.d.i();
        String lineSeparator = System.lineSeparator();
        Intrinsics.checkNotNullExpressionValue(lineSeparator, "lineSeparator(...)");
        return CollectionsKt___CollectionsKt.joinToString$default(i2, lineSeparator, null, null, 0, null, new g(this), 30, null);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void m(int i2) {
        s(i2, sxk.c.b);
        r(i2, this.c.a(i2 - this.d.b));
    }

    public final boolean o(View view, int i2, pbe pbe, RecyclerView.ViewHolder viewHolder) {
        Drawable drawable;
        PhotoItemViewData photoItemViewData;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(pbe, Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar = this.d.get(Integer.valueOf(i2));
        if (bVar == null) {
            kg8.P("ThumbLineWindowLoadingStrategy", null, new k4m(i2), 2);
            return false;
        }
        view.setTag(bVar);
        Intrinsics.checkNotNullParameter(pbe, Constants.METHOD_CALLBACK);
        bVar.k.add(pbe);
        i4m i4m = bVar.l;
        if (!(i4m == null || (photoItemViewData = i4m.b) == null)) {
            pbe.g(photoItemViewData);
        }
        i4m i4m2 = bVar.l;
        if (i4m2 == null || (drawable = i4m2.c) == null) {
            return true;
        }
        pbe.r(drawable);
        return true;
    }

    public final void p(t tVar) {
        tv2<com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b> tv2 = this.d;
        List<Integer> j2 = tv2.j();
        if (j2.isEmpty()) {
            kg8.i("ThumbLineWindowLoadingStrategy", l0.INSTANCE, 2);
            return;
        }
        qi8.b("ThumbLineWindowLoadingStrategy.allClimbToState.focus." + tv2.b, new m0(j2, this, tVar));
    }

    public final void r(int i2, sxk sxk) {
        com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar = this.d.get(Integer.valueOf(i2));
        if (bVar != null) {
            if (Intrinsics.areEqual(sxk, sxk.f.b)) {
                bVar.b(bVar.h);
            } else if (Intrinsics.areEqual(sxk, sxk.b.b)) {
                bVar.b(bVar.g);
            } else if (Intrinsics.areEqual(sxk, sxk.c.b)) {
                bVar.b(bVar.f);
            } else {
                z2c.a("[climbToState] invalid state , skip climb , position = ", i2, "ThumbLineWindowLoadingStrategy", null);
            }
        }
    }

    public final void s(int i2, sxk sxk) {
        com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar = this.d.get(Integer.valueOf(i2));
        if (bVar != null) {
            if (Intrinsics.areEqual(sxk, sxk.b.b)) {
                bVar.c(bVar.g);
            } else if (Intrinsics.areEqual(sxk, sxk.c.b)) {
                bVar.c(bVar.f);
            } else {
                z2c.a("[fallOffToState] invalid state , skip fall off , position = ", i2, "ThumbLineWindowLoadingStrategy", null);
            }
        }
    }

    public final void t() {
        tv2<com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b> tv2 = this.d;
        for (Number number : tv2.j()) {
            int intValue = number.intValue();
            com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar = tv2.get(Integer.valueOf(intValue));
            b bVar2 = this.b.d;
            if (bVar2 != null) {
                bVar2.d(intValue, bVar);
            }
        }
    }

    public final void u(com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar) {
        s sVar = new Function1<com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b, Boolean>(this) { // from class: com.oplus.gallery.photo_page.ui.section.thumblinesection.j0.s
            public final Boolean invoke(com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar2) {
                Intrinsics.checkNotNullParameter(bVar2, "p0");
                return Boolean.valueOf(j0.n((j0) this.receiver, bVar2));
            }
        };
        bVar.getClass();
        Intrinsics.checkNotNullParameter(sVar, "<set-?>");
        bVar.m = sVar;
        i1m i1m = new i1m(bVar);
        bVar.n = i1m;
        ClimberStateMachine.b bVar2 = bVar.i;
        b.f fVar = bVar.f;
        if (bVar2 == fVar) {
            i1m.invoke((i1m) bVar);
        }
        bVar.b(fVar);
        b.a aVar = com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.o;
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        bVar.m = aVar;
    }

    public final void v(View view, pbe pbe, ThumbLineAdapter.BaseVH baseVH) {
        com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(pbe, Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(baseVH, "viewHolder");
        Object tag = view.getTag();
        if (tag instanceof com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b) {
            bVar = (com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b) tag;
        } else {
            bVar = null;
        }
        LinkedHashMap linkedHashMap = this.e;
        LinkedHashSet linkedHashSet = this.g;
        if (bVar != null) {
            Intrinsics.checkNotNullParameter(pbe, Constants.METHOD_CALLBACK);
            bVar.k.remove(pbe);
            view.setTag(null);
            if (w(bVar)) {
                u(bVar);
                linkedHashMap.remove(bVar);
                linkedHashSet.remove(bVar);
                return;
            }
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar2 = (com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b) it.next();
            bVar2.getClass();
            Intrinsics.checkNotNullParameter(pbe, Constants.METHOD_CALLBACK);
            LinkedHashSet linkedHashSet2 = bVar2.k;
            if (linkedHashSet2.contains(pbe)) {
                Intrinsics.checkNotNullParameter(pbe, Constants.METHOD_CALLBACK);
                linkedHashSet2.remove(pbe);
                view.setTag(null);
                if (w(bVar2)) {
                    u(bVar2);
                    linkedHashMap.remove(bVar2);
                    it.remove();
                }
            }
        }
    }

    public final boolean w(com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar) {
        boolean z;
        boolean z2 = !bVar.k.isEmpty();
        if (((f) this.e.getOrDefault(bVar, f.UNKNOWN)) == f.DESTROYED) {
            z = true;
        } else {
            z = false;
        }
        if (z2 || !z) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void detach() {
    }
}
