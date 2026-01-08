package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Range;
import android.util.Size;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMapKt;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.b4a;
import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.qk5;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.channel.client.data.Action;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.abilities.config.SensitiveFuncBanItem;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import com.oplus.tblplayer.monitor.ErrorCode;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: EliminateVM.kt */
@SourceDebugExtension({"SMAP\nEliminateVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,2013:1\n1855#2,2:2014\n1855#2,2:2016\n1855#2,2:2018\n1855#2,2:2020\n29#3:2022\n81#4:2023\n*S KotlinDebug\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM\n*L\n432#1:2014,2\n435#1:2016,2\n490#1:2018,2\n493#1:2020,2\n614#1:2022\n614#1:2023\n*E\n"})
/* loaded from: classes10.dex */
public final class f47 extends s96 {
    public final d A;
    public final e47 B;
    public Job C;
    public com.oplus.gallery.business_lib.supertext.a D;
    public String E;
    public k8i<List<sl6>> f;
    public k8i<EliminateType> g;
    public k8i<w37> h;
    public k8i<cue> i;
    public k8i<due> j;
    public k8i<qde> k;
    public final List<Pair<String, Function1<cee, Unit>>> s;
    public final List<Pair<String, kui<Unit>>> t;
    public final Lazy u;
    public boolean y;
    public final Lazy l = LazyKt.lazy(s.INSTANCE);
    public final Lazy m = LazyKt.lazy(t.INSTANCE);
    public final b0 n = new b0(this);
    public final e0 o = new e0(this);
    public final m p = new m(this);
    public final p q = new p(this);
    public final z r = new z(this);
    public final Lazy v = LazyKt.lazy(v.INSTANCE);
    public final Lazy w = LazyKt.lazy(r.INSTANCE);
    public final ArrayList<w37> x = new ArrayList<>();
    public EliminateType z = EliminateType.AI;

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends c {
        public boolean i;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a() {
            super(AvEffect.g.f14104a, Constant.CMD_PHOTO_COMPLETE);
            Intrinsics.checkNotNullParameter(Constant.CMD_PHOTO_COMPLETE, "command");
        }

        @Override // com.oplus.aiunit.vision.f47.c, com.oplus.aiunit.vision.yde
        public final void l(yde yde) {
            Intrinsics.checkNotNullParameter(yde, "operatingRecord");
            super.l(yde);
            if (yde instanceof a) {
                this.i = ((a) yde).i | this.i;
            }
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isEliminateAllPasserby;
        final /* synthetic */ u17 $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(u17 u17, boolean z) {
            super(0);
            this.$path = u17;
            this.$isEliminateAllPasserby = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "postRequestEliminate: path=" + this.$path + ", isEliminateAllPasserby=" + this.$isEliminateAllPasserby;
        }
    }

    /* compiled from: EliminateVM.kt */
    @SourceDebugExtension({"SMAP\nEliminateVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$AiEliminateVMImpl\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2013:1\n29#2:2014\n81#3:2015\n1#4:2016\n1#4:2037\n1549#5:2017\n1620#5,3:2018\n766#5:2021\n857#5,2:2022\n1747#5,3:2024\n1603#5,9:2027\n1855#5:2036\n1856#5:2038\n1612#5:2039\n1549#5:2040\n1620#5,3:2041\n1045#5:2044\n1855#5,2:2045\n1549#5:2047\n1620#5,3:2048\n1559#5:2051\n1590#5,4:2052\n1549#5:2056\n1620#5,3:2057\n1549#5:2060\n1620#5,3:2061\n1549#5:2064\n1620#5,3:2065\n1549#5:2068\n1620#5,3:2069\n1549#5:2072\n1620#5,3:2073\n1549#5:2076\n1620#5,3:2077\n1549#5:2080\n1620#5,3:2081\n1549#5:2084\n1620#5,3:2085\n1549#5:2088\n1620#5,3:2089\n1549#5:2092\n1620#5,3:2093\n1549#5:2096\n1620#5,3:2097\n1747#5,3:2100\n*S KotlinDebug\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$AiEliminateVMImpl\n*L\n981#1:2014\n981#1:2015\n1350#1:2037\n1224#1:2017\n1224#1:2018,3\n1301#1:2021\n1301#1:2022,2\n1337#1:2024,3\n1350#1:2027,9\n1350#1:2036\n1350#1:2038\n1350#1:2039\n1350#1:2040\n1350#1:2041,3\n1350#1:2044\n1353#1:2045,2\n1370#1:2047\n1370#1:2048,3\n1403#1:2051\n1403#1:2052,4\n1418#1:2056\n1418#1:2057,3\n1419#1:2060\n1419#1:2061,3\n1420#1:2064\n1420#1:2065,3\n1421#1:2068\n1421#1:2069,3\n1422#1:2072\n1422#1:2073,3\n1423#1:2076\n1423#1:2077,3\n1424#1:2080\n1424#1:2081,3\n1575#1:2084\n1575#1:2085,3\n1604#1:2088\n1604#1:2089,3\n1631#1:2092\n1631#1:2093,3\n1632#1:2096\n1632#1:2097,3\n1636#1:2100,3\n*E\n"})
    /* loaded from: classes10.dex */
    public final class b extends d {
        public gc c;
        public EliminateState d;
        public final i e;
        public Job f;
        public Job g;
        public d4a h;
        public boolean i;
        public yde j;
        public boolean k;
        public boolean l;
        public h m;
        public g.a n;
        public boolean p;
        public d4a q;
        public k47 r;
        public boolean s;
        public j t;
        public int v;
        public final t w;
        public final s x;
        public final r y;
        public final d z;
        public final g o = new g();
        public final Lazy u = LazyKt.lazy(g.INSTANCE);
        public final g47 A = new g47();
        public final h47 B = new h47();
        public final c C = new c(this);

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f3958a;

            static {
                int[] iArr = new int[EliminateType.values().length];
                try {
                    iArr[EliminateType.AI.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EliminateType.MANUAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EliminateType.PASSERBY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f3958a = iArr;
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class a0 extends Lambda implements Function0<String> {
            public static final a0 INSTANCE = new a0();

            public a0() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[waitUntilPrepared] timeout";
            }
        }

        /* compiled from: EliminateVM.kt */
        /* renamed from: com.oplus.aiunit.vision.f47$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0176b extends Lambda implements Function0<String> {
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0176b(b bVar) {
                super(0);
                this.this$0 = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[cancelSegment] segmentJob=" + this.this$0.f + ", segmentUsage=" + this.this$0.h;
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class c implements d4a.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ b f3959a;

            public c(b bVar) {
                this.f3959a = bVar;
            }

            @Override // com.oplus.aiunit.vision.d4a.a
            public final void a(Object obj, String str) {
                Intrinsics.checkNotNullParameter(str, "key");
                b bVar = this.f3959a;
                if (!bVar.k) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    bVar.B((Map) obj);
                }
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class d implements d4a.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ b f3960a;
            public final /* synthetic */ f47 b;

            public d(b bVar, f47 f47) {
                this.f3960a = bVar;
                this.b = f47;
            }

            @Override // com.oplus.aiunit.vision.d4a.a
            public final void a(Object obj, String str) {
                Intrinsics.checkNotNullParameter(str, "key");
                kg8.c("EliminateVM", 3, new m47(str, obj));
                if (!this.f3960a.k) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.b.r(new w37(EliminateState.COMPLETING_PROGRESS, null, ((Integer) obj).intValue(), 0, false, 26));
                }
            }
        }

        /* compiled from: EliminateVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$AiEliminateVMImpl$detectPasserby$1", f = "EliminateVM.kt", i = {0}, l = {1461}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
        @SourceDebugExtension({"SMAP\nEliminateVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$AiEliminateVMImpl$detectPasserby$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2013:1\n1#2:2014\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isPasserbyClick;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ b this$0;
            final /* synthetic */ f47 this$1;

            /* compiled from: EliminateVM.kt */
            /* loaded from: classes10.dex */
            public static final class a extends Lambda implements Function1<mp6, Unit> {
                final /* synthetic */ boolean $isPasserbyClick;
                final /* synthetic */ C0178b $passerbyCountObserver;
                final /* synthetic */ c $passerbyDetectObserver;
                final /* synthetic */ d4a $this_apply;
                final /* synthetic */ b this$0;

                /* compiled from: EliminateVM.kt */
                /* renamed from: com.oplus.aiunit.vision.f47$b$e$a$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0177a extends Lambda implements Function0<String> {
                    final /* synthetic */ mp6 $it;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0177a(mp6 mp6) {
                        super(0);
                        this.$it = mp6;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[detectPasserby] onResult: " + this.$it;
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(b bVar, d4a d4a, boolean z, c cVar, C0178b bVar2) {
                    super(1);
                    this.this$0 = bVar;
                    this.$this_apply = d4a;
                    this.$isPasserbyClick = z;
                    this.$passerbyDetectObserver = cVar;
                    this.$passerbyCountObserver = bVar2;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
                    invoke(mp6);
                    return Unit.INSTANCE;
                }

                public final void invoke(mp6 mp6) {
                    PasserbyState passerbyState;
                    g.a aVar;
                    yde yde;
                    Object obj;
                    Intrinsics.checkNotNullParameter(mp6, "it");
                    kg8.c("EliminateVM", 3, new C0177a(mp6));
                    if (!this.this$0.l) {
                        Map map = (Map) this.$this_apply.a(Constant.STORE_KEY_PASSERBY_DETECT_SEGMENT_INFO);
                        a aVar2 = null;
                        if (map != null) {
                            b bVar = this.this$0;
                            Object obj2 = map.get(Constant.DETECT_SEGMENT_INFO_MAP_KEY_MASK);
                            Bitmap bitmap = obj2 instanceof Bitmap ? (Bitmap) obj2 : null;
                            if (bitmap != null) {
                                Object obj3 = map.get(Constant.DETECT_SEGMENT_INFO_MAP_KEY_MASK_ARRAY);
                                byte[] bArr = obj3 instanceof byte[] ? (byte[]) obj3 : null;
                                if (!(bArr == null || (obj = map.get(Constant.DETECT_SEGMENT_INFO_MAP_KEY_MASK_METADATA)) == null)) {
                                    bVar.m = new h(bitmap, bArr, obj);
                                }
                            }
                        }
                        zte zte = new zte(null, CollectionsKt.emptyList(), false);
                        int i = mp6.c;
                        if (i == 0) {
                            passerbyState = null;
                        } else if (i == 332) {
                            passerbyState = PasserbyState.CONTENT_SENSITIVE;
                        } else if (i != 336) {
                            switch (i) {
                                case Constant.CODE_NETWORK_UNAVAILABLE:
                                    passerbyState = PasserbyState.ERROR_NETWORK_UNAVAILABLE;
                                    break;
                                case Constant.CODE_LOW_MEMORY_ERROR:
                                    passerbyState = PasserbyState.ERROR_LOW_MEMORY;
                                    break;
                                case Constant.CODE_HIGH_TEMPERATURE_ERROR:
                                    passerbyState = PasserbyState.ERROR_HIGH_TEMPERATURE;
                                    break;
                                default:
                                    passerbyState = PasserbyState.ERROR_UNKNOWN;
                                    break;
                            }
                        } else {
                            passerbyState = PasserbyState.DETECT_SUCCESS;
                        }
                        if (passerbyState != null) {
                            this.this$0.C(passerbyState, null, zte, this.$isPasserbyClick);
                        }
                        int i2 = mp6.c;
                        if (i2 == 0) {
                            this.this$0.D(true);
                        } else if (i2 != 336) {
                            this.this$0.B(MapsKt.emptyMap());
                        } else {
                            b bVar2 = this.this$0;
                            g.a aVar3 = bVar2.n;
                            if (aVar3 != null) {
                                List emptyList = CollectionsKt.emptyList();
                                Intrinsics.checkNotNullParameter(emptyList, "layerInfos");
                                aVar = new g.a(aVar3.f3973a, emptyList);
                            } else {
                                aVar = null;
                            }
                            bVar2.n = aVar;
                            xpa xpa = f47.this.c;
                            if (xpa != null) {
                                AvEffect.g.f14104a.getClass();
                                yde = (yde) han.d(xpa, "OperatingVM/FindRecord", AvEffect.g.b);
                            } else {
                                yde = null;
                            }
                            if (yde instanceof a) {
                                aVar2 = (a) yde;
                            }
                            if (aVar2 != null) {
                                aVar2.i = true;
                            }
                        }
                        this.$this_apply.h(Constant.IMME_KEY_PASSERBY_LAYER, this.$passerbyDetectObserver);
                        this.$this_apply.h(Constant.IMME_KEY_PASSERBY_COUNT, this.$passerbyCountObserver);
                    }
                }
            }

            /* compiled from: EliminateVM.kt */
            /* renamed from: com.oplus.aiunit.vision.f47$b$e$b  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0178b implements d4a.a {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ b f3961a;

                public C0178b(b bVar) {
                    this.f3961a = bVar;
                }

                @Override // com.oplus.aiunit.vision.d4a.a
                public final void a(Object obj, String str) {
                    Intrinsics.checkNotNullParameter(str, "key");
                    if (!this.f3961a.l) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        y37.n.add(Integer.valueOf(((Integer) obj).intValue()));
                    }
                }
            }

            /* compiled from: EliminateVM.kt */
            /* loaded from: classes10.dex */
            public static final class c implements d4a.a {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ b f3962a;

                public c(b bVar) {
                    this.f3962a = bVar;
                }

                @Override // com.oplus.aiunit.vision.d4a.a
                public final void a(Object obj, String str) {
                    String str2;
                    cee cee;
                    Intrinsics.checkNotNullParameter(str, "key");
                    kg8.c("EliminateVM", 3, new n47(str, obj));
                    b bVar = this.f3962a;
                    if (!bVar.l) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        int i = bVar.v;
                        bVar.v = i + 1;
                        g.a aVar = new g.a(i, b.q(bVar, (Map) obj));
                        bVar.n = aVar;
                        xpa xpa = f47.this.c;
                        if (xpa == null || (cee = (cee) han.b(xpa, "OperatingVM/Record")) == null || (str2 = String.valueOf(cee.f2759a.hashCode())) == null) {
                            str2 = "default_passerby_layer_list_cache_key";
                        }
                        g gVar = bVar.o;
                        gVar.getClass();
                        Intrinsics.checkNotNullParameter(str2, "key");
                        Intrinsics.checkNotNullParameter(aVar, "detectInfo");
                        kg8.c("PasserbyDetectInfoCache", 3, new h57(str2, aVar));
                        gVar.f3972a.put(str2, aVar);
                    }
                }
            }

            /* compiled from: EliminateVM.kt */
            /* loaded from: classes10.dex */
            public /* synthetic */ class d {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f3963a;

                static {
                    int[] iArr = new int[EliminateState.values().length];
                    try {
                        iArr[EliminateState.ERROR_NETWORK_UNAVAILABLE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EliminateState.ERROR_LOW_MEMORY.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EliminateState.ERROR_HIGH_TEMPERATURE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[EliminateState.ERROR_CONTENT_NOT_SUPPORT.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f3963a = iArr;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(b bVar, f47 f47, boolean z, Continuation<? super e> continuation) {
                super(2, continuation);
                this.this$0 = bVar;
                this.this$1 = f47;
                this.$isPasserbyClick = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                e eVar = new e(this.this$0, this.this$1, this.$isPasserbyClick, continuation);
                eVar.L$0 = obj;
                return eVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i;
                PasserbyState passerbyState;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.this$0;
                    this.L$0 = (CoroutineScope) this.L$0;
                    this.label = 1;
                    obj = bVar.z(false, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 == 1) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j jVar = (j) obj;
                if (jVar == null) {
                    b bVar2 = this.this$0;
                    f47 f47 = this.this$1;
                    EliminateState eliminateState = bVar2.d;
                    if (eliminateState == null) {
                        i = -1;
                    } else {
                        i = d.f3963a[eliminateState.ordinal()];
                    }
                    if (i == 1) {
                        passerbyState = PasserbyState.ERROR_NETWORK_UNAVAILABLE;
                    } else if (i == 2) {
                        passerbyState = PasserbyState.ERROR_LOW_MEMORY;
                    } else if (i == 3) {
                        passerbyState = PasserbyState.ERROR_HIGH_TEMPERATURE;
                    } else if (i != 4) {
                        passerbyState = PasserbyState.ERROR_UNKNOWN;
                    } else {
                        passerbyState = PasserbyState.CONTENT_SENSITIVE;
                    }
                    f47.q(f47, passerbyState, null, null, true, 14);
                    return Unit.INSTANCE;
                }
                boolean z = jVar.b;
                if (!z) {
                    f47.q(this.this$1, PasserbyState.NOT_SUPPORT_IMAGE_SIZE, null, null, true, 14);
                    return Unit.INSTANCE;
                }
                a0k a0k = this.this$1.f9810a.b;
                AvEffect.g gVar = AvEffect.g.f14104a;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to(Constants.GLOBAL_KEY_EXECUTE_COMMAND, Constant.CMD_PASSERBY_DETECT);
                Map mutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(Constant.SEGMENT_INFO_MAP_KEY_SEGMENT_INFO, jVar.f3978a), TuplesKt.to(Constant.SEGMENT_INFO_MAP_KEY_IS_SIZE_SUPPORT, Boxing.boxBoolean(z)));
                Bitmap bitmap = jVar.c;
                if (bitmap != null) {
                    mutableMapOf.put(Constant.SEGMENT_INFO_MAP_KEY_MASK, bitmap);
                }
                byte[] bArr = jVar.d;
                if (bArr != null) {
                    mutableMapOf.put(Constant.SEGMENT_INFO_MAP_KEY_MASK_ARRAY, bArr);
                }
                Unit unit = Unit.INSTANCE;
                pairArr[1] = TuplesKt.to(Constant.STORE_KEY_PHOTO_SEGMENT_INFO, mutableMapOf);
                pairArr[2] = TuplesKt.to("passerby_detect_time", Boxing.boxLong(System.currentTimeMillis()));
                d4a d2 = a0k.d(gVar, ArrayMapKt.arrayMapOf(pairArr));
                if (d2 != null) {
                    b bVar3 = this.this$0;
                    boolean z2 = this.$isPasserbyClick;
                    c cVar = new c(bVar3);
                    C0178b bVar4 = new C0178b(bVar3);
                    fh1 fh1 = (fh1) d2;
                    fh1.e(Constant.IMME_KEY_PASSERBY_LAYER, cVar);
                    fh1.e(Constant.IMME_KEY_PASSERBY_COUNT, bVar4);
                    fh1.g(new a(bVar3, d2, z2, cVar, bVar4));
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<String> {
            final /* synthetic */ List<Integer> $curLayerIds;
            final /* synthetic */ List<Integer> $targetLayerIds;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(List<Integer> list, List<Integer> list2) {
                super(0);
                this.$curLayerIds = list;
                this.$targetLayerIds = list2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[diffPasserbyLayerList] curLayerIds=" + this.$curLayerIds + ", targetLayerIds=" + this.$targetLayerIds;
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class g extends Lambda implements Function0<Set<Integer>> {
            public static final g INSTANCE = new g();

            public g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Set<Integer> invoke() {
                return new LinkedHashSet();
            }
        }

        /* compiled from: EliminateVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$AiEliminateVMImpl", f = "EliminateVM.kt", i = {0, 0, 0}, l = {1123}, m = "loadSegmentData", n = {"this", "needSendState", "waitTime"}, s = {"L$0", "Z$0", "J$0"})
        /* loaded from: classes10.dex */
        public static final class h extends ContinuationImpl {
            long J$0;
            Object L$0;
            boolean Z$0;
            int label;
            /* synthetic */ Object result;
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public h(b bVar, Continuation<? super h> continuation) {
                super(continuation);
                this.this$0 = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return this.this$0.z(false, this);
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class i extends Lambda implements Function0<String> {
            public static final i INSTANCE = new i();

            public i() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[loadSegmentData] timeout";
            }
        }

        /* compiled from: EliminateVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$AiEliminateVMImpl$notifyWindowFocusChanged$1", f = "EliminateVM.kt", i = {}, l = {944}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ b this$0;

            /* compiled from: EliminateVM.kt */
            @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$AiEliminateVMImpl$notifyWindowFocusChanged$1$1", f = "EliminateVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* loaded from: classes10.dex */
            public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ b this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(b bVar, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.this$0 = bVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        gc gcVar = this.this$0.c;
                        if (gcVar != null) {
                            gcVar.a();
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public j(b bVar, Continuation<? super j> continuation) {
                super(2, continuation);
                this.this$0 = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new j(this.this$0, continuation);
            }

            /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                GalleryApplication galleryApplication;
                AutoCloseable autoCloseable;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    f47 f47 = f47.this;
                    Context applicationContext = f47.d.getApplicationContext();
                    th = 0;
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(yla.class);
                    } else {
                        autoCloseable = th;
                    }
                    yla yla = (yla) autoCloseable;
                    if (yla != null) {
                        try {
                            yla.U6(f47.d, "is_agree_ai_unit_privacy");
                            Unit unit = Unit.INSTANCE;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                    a aVar = new a(this.this$0, th);
                    this.label = 1;
                    if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class k extends Lambda implements Function0<Unit> {
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public k(b bVar) {
                super(0);
                this.this$0 = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                xpa xpa = f47.this.c;
                if (xpa != null) {
                    han.e(xpa, "OperatingVM/Action", new qde(R$id.action_finish_strategy));
                }
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class l extends Lambda implements Function1<NotificationAction, Unit> {
            final /* synthetic */ f47 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public l(f47 f47) {
                super(1);
                this.this$0 = f47;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
                invoke(notificationAction);
                return Unit.INSTANCE;
            }

            public final void invoke(NotificationAction notificationAction) {
                Intrinsics.checkNotNullParameter(notificationAction, "it");
                xpa xpa = this.this$0.c;
                if (xpa != null) {
                    han.e(xpa, "NotificationVM/NotificationAction", notificationAction);
                }
            }
        }

        /* compiled from: EliminateVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$AiEliminateVMImpl$onDestroy$2", f = "EliminateVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public m(b bVar, Continuation<? super m> continuation) {
                super(2, continuation);
                this.this$0 = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new m(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                Unit unit;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    i iVar = this.this$0.e;
                    iVar.b.f3021a.clear();
                    qk5 qk5 = iVar.c;
                    qk5.getClass();
                    try {
                        Result.Companion companion = Result.Companion;
                        qk5.a(qk5.f9031a);
                        fl5 fl5 = qk5.c;
                        if (fl5 != null) {
                            fl5.close();
                            fl5.k(fl5.f4183a);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        obj2 = Result.m99constructorimpl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r3 = Result.m102exceptionOrNullimpl(obj2);
                    if (r3 != null) {
                        v83.f("clear, fail: ", r3, "ByteArrayDiskCache", 3, null);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class n extends Lambda implements Function0<String> {
            public static final n INSTANCE = new n();

            public n() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onStart],eliminateStatusPub continue publish";
            }
        }

        /* compiled from: EliminateVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$AiEliminateVMImpl$onStart$2", f = "EliminateVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ w37 $eliminateStatus;
            int label;
            final /* synthetic */ f47 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public o(f47 f47, w37 w37, Continuation<? super o> continuation) {
                super(2, continuation);
                this.this$0 = f47;
                this.$eliminateStatus = w37;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new o(this.this$0, this.$eliminateStatus, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    k8i<w37> k8i = this.this$0.h;
                    if (k8i != null) {
                        w37 w37 = this.$eliminateStatus;
                        Intrinsics.checkNotNullExpressionValue(w37, "$eliminateStatus");
                        k8i.a(w37);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class p extends Lambda implements Function0<String> {
            public static final p INSTANCE = new p();

            public p() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onStop],currently running algorithm is client";
            }
        }

        /* compiled from: EliminateVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$AiEliminateVMImpl$postSegment$1", f = "EliminateVM.kt", i = {}, l = {ErrorCode.REASON_DS_HTTP_INVALID_CONTENT}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class q extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public q(b bVar, Continuation<? super q> continuation) {
                super(2, continuation);
                this.this$0 = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new q(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    kg8.b("EliminateVM", 3, "[performSegment]");
                    b bVar = this.this$0;
                    this.label = 1;
                    if (b.r(bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Job job = this.this$0.f;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.this$0.f = null;
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((q) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class r implements d4a.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ b f3964a;
            public final /* synthetic */ f47 b;

            public r(b bVar, f47 f47) {
                this.f3964a = bVar;
                this.b = f47;
            }

            @Override // com.oplus.aiunit.vision.d4a.a
            public final void a(Object obj, String str) {
                Intrinsics.checkNotNullParameter(str, "key");
                kg8.c("EliminateVM", 3, new z47(str, obj));
                b bVar = this.f3964a;
                if (!bVar.k) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    this.b.r(new w37(EliminateState.PRE_COMPLETE_RESULT, b.q(bVar, (Map) obj), 0, 0, false, 28));
                }
            }
        }

        /* compiled from: EliminateVM.kt */
        @SourceDebugExtension({"SMAP\nEliminateVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$AiEliminateVMImpl$recognizeLayerObserver$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2013:1\n1549#2:2014\n1620#2,3:2015\n*S KotlinDebug\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$AiEliminateVMImpl$recognizeLayerObserver$1\n*L\n807#1:2014\n807#1:2015,3\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class s implements d4a.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ b f3965a;
            public final /* synthetic */ f47 b;

            public s(b bVar, f47 f47) {
                this.f3965a = bVar;
                this.b = f47;
            }

            @Override // com.oplus.aiunit.vision.d4a.a
            public final void a(Object obj, String str) {
                int i;
                Bitmap bitmap;
                Intrinsics.checkNotNullParameter(str, "key");
                kg8.c("EliminateVM", 3, new a57(str, obj));
                b bVar = this.f3965a;
                if (!bVar.k) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    ArrayList q = b.q(bVar, (Map) obj);
                    j jVar = bVar.t;
                    if (jVar != null) {
                        EliminateState eliminateState = EliminateState.LAYER_RECOGNIZED;
                        byte[] bArr = jVar.d;
                        if (!(bArr == null || (bitmap = jVar.c) == null)) {
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(q, 10));
                            Iterator it = q.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Integer.valueOf(((vkb) it.next()).f11305a));
                            }
                            Bitmap u = b.u(bArr, width, height, arrayList);
                            if (u != null) {
                                int width2 = u.getWidth();
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = q.iterator();
                                while (it2.hasNext()) {
                                    RectF rectF = ((vkb) it2.next()).e;
                                    if (rectF != null) {
                                        arrayList2.add(rectF);
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    RectF rectF2 = (RectF) it3.next();
                                    arrayList3.add(Range.create(Integer.valueOf((int) rectF2.left), Integer.valueOf((int) rectF2.right)));
                                }
                                List<Range> sortedWith = CollectionsKt.sortedWith(arrayList3, new o47());
                                Ref.IntRef intRef = new Ref.IntRef();
                                int i2 = 0;
                                for (Range range : sortedWith) {
                                    Comparable lower = range.getLower();
                                    Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
                                    intRef.element = Math.max(((Number) range.getUpper()).intValue() - Math.max(((Number) lower).intValue(), i2), 0) + intRef.element;
                                    Comparable upper = range.getUpper();
                                    Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
                                    i2 = Math.max(i2, ((Number) upper).intValue());
                                }
                                kg8.c("EliminateVM", 3, new p47(intRef));
                                int i3 = intRef.element;
                                if (i3 <= 0) {
                                    kg8.l("EliminateVM", 3, "[calculatePreCompleteEffectDuration] realLayerLength less than 0", null);
                                } else {
                                    Ref.IntRef intRef2 = new Ref.IntRef();
                                    intRef2.element = (int) ((((float) 2500) * ((float) width2)) / ((float) i3));
                                    intRef2.element = ((Number) tgc.f(2500, Integer.valueOf(intRef2.element), 6000)).intValue();
                                    kg8.c("EliminateVM", 3, new l47(width2, i3, intRef2));
                                    i = intRef2.element;
                                    this.b.r(new w37(eliminateState, q, 0, i, false, 20));
                                }
                            }
                        }
                        i = 6000;
                        this.b.r(new w37(eliminateState, q, 0, i, false, 20));
                    }
                    Lazy lazy = bVar.u;
                    ((Set) lazy.getValue()).clear();
                    Set set = (Set) lazy.getValue();
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(q, 10));
                    Iterator it4 = q.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(Integer.valueOf(((vkb) it4.next()).f11305a));
                    }
                    set.addAll(arrayList4);
                }
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class t implements d4a.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ b f3966a;
            public final /* synthetic */ f47 b;

            public t(b bVar, f47 f47) {
                this.f3966a = bVar;
                this.b = f47;
            }

            @Override // com.oplus.aiunit.vision.d4a.a
            public final void a(Object obj, String str) {
                Intrinsics.checkNotNullParameter(str, "key");
                kg8.c("EliminateVM", 3, new b57(str, obj));
                b bVar = this.f3966a;
                if (!bVar.k) {
                    this.b.r(new w37(EliminateState.LAYER_RECOGNIZE_START, null, 0, 0, bVar.s, 14));
                }
            }
        }

        /* compiled from: EliminateVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$AiEliminateVMImpl", f = "EliminateVM.kt", i = {0, 0, 0, 0, 0}, l = {1165}, m = "requestEliminate", n = {"this", "path", "bitmapWidth", "bitmapHeight", "isEliminateAllPasserby"}, s = {"L$0", "L$1", "I$0", "I$1", "Z$0"})
        /* loaded from: classes10.dex */
        public static final class u extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            boolean Z$0;
            int label;
            /* synthetic */ Object result;
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public u(b bVar, Continuation<? super u> continuation) {
                super(continuation);
                this.this$0 = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return this.this$0.p(null, 0, 0, false, this);
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class v extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isEliminateAllPasserby;
            final /* synthetic */ u17 $path;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public v(u17 u17, boolean z) {
                super(0);
                this.$path = u17;
                this.$isEliminateAllPasserby = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[requestEliminate] path=" + this.$path + ", isEliminateAllPasserby=" + this.$isEliminateAllPasserby;
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class w extends Lambda implements Function0<String> {
            final /* synthetic */ yde $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public w(yde yde) {
                super(0);
                this.$this_apply = yde;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[requestEliminate] record=" + this.$this_apply;
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class x extends Lambda implements Function1<d4a, Unit> {
            final /* synthetic */ boolean $isEliminateAllPasserby;
            final /* synthetic */ j $segmentData;
            final /* synthetic */ yde $this_apply;
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public x(b bVar, boolean z, j jVar, yde yde) {
                super(1);
                this.this$0 = bVar;
                this.$isEliminateAllPasserby = z;
                this.$segmentData = jVar;
                this.$this_apply = yde;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
                invoke(d4a);
                return Unit.INSTANCE;
            }

            public final void invoke(d4a d4a) {
                if (d4a != null) {
                    b bVar = this.this$0;
                    boolean z = this.$isEliminateAllPasserby;
                    j jVar = this.$segmentData;
                    yde yde = this.$this_apply;
                    bVar.s = z;
                    bVar.t = jVar;
                    d4a.e(Constant.IMME_KEY_RECOGNIZE_START, bVar.w);
                    d4a.e(Constant.IMME_KEY_RECOGNIZED_LAYER, bVar.x);
                    d4a.e(Constant.IMME_KEY_PRE_COMPLETE_LAYER, bVar.y);
                    d4a.e(Constant.IMME_KEY_COMPLETING_PROGRESS, bVar.z);
                    d4a.e(Constant.IMME_KEY_RECOGNIZE_IS_LAYER_SELECTED, bVar.A);
                    d4a.e(Constant.IMME_KEY_RECOGNIZE_FLAG_TYPE, bVar.B);
                    d4a.e(Constant.IMME_KEY_COMPLETE_RESPONSE_RESULT, bVar.C);
                    k47 k47 = new k47(bVar, f47.this, yde, d4a);
                    bVar.r = k47;
                    d4a.g(k47);
                    bVar.q = d4a;
                }
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class y extends Lambda implements Function0<String> {
            public static final y INSTANCE = new y();

            public y() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "updatePasserbyWithLayerInfoList: passerbyDetectSegmentInfo is null";
            }
        }

        /* compiled from: EliminateVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$AiEliminateVMImpl", f = "EliminateVM.kt", i = {0, 0}, l = {1088}, m = "waitUntilPrepared", n = {"this", "waitTime"}, s = {"L$0", "J$0"})
        /* loaded from: classes10.dex */
        public static final class z extends ContinuationImpl {
            long J$0;
            Object L$0;
            int label;
            /* synthetic */ Object result;
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public z(b bVar, Continuation<? super z> continuation) {
                super(continuation);
                this.this$0 = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return this.this$0.E(this);
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
            super();
            this.e = new i(f47.this.d);
            this.w = new t(this, f47.this);
            this.x = new s(this, f47.this);
            this.y = new r(this, f47.this);
            this.z = new d(this, f47.this);
        }

        public static final ArrayList q(b bVar, Map map) {
            bVar.getClass();
            Object obj = map.get(Constant.LAYER_INFO_MAP_KEY_ID_LIST);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
            Object obj2 = map.get(Constant.LAYER_INFO_MAP_KEY_CONTENT_BITMAP_LIST);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<android.graphics.Bitmap>");
            List list = (List) obj2;
            Object obj3 = map.get(Constant.LAYER_INFO_MAP_KEY_MASK_BITMAP_LIST);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.List<android.graphics.Bitmap>");
            List list2 = (List) obj3;
            Object obj4 = map.get(Constant.LAYER_INFO_MAP_KEY_POINTS_LIST);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.List<kotlin.FloatArray>>");
            List list3 = (List) obj4;
            Object obj5 = map.get(Constant.LAYER_INFO_MAP_KEY_MASK_RECT_LIST);
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.collections.List<android.graphics.RectF>");
            List list4 = (List) obj5;
            Object obj6 = map.get(Constant.LAYER_INFO_MAP_KEY_IS_PASSERBY_LIST);
            Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Boolean>");
            List list5 = (List) obj6;
            Object obj7 = map.get(Constant.LAYER_INFO_MAP_KEY_IS_ELIMINATED_LIST);
            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Boolean>");
            List list6 = (List) obj7;
            List list7 = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10));
            int i2 = 0;
            for (Object obj8 : list7) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(new vkb(((Number) obj8).intValue(), (Bitmap) list.get(i2), (Bitmap) list2.get(i2), (List) list3.get(i2), (RectF) list4.get(i2), ((Boolean) list5.get(i2)).booleanValue(), ((Boolean) list6.get(i2)).booleanValue()));
                i2 = i3;
            }
            return arrayList;
        }

        /* JADX WARN: Type inference failed for: r1v18, types: [T, com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState] */
        /* JADX WARNING: Removed duplicated region for block: B:10:0x002f  */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0061  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x00e8  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0138  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x013b  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0151  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x016d  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x016f  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0172  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x0175  */
        /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final java.lang.Object r(com.oplus.aiunit.vision.f47.b r22, kotlin.coroutines.Continuation r23) {
            /*
            // Method dump skipped, instructions count: 380
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f47.b.r(com.oplus.aiunit.vision.f47$b, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static final void s(b bVar, boolean z2) {
            boolean z3;
            bVar.getClass();
            qlc qlc = y37.f12385a;
            f47 f47 = f47.this;
            y37.b = (long) (f47.o(f47).getHeight() * f47.o(f47).getWidth());
            Application application = f47.d;
            Intrinsics.checkNotNullParameter(application, "context");
            if (AISettings.getDetectData$default(application, "aigc_segmentation", null, 4, null).getRunType() == 0 || AISettings.getDetectData$default(application, "aigc_sdinpainting", null, 4, null).getRunType() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            y37.i = z3;
            y37.l = z2;
            y37.h = (int) (System.currentTimeMillis() - y37.k);
            if (y37.c != -1) {
                ynm.c(kom.b, "2006025014", "2006025", null, false, a47.INSTANCE, 12);
            }
        }

        public static Bitmap u(byte[] bArr, int i2, int i3, ArrayList arrayList) {
            if (!(!arrayList.isEmpty())) {
                arrayList = null;
            }
            if (arrayList == null) {
                return null;
            }
            Intrinsics.checkNotNullParameter(bArr, "maskArray");
            Intrinsics.checkNotNullParameter(arrayList, "selectedLayers");
            if (arrayList.isEmpty()) {
                return null;
            }
            long currentTimeMillis = System.currentTimeMillis();
            int intValue = ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) arrayList)).intValue() + 1;
            byte[] bArr2 = new byte[intValue];
            for (int i4 = 0; i4 < intValue; i4++) {
                bArr2[i4] = 0;
            }
            for (Number number : arrayList) {
                bArr2[number.intValue()] = -1;
            }
            byte[] bArr3 = new byte[bArr.length];
            int length = bArr.length;
            for (int i5 = 0; i5 < length; i5++) {
                byte b = bArr[i5];
                if (b < intValue) {
                    bArr3[i5] = bArr2[b];
                }
            }
            Bitmap.Config config = Bitmap.Config.ALPHA_8;
            Bitmap f2 = w42.f(i2, i3, config);
            if (f2 == null) {
                f2 = Bitmap.createBitmap(i2, i3, config);
                Intrinsics.checkNotNullExpressionValue(f2, "createBitmap(...)");
            }
            a42.e(f2, bArr3);
            StringBuilder sb = new StringBuilder("[filterAlpha8Layer]  cost time:");
            kg8 kg8 = kg8.f6299a;
            wy5.a(currentTimeMillis, sb, "ms", "EliminateMaskFilter", null);
            return f2;
        }

        public final void A() {
            kg8.b("EliminateVM", 3, "[postSegment]");
            Job job = this.f;
            boolean z2 = false;
            if (job != null && job.isActive()) {
                z2 = true;
            }
            if (z2) {
                kg8.b("EliminateVM", 3, "[postSegment] isSegmentExecuting, unnecessary segment");
            } else {
                this.f = BuildersKt__Builders_commonKt.launch$default(f47.this, tfj.b(Dispatchers.INSTANCE), null, new q(this, null), 2, null);
            }
        }

        public final void B(Map<String, ? extends Object> map) {
            String str;
            int i2;
            qlc qlc;
            int i3 = -1;
            Object orDefault = map.getOrDefault(Constant.RESPONSE_RESULT_MAP_KEY_CODE, -1);
            Intrinsics.checkNotNull(orDefault, "null cannot be cast to non-null type kotlin.Int");
            int intValue = ((Integer) orDefault).intValue();
            Object orDefault2 = map.getOrDefault("response_result_map_key_specfic_code", -1);
            Intrinsics.checkNotNull(orDefault2, "null cannot be cast to non-null type kotlin.Int");
            int intValue2 = ((Integer) orDefault2).intValue();
            String str2 = "";
            Object orDefault3 = map.getOrDefault(Constant.RESPONSE_RESULT_MAP_KEY_MESSAGE, str2);
            if (orDefault3 instanceof String) {
                str = (String) orDefault3;
            } else {
                str = null;
            }
            if (str != null) {
                str2 = str;
            }
            if (intValue2 > 0) {
                i2 = EditExceptionType.CLOUD_EXCEPTION.ordinal();
            } else if (intValue > 0) {
                i2 = EditExceptionType.AIUNIT_EXCEPTION.ordinal();
            } else {
                return;
            }
            if (intValue2 > 0) {
                intValue = intValue2;
            } else if (intValue <= 0) {
                return;
            }
            f47 f47 = f47.this;
            xpa xpa = f47.c;
            if (xpa != null && (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) != null) {
                e9a h2 = f47.h();
                if (h2 != null) {
                    i3 = h2.e();
                }
                sh6.a(i2, intValue, str2, i3, qlc);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:71:0x0175  */
        /* JADX WARNING: Removed duplicated region for block: B:88:0x0203  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void C(com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState r12, com.oplus.aiunit.vision.yte r13, com.oplus.aiunit.vision.zte r14, boolean r15) {
            /*
            // Method dump skipped, instructions count: 521
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f47.b.C(com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState, com.oplus.aiunit.vision.yte, com.oplus.aiunit.vision.zte, boolean):void");
        }

        public final void D(boolean z2) {
            List<vkb> list;
            g.a aVar = this.n;
            if (!(aVar == null || (list = aVar.b) == null)) {
                h hVar = this.m;
                if (hVar == null) {
                    kg8.s("EliminateVM", 3, null, y.INSTANCE, 4);
                    return;
                }
                List<vkb> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (vkb vkb : list2) {
                    arrayList.add(Integer.valueOf(vkb.f11305a));
                }
                Bitmap bitmap = hVar.f3975a;
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                byte[] bArr = hVar.b;
                C(PasserbyState.DETECT_SUCCESS, new yte(list, bitmap, bArr), new zte(u(bArr, width, height, arrayList), list, y()), z2);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0039  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0044  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0053  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0056  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x006a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object E(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            /*
                r10 = this;
                boolean r0 = r11 instanceof com.oplus.aiunit.vision.f47.b.z
                if (r0 == 0) goto L_0x0013
                r0 = r11
                com.oplus.aiunit.vision.f47$b$z r0 = (com.oplus.aiunit.vision.f47.b.z) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.oplus.aiunit.vision.f47$b$z r0 = new com.oplus.aiunit.vision.f47$b$z
                r0.<init>(r10, r11)
            L_0x0018:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 50
                r5 = 1
                if (r2 == 0) goto L_0x0039
                if (r2 != r5) goto L_0x0031
                long r6 = r0.J$0
                java.lang.Object r10 = r0.L$0
                com.oplus.aiunit.vision.f47$b r10 = (com.oplus.aiunit.vision.f47.b) r10
                kotlin.ResultKt.throwOnFailure(r11)
                goto L_0x0063
            L_0x0031:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L_0x0039:
                kotlin.ResultKt.throwOnFailure(r11)
                r6 = 0
            L_0x003e:
                com.oplus.aiunit.vision.f47 r11 = com.oplus.aiunit.vision.f47.this
                com.oplus.aiunit.vision.xpa r11 = r11.c
                if (r11 == 0) goto L_0x0053
                java.lang.String r2 = "PreviewVM/PreviewLoaded"
                java.lang.Object r11 = com.oplus.aiunit.vision.han.b(r11, r2)
                java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r2)
                goto L_0x0054
            L_0x0053:
                r11 = 0
            L_0x0054:
                if (r11 != 0) goto L_0x0074
                r0.L$0 = r10
                r0.J$0 = r6
                r0.label = r5
                java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r3, r0)
                if (r11 != r1) goto L_0x0063
                return r1
            L_0x0063:
                long r6 = r6 + r3
                r8 = 5000(0x1388, double:2.4703E-320)
                int r11 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r11 < 0) goto L_0x003e
                com.oplus.aiunit.vision.f47$b$a0 r10 = com.oplus.aiunit.vision.f47.b.a0.INSTANCE
                r11 = 4
                java.lang.String r0 = "EliminateVM"
                r1 = 3
                r2 = 0
                com.oplus.aiunit.vision.kg8.s(r0, r1, r2, r10, r11)
            L_0x0074:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f47.b.E(kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void a(boolean z2, Rect rect, boolean z3) {
            Intrinsics.checkNotNullParameter(rect, "previewRect");
            f47 f47 = f47.this;
            int dimensionPixelSize = f47.d.getResources().getDimensionPixelSize(R$dimen.picture3d_eliminate_photo_default_horizontal_margin);
            rect.left += dimensionPixelSize;
            rect.right -= dimensionPixelSize;
            if (!z2 && !z3) {
                rect.top = f47.d.getResources().getDimensionPixelSize(R$dimen.picture3d_eliminate_preview_margin_top) + rect.top;
            }
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void b() {
            Job job = this.g;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.g = null;
            this.l = true;
            f47.q(f47.this, PasserbyState.DETECT_CANCEL, null, null, false, 14);
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void c() {
            yde yde = this.j;
            if (yde != null) {
                s96.g(f47.this, yde, OperatingType.ONLY_RECORD, false, null, 12);
                this.j = null;
            }
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void d(boolean z2) {
            kg8.b("EliminateVM", 3, "[detectPasserby] ");
            f47.q(f47.this, PasserbyState.DETECT_START, null, null, true, 14);
            this.l = false;
            this.g = BuildersKt__Builders_commonKt.launch$default(f47.this, tfj.b(Dispatchers.INSTANCE), null, new e(this, f47.this, z2, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void e() {
            kg8.c("EliminateVM", 3, q47.INSTANCE);
            int i2 = 1;
            this.p = true;
            t();
            o();
            f47 f47 = f47.this;
            f47.f9810a.A();
            e9a h2 = f47.h();
            if (h2 == null || h2.e() != R$id.strategy_specific_passerby_eliminate) {
                i2 = 0;
            }
            vw4.f(i2, false);
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void f() {
            int i2;
            kg8.c("EliminateVM", 3, r47.INSTANCE);
            this.p = true;
            t();
            o();
            f47 f47 = f47.this;
            f47.f9810a.A();
            e9a h2 = f47.h();
            if (h2 == null || h2.e() != R$id.strategy_specific_passerby_eliminate) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            vw4.f(i2, true);
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void g(yde yde) {
            Intrinsics.checkNotNullParameter(yde, "record");
            Intrinsics.checkNotNullParameter(yde, "record");
            al2.b(new StringBuilder("[notifyRecordChanged] isPageExited="), this.p, "EliminateVM", 3);
            if (!this.p) {
                if (!z07.b(f47.this.d) && x() == null) {
                    A();
                    Unit unit = Unit.INSTANCE;
                }
                v(yde);
            }
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void h() {
            kg8.c("EliminateVM", 3, s47.INSTANCE);
            t();
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void i(boolean z2) {
            if (z2) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(f47.this, Dispatchers.getIO(), null, new j(this, null), 2, null);
            }
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void j() {
            f47 f47 = f47.this;
            ArrayList<sl6> o2 = kw6.o(f47.d, R$array.picture3d_editor_array_eliminate_state_id_array, R$array.picture3d_editor_array_eliminate_state_icon_array, R$array.picture3d_editor_array_eliminate_state_text_array);
            if (!((Boolean) f47.v.getValue()).booleanValue()) {
                o2.remove(o2.size() - 1);
            }
            k8i<List<sl6>> k8i = f47.f;
            if (k8i != null) {
                k8i.a(o2);
            }
            gc gcVar = new gc(f47.d, new hc(R$string.authorizing_eliminate_statement, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_no_network_tips_content), "aigc_sdinpainting");
            gcVar.c(new k(this), new l(f47));
            this.c = gcVar;
            Job unused = BuildersKt__Builders_commonKt.launch$default(f47.this, Dispatchers.getIO(), null, new y47(f47, this, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void k() {
            Job job = this.f;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.f = null;
            Job job2 = this.g;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.g = null;
            Job job3 = this.f3969a;
            if (job3 != null) {
                Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
            }
            this.f3969a = null;
            d4a d4a = this.q;
            if (d4a != null) {
                d4a.h(Constant.IMME_KEY_RECOGNIZE_START, this.w);
                d4a.h(Constant.IMME_KEY_RECOGNIZED_LAYER, this.x);
                d4a.h(Constant.IMME_KEY_PRE_COMPLETE_LAYER, this.y);
                d4a.h(Constant.IMME_KEY_COMPLETING_PROGRESS, this.z);
                d4a.h(Constant.IMME_KEY_RECOGNIZE_IS_LAYER_SELECTED, this.A);
                d4a.h(Constant.IMME_KEY_RECOGNIZE_FLAG_TYPE, this.B);
                d4a.h(Constant.IMME_KEY_COMPLETE_RESPONSE_RESULT, this.C);
                k47 k47 = this.r;
                if (k47 != null) {
                    d4a.f(k47);
                    this.r = null;
                }
                this.q = null;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new m(this, null), 2, null);
            gc gcVar = this.c;
            if (gcVar != null) {
                gcVar.b();
            }
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void m() {
            f47 f47 = f47.this;
            f47.y = false;
            if (!f47.x.isEmpty()) {
                kg8.c("EliminateVM", 3, n.INSTANCE);
                Iterator<w37> it = f47.x.iterator();
                while (it.hasNext()) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(f47.this, Dispatchers.getMain(), null, new o(f47, it.next(), null), 2, null);
                }
                f47.x.clear();
            }
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void n() {
            f47 f47 = f47.this;
            boolean z2 = true;
            f47.y = true;
            Application application = f47.d;
            Intrinsics.checkNotNullParameter(application, "context");
            if (!(AISettings.getDetectData$default(application, "aigc_segmentation", null, 4, null).getRunType() == 0 || AISettings.getDetectData$default(application, "aigc_sdinpainting", null, 4, null).getRunType() == 0)) {
                z2 = false;
            }
            if (z2) {
                kg8.c("EliminateVM", 3, p.INSTANCE);
                t();
                o();
            }
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final void o() {
            yde yde;
            cee cee;
            al2.b(new StringBuilder("[postCancelEliminate] isExecutingEliminate="), this.i, "EliminateVM", 3);
            Job job = this.f3969a;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.f3969a = null;
            this.k = true;
            w37 w37 = new w37(EliminateState.CANCELED, null, 0, 0, false, 30);
            f47 f47 = f47.this;
            f47.r(w37);
            yde yde2 = this.j;
            if (yde2 != null) {
                if (this.i) {
                    kg8.b("EliminateVM", 3, "[postCancelEliminate] cancel effect = " + yde2);
                    f47.a(yde2, false);
                } else {
                    s96.l(f47, yde2, true, 4);
                    xpa xpa = f47.c;
                    if (xpa == null || (cee = (cee) han.b(xpa, "OperatingVM/Record")) == null || (yde = cee.f2759a) == null) {
                        yde = hnd.i;
                    }
                    v(yde);
                }
                this.j = null;
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0078, code lost:
            if (r21.b() > 0) goto L_0x0087;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0085, code lost:
            if (r21.b() > 1) goto L_0x0087;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0087, code lost:
            r6 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0089, code lost:
            r6 = false;
         */
        /* JADX WARNING: Removed duplicated region for block: B:10:0x0030  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0055  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00c2  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00c5  */
        @Override // com.oplus.aiunit.vision.f47.d
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object p(com.oplus.aiunit.vision.u17 r21, int r22, int r23, boolean r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
            /*
            // Method dump skipped, instructions count: 921
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f47.b.p(com.oplus.aiunit.vision.u17, int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final void t() {
            c9a c9a;
            bh1 a2;
            kg8.c("EliminateVM", 3, new C0176b(this));
            Job job = this.f;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.f = null;
            d4a d4a = this.h;
            if (d4a != null) {
                a0k a0k = f47.this.f9810a.b;
                a0k.getClass();
                Intrinsics.checkNotNullParameter(d4a, "effectUsage");
                kg8.c("SessionProxy", 3, new g0k(d4a));
                a4a a4a = a0k.d;
                if (a4a != null && (c9a = a0k.b) != null && (a2 = c9a.a()) != null) {
                    a2.X(a4a, d4a);
                    b4a.a.e(a2, a4a, d4a, false, false, 12);
                }
            }
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:65:0x007f */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r8v1. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX DEBUG: Type inference failed for r1v14. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX DEBUG: Type inference failed for r3v5. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void v(com.oplus.aiunit.vision.yde r15) {
            /*
            // Method dump skipped, instructions count: 324
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f47.b.v(com.oplus.aiunit.vision.yde):void");
        }

        public final String w() {
            String valueOf;
            xpa xpa = f47.this.c;
            if (xpa != null) {
                AvEffect.g.f14104a.getClass();
                yde yde = (yde) han.d(xpa, "OperatingVM/FindRecord", AvEffect.g.b);
                if (yde != null && (valueOf = String.valueOf(yde.hashCode())) != null) {
                    return valueOf;
                }
            }
            return "default_segment_cache_key";
        }

        /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.f47$j, java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00d3 A[Catch: all -> 0x0108, TryCatch #5 {all -> 0x0108, blocks: (B:45:0x00cf, B:47:0x00d3, B:49:0x00e5, B:50:0x00f8, B:52:0x00fd), top: B:64:0x00cf }] */
        /* JADX WARNING: Removed duplicated region for block: B:51:0x00fc  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.vision.f47.j x() {
            /*
            // Method dump skipped, instructions count: 283
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f47.b.x():com.oplus.aiunit.vision.f47$j");
        }

        public final boolean y() {
            List<vkb> list;
            boolean z2;
            boolean z3;
            g.a aVar = this.n;
            if (aVar == null || (list = aVar.b) == null) {
                return false;
            }
            List<vkb> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (vkb vkb : list2) {
                    if (!vkb.f || vkb.g) {
                        z3 = false;
                        continue;
                    } else {
                        z3 = true;
                        continue;
                    }
                    if (z3) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
            if (z2) {
                return true;
            }
            return false;
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0073  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x007e  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x009e  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00a1  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00a7  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00c4  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object z(boolean r18, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.f47.j> r19) {
            /*
            // Method dump skipped, instructions count: 224
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f47.b.z(boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class b0 implements kui<Rect> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3967a;

        public b0(f47 f47) {
            this.f3967a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Rect a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length < 3) {
                return null;
            }
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = objArr[1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.graphics.Rect");
            Rect rect = (Rect) obj2;
            Object obj3 = objArr[2];
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            this.f3967a.A.a(booleanValue, rect, ((Boolean) obj3).booleanValue());
            return rect;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static abstract class c extends ald {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AvEffect avEffect, String str) {
            super(ArrayMapKt.arrayMapOf(TuplesKt.to(com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_KEY_EXECUTE_COMMAND, str)), avEffect.b());
            Intrinsics.checkNotNullParameter(avEffect, "effect");
            Intrinsics.checkNotNullParameter(str, "command");
        }

        @Override // com.oplus.aiunit.vision.yde
        public final boolean i() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.yde
        public void l(yde yde) {
            Intrinsics.checkNotNullParameter(yde, "operatingRecord");
            this.g.addAll(0, yde.m());
        }

        public final void o(Object obj, String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(obj, "value");
            d().put(str, obj);
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class c0 extends irk<u17, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3968a;

        public c0(f47 f47) {
            this.f3968a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(u17 u17) {
            u17 u172 = u17;
            Intrinsics.checkNotNullParameter(u172, BusinessConstants.PARAM_ARG);
            this.f3968a.p(u172, false);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class d0 extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3970a;

        public d0(f47 f47) {
            this.f3970a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            this.f3970a.A.o();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends c {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e() {
            super(AvEffect.w.f14124a, Const.CMD_MAGIC_ELIMINATE);
            Intrinsics.checkNotNullParameter(Const.CMD_MAGIC_ELIMINATE, "command");
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class e0 extends irk<dee, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3971a;

        public e0(f47 f47) {
            this.f3971a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(dee dee) {
            dee dee2 = dee;
            Intrinsics.checkNotNullParameter(dee2, BusinessConstants.PARAM_ARG);
            this.f3971a.A.h();
            dee2.onResult(false);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    @SourceDebugExtension({"SMAP\nEliminateVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$MagicEliminateVMImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,2013:1\n1549#2:2014\n1620#2,3:2015\n29#3:2018\n81#4:2019\n*S KotlinDebug\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$MagicEliminateVMImpl\n*L\n1861#1:2014\n1861#1:2015,3\n1888#1:2018\n1888#1:2019\n*E\n"})
    /* loaded from: classes10.dex */
    public final class f extends d {
        public final w17 c = new w17();
        public e d;

        /* compiled from: EliminateVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$MagicEliminateVMImpl$clearOldVersion$1", f = "EliminateVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $currentPath;
            int label;
            final /* synthetic */ f this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(f fVar, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = fVar;
                this.$currentPath = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$currentPath, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    String f = this.this$0.c.f().f();
                    String f2 = this.this$0.c.j().f();
                    if (Intrinsics.areEqual(this.$currentPath, f)) {
                        pv7.p(f2);
                    } else {
                        pv7.p(f);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ mp6 $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(mp6 mp6) {
                super(0);
                this.$result = mp6;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onEditorResultChange: " + this.$result;
            }
        }

        /* compiled from: EliminateVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$MagicEliminateVMImpl$onEditorResultChange$2$2", f = "EliminateVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ f47 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(f47 f47, Continuation<? super c> continuation) {
                super(2, continuation);
                this.this$0 = f47;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    f47 f47 = this.this$0;
                    xpa xpa = f47.c;
                    if (xpa != null) {
                        xpa.h("Pipeline/EditorResultState", f47.r);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ List<PointF> $points;
            final /* synthetic */ float $strokeWidth;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends android.graphics.PointF> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(List<? extends PointF> list, float f) {
                super(0);
                this.$points = list;
                this.$strokeWidth = f;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "requestEliminate: points=" + this.$points + ", strokeWidth=" + this.$strokeWidth;
            }
        }

        /* compiled from: EliminateVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$MagicEliminateVMImpl$requestEliminate$3$1", f = "EliminateVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ f47 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(f47 f47, Continuation<? super e> continuation) {
                super(2, continuation);
                this.this$0 = f47;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new e(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    f47 f47 = this.this$0;
                    xpa xpa = f47.c;
                    if (xpa != null) {
                        han.l(xpa, "Pipeline/EditorResultState", f47.r);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public f() {
            super();
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, kotlin.coroutines.Continuation, com.oplus.aiunit.vision.f47$e, java.lang.String] */
        @Override // com.oplus.aiunit.vision.f47.d
        public final void l(mp6 mp6) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            Intrinsics.checkNotNullParameter(mp6, "result");
            kg8.c("EliminateVM", 3, new b(mp6));
            e eVar = this.d;
            if (eVar != null) {
                w37 w37 = new w37(EliminateState.FINAL_RESULT, null, 0, 0, false, 30);
                f47 f47 = f47.this;
                f47.r(w37);
                th = 0;
                if (mp6.c == 0) {
                    s96.g(f47, eVar, OperatingType.ONLY_RECORD, false, null, 12);
                } else {
                    s96.l(f47, eVar, false, 6);
                    if (mp6.c == 722) {
                        String i = bq4.i("eliminate_pen_component_current_component_dir_v2", th);
                        w17 w17 = this.c;
                        if (i == null) {
                            i = w17.f().f();
                            Intrinsics.checkNotNullExpressionValue(i, "getAbsolutePath(...)");
                        }
                        q(i);
                        q(w17.i().f());
                        Context applicationContext = f47.d.getApplicationContext();
                        if (applicationContext instanceof GalleryApplication) {
                            galleryApplication = (GalleryApplication) applicationContext;
                        } else {
                            galleryApplication = th;
                        }
                        if (galleryApplication != null) {
                            autoCloseable = galleryApplication.a(yla.class);
                        } else {
                            autoCloseable = th;
                        }
                        yla yla = (yla) autoCloseable;
                        if (yla != null) {
                            try {
                                yla.D7(0);
                                Unit unit = Unit.INSTANCE;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } finally {
                                    AutoCloseableKt.closeFinally(yla, th);
                                }
                            }
                        }
                    }
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(f47, tfj.i(Dispatchers.INSTANCE), null, new c(f47, th), 2, null);
                this.d = th;
            }
        }

        @Override // com.oplus.aiunit.vision.f47.d
        public final Object p(u17 u17, int i, int i2, boolean z, Continuation<? super Unit> continuation) {
            f47 f47 = f47.this;
            if (u17 == null || u17.b() <= 1) {
                f47.r(new w37(EliminateState.PATH_INVALID, null, 0, 0, false, 30));
                return Unit.INSTANCE;
            }
            f47.r(new w37(EliminateState.MAGIC_ELIMINATE_START, null, 0, 0, false, 30));
            ArrayList arrayList = u17.d;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                PointF pointF = (PointF) it.next();
                arrayList2.add(new PointF(pointF.x * ((float) i), pointF.y * ((float) i2)));
            }
            float c2 = u17.c(i, i2);
            kg8.c("EliminateVM", 3, new d(arrayList2, c2));
            e eVar = new e();
            f47 f472 = f47.this;
            StringBuilder sb = new StringBuilder();
            String i3 = bq4.i("eliminate_pen_component_current_component_dir_v2", null);
            if (i3 == null) {
                i3 = this.c.f().f();
                Intrinsics.checkNotNullExpressionValue(i3, "getAbsolutePath(...)");
            }
            sb.append(i3);
            sb.append(tt7.c);
            sb.append("libcv_inpainting.so");
            eVar.o(sb.toString(), Const.PARAM_KEY_LIBRARY_PATH);
            eVar.o(arrayList2, Const.PARAM_KEY_MAGIC_ELIMINATE_POINT);
            eVar.o(Boxing.boxFloat(c2), Const.PARAM_KEY_MAGIC_ELIMINATE_STROKE_WIDTH);
            Job unused = BuildersKt__Builders_commonKt.launch$default(f472, tfj.i(Dispatchers.INSTANCE), null, new e(f472, null), 2, null);
            s96.g(f472, eVar, OperatingType.ONLY_EFFECT, false, null, 12);
            this.d = eVar;
            return Unit.INSTANCE;
        }

        public final void q(String str) {
            boolean z;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.G(3, "MagicEliminateVMImpl", "clearOldVersion: currentPath is null or empty, return");
            } else {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this, str, null), 2, null);
            }
        }
    }

    /* compiled from: EliminateVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$updateOperatingViewState$1", f = "EliminateVM.kt", i = {}, l = {542}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class f0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ f47 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(f47 f47, Continuation<? super f0> continuation) {
            super(2, continuation);
            this.this$0 = f47;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f0(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.m(true, false, true);
                this.label = 1;
                if (DelayKt.delay(300, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.this$0.m(true, true, true);
            this.this$0.C = null;
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final LinkedHashMap f3972a = new LinkedHashMap();

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public final int f3973a;
            public final List<vkb> b;

            public a(int i, List<vkb> list) {
                Intrinsics.checkNotNullParameter(list, "layerInfos");
                this.f3973a = i;
                this.b = list;
            }

            public final boolean equals(Object obj) {
                a aVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof a) && this.f3973a == (aVar = (a) obj).f3973a && Intrinsics.areEqual(this.b, aVar.b)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.b.hashCode() + (Integer.hashCode(this.f3973a) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("PasserbyDetectInfo(groupId=");
                sb.append(this.f3973a);
                sb.append(", layerInfos=");
                return irl.a(sb, this.b, ')');
            }
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class g0 extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3974a;

        public g0(f47 f47) {
            this.f3974a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            this.f3974a.A.i(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class h {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f3975a;
        public final byte[] b;
        public final Object c;

        public h(Bitmap bitmap, byte[] bArr, Object obj) {
            Intrinsics.checkNotNullParameter(bitmap, "mask");
            Intrinsics.checkNotNullParameter(bArr, "maskArray");
            Intrinsics.checkNotNullParameter(obj, "maskMetadata");
            this.f3975a = bitmap;
            this.b = bArr;
            this.c = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (Intrinsics.areEqual(this.f3975a, hVar.f3975a) && Intrinsics.areEqual(this.b, hVar.b) && Intrinsics.areEqual(this.c, hVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = Arrays.hashCode(this.b);
            return this.c.hashCode() + ((hashCode + (this.f3975a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PasserbyDetectSegmentInfo(mask=");
            sb.append(this.f3975a);
            sb.append(", maskArray=");
            tb.b(this.b, sb, ", maskMetadata=");
            return hsd.a(sb, this.c, ')');
        }
    }

    /* compiled from: EliminateVM.kt */
    @SourceDebugExtension({"SMAP\nEliminateVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$SegmentCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2013:1\n1#2:2014\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class i {

        /* renamed from: a  reason: collision with root package name */
        public Pair<String, j> f3976a;
        public final cwc<a> b = new cwc<>(100);
        public final qk5 c;

        /* compiled from: EliminateVM.kt */
        /* loaded from: classes10.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public final Object f3977a;
            public final boolean b;
            public final Size c;

            public a(Object obj, boolean z, Size size) {
                Intrinsics.checkNotNullParameter(obj, "segmentInfo");
                Intrinsics.checkNotNullParameter(size, "segmentMaskSize");
                this.f3977a = obj;
                this.b = z;
                this.c = size;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                if (Intrinsics.areEqual(this.f3977a, aVar.f3977a) && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.c.hashCode() + rd5.a(this.b, this.f3977a.hashCode() * 31, 31);
            }

            public final String toString() {
                return "SegmentMetadata(segmentInfo=" + this.f3977a + ", isSizeSupportSegment=" + this.b + ", segmentMaskSize=" + this.c + ')';
            }
        }

        public i(Application application) {
            Intrinsics.checkNotNullParameter(application, "context");
            this.c = new qk5(application, new qk5.a());
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class j {

        /* renamed from: a  reason: collision with root package name */
        public final Object f3978a;
        public final boolean b;
        public final Bitmap c;
        public final byte[] d;

        public j(Object obj, boolean z, Bitmap bitmap, byte[] bArr) {
            Intrinsics.checkNotNullParameter(obj, "segmentInfo");
            this.f3978a = obj;
            this.b = z;
            this.c = bitmap;
            this.d = bArr;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            if (Intrinsics.areEqual(this.f3978a, jVar.f3978a) && this.b == jVar.b && Intrinsics.areEqual(this.c, jVar.c) && Intrinsics.areEqual(this.d, jVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = rd5.a(this.b, this.f3978a.hashCode() * 31, 31);
            int i2 = 0;
            Bitmap bitmap = this.c;
            if (bitmap == null) {
                i = 0;
            } else {
                i = bitmap.hashCode();
            }
            int i3 = (a2 + i) * 31;
            byte[] bArr = this.d;
            if (bArr != null) {
                i2 = Arrays.hashCode(bArr);
            }
            return i3 + i2;
        }

        public final String toString() {
            return "SegmentData(segmentInfo=" + this.f3978a + ", isSizeSupportSegment=" + this.b + ", segmentMask=" + this.c + ", segmentMaskArray=" + Arrays.toString(this.d) + ')';
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class k {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3979a;

        static {
            int[] iArr = new int[EliminateState.values().length];
            try {
                iArr[EliminateState.WAIT_DETECT_INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EliminateState.LAYER_RECOGNIZE_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EliminateState.LAYER_RECOGNIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EliminateState.ERROR_CONTENT_NOT_SUPPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f3979a = iArr;
        }
    }

    /* compiled from: EliminateVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$_eliminateListener$1$1", f = "EliminateVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nEliminateVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$_eliminateListener$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,2013:1\n29#2:2014\n81#3:2015\n*S KotlinDebug\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$_eliminateListener$1$1\n*L\n404#1:2014\n404#1:2015\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EditingVM $editingVM;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(EditingVM editingVM, Continuation<? super l> continuation) {
            super(2, continuation);
            this.$editingVM = editingVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.$editingVM, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r1v11 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GalleryApplication galleryApplication;
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context applicationContext = this.$editingVM.getApplication().getApplicationContext();
                Throwable th = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj2 = galleryApplication.a(yla.class);
                } else {
                    obj2 = th;
                }
                yla yla = (yla) obj2;
                if (yla != null) {
                    try {
                        yla.V2();
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3980a;

        public m(f47 f47) {
            this.f3980a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            this.f3980a.A.e();
            ie72.a(false, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3981a;

        public n(f47 f47) {
            this.f3981a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            f47 f47 = this.f3981a;
            f47.A.c();
            f47.r(new w37(EliminateState.RESULT_SAVED, null, 0, 0, false, 30));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3982a;

        public o(f47 f47) {
            this.f3982a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            this.f3982a.f9810a.A();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class p extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3983a;

        public p(f47 f47) {
            this.f3983a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            this.f3983a.A.f();
            ie72.a(true, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class q extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3984a;

        public q(f47 f47) {
            this.f3984a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            f47 f47 = this.f3984a;
            f47.p(null, true);
            if (!bq4.e("is_eliminate_all_passerby_used", false, 6)) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(f47, Dispatchers.getIO(), null, new p57(f47, null), 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<Boolean> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_interactive_segment_support", false, 6));
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<Boolean> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light", false, 6));
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<Boolean> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_local_anti_spam", false, 4));
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function0<Boolean> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ai_eliminate", false, 4));
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function0<Boolean> {
        public static final v INSTANCE = new v();

        public v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.d("is_support_passers_eliminate", false, false));
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class w extends irk<Integer, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3985a;

        public w(f47 f47) {
            this.f3985a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Integer num) {
            EliminateType eliminateType;
            int intValue = num.intValue();
            f47 f47 = this.f3985a;
            f47.getClass();
            if (intValue == R$id.picture3d_editor_id_eliminate_ai_circle_selection) {
                eliminateType = EliminateType.AI;
            } else if (intValue == R$id.picture3d_editor_id_eliminate_smear) {
                eliminateType = EliminateType.MANUAL;
            } else if (intValue == R$id.picture3d_editor_id_eliminate_passers) {
                eliminateType = EliminateType.PASSERBY;
            } else {
                kg8.l("EliminateVM", 3, "[notifyMenuClick] item selected is invalid: " + intValue, null);
                eliminateType = null;
            }
            if (eliminateType != null) {
                Intrinsics.checkNotNullParameter(eliminateType, "value");
                if (f47.z == eliminateType) {
                    kg8.b("EliminateVM", 3, "[currentEliminateType] field == value, unnecessary update field");
                } else {
                    f47.z = eliminateType;
                    k8i<EliminateType> k8i = f47.g;
                    if (k8i != null) {
                        k8i.a(eliminateType);
                    }
                    EliminateType eliminateType2 = EliminateType.PASSERBY;
                    d dVar = f47.A;
                    if (eliminateType == eliminateType2) {
                        y37.m = true;
                        y37.p = 0;
                        dVar.d(true);
                    } else {
                        dVar.b();
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class y extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f47 f3986a;

        public y(f47 f47) {
            this.f3986a = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            this.f3986a.t(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class z extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ f47 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(f47 f47) {
            super(1);
            this.this$0 = f47;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
            invoke(mp6);
            return Unit.INSTANCE;
        }

        public final void invoke(mp6 mp6) {
            Intrinsics.checkNotNullParameter(mp6, "it");
            this.this$0.A.l(mp6);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f47(EditingVM editingVM) {
        super(editingVM);
        d dVar;
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        g0 g0Var = new g0(this);
        w wVar = new w(this);
        c0 c0Var = new c0(this);
        d0 d0Var = new d0(this);
        q qVar = new q(this);
        o oVar = new o(this);
        n nVar = new n(this);
        y yVar = new y(this);
        x xVar = new x(this);
        this.s = CollectionsKt.listOf(TuplesKt.to("OperatingVM/Record", xVar));
        this.t = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("EliminateVM/WindowFocusChanged", g0Var), TuplesKt.to("EliminateVM/MenuClick", wVar), TuplesKt.to("EliminateVM/RequestEliminate", c0Var), TuplesKt.to("EliminateVM/CancelEliminate", d0Var), TuplesKt.to("EliminateVM/EliminateAllPasserby", qVar), TuplesKt.to("EliminateVM/CompleteStart", oVar), TuplesKt.to("EliminateVM/CompleteEnd", nVar), TuplesKt.to("EliminateVM/OperationState", yVar)});
        Lazy lazy = LazyKt.lazy(u.INSTANCE);
        this.u = lazy;
        EliminateState eliminateState = EliminateState.INITIAL;
        List emptyList = CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(eliminateState, "eliminateState");
        Intrinsics.checkNotNullParameter(emptyList, "layerInfoList");
        if (((Boolean) lazy.getValue()).booleanValue()) {
            dVar = new b();
        } else {
            dVar = new f();
        }
        this.A = dVar;
        this.B = new e47(this, editingVM);
        this.E = "";
    }

    public static final Size o(f47 f47) {
        mth mth;
        xpa xpa = f47.c;
        if (xpa == null || (mth = (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties")) == null) {
            return new Size(0, 0);
        }
        return new Size(mth.b(), mth.a());
    }

    public static void q(f47 f47, PasserbyState passerbyState, zte zte, List list, boolean z2, int i2) {
        if ((i2 & 2) != 0) {
            zte = null;
        }
        if ((i2 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        f47.getClass();
        kg8.c("EliminateVM", 3, new s57(passerbyState, zte, list, null, z2));
        k8i<cue> k8i = f47.i;
        if (k8i != null) {
            k8i.a(new cue(passerbyState, zte, list, null, z2));
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        qlc qlc;
        Unit unit;
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            Iterator<T> it = this.s.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                han.l(xpa, (String) pair.getFirst(), (Function1) pair.getSecond());
            }
            Iterator<T> it2 = this.t.iterator();
            while (it2.hasNext()) {
                Pair pair2 = (Pair) it2.next();
                xpa.o((String) pair2.getFirst(), (kui) pair2.getSecond());
            }
            this.f = xpa.j(null, "EliminateVM/EliminateMenu");
            this.g = xpa.j(null, "EliminateVM/EliminateType");
            this.h = xpa.j(null, "EliminateVM/EliminateStatus");
            this.i = xpa.j(null, "EliminateVM/PasserbyStatus");
            this.j = xpa.j(null, "EliminateVM/PasserbyTips");
            this.k = xpa.j(null, "OperatingVM/Action");
        }
        this.A.j();
        if (xpa != null) {
            qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
        } else {
            qlc = null;
        }
        if (qlc != null) {
            com.oplus.gallery.business_lib.supertext.a aVar = new com.oplus.gallery.business_lib.supertext.a(this.d);
            this.D = aVar;
            aVar.i(null, new oil(qlc), 1.0f, new r57(this));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("EliminateVM", 3, "ocrBitmapWithCache,mediaItem is null", null);
        }
        if (((Boolean) this.u.getValue()).booleanValue()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new q57(this, null), 3, null);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        this.A.k();
        xpa xpa = this.c;
        if (xpa != null) {
            Iterator<T> it = this.s.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                xpa.h((String) pair.getFirst(), (Function1) pair.getSecond());
            }
            Iterator<T> it2 = this.t.iterator();
            while (it2.hasNext()) {
                Pair pair2 = (Pair) it2.next();
                xpa.b((String) pair2.getFirst(), (kui) pair2.getSecond());
            }
            han.p(xpa, "EliminateVM/EliminateMenu", this.f);
            han.p(xpa, "EliminateVM/EliminateType", this.g);
            han.p(xpa, "EliminateVM/EliminateStatus", this.h);
            han.p(xpa, "EliminateVM/PasserbyStatus", this.i);
            han.p(xpa, "EliminateVM/PasserbyTips", this.j);
            han.p(xpa, "OperatingVM/Action", this.k);
        }
        t(true);
        com.oplus.gallery.business_lib.supertext.a aVar = this.D;
        if (aVar != null) {
            aVar.j();
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.q);
            xpa.b("OperatingAction/Cancel", this.p);
            xpa.b("OperatingAction/Undo", this.o);
            xpa.b("PreviewVM/ChangePreviewSize", this.n);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.q);
            xpa.o("OperatingAction/Cancel", this.p);
            xpa.o("OperatingAction/Undo", this.o);
            xpa.o("PreviewVM/ChangePreviewSize", this.n);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onStart() {
        super.onStart();
        this.A.m();
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onStop() {
        super.onStop();
        this.A.n();
    }

    public final void p(u17 u17, boolean z2) {
        kg8.c("EliminateVM", 3, new a0(u17, z2));
        if (bq4.g("eliminate_banned_count", 0) > System.currentTimeMillis()) {
            r(new w37(EliminateState.ELIMINATE_BAN, null, 0, 0, false, 30));
            kg8.b("EliminateVM", 3, "postRequestEliminate: eliminate is banned");
            return;
        }
        d dVar = this.A;
        dVar.getClass();
        kg8.c("EliminateVM", 3, new d57(u17, z2));
        dVar.f3969a = BuildersKt__Builders_commonKt.launch$default(f47.this, tfj.b(Dispatchers.INSTANCE), null, new e57(f47.this, dVar, u17, z2, null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    public final void r(w37 w37) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        e47 e47 = this.B;
        f47 f47 = e47.f3533a;
        Intrinsics.checkNotNullParameter(f47, "this$0");
        EditingVM editingVM = e47.b;
        Intrinsics.checkNotNullParameter(editingVM, "$editingVM");
        Intrinsics.checkNotNullParameter(w37, "status");
        f47.getClass();
        kg8.c("EliminateVM", 3, new n57(w37));
        th = 0;
        Job unused = BuildersKt__Builders_commonKt.launch$default(f47, Dispatchers.getMain(), null, new o57(f47, w37, th), 2, null);
        int i2 = k.f3979a[w37.f11539a.ordinal()];
        if (i2 == 1 || i2 == 2) {
            if (f47.z == EliminateType.PASSERBY && !w37.e) {
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(f47, Dispatchers.getIO(), null, new l(editingVM, th), 2, null);
            }
        } else if (i2 == 3) {
            a5c a5c = editingVM.l;
            if (a5c != null) {
                kg8.e("PublisherDataProcess", Action.LIFE_CIRCLE_VALUE_PAUSE, th);
                a5c.b = false;
            }
        } else if (i2 == 4) {
            Context applicationContext = f47.d.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(yla.class);
            } else {
                autoCloseable = th;
            }
            yla yla = (yla) autoCloseable;
            if (yla != null) {
                try {
                    yla.s7(SensitiveFuncBanItem.AI_ELIMINATE);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th);
                    }
                }
            }
        }
    }

    public final void t(boolean z2) {
        bge bge;
        xpa xpa = this.c;
        if (xpa != null) {
            han.e(xpa, "PreviewVM/IsTouchable", Boolean.valueOf(z2));
        }
        if (xpa != null) {
            han.e(xpa, "PreviewVM/IsScrollable", Boolean.valueOf(z2));
        }
        boolean z3 = false;
        if (z2) {
            if (xpa != null) {
                bge = (bge) han.b(xpa, "OperatingVM/OperatingViewState");
            } else {
                bge = null;
            }
            if (bge != null && l22.e(bge.f2357a)) {
                z3 = true;
            }
            if (z3) {
                m(true, true, true);
            } else {
                this.C = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new f0(this, null), 2, null);
            }
        } else {
            Job job = this.C;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.C = null;
            m(false, false, true);
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class x extends Lambda implements Function1<cee, Unit> {
        final /* synthetic */ f47 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(f47 f47) {
            super(1);
            this.this$0 = f47;
        }

        public final void invoke(cee cee) {
            Intrinsics.checkNotNullParameter(cee, "it");
            boolean areEqual = Intrinsics.areEqual(cee.f2759a.e(), "AiEliminateEffect");
            yde yde = cee.f2759a;
            if (areEqual || Intrinsics.areEqual(yde.e(), "MagicEliminateEffect") || Intrinsics.areEqual(yde, hnd.i)) {
                this.this$0.A.g(yde);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(cee cee) {
            invoke(cee);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public abstract class d {

        /* renamed from: a  reason: collision with root package name */
        public Job f3969a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
        }

        public void a(boolean z, Rect rect, boolean z2) {
            Intrinsics.checkNotNullParameter(rect, "previewRect");
        }

        public void g(yde yde) {
            Intrinsics.checkNotNullParameter(yde, "record");
        }

        public void l(mp6 mp6) {
            Intrinsics.checkNotNullParameter(mp6, "result");
        }

        @WorkerThread
        public abstract Object p(u17 u17, int i, int i2, boolean z, Continuation<? super Unit> continuation);

        @MainThread
        public void b() {
        }

        public void c() {
        }

        public void e() {
        }

        public void f() {
        }

        public void h() {
        }

        public void j() {
        }

        public void k() {
        }

        public void m() {
        }

        public void n() {
        }

        @MainThread
        public void o() {
        }

        @MainThread
        public void d(boolean z) {
        }

        public void i(boolean z) {
        }
    }
}
