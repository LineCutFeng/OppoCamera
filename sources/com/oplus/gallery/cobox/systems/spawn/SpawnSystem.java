package com.oplus.gallery.cobox.systems.spawn;

import android.net.Uri;
import androidx.core.util.Pools;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.a16;
import com.oplus.aiunit.vision.a3l;
import com.oplus.aiunit.vision.b3l;
import com.oplus.aiunit.vision.b71;
import com.oplus.aiunit.vision.c3l;
import com.oplus.aiunit.vision.c71;
import com.oplus.aiunit.vision.cj;
import com.oplus.aiunit.vision.clb;
import com.oplus.aiunit.vision.d3l;
import com.oplus.aiunit.vision.d77;
import com.oplus.aiunit.vision.dlb;
import com.oplus.aiunit.vision.e54;
import com.oplus.aiunit.vision.e6l;
import com.oplus.aiunit.vision.g81;
import com.oplus.aiunit.vision.gj;
import com.oplus.aiunit.vision.hlb;
import com.oplus.aiunit.vision.j61;
import com.oplus.aiunit.vision.jcc;
import com.oplus.aiunit.vision.k38;
import com.oplus.aiunit.vision.k81;
import com.oplus.aiunit.vision.kbh;
import com.oplus.aiunit.vision.m54;
import com.oplus.aiunit.vision.m71;
import com.oplus.aiunit.vision.msi;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.nph;
import com.oplus.aiunit.vision.o2l;
import com.oplus.aiunit.vision.p2l;
import com.oplus.aiunit.vision.pt4;
import com.oplus.aiunit.vision.pz9;
import com.oplus.aiunit.vision.q5n;
import com.oplus.aiunit.vision.q71;
import com.oplus.aiunit.vision.r2l;
import com.oplus.aiunit.vision.r71;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.ra7;
import com.oplus.aiunit.vision.red;
import com.oplus.aiunit.vision.s2l;
import com.oplus.aiunit.vision.szk;
import com.oplus.aiunit.vision.t2l;
import com.oplus.aiunit.vision.t71;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.u2l;
import com.oplus.aiunit.vision.v2l;
import com.oplus.aiunit.vision.va7;
import com.oplus.aiunit.vision.w2l;
import com.oplus.aiunit.vision.x2l;
import com.oplus.aiunit.vision.x44;
import com.oplus.aiunit.vision.y06;
import com.oplus.aiunit.vision.y2l;
import com.oplus.aiunit.vision.yk7;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.z2l;
import com.oplus.aiunit.vision.za7;
import com.oplus.aiunit.vision.zri;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.solutions.LayoutOrientation;
import com.oplus.gallery.cobox.solutions.SolutionType;
import com.oplus.gallery.cobox.systemdependencies.asset.AssetsCtrl;
import com.oplus.gallery.cobox.systemdependencies.asset.a;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.s1;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpawnSystem.kt */
@SourceDebugExtension({"SMAP\nSpawnSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,816:1\n41#2,5:817\n41#2,3:822\n45#2:848\n41#2,5:851\n41#2,3:856\n45#2:860\n191#3,2:825\n193#3,2:830\n195#3,2:836\n243#3,8:838\n198#3:847\n372#4,3:827\n375#4,4:832\n1#5:846\n1#5:859\n69#6:849\n69#6:850\n1855#7,2:861\n1855#7,2:869\n1855#7,2:871\n6143#8,2:863\n13309#8,2:865\n13309#8,2:867\n29#9:873\n*S KotlinDebug\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem\n*L\n143#1:817,5\n156#1:822,3\n156#1:848\n337#1:851,5\n361#1:856,3\n361#1:860\n167#1:825,2\n167#1:830,2\n167#1:836,2\n167#1:838,8\n167#1:847\n167#1:827,3\n167#1:832,4\n167#1:846\n237#1:849\n238#1:850\n384#1:861,2\n500#1:869,2\n720#1:871,2\n391#1:863,2\n402#1:865,2\n411#1:867,2\n740#1:873\n*E\n"})
/* loaded from: classes8.dex */
public final class SpawnSystem extends e6l {
    public szk g;
    public szk h;
    public boolean i;
    public boolean j;
    public final Lazy k = LazyKt.lazy(new r2l(this));
    public final Lazy l = LazyKt.lazy(new d3l(this));
    public final Lazy m = LazyKt.lazy(new p2l(this));
    public final Lazy n = LazyKt.lazy(new x2l(this));
    public final Lazy o = LazyKt.lazy(new a3l(this));
    public final Lazy p = LazyKt.lazy(new z2l(this));

    /* compiled from: SpawnSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f13827a;
        public final float b;
        public final LayoutManager.LayoutClassification c;
        public final AssetsCtrl d;
        public float e = 0.0f;
        public float f = 0.0f;

        public a(float f, float f2, LayoutManager.LayoutClassification layoutClassification, AssetsCtrl assetsCtrl) {
            Intrinsics.checkNotNullParameter(layoutClassification, "layoutClassification");
            this.f13827a = f;
            this.b = f2;
            this.c = layoutClassification;
            this.d = assetsCtrl;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f13827a, aVar.f13827a) == 0 && Float.compare(this.b, aVar.b) == 0 && this.c == aVar.c && Intrinsics.areEqual(this.d, aVar.d) && Float.compare(this.e, aVar.e) == 0 && Float.compare(this.f, aVar.f) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = (this.c.hashCode() + ym4.a(this.b, Float.hashCode(this.f13827a) * 31, 31)) * 31;
            AssetsCtrl assetsCtrl = this.d;
            if (assetsCtrl == null) {
                i = 0;
            } else {
                i = assetsCtrl.hashCode();
            }
            return Float.hashCode(this.f) + ym4.a(this.e, (hashCode + i) * 31, 31);
        }

        public final String toString() {
            float f = this.e;
            float f2 = this.f;
            StringBuilder sb = new StringBuilder("AssetEntityLayoutScopeContext(layoutWidth=");
            sb.append(this.f13827a);
            sb.append(", layoutHeight=");
            sb.append(this.b);
            sb.append(", layoutClassification=");
            sb.append(this.c);
            sb.append(", assets=");
            sb.append(this.d);
            sb.append(", relayoutWidth=");
            sb.append(f);
            sb.append(", relayoutHeight=");
            return j61.a(sb, f2, ")");
        }
    }

    /* compiled from: SpawnSystem.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final y06 f13828a;
        public final red b;
        public final m71 c;
        public final LayoutManager d;
        public final C0731b e;
        public a f = null;

        /* compiled from: SpawnSystem.kt */
        /* loaded from: classes8.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public za7 f13829a;
            public final List<nn4<?>> b;
            public t71 c;
            public k81 d;
            public jcc e;
            public clb f;
            public hlb g;
            public final List<clb> h;
            public kbh i;

            public a() {
                this(null);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                if (Intrinsics.areEqual(this.f13829a, aVar.f13829a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f) && Intrinsics.areEqual(this.g, aVar.g) && Intrinsics.areEqual(this.h, aVar.h) && Intrinsics.areEqual(this.i, aVar.i)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                int i;
                int i2;
                int i3;
                int i4;
                int i5;
                int i6;
                za7 za7 = this.f13829a;
                int i7 = 0;
                if (za7 == null) {
                    i = 0;
                } else {
                    i = za7.hashCode();
                }
                int a2 = ra3.a(this.b, i * 31, 31);
                t71 t71 = this.c;
                if (t71 == null) {
                    i2 = 0;
                } else {
                    i2 = t71.hashCode();
                }
                int i8 = (a2 + i2) * 31;
                k81 k81 = this.d;
                if (k81 == null) {
                    i3 = 0;
                } else {
                    i3 = k81.hashCode();
                }
                int i9 = (i8 + i3) * 31;
                jcc jcc = this.e;
                if (jcc == null) {
                    i4 = 0;
                } else {
                    i4 = jcc.hashCode();
                }
                int i10 = (i9 + i4) * 31;
                clb clb = this.f;
                if (clb == null) {
                    i5 = 0;
                } else {
                    i5 = clb.hashCode();
                }
                int i11 = (i10 + i5) * 31;
                hlb hlb = this.g;
                if (hlb == null) {
                    i6 = 0;
                } else {
                    i6 = hlb.hashCode();
                }
                int a3 = ra3.a(this.h, (i11 + i6) * 31, 31);
                kbh kbh = this.i;
                if (kbh != null) {
                    i7 = kbh.hashCode();
                }
                return a3 + i7;
            }

            public final String toString() {
                za7 za7 = this.f13829a;
                t71 t71 = this.c;
                k81 k81 = this.d;
                jcc jcc = this.e;
                clb clb = this.f;
                hlb hlb = this.g;
                kbh kbh = this.i;
                return "CurrentEntityContext(entityDesc=" + za7 + ", builtComponents=" + this.b + ", assetPlaceholder=" + t71 + ", assetsPlaceholder=" + k81 + ", material=" + jcc + ", layout=" + clb + ", layoutContainer=" + hlb + ", assetsLayouts=" + this.h + ", playback=" + kbh + ")";
            }

            public a(Object obj) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Intrinsics.checkNotNullParameter(arrayList, "builtComponents");
                Intrinsics.checkNotNullParameter(arrayList2, "assetsLayouts");
                this.f13829a = null;
                this.b = arrayList;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.h = arrayList2;
                this.i = null;
            }
        }

        /* compiled from: SpawnSystem.kt */
        /* renamed from: com.oplus.gallery.cobox.systems.spawn.SpawnSystem$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0731b {

            /* renamed from: a  reason: collision with root package name */
            public LayoutOrientation f13830a;
            public hlb b;
            public clb c;
            public final List<clb> d;

            public C0731b() {
                this(null);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0731b)) {
                    return false;
                }
                C0731b bVar = (C0731b) obj;
                if (this.f13830a == bVar.f13830a && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                int i;
                int hashCode = this.f13830a.hashCode() * 31;
                hlb hlb = this.b;
                int i2 = 0;
                if (hlb == null) {
                    i = 0;
                } else {
                    i = hlb.hashCode();
                }
                int i3 = (hashCode + i) * 31;
                clb clb = this.c;
                if (clb != null) {
                    i2 = clb.hashCode();
                }
                return this.d.hashCode() + ((i3 + i2) * 31);
            }

            public final String toString() {
                LayoutOrientation layoutOrientation = this.f13830a;
                hlb hlb = this.b;
                clb clb = this.c;
                return "LayoutContext(layoutOrientation=" + layoutOrientation + ", layoutContainer=" + hlb + ", rootLayout=" + clb + ", allLayouts=" + this.d + ")";
            }

            public C0731b(Object obj) {
                LayoutOrientation layoutOrientation = LayoutOrientation.Unspecified;
                ArrayList arrayList = new ArrayList();
                Intrinsics.checkNotNullParameter(layoutOrientation, "layoutOrientation");
                Intrinsics.checkNotNullParameter(arrayList, "allLayouts");
                this.f13830a = layoutOrientation;
                this.b = null;
                this.c = null;
                this.d = arrayList;
            }
        }

        public b(y06 y06, red red, m71 m71, LayoutManager layoutManager) {
            C0731b bVar = new C0731b(null);
            Intrinsics.checkNotNullParameter(y06, "ecs");
            Intrinsics.checkNotNullParameter(red, "sceneSize");
            Intrinsics.checkNotNullParameter(bVar, "layoutContext");
            this.f13828a = y06;
            this.b = red;
            this.c = m71;
            this.d = layoutManager;
            this.e = bVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f13828a, bVar.f13828a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d) && Intrinsics.areEqual(this.e, bVar.e) && Intrinsics.areEqual(this.f, bVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int hashCode = (this.b.hashCode() + (this.f13828a.hashCode() * 31)) * 31;
            int i3 = 0;
            m71 m71 = this.c;
            if (m71 == null) {
                i = 0;
            } else {
                i = m71.hashCode();
            }
            int i4 = (hashCode + i) * 31;
            LayoutManager layoutManager = this.d;
            if (layoutManager == null) {
                i2 = 0;
            } else {
                i2 = layoutManager.hashCode();
            }
            int hashCode2 = (this.e.hashCode() + ((i4 + i2) * 31)) * 31;
            a aVar = this.f;
            if (aVar != null) {
                i3 = aVar.hashCode();
            }
            return hashCode2 + i3;
        }

        public final String toString() {
            a aVar = this.f;
            return "SceneBuildingContext(ecs=" + this.f13828a + ", sceneSize=" + this.b + ", assetMgr=" + this.c + ", layoutMgr=" + this.d + ", layoutContext=" + this.e + ", currentEntity=" + aVar + ")";
        }
    }

    /* compiled from: SpawnSystem.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13831a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[Configs.WorkflowMode.values().length];
            try {
                iArr[Configs.WorkflowMode.EXPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Configs.WorkflowMode.PREVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13831a = iArr;
            int[] iArr2 = new int[LayoutManager.LayoutClassification.values().length];
            try {
                iArr2[LayoutManager.LayoutClassification.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LayoutManager.LayoutClassification.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
            int[] iArr3 = new int[LayoutOrientation.values().length];
            try {
                iArr3[LayoutOrientation.Horizontal.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[LayoutOrientation.Vertical.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[LayoutOrientation.Unspecified.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            c = iArr3;
        }
    }

    /* compiled from: SpawnSystem.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function2<va7, ra7, Unit> {
        public static final d INSTANCE = new d();

        /* compiled from: SpawnSystem.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkExistenceOfExportable] Exportable has been added to 'camera'";
            }
        }

        public d() {
            super(2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(va7 va7, ra7 ra7) {
            invoke(va7, ra7);
            return Unit.INSTANCE;
        }

        public final void invoke(va7 va7, ra7 ra7) {
            Intrinsics.checkNotNullParameter(va7, "$this$configEntity");
            Intrinsics.checkNotNullParameter(ra7, "it");
            va7.b(new yk7());
            cj.a("SpawnSystem", a.INSTANCE);
        }
    }

    /* compiled from: SpawnSystem.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function2<va7, ra7, Unit> {
        final /* synthetic */ yk7 $exportable;

        /* compiled from: SpawnSystem.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkExistenceOfExportable] Exportable has been removed from 'camera'";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(yk7 yk7) {
            super(2);
            this.$exportable = yk7;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(va7 va7, ra7 ra7) {
            invoke(va7, ra7);
            return Unit.INSTANCE;
        }

        public final void invoke(va7 va7, ra7 ra7) {
            Intrinsics.checkNotNullParameter(va7, "$this$configEntity");
            Intrinsics.checkNotNullParameter(ra7, "it");
            va7.c(this.$exportable);
            cj.a("SpawnSystem", a.INSTANCE);
        }
    }

    /* compiled from: SpawnSystem.kt */
    @SourceDebugExtension({"SMAP\nSpawnSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$relayoutEntitiesIfNeed$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,816:1\n1#2:817\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function2<String, ra7, Unit> {
        final /* synthetic */ Ref.ObjectRef<ra7> $assetGroup;
        final /* synthetic */ y06 $ecs;
        final /* synthetic */ Ref.ObjectRef<hlb> $layoutContainer;
        final /* synthetic */ Ref.ObjectRef<ra7> $root;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.ObjectRef<hlb> objectRef, Ref.ObjectRef<ra7> objectRef2, Ref.ObjectRef<ra7> objectRef3, y06 y06) {
            super(2);
            this.$layoutContainer = objectRef;
            this.$assetGroup = objectRef2;
            this.$root = objectRef3;
            this.$ecs = y06;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, ra7 ra7) {
            invoke(str, ra7);
            return Unit.INSTANCE;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x0031 */
        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.aiunit.vision.ra7 */
        /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r0v17, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v8 */
        /* JADX WARN: Type inference failed for: r4v9 */
        public final void invoke(String str, ra7 ra7) {
            String parent;
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            Ref.ObjectRef<hlb> objectRef = this.$layoutContainer;
            hlb hlb = objectRef.element;
            T t = hlb;
            if (hlb == null) {
                t = (hlb) pz9.c(ra7, hlb.g);
            }
            objectRef.element = t;
            Ref.ObjectRef<ra7> objectRef2 = this.$assetGroup;
            ra7 ra72 = objectRef2.element;
            T t2 = 0;
            t2 = 0;
            if (ra72 == null) {
                if (!(pz9.c(ra7, k81.c) != null)) {
                    ra7 = 0;
                }
            } else {
                ra7 = ra72;
            }
            objectRef2.element = ra7;
            Ref.ObjectRef<ra7> objectRef3 = this.$root;
            ra7 ra73 = objectRef3.element;
            if (ra73 == null) {
                ra7 ra74 = this.$assetGroup.element;
                if (!(ra74 == null || (parent = ra74.getParent()) == null)) {
                    t2 = this.$ecs.a().get(parent);
                }
            } else {
                t2 = ra73;
            }
            objectRef3.element = t2;
            if (this.$root.element != null && this.$assetGroup.element != null) {
                hlb hlb2 = this.$layoutContainer.element;
            }
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem\n*L\n1#1,328:1\n393#2,3:329\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class g<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            float f;
            clb clb;
            clb clb2;
            ra7 ra7 = (ra7) t;
            float f2 = 0.0f;
            if (ra7 == null || (clb2 = (clb) pz9.c(ra7, clb.t)) == null) {
                f = 0.0f;
            } else {
                f = clb2.c + clb2.d;
            }
            Float valueOf = Float.valueOf(f);
            ra7 ra72 = (ra7) t2;
            if (!(ra72 == null || (clb = (clb) pz9.c(ra72, clb.t)) == null)) {
                f2 = clb.c + clb.d;
            }
            return ComparisonsKt.compareValues(valueOf, Float.valueOf(f2));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SpawnSystem() {
        super("spawn", o2l.INSTANCE);
        Intrinsics.checkNotNullParameter("spawn", "name");
    }

    public static b71 l(AssetsCtrl assetsCtrl, q5n q5n, k38 k38) {
        r71 r71;
        if (k38 != null) {
            q71.a aVar = q71.f8836a;
            LinkedList linkedList = tii.d;
            r71 = q71.a.a(aVar, tii.b.c(0.0f, 0.0f, k38.b(), k38.a()), 6);
        } else {
            com.oplus.gallery.cobox.systemdependencies.asset.a.b.getClass();
            r71 = a.C0716a.b;
        }
        String str = q5n.f8818a;
        Uri parse = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(parse, "parse(this)");
        int d2 = assetsCtrl.d(parse, r71);
        if (d2 >= 0) {
            return AssetsCtrl.a.a(assetsCtrl, d2);
        }
        throw new IllegalArgumentException("Invalid UnresolvedAsset path: " + str);
    }

    public static void m(ra7 ra7, a aVar) {
        AssetsCtrl assetsCtrl;
        b71 a2;
        clb clb = (clb) pz9.b(ra7, clb.t);
        t71 t71 = (t71) pz9.c(ra7, t71.d);
        if (t71 != null && (assetsCtrl = aVar.d) != null && (a2 = AssetsCtrl.a.a(assetsCtrl, t71.b)) != null) {
            int i = c.b[aVar.c.ordinal()];
            if (i == 1) {
                k38 k38 = new k38(c71.d(a2), c71.b(a2));
                float f2 = k38.b;
                float f3 = aVar.b;
                float f4 = k38.f6138a * (f3 / f2);
                new k38(f4, f3);
                clb.d = 0.0f;
                clb.f = f3;
                float f5 = aVar.e;
                clb.c = f5;
                float f6 = f5 + f4;
                clb.e = f6;
                aVar.e = f6;
                aVar.f = f3;
            } else if (i == 2) {
                k38 k382 = new k38(c71.d(a2), c71.b(a2));
                float f7 = k382.f6138a;
                float f8 = aVar.f13827a;
                float f9 = k382.b * (f8 / f7);
                new k38(f8, f9);
                float f10 = aVar.f;
                clb.d = f10;
                float f11 = f10 + f9;
                clb.f = f11;
                clb.c = 0.0f;
                clb.e = f8;
                aVar.e = f8;
                aVar.f = f11;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.e6l
    public final void h(e54 e54, long j) {
        Intrinsics.checkNotNullParameter(e54, AIAskManager.KEY_QUERY);
        gj.a("SpawnSystem.spawn");
        try {
            cj.e("SpawnSystem", new y2l(j));
            j(j);
            if (this.i) {
                this.i = false;
                i(d());
            }
            if (this.j) {
                this.j = false;
                n(d());
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    public final Object i(y06 y06) {
        Object obj;
        yk7 yk7;
        gj.a("SpawnSystem.spawn.installExportable");
        try {
            t1 t1Var = (t1) this.k.getValue();
            if (t1Var != null) {
                int i = c.f13831a[t1Var.i().a().ordinal()];
                yk7.a aVar = yk7.s;
                if (i == 1) {
                    x44 x44 = y06.a().get("camera");
                    if (x44 == null || (obj = (yk7) pz9.c(x44, aVar)) == null) {
                        obj = Boolean.valueOf(y06.a().c("camera", d.INSTANCE));
                    }
                } else if (i == 2) {
                    x44 x442 = y06.a().get("camera");
                    if (!(x442 == null || (yk7 = (yk7) pz9.c(x442, aVar)) == null)) {
                        obj = Boolean.valueOf(y06.a().c("camera", new e(yk7)));
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                return obj;
            }
            obj = null;
            return obj;
        } finally {
            gj.c();
        }
    }

    public final void j(long j) {
        Unit unit;
        s1 E0;
        m54 m54;
        c.r rVar;
        c.r rVar2;
        Lazy lazy = this.k;
        gj.a("SpawnSystem.spawn.createScene");
        try {
            if (!Intrinsics.areEqual(this.h, this.g)) {
                k(d());
                t1 t1Var = (t1) lazy.getValue();
                if (t1Var != null) {
                    Unit unit2 = (Unit) t1Var.M0(c3l.INSTANCE);
                }
                p(this.g);
                szk szk = this.g;
                this.h = szk;
                if (szk != null) {
                    t1 t1Var2 = (t1) lazy.getValue();
                    if (t1Var2 != null) {
                        rVar2 = t1Var2.Q0();
                    } else {
                        rVar2 = null;
                    }
                    if (rVar2 != null) {
                        rVar2.n(szk);
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    t1 t1Var3 = (t1) lazy.getValue();
                    if (t1Var3 != null) {
                        rVar = t1Var3.Q0();
                    } else {
                        rVar = null;
                    }
                    if (rVar != null) {
                        rVar.n(d77.f3141a);
                    }
                }
                t1 t1Var4 = (t1) lazy.getValue();
                if (!(t1Var4 == null || (E0 = t1Var4.E0()) == null)) {
                    ReentrantLock reentrantLock = m54.e;
                    reentrantLock.lock();
                    LinkedHashMap linkedHashMap = m54.c;
                    Object obj = linkedHashMap.get(m54.k.class);
                    if (obj == null) {
                        cj.a("CoboxSystemLifeEvent", SpawnSystem$createSceneIfNeed$lambda$3$$inlined$obtain$libcobox_release$1.INSTANCE);
                        obj = new Pools.SimplePool(32);
                        linkedHashMap.put(m54.k.class, obj);
                    }
                    m54 m542 = (m54) ((Pools.SimplePool) obj).acquire();
                    if (m542 == null) {
                        Function0 function0 = (Function0) m54.d.get(m54.k.class);
                        if (function0 != null) {
                            m54 = (m54) function0.invoke();
                        } else {
                            m54 = null;
                        }
                        if (!(m54 instanceof m54.k)) {
                            m54 = null;
                        }
                        m542 = (m54.k) m54;
                        if (m542 == null) {
                            cj.g("CoboxSystemLifeEvent", null, SpawnSystem$createSceneIfNeed$lambda$3$$inlined$obtain$libcobox_release$2.INSTANCE);
                            m542 = (m54) m54.k.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        }
                    }
                    Intrinsics.checkNotNull(m542);
                    m542.b.a(j);
                    m54.k kVar = (m54.k) m542;
                    reentrantLock.unlock();
                    E0.d(kVar);
                }
            }
            y06 d2 = d();
            b3l b3l = new b3l(this);
            Intrinsics.checkNotNullParameter(d2, "<this>");
            Intrinsics.checkNotNullParameter(b3l, "sceneScope");
            d2.a().e(b3l);
            Unit unit3 = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    public final void k(y06 y06) {
        msi msi = (msi) this.o.getValue();
        if (msi == null) {
            cj.d("SpawnSystem", null, v2l.INSTANCE, 2);
        } else {
            TaskManager taskManager = (TaskManager) this.l.getValue();
            if (taskManager == null) {
                cj.d("SpawnSystem", null, w2l.INSTANCE, 2);
            } else {
                Set a2 = y06.b().a(zri.w);
                if (!a2.isEmpty()) {
                    taskManager.G0(TaskManager.Pipe.Rendering, false, new u2l(CollectionsKt.toList(a2), msi));
                    nph nph = (nph) this.p.getValue();
                    if (nph != null) {
                        nph.w();
                    }
                }
            }
        }
        m71 m71 = (m71) this.m.getValue();
        if (m71 == null) {
            cj.d("SpawnSystem", null, t2l.INSTANCE, 2);
        } else {
            m71.W().f();
        }
    }

    public final void n(y06 y06) {
        LayoutManager.LayoutClassification layoutClassification;
        g81 g81;
        clb clb;
        t71 t71;
        gj.a("SpawnSystem.spawn.relayoutEntities");
        try {
            szk szk = this.g;
            if (szk == null) {
                return;
            }
            if (szk.getType() == SolutionType.Join) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                y06.a().a(new f(objectRef3, objectRef2, objectRef, y06));
                hlb hlb = (hlb) objectRef3.element;
                if (hlb == null || (layoutClassification = hlb.b) == null) {
                    layoutClassification = LayoutManager.LayoutClassification.FIXED;
                }
                ra7 ra7 = (ra7) objectRef2.element;
                if (ra7 != null) {
                    float width = (float) szk.i().getWidth();
                    float height = (float) szk.i().getHeight();
                    int size = ra7.getChildren().size();
                    ra7[] ra7Arr = new ra7[size];
                    for (String str : ra7.getChildren()) {
                        x44 x44 = y06.a().get(str);
                        if (!(x44 == null || (t71 = (t71) pz9.c(x44, t71.d)) == null)) {
                            ra7Arr[t71.b] = x44;
                        }
                    }
                    if (size > 1) {
                        ArraysKt.sortWith(ra7Arr, new g());
                    }
                    m71 m71 = (m71) this.m.getValue();
                    if (m71 != null) {
                        g81 = m71.J0();
                    } else {
                        g81 = null;
                    }
                    a aVar = new a(width, height, layoutClassification, g81);
                    for (int i = 0; i < size; i++) {
                        ra7 ra72 = ra7Arr[i];
                        if (ra72 != null) {
                            m(ra72, aVar);
                        }
                    }
                    LayoutManager layoutManager = (LayoutManager) this.n.getValue();
                    if (layoutManager != null) {
                        layoutManager.I(new k38(aVar.e, aVar.f));
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        ra7 ra73 = ra7Arr[i2];
                        if (!(ra73 == null || (clb = (clb) pz9.c(ra73, clb.t)) == null)) {
                            o(ra73, clb);
                        }
                    }
                    float f2 = aVar.e;
                    float f3 = aVar.f;
                    clb.a aVar2 = clb.t;
                    clb clb2 = (clb) pz9.c(ra7, aVar2);
                    if (clb2 != null) {
                        clb2.c = 0.0f;
                        clb2.d = 0.0f;
                        clb2.e = f2;
                        clb2.f = f3;
                        o(ra7, clb2);
                    }
                    ra7 ra74 = (ra7) objectRef.element;
                    if (ra74 != null) {
                        float f4 = aVar.e;
                        float f5 = aVar.f;
                        clb clb3 = (clb) pz9.c(ra74, aVar2);
                        if (clb3 != null) {
                            clb3.c = 0.0f;
                            clb3.d = 0.0f;
                            clb3.e = f4;
                            clb3.f = f5;
                            o(ra74, clb3);
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            gj.c();
        }
    }

    public final void o(ra7 ra7, clb clb) {
        LayoutManager layoutManager = (LayoutManager) this.n.getValue();
        if (layoutManager != null) {
            layoutManager.l0(clb);
        }
        dlb dlb = (dlb) pz9.c(ra7, dlb.r);
        if (dlb != null) {
            float f2 = clb.c;
            float f3 = clb.d;
            float f4 = clb.e;
            float f5 = clb.f;
            dlb.e = f2;
            dlb.f = f3;
            dlb.g = f4;
            dlb.h = f5;
            float f6 = clb.g;
            dlb.j = f6;
            float f7 = clb.h;
            dlb.l = f7;
            float f8 = clb.i;
            dlb.n = f8;
            float f9 = clb.j;
            dlb.p = f9;
            dlb.i = f6;
            dlb.k = f7;
            dlb.m = f8;
            dlb.o = f9;
        }
        pt4 pt4 = (pt4) pz9.c(ra7, pt4.n);
        if (pt4 != null) {
            pt4.j = Float.NaN;
        }
    }

    public final void p(szk szk) {
        y06 d2 = d();
        Intrinsics.checkNotNullParameter(d2, "<this>");
        d2.a().b();
        if (szk != null) {
            y06 d3 = d();
            b bVar = new b(d3, new red(szk.i().getWidth(), szk.i().getHeight()), (m71) a16.b(this).get("assets"), (LayoutManager) a16.b(this).get("layout"));
            LayoutManager layoutManager = bVar.d;
            if (layoutManager != null) {
                layoutManager.reset();
                layoutManager.I(new k38(szk.i().getWidth(), szk.i().getHeight()));
            }
            d dVar = new d(d3, szk, this, bVar);
            Intrinsics.checkNotNullParameter(d3, "<this>");
            Intrinsics.checkNotNullParameter(dVar, "sceneScope");
            d3.a().e(dVar);
            cj.e("SpawnSystem", new s2l(szk));
        }
    }
}
