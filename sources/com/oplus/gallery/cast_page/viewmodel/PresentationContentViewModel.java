package com.oplus.gallery.cast_page.viewmodel;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.core.util.Pools;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.f2l;
import com.oplus.aiunit.vision.fbh;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gla;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.kqh;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.ooh;
import com.oplus.aiunit.vision.otg;
import com.oplus.aiunit.vision.poh;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qoh;
import com.oplus.aiunit.vision.rch;
import com.oplus.aiunit.vision.roh;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.snh;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.uha;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.uoh;
import com.oplus.aiunit.vision.uvd;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.voh;
import com.oplus.aiunit.vision.woh;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.yoh;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.foundation.arch.sectionpage.ISectionViewModelSet;
import com.oplus.gallery.foundation.arch.sectionpage.SectionViewModelSetManager;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.abilities.cast.PlayState;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;

/* compiled from: PresentationContentViewModel.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002:\u000b\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/cast_page/viewmodel/PresentationContentViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel;", "Lcom/oplus/aiunit/vision/uha;", "Landroid/app/Application;", "viewModelApplication", "<init>", "(Landroid/app/Application;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "e", "f", "g", "h", "i", "j", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPresentationContentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationContentViewModel.kt\ncom/oplus/gallery/cast_page/viewmodel/PresentationContentViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1309:1\n1#2:1310\n13374#3,3:1311\n*S KotlinDebug\n*F\n+ 1 PresentationContentViewModel.kt\ncom/oplus/gallery/cast_page/viewmodel/PresentationContentViewModel\n*L\n387#1:1311,3\n*E\n"})
/* loaded from: classes8.dex */
public final class PresentationContentViewModel extends AlbumViewModel implements uha {
    public static final /* synthetic */ int X = 0;
    public float A;
    public float B;
    public c E;
    public Lifecycle G;
    public int O;
    public f2l P;
    public final a y;
    public final MutableLiveData<d> u = new MutableLiveData<>();
    public final uvd v = new uvd(new o(this));
    public final uvd w = new uvd(new s(this));
    public final uvd x = new uvd(new n(this));
    public final b z = new b();
    public int C = 1;
    public fu1<qlc, vbb> D = Companion.a();
    public final Pools.SimplePool<c> F = new Pools.SimplePool<>(1);
    public final Lazy H = LazyKt.lazy(new r(this));
    public final MutableLiveData<Pair<Integer, Integer>> Q = new MutableLiveData<>();
    public final MutableLiveData<i> R = new MutableLiveData<>();
    public final MutableLiveData<Boolean> S = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<fbh> T = new MutableLiveData<>();
    public final MutableLiveData<PlayState> U = new MutableLiveData<>();
    public final Lazy V = LazyKt.lazy(new p(this));
    public final Lazy W = LazyKt.lazy(new q(this));

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class Companion {

        /* compiled from: PresentationContentViewModel.kt */
        /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cast_page/viewmodel/PresentationContentViewModel$Companion$PreviewQuality;", "", "(Ljava/lang/String;I)V", "LOW", "MEDIUM", "HIGH", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes8.dex */
        public static final class PreviewQuality extends Enum<PreviewQuality> {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ PreviewQuality[] $VALUES;
            public static final PreviewQuality LOW = new PreviewQuality("LOW", 0);
            public static final PreviewQuality MEDIUM = new PreviewQuality("MEDIUM", 1);
            public static final PreviewQuality HIGH = new PreviewQuality("HIGH", 2);

            private static final /* synthetic */ PreviewQuality[] $values() {
                return new PreviewQuality[]{LOW, MEDIUM, HIGH};
            }

            static {
                PreviewQuality[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private PreviewQuality(String str, int i) {
            }

            public static EnumEntries<PreviewQuality> getEntries() {
                return $ENTRIES;
            }

            public static PreviewQuality valueOf(String str) {
                return (PreviewQuality) Enum.valueOf(PreviewQuality.class, str);
            }

            public static PreviewQuality[] values() {
                return (PreviewQuality[]) $VALUES.clone();
            }
        }

        public static final fu1 a() {
            int i = PresentationContentViewModel.X;
            return new fu1(new vbb[32], new obb[96], -1, -1, 18, 36, 8, new vei(-1, -1), new vei(-1, -1), new vei(-1, -1), -1);
        }

        public static h b(int i, MutableLiveData mutableLiveData) {
            d dVar;
            if (mutableLiveData == null || (dVar = (d) mutableLiveData.getValue()) == null) {
                return null;
            }
            return (h) dVar.b.c.b(i);
        }

        public static int c(MutableLiveData mutableLiveData) {
            int i;
            d dVar;
            j jVar;
            if (mutableLiveData == null || (dVar = (d) mutableLiveData.getValue()) == null || (jVar = dVar.b) == null) {
                i = 0;
            } else {
                i = jVar.f13749a;
            }
            return RangesKt.coerceAtLeast(i, 0);
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final CoroutineScope f13741a;

        public a(CoroutineScope coroutineScope) {
            Intrinsics.checkNotNullParameter(coroutineScope, "queueTaskScope");
            this.f13741a = coroutineScope;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f13741a, ((a) obj).f13741a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f13741a.hashCode();
        }

        public final String toString() {
            return "CoroutinePool(queueTaskScope=" + this.f13741a + ')';
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    @SourceDebugExtension({"SMAP\nPresentationContentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationContentViewModel.kt\ncom/oplus/gallery/cast_page/viewmodel/PresentationContentViewModel$DataFocus\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1309:1\n1#2:1310\n*E\n"})
    /* loaded from: classes8.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        public final MutableLiveData<Integer> f13742a = new MutableLiveData<>();
        public final MutableLiveData<h> b = new MutableLiveData<>();
        public final MutableLiveData<g> c = new MutableLiveData<>();
        public final MutableLiveData<e> d = new MutableLiveData<>();
        public final MutableLiveData<f> e = new MutableLiveData<>();
        public final AtomicBoolean f = new AtomicBoolean();

        /* compiled from: PresentationContentViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[scheduleCheckFocusHint] scheduling";
            }
        }

        /* compiled from: PresentationContentViewModel.kt */
        /* renamed from: com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0702b extends Lambda implements Function0<String> {
            final /* synthetic */ f $focusHintDiff;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0702b(f fVar) {
                super(0);
                this.$focusHintDiff = fVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[setOrPostFocusHint] focusHint changed. focusHint=(" + this.$focusHintDiff.f13746a + " --> " + this.$focusHintDiff.b + ')';
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        public final void a() {
            PresentationContentViewModel presentationContentViewModel = PresentationContentViewModel.this;
            presentationContentViewModel.getClass();
            kg8.i("PresentationContentViewModel", a.INSTANCE, 2);
            this.f.set(true);
            ListViewModel.refresh$default(presentationContentViewModel, false, null, 3, null);
        }

        public final void b(e eVar) {
            MutableLiveData<e> mutableLiveData = this.d;
            f fVar = new f(mutableLiveData.getValue(), eVar);
            PresentationContentViewModel.this.getClass();
            kg8.i("PresentationContentViewModel", new C0702b(fVar), 2);
            bd2.f(mutableLiveData, eVar);
            bd2.f(this.e, fVar);
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public final class c {

        /* renamed from: a  reason: collision with root package name */
        public IntRange f13743a;
        public final vbb[] b;
        public final obb<qlc>[] c;
        public final /* synthetic */ PresentationContentViewModel d;

        public c() {
            throw null;
        }

        public c(PresentationContentViewModel presentationContentViewModel) {
            IntRange empty = IntRange.Companion.getEMPTY();
            int i = presentationContentViewModel.D.n;
            vbb[] vbbArr = new vbb[i];
            obb<qlc>[] obbArr = new obb[i];
            Intrinsics.checkNotNullParameter(empty, "dataRange");
            Intrinsics.checkNotNullParameter(vbbArr, "viewDataArray");
            Intrinsics.checkNotNullParameter(obbArr, "itemInfoArray");
            this.d = presentationContentViewModel;
            this.f13743a = empty;
            this.b = vbbArr;
            this.c = obbArr;
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final j f13744a;
        public final j b;

        public d(j jVar, j jVar2) {
            Intrinsics.checkNotNullParameter(jVar2, "newDataSet");
            this.f13744a = jVar;
            this.b = jVar2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f13744a, dVar.f13744a) && Intrinsics.areEqual(this.b, dVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            j jVar = this.f13744a;
            if (jVar == null) {
                i = 0;
            } else {
                i = jVar.hashCode();
            }
            return this.b.hashCode() + (i * 31);
        }

        public final String toString() {
            return "DiffedViewDataSet(oldDataSet=" + this.f13744a + ", newDataSet=" + this.b + ')';
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final String f13745a;
        public final int b;

        public e(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "id");
            this.f13745a = str;
            this.b = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.areEqual(this.f13745a, eVar.f13745a) && this.b == eVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (this.f13745a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FocusHint(id=");
            sb.append(this.f13745a);
            sb.append(", slot=");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        public final e f13746a;
        public final e b;

        public f() {
            this(null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (Intrinsics.areEqual(this.f13746a, fVar.f13746a) && Intrinsics.areEqual(this.b, fVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            e eVar = this.f13746a;
            if (eVar == null) {
                i = 0;
            } else {
                i = eVar.hashCode();
            }
            int i3 = i * 31;
            e eVar2 = this.b;
            if (eVar2 != null) {
                i2 = eVar2.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "FocusHintDiff(oldFocusHint=" + this.f13746a + ", newFocusHint=" + this.b + ')';
        }

        public f(e eVar, e eVar2) {
            this.f13746a = eVar;
            this.b = eVar2;
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final h f13747a;
        public final h b;

        public g() {
            this(null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            if (Intrinsics.areEqual(this.f13747a, gVar.f13747a) && Intrinsics.areEqual(this.b, gVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            h hVar = this.f13747a;
            if (hVar == null) {
                i = 0;
            } else {
                i = hVar.hashCode();
            }
            int i3 = i * 31;
            h hVar2 = this.b;
            if (hVar2 != null) {
                i2 = hVar2.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "ItemViewDataDiff(oldItem=" + this.f13747a + ", newItem=" + this.b + ')';
        }

        public g(h hVar, h hVar2) {
            this.f13747a = hVar;
            this.b = hVar2;
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    @SourceDebugExtension({"SMAP\nPresentationContentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationContentViewModel.kt\ncom/oplus/gallery/cast_page/viewmodel/PresentationContentViewModel$PhotoItemViewData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1309:1\n1#2:1310\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends vbb {
        public String f;
        public Bundle g;
        public String h;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(vbb vbb, String str, Bundle bundle, String str2) {
            super(vbb.getId(), vbb.getPosition(), vbb.getModelType(), vbb.f11177a, vbb.b, vbb.c, vbb.d, new ExtraMap(vbb.e));
            Intrinsics.checkNotNullParameter(vbb, "srcItemViewData");
            Intrinsics.checkNotNullParameter(vbb, "srcItemViewData");
            this.f = str;
            this.g = bundle;
            this.h = str2;
        }

        @Override // com.oplus.aiunit.vision.vbb
        public final void b(vbb vbb) {
            h hVar;
            super.b(vbb);
            if (vbb instanceof h) {
                hVar = (h) vbb;
            } else {
                hVar = null;
            }
            if (hVar != null) {
                this.f = hVar.f;
                this.h = hVar.h;
                this.g = hVar.g;
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:50:0x00e2  */
        /* JADX WARNING: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
        @Override // com.oplus.aiunit.vision.vbb
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean equals(java.lang.Object r6) {
            /*
                r5 = this;
                boolean r0 = r6 instanceof com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.h
                r1 = 0
                if (r0 != 0) goto L_0x0006
                return r1
            L_0x0006:
                java.lang.String r2 = r5.getId()
                com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$h r6 = (com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.h) r6
                java.lang.String r3 = r6.getId()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 == 0) goto L_0x00e3
                int r2 = r5.getPosition()
                int r3 = r6.getPosition()
                if (r2 != r3) goto L_0x00e3
                int r2 = r5.b
                int r3 = r6.b
                if (r2 != r3) goto L_0x00e3
                java.lang.String r2 = r5.c
                java.lang.String r3 = r6.c
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 == 0) goto L_0x00e3
                java.lang.String r2 = r5.getModelType()
                java.lang.String r3 = r6.getModelType()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 == 0) goto L_0x00e3
                java.lang.String r2 = r5.f
                java.lang.String r3 = r6.f
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 == 0) goto L_0x00e3
                java.lang.String r2 = r5.h
                r3 = 0
                if (r0 == 0) goto L_0x004f
                r0 = r6
                goto L_0x0050
            L_0x004f:
                r0 = r3
            L_0x0050:
                if (r0 == 0) goto L_0x0055
                java.lang.String r0 = r0.h
                goto L_0x0056
            L_0x0055:
                r0 = r3
            L_0x0056:
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00e3
                com.oplus.gallery.foundation.util.collections.ExtraMap r5 = r5.e
                java.lang.String r0 = "fileSize"
                java.lang.Object r2 = r5.get(r0)
                com.oplus.gallery.foundation.util.collections.ExtraMap r4 = r6.e
                java.lang.Object r0 = r4.get(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00e3
                java.lang.String r0 = "dateModifiedInSec"
                java.lang.Object r2 = r5.get(r0)
                com.oplus.gallery.foundation.util.collections.ExtraMap r4 = r6.e
                java.lang.Object r0 = r4.get(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00e3
                java.lang.String r0 = "isFavorite"
                java.lang.Object r2 = r5.get(r0)
                com.oplus.gallery.foundation.util.collections.ExtraMap r4 = r6.e
                java.lang.Object r0 = r4.get(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00e3
                java.lang.String r0 = "mediaIconType"
                java.lang.Object r2 = r5.get(r0)
                com.oplus.gallery.foundation.util.collections.ExtraMap r4 = r6.e
                java.lang.Object r0 = r4.get(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00e3
                java.lang.String r0 = "thumbRotation"
                java.lang.Object r2 = r5.get(r0)
                com.oplus.gallery.foundation.util.collections.ExtraMap r4 = r6.e
                java.lang.Object r0 = r4.get(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00e3
                java.lang.String r0 = "latLong"
                java.lang.Object r5 = r5.get(r0)
                boolean r2 = r5 instanceof double[]
                if (r2 == 0) goto L_0x00c6
                double[] r5 = (double[]) r5
                goto L_0x00c7
            L_0x00c6:
                r5 = r3
            L_0x00c7:
                r2 = 1
                if (r5 == 0) goto L_0x00df
                com.oplus.gallery.foundation.util.collections.ExtraMap r6 = r6.e
                java.lang.Object r6 = r6.get(r0)
                boolean r0 = r6 instanceof double[]
                if (r0 == 0) goto L_0x00d7
                r3 = r6
                double[] r3 = (double[]) r3
            L_0x00d7:
                boolean r5 = java.util.Arrays.equals(r5, r3)
                if (r5 != r2) goto L_0x00df
                r5 = r2
                goto L_0x00e0
            L_0x00df:
                r5 = r1
            L_0x00e0:
                if (r5 == 0) goto L_0x00e3
                r1 = r2
            L_0x00e3:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.h.equals(java.lang.Object):boolean");
        }

        @Override // com.oplus.aiunit.vision.vbb
        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            double[] dArr;
            int hashCode = getId().hashCode();
            int a2 = l65.a(this.b, (Integer.hashCode(getPosition()) + ((hashCode + (this.b * 31)) * 31)) * 31, 31);
            String str = this.c;
            int i8 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int hashCode2 = (getModelType().hashCode() + ((a2 + i) * 31)) * 31;
            String str2 = this.f;
            if (str2 != null) {
                i2 = str2.hashCode();
            } else {
                i2 = 0;
            }
            int i9 = (hashCode2 + i2) * 31;
            String str3 = this.h;
            if (str3 != null) {
                i3 = str3.hashCode();
            } else {
                i3 = 0;
            }
            int i10 = (i9 + i3) * 31;
            ExtraMap extraMap = this.e;
            Object obj = extraMap.get((Object) "fileSize");
            if (obj != null) {
                i4 = obj.hashCode();
            } else {
                i4 = 0;
            }
            int i11 = (i10 + i4) * 31;
            Object obj2 = extraMap.get((Object) "dateModifiedInSec");
            if (obj2 != null) {
                i5 = obj2.hashCode();
            } else {
                i5 = 0;
            }
            int i12 = (i11 + i5) * 31;
            Object obj3 = extraMap.get((Object) "isFavorite");
            if (obj3 != null) {
                i6 = obj3.hashCode();
            } else {
                i6 = 0;
            }
            int i13 = (i12 + i6) * 31;
            Object obj4 = extraMap.get((Object) "mediaIconType");
            if (obj4 != null) {
                i7 = obj4.hashCode();
            } else {
                i7 = 0;
            }
            int i14 = (i13 + i7) * 31;
            Object obj5 = extraMap.get((Object) "thumbRotation");
            if (obj5 != null) {
                i8 = obj5.hashCode();
            }
            int i15 = i14 + i8;
            Object obj6 = extraMap.get((Object) "latLong");
            if (obj6 instanceof double[]) {
                dArr = (double[]) obj6;
            } else {
                dArr = null;
            }
            if (dArr != null) {
                return (i15 * 31) + ArraysKt.toTypedArray(dArr).hashCode();
            }
            return i15;
        }

        @Override // com.oplus.aiunit.vision.vbb, com.oplus.aiunit.vision.uln
        public final boolean isContentEquals(uln uln) {
            h hVar;
            boolean z = uln instanceof h;
            if (!z) {
                return false;
            }
            h hVar2 = (h) uln;
            if (!Intrinsics.areEqual(getId(), hVar2.getId())) {
                return false;
            }
            String str = this.h;
            String str2 = null;
            if (z) {
                hVar = hVar2;
            } else {
                hVar = null;
            }
            if (hVar != null) {
                str2 = hVar.h;
            }
            if (!Intrinsics.areEqual(str, str2)) {
                return false;
            }
            ExtraMap extraMap = this.e;
            if (!Intrinsics.areEqual(extraMap.get((Object) "thumbRotation"), hVar2.e.get((Object) "thumbRotation")) || !Intrinsics.areEqual(extraMap.get((Object) "fileSize"), hVar2.e.get((Object) "fileSize"))) {
                return false;
            }
            return true;
        }

        /* JADX WARNING: Removed duplicated region for block: B:42:0x00bb  */
        /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
        @Override // com.oplus.aiunit.vision.vbb, com.oplus.aiunit.vision.uln
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean needUpdateUI(com.oplus.aiunit.vision.uln r6) {
            /*
                r5 = this;
                boolean r0 = r6 instanceof com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.h
                r1 = 1
                if (r0 != 0) goto L_0x0006
                return r1
            L_0x0006:
                java.lang.String r2 = r5.getId()
                com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$h r6 = (com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.h) r6
                java.lang.String r3 = r6.getId()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 == 0) goto L_0x00bc
                java.lang.String r2 = r5.f
                java.lang.String r3 = r6.f
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 == 0) goto L_0x00bc
                java.lang.String r2 = r5.h
                r3 = 0
                if (r0 == 0) goto L_0x0027
                r0 = r6
                goto L_0x0028
            L_0x0027:
                r0 = r3
            L_0x0028:
                if (r0 == 0) goto L_0x002d
                java.lang.String r0 = r0.h
                goto L_0x002e
            L_0x002d:
                r0 = r3
            L_0x002e:
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00bc
                com.oplus.gallery.foundation.util.collections.ExtraMap r5 = r5.e
                java.lang.String r0 = "fileSize"
                java.lang.Object r2 = r5.get(r0)
                com.oplus.gallery.foundation.util.collections.ExtraMap r4 = r6.e
                java.lang.Object r0 = r4.get(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00bc
                java.lang.String r0 = "dateModifiedInSec"
                java.lang.Object r2 = r5.get(r0)
                com.oplus.gallery.foundation.util.collections.ExtraMap r4 = r6.e
                java.lang.Object r0 = r4.get(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00bc
                java.lang.String r0 = "isFavorite"
                java.lang.Object r2 = r5.get(r0)
                com.oplus.gallery.foundation.util.collections.ExtraMap r4 = r6.e
                java.lang.Object r0 = r4.get(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00bc
                java.lang.String r0 = "mediaIconType"
                java.lang.Object r2 = r5.get(r0)
                com.oplus.gallery.foundation.util.collections.ExtraMap r4 = r6.e
                java.lang.Object r0 = r4.get(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00bc
                java.lang.String r0 = "thumbRotation"
                java.lang.Object r2 = r5.get(r0)
                com.oplus.gallery.foundation.util.collections.ExtraMap r4 = r6.e
                java.lang.Object r0 = r4.get(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r0 == 0) goto L_0x00bc
                java.lang.String r0 = "latLong"
                java.lang.Object r5 = r5.get(r0)
                boolean r2 = r5 instanceof double[]
                if (r2 == 0) goto L_0x009e
                double[] r5 = (double[]) r5
                goto L_0x009f
            L_0x009e:
                r5 = r3
            L_0x009f:
                r2 = 0
                if (r5 == 0) goto L_0x00b7
                com.oplus.gallery.foundation.util.collections.ExtraMap r6 = r6.e
                java.lang.Object r6 = r6.get(r0)
                boolean r0 = r6 instanceof double[]
                if (r0 == 0) goto L_0x00af
                r3 = r6
                double[] r3 = (double[]) r3
            L_0x00af:
                boolean r5 = java.util.Arrays.equals(r5, r3)
                if (r5 != r1) goto L_0x00b7
                r5 = r1
                goto L_0x00b8
            L_0x00b7:
                r5 = r2
            L_0x00b8:
                if (r5 == 0) goto L_0x00bb
                goto L_0x00bc
            L_0x00bb:
                r1 = r2
            L_0x00bc:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.h.needUpdateUI(com.oplus.aiunit.vision.uln):boolean");
        }

        @Override // com.oplus.aiunit.vision.vbb
        public final String toString() {
            return super.toString() + ", mimeType: " + this.f + ", fileSize=" + this.e.get((Object) "fileSize");
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i {

        /* renamed from: a  reason: collision with root package name */
        public final float f13748a;
        public final float b;
        public final float c;
        public final float d;

        public i(float f, float f2, float f3, float f4) {
            this.f13748a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Float.compare(this.f13748a, iVar.f13748a) == 0 && Float.compare(this.b, iVar.b) == 0 && Float.compare(this.c, iVar.c) == 0 && Float.compare(this.d, iVar.d) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.d) + ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f13748a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TransformData(scale=");
            sb.append(this.f13748a);
            sb.append(", toAngle=");
            sb.append(this.b);
            sb.append(", deltaTranslateRateX=");
            sb.append(this.c);
            sb.append(", deltaTranslateRateY=");
            return tue.b(sb, this.d, ')');
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j {

        /* renamed from: a  reason: collision with root package name */
        public final int f13749a;
        public final SectionDiffer<?> b;
        public final uvd c;

        public j(int i, SectionDiffer<?> sectionDiffer, uvd uvd) {
            Intrinsics.checkNotNullParameter(uvd, "itemViewDataSet");
            this.f13749a = i;
            this.b = sectionDiffer;
            this.c = uvd;
        }

        public final boolean equals(Object obj) {
            j jVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof j) && this.f13749a == (jVar = (j) obj).f13749a && Intrinsics.areEqual(this.b, jVar.b) && Intrinsics.areEqual(this.c, jVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = Integer.hashCode(this.f13749a) * 31;
            SectionDiffer<?> sectionDiffer = this.b;
            if (sectionDiffer == null) {
                i = 0;
            } else {
                i = sectionDiffer.hashCode();
            }
            return this.c.hashCode() + ((hashCode + i) * 31);
        }

        public final String toString() {
            return "ViewDataSet(dataCount=" + this.f13749a + ", dataDiffer=" + this.b + ", itemViewDataSet=" + this.c + ')';
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class k {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13750a;

        static {
            int[] iArr = new int[PlaybackState.values().length];
            try {
                iArr[PlaybackState.PREPARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaybackState.PLAYING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlaybackState.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlaybackState.STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlaybackState.COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13750a = iArr;
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends otg {
        public final String v;
        public final PresentationContentViewModel w;
        public final String x;

        public l(PresentationContentViewModel presentationContentViewModel, String str, com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, boolean z, fu1<qlc, vbb> fu1, int i, m mVar) {
            super(aVar, z, i, fu1, presentationContentViewModel, mVar);
            this.v = presentationContentViewModel.getTaskConfigStrategy().e(null);
            this.w = presentationContentViewModel;
            this.x = str;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.x;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.w;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.v;
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class m extends FunctionReferenceImpl implements Function2<qlc, Integer, vbb> {
        public m(Object obj) {
            super(2, obj, PresentationContentViewModel.class, "createViewData", "createViewData(Lcom/oplus/gallery/business_lib/model/data/base/item/MediaItem;I)Lcom/oplus/gallery/business_lib/ui/view/ItemViewData;", 0);
        }

        public final vbb invoke(qlc qlc, int i) {
            Intrinsics.checkNotNullParameter(qlc, "p0");
            return ((PresentationContentViewModel) this.receiver).D(i, qlc);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ vbb invoke(qlc qlc, Integer num) {
            return invoke(qlc, num.intValue());
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function1<Integer, String> {
        final /* synthetic */ PresentationContentViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(PresentationContentViewModel presentationContentViewModel) {
            super(1);
            this.this$0 = presentationContentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final String invoke(int i) {
            qlc qlc = (qlc) this.this$0.x.b(i);
            if (qlc != null) {
                return qlc.H();
            }
            return null;
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<Observer<rch>> {
        final /* synthetic */ PresentationContentViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(PresentationContentViewModel presentationContentViewModel) {
            super(0);
            this.this$0 = presentationContentViewModel;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(PresentationContentViewModel presentationContentViewModel, rch rch) {
            fbh fbh;
            Intrinsics.checkNotNullParameter(presentationContentViewModel, "this$0");
            int i = PresentationContentViewModel.X;
            presentationContentViewModel.getClass();
            if (rch != null) {
                fbh = new fbh();
                long j = rch.e;
                fbh.b = j;
                fbh.f4067a = (long) (rch.f * ((double) j));
                fbh.c = rch.c;
            } else {
                fbh = null;
            }
            MutableLiveData<fbh> mutableLiveData = presentationContentViewModel.T;
            if (!Intrinsics.areEqual(mutableLiveData.getValue(), fbh)) {
                mutableLiveData.postValue(fbh);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final Observer<rch> invoke() {
            return new qoh(this.this$0, 0);
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    @SourceDebugExtension({"SMAP\nPresentationContentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationContentViewModel.kt\ncom/oplus/gallery/cast_page/viewmodel/PresentationContentViewModel$playbackStateObserver$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1309:1\n1#2:1310\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<Observer<PlaybackState>> {
        final /* synthetic */ PresentationContentViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(PresentationContentViewModel presentationContentViewModel) {
            super(0);
            this.this$0 = presentationContentViewModel;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$3(PresentationContentViewModel presentationContentViewModel, PlaybackState playbackState) {
            PlayState playState;
            Intrinsics.checkNotNullParameter(presentationContentViewModel, "this$0");
            if (playbackState != null) {
                int i = PresentationContentViewModel.X;
                presentationContentViewModel.getClass();
                int i2 = k.f13750a[playbackState.ordinal()];
                PlayState playState2 = null;
                boolean z = true;
                if (i2 == 1) {
                    playState = PlayState.PREPARED;
                } else if (i2 == 2) {
                    playState = PlayState.PLAYING;
                } else if (i2 == 3) {
                    playState = PlayState.PAUSED;
                } else if (i2 == 4) {
                    playState = PlayState.STOPPED;
                } else if (i2 != 5) {
                    playState = null;
                } else {
                    playState = PlayState.COMPLETED;
                }
                if (playState != null) {
                    MutableLiveData<PlayState> mutableLiveData = presentationContentViewModel.U;
                    if (mutableLiveData.getValue() == playState) {
                        z = false;
                    }
                    if (z) {
                        playState2 = playState;
                    }
                    if (playState2 != null) {
                        mutableLiveData.postValue(playState2);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final Observer<PlaybackState> invoke() {
            return new roh(this.this$0, 0);
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<SectionViewModelSetManager> {
        final /* synthetic */ PresentationContentViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(PresentationContentViewModel presentationContentViewModel) {
            super(0);
            this.this$0 = presentationContentViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SectionViewModelSetManager invoke() {
            return new SectionViewModelSetManager(this.this$0);
        }
    }

    static {
        new Companion();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PresentationContentViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "viewModelApplication");
        new MutableLiveData();
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.y = new a(CoroutineScopeKt.plus(viewModelScope, ExecutorsKt.from(newSingleThreadExecutor)));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    public final vbb D(int i2, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Bundle bundle = new Bundle();
        bundle.putInt("key_require_specified_attrs", 1);
        return new h(super.D(i2, qlc), (String) this.v.b(i2), qlc.N(bundle), qlc.w());
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    /* renamed from: P */
    public final void prepareThumbnail(vbb vbb, int i2, Drawable drawable) {
        Intrinsics.checkNotNullParameter(vbb, "viewData");
    }

    public final snh V() {
        return (snh) ((ISectionViewModelSet) this.H.getValue()).a(snh.class);
    }

    public final kqh W() {
        return (kqh) ((ISectionViewModelSet) this.H.getValue()).a(kqh.class);
    }

    @MainThread
    public final void X(int i2) {
        h hVar;
        b bVar = this.z;
        MutableLiveData<Integer> mutableLiveData = bVar.f13742a;
        Integer value = mutableLiveData.getValue();
        MutableLiveData<h> mutableLiveData2 = bVar.b;
        h value2 = mutableLiveData2.getValue();
        h hVar2 = (h) PresentationContentViewModel.this.w.b(i2);
        Bundle bundle = null;
        if (hVar2 != null) {
            Intrinsics.checkNotNullParameter(hVar2, "srcItemViewData");
            String str = hVar2.f;
            Bundle bundle2 = hVar2.g;
            if (bundle2 != null) {
                bundle = new Bundle(bundle2);
            }
            hVar = new h(hVar2, str, bundle, hVar2.h);
        } else {
            hVar = null;
        }
        boolean z = !Intrinsics.areEqual(value2, hVar);
        kg8.i("PresentationContentViewModel", new e(value, i2, z, value2, hVar), 2);
        Integer value3 = mutableLiveData.getValue();
        if (value3 == null || i2 != value3.intValue()) {
            bd2.f(mutableLiveData, Integer.valueOf(i2));
        }
        if (z) {
            g gVar = new g(value2, hVar);
            bd2.f(mutableLiveData2, hVar);
            bd2.f(bVar.c, gVar);
        }
        this.A = 0.0f;
        this.B = 0.0f;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final BaseReloadTask<qlc, vbb> createReloadTask(com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, fu1<qlc, vbb> fu1, boolean z, String str) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
        l lVar = new l(this, str, aVar, z, fu1, this.C, new m(this));
        lVar.b = getTaskConfigStrategy().d(this, null);
        return lVar;
    }

    @Override // com.oplus.aiunit.vision.uha
    public final Lifecycle d() {
        return this.G;
    }

    @Override // com.oplus.aiunit.vision.uha
    public final void f(Lifecycle lifecycle) {
        if (!Intrinsics.areEqual(this.G, lifecycle)) {
            Lifecycle lifecycle2 = this.G;
            Lazy lazy = this.H;
            if (lifecycle2 != null) {
                lifecycle2.removeObserver((ISectionViewModelSet) lazy.getValue());
            }
            this.G = lifecycle;
            if (lifecycle != null) {
                lifecycle.addObserver((ISectionViewModelSet) lazy.getValue());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.uha
    public final Map<Class<? extends gla>, gla> g() {
        return MapsKt.mapOf(TuplesKt.to(snh.class, new snh(this, new ooh(this), new f(this), getSession(), this)), TuplesKt.to(kqh.class, new kqh(this, new poh(this), getSession(), this.y.f13741a)));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final fu1<qlc, vbb> getReloadInfo() {
        return this.D;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final int getSpanCount() {
        return this.C;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "PresentationContentViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void onActiveDataInfoUpdated(ListViewModel<qlc, vbb>.a aVar) {
        j jVar;
        obb<qlc> obb;
        int i2;
        String str;
        qlc qlc;
        fue fue;
        Intrinsics.checkNotNullParameter(aVar, "activeInfo");
        super.onActiveDataInfoUpdated(aVar);
        s6o.a();
        c cVar = this.E;
        Pools.SimplePool<c> simplePool = this.F;
        c acquire = simplePool.acquire();
        if (acquire == null) {
            acquire = new c(this);
        }
        fu1<qlc, vbb> fu1 = this.D;
        IntRange e2 = fu1.j.e();
        Intrinsics.checkNotNullParameter(e2, "<set-?>");
        acquire.f13743a = e2;
        vbb[] vbbArr = acquire.b;
        vbb[] vbbArr2 = (vbb[]) ArraysKt.h(fu1.b, vbbArr);
        int length = vbbArr.length;
        boolean z = false;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            vbb vbb = vbbArr[i3];
            int i5 = i4 + 1;
            if (vbb != null) {
                int position = vbb.getPosition();
                obb<qlc>[] obbArr = fu1.c;
                acquire.c[i4] = obbArr[position % obbArr.length];
            }
            i3++;
            i4 = i5;
        }
        this.E = acquire;
        if (cVar != null) {
            cVar.f13743a = IntRange.Companion.getEMPTY();
            ArraysKt.l(cVar.b, null);
            ArraysKt.l(cVar.c, null);
        }
        if (cVar != null) {
            simplePool.release(cVar);
        }
        SectionDiffer<qlc> sectionDiffer = aVar.b;
        MutableLiveData<d> mutableLiveData = this.u;
        d value = mutableLiveData.getValue();
        if (value != null) {
            jVar = value.b;
        } else {
            jVar = null;
        }
        int totalSize = getTotalSize();
        uvd uvd = this.w;
        bd2.f(mutableLiveData, new d(jVar, new j(totalSize, sectionDiffer, uvd)));
        b bVar = this.z;
        Integer value2 = bVar.f13742a.getValue();
        if (value2 == null) {
            kg8.i("PresentationContentViewModel", xoh.INSTANCE, 2);
        } else {
            int intValue = value2.intValue();
            h hVar = (h) uvd.b(intValue);
            if (hVar == null) {
                kg8.i("PresentationContentViewModel", yoh.INSTANCE, 2);
            } else {
                h value3 = bVar.b.getValue();
                if (value3 != null) {
                    if (!Intrinsics.areEqual(value3.getId(), hVar.getId())) {
                        kg8.i("PresentationContentViewModel", uoh.INSTANCE, 2);
                    } else if (Intrinsics.areEqual(value3, hVar)) {
                        kg8.i("PresentationContentViewModel", voh.INSTANCE, 2);
                    }
                }
                kg8.i("PresentationContentViewModel", new woh(intValue), 2);
                X(intValue);
            }
        }
        f2l f2l = this.P;
        if (f2l != null) {
            String str2 = f2l.c;
            Intrinsics.checkNotNullParameter(str2, "itemPath");
            PresentationContentViewModel presentationContentViewModel = PresentationContentViewModel.this;
            presentationContentViewModel.getClass();
            int i6 = f2l.d;
            kg8.i("PresentationContentViewModel", new a(str2, i6, bVar), 2);
            if (bVar.f.compareAndSet(true, false)) {
                obb<qlc>[] obbArr2 = presentationContentViewModel.D.c;
                int length2 = obbArr2.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length2) {
                        obb = null;
                        break;
                    }
                    obb = obbArr2[i7];
                    if (obb == null || (qlc = obb.b) == null || (fue = qlc.b) == null) {
                        str = null;
                    } else {
                        str = fue.toString();
                    }
                    if (Intrinsics.areEqual(str, str2)) {
                        break;
                    }
                    i7++;
                }
                if (obb != null) {
                    i2 = obb.f7968a;
                } else {
                    i2 = -1;
                }
                if (i2 >= 0) {
                    e eVar = new e(str2, i2);
                    kg8.i("PresentationContentViewModel", new b(eVar), 2);
                    bVar.b(eVar);
                    return;
                }
                if (i6 >= 0 && i6 < Companion.c(presentationContentViewModel.u)) {
                    z = true;
                }
                if (z) {
                    e eVar2 = new e(str2, i6);
                    kg8.i("PresentationContentViewModel", new c(eVar2), 2);
                    bVar.b(eVar2);
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(PresentationContentViewModel.this, Dispatchers.getMain(), null, new d(presentationContentViewModel, bVar, str2, null), 2, null);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ISectionViewModelSet iSectionViewModelSet = (ISectionViewModelSet) this.H.getValue();
        Intrinsics.checkNotNull(iSectionViewModelSet, "null cannot be cast to non-null type com.oplus.gallery.foundation.arch.sectionpage.SectionViewModelSetManager");
        ((SectionViewModelSetManager) iSectionViewModelSet).b();
        CoroutineScopeKt.cancel$default(this.y.f13741a, null, 1, null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onCreate() {
        super.onCreate();
        W().f.observeForever((Observer) this.V.getValue());
        W().g.observeForever((Observer) this.W.getValue());
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onDestroy() {
        super.onDestroy();
        W().f.removeObserver((Observer) this.V.getValue());
        W().g.removeObserver((Observer) this.W.getValue());
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStart() {
        super.onStart();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setReloadInfo(fu1<qlc, vbb> fu1) {
        Intrinsics.checkNotNullParameter(fu1, "<set-?>");
        this.D = fu1;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setSpanCount(int i2) {
        this.C = i2;
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function1<Integer, h> {
        final /* synthetic */ PresentationContentViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(PresentationContentViewModel presentationContentViewModel) {
            super(1);
            this.this$0 = presentationContentViewModel;
        }

        public final h invoke(int i) {
            c cVar = this.this$0.E;
            if (cVar == null) {
                return null;
            }
            IntRange intRange = cVar.f13743a;
            if (!(i <= intRange.getLast() && intRange.getFirst() <= i)) {
                return null;
            }
            vbb vbb = cVar.b[i % cVar.d.D.n];
            if (vbb instanceof h) {
                return (h) vbb;
            }
            return null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ h invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function1<Integer, qlc> {
        final /* synthetic */ PresentationContentViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(PresentationContentViewModel presentationContentViewModel) {
            super(1);
            this.this$0 = presentationContentViewModel;
        }

        public final qlc invoke(int i) {
            obb<qlc> obb;
            c cVar = this.this$0.E;
            if (cVar == null) {
                return null;
            }
            IntRange intRange = cVar.f13743a;
            if (!(i <= intRange.getLast() && intRange.getFirst() <= i)) {
                obb = null;
            } else {
                obb = cVar.c[i % cVar.d.D.n];
            }
            if (obb != null) {
                return obb.b;
            }
            return null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ qlc invoke(Integer num) {
            return invoke(num.intValue());
        }
    }
}
