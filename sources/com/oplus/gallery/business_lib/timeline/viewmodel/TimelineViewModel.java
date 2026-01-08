package com.oplus.gallery.business_lib.timeline.viewmodel;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.acm;
import com.oplus.aiunit.vision.afi;
import com.oplus.aiunit.vision.bcm;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bgm;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c95;
import com.oplus.aiunit.vision.cdm;
import com.oplus.aiunit.vision.cia;
import com.oplus.aiunit.vision.cl4;
import com.oplus.aiunit.vision.d3f;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.dgm;
import com.oplus.aiunit.vision.dh0;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.dvk;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e5h;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.evk;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.fbe;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.iyb;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jgm;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kt7;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.lgm;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.mgm;
import com.oplus.aiunit.vision.mi5;
import com.oplus.aiunit.vision.mtk;
import com.oplus.aiunit.vision.n9m;
import com.oplus.aiunit.vision.nbb;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.oam;
import com.oplus.aiunit.vision.ogm;
import com.oplus.aiunit.vision.pgm;
import com.oplus.aiunit.vision.pxa;
import com.oplus.aiunit.vision.pzk;
import com.oplus.aiunit.vision.qgm;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rgm;
import com.oplus.aiunit.vision.rkd;
import com.oplus.aiunit.vision.rxi;
import com.oplus.aiunit.vision.sgm;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sxi;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tgm;
import com.oplus.aiunit.vision.txi;
import com.oplus.aiunit.vision.ub5;
import com.oplus.aiunit.vision.ugm;
import com.oplus.aiunit.vision.ux1;
import com.oplus.aiunit.vision.vam;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.x4m;
import com.oplus.aiunit.vision.x8j;
import com.oplus.aiunit.vision.xgm;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ybm;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.yge;
import com.oplus.aiunit.vision.zgm;
import com.oplus.aiunit.vision.zuk;
import com.oplus.aiunit.vision.zvk;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.timeline.PickedDayAlbum;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.model.data.config.PhotoPresentType;
import com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.g;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import com.oplus.gallery.foundation.util.collections.ConcurrentExtraMap;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TimelineViewModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\b\u0012\u0004\u0012\u00020\u00060\u00052\u00020\u00072\u00020\b2\u00020\t:\u0004\u000e\u000f\u0010\u0011B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/gallery/business_lib/timeline/viewmodel/g$a;", "Lcom/oplus/aiunit/vision/nrj;", "", "Lcom/oplus/aiunit/vision/hbe;", "Lcom/oplus/aiunit/vision/fue;", "Lcom/oplus/aiunit/vision/mtk;", "Lcom/oplus/aiunit/vision/yca;", "Lcom/oplus/aiunit/vision/cia;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "b", "c", "d", "e", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1811:1\n33#2,3:1812\n1#3:1815\n1855#4,2:1816\n1855#4,2:1822\n1855#4,2:1832\n1855#4,2:1834\n1855#4,2:1836\n1855#4,2:1838\n1855#4,2:1840\n1855#4,2:1842\n1549#4:1844\n1620#4,3:1845\n1855#4,2:1850\n766#4:1852\n857#4,2:1853\n766#4:1855\n857#4,2:1856\n29#5:1818\n29#5:1820\n29#5:1824\n29#5:1826\n29#5:1828\n29#5:1830\n29#5:1848\n81#6:1819\n81#6:1821\n81#6:1825\n81#6:1827\n81#6:1829\n81#6:1831\n81#6:1849\n*S KotlinDebug\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel\n*L\n221#1:1812,3\n487#1:1816,2\n633#1:1822,2\n972#1:1832,2\n1063#1:1834,2\n1122#1:1836,2\n1260#1:1838,2\n1276#1:1840,2\n1330#1:1842,2\n1638#1:1844\n1638#1:1845,3\n1679#1:1850,2\n1731#1:1852\n1731#1:1853,2\n1737#1:1855\n1737#1:1856,2\n602#1:1818\n627#1:1820\n649#1:1824\n661#1:1826\n679#1:1828\n802#1:1830\n1662#1:1848\n602#1:1819\n627#1:1821\n649#1:1825\n661#1:1827\n679#1:1829\n802#1:1831\n1662#1:1849\n*E\n"})
/* loaded from: classes8.dex */
public abstract class TimelineViewModel extends BaseViewModel implements g.a, nrj, hbe<fue>, mtk, yca, cia {
    public final MutableLiveData<Boolean> C;
    public final MutableLiveData D;
    public final MutableLiveData<Boolean> E;
    public final MutableLiveData F;
    public final LinkedHashMap G;
    public final LinkedHashMap H;
    public boolean O;
    public mgm S;
    public c T;
    public final rkd c;
    public final MutableLiveData<SelectLimitType> e;
    public final MutableLiveData f;
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData i;
    public hbe<fue> k;
    public d o;
    public e p;
    public volatile boolean t;
    public volatile boolean u;
    public boolean y;
    public static final /* synthetic */ KProperty<Object>[] V = {it1.a(TimelineViewModel.class, "dataChangeProxy", "getDataChangeProxy()Lkotlin/Pair;", 0)};
    public static final b U = new b();
    public static final Lazy<HandlerThread> W = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final String f13675a = "TIMELINE.".concat(getClass().getSimpleName());
    public int b = -1;
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final Lazy h = LazyKt.lazy(g0.INSTANCE);
    public final bgm j = new bgm(this);
    public final HashMap<String, cdm> l = new HashMap<>();
    public final HashMap<String, o9e> m = new HashMap<>();
    public final ArrayList n = new ArrayList();
    public final MutableLiveData<Pair<String, mi5>> q = new MutableLiveData<>(new Pair("EMPTY", null));
    public final f0 r = new f0(new Pair("EMPTY", null), this);
    public final Object s = new Object();
    public final LinkedHashMap v = new LinkedHashMap();
    public final LinkedHashMap w = new LinkedHashMap();
    public boolean x = true;
    public final Lazy z = LazyKt.lazy(new f(this));
    public final n9m A = new n9m();
    public final dgm B = new dgm(this);
    public final p P = new p(this);
    public final Lazy Q = LazyKt.lazy(new a0(this));
    public final j0 R = new j0(this);

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<HandlerThread> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerThread invoke() {
            return de3.a("TimelineViewModel");
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a0 extends Lambda implements Function0<d3f> {
        final /* synthetic */ TimelineViewModel this$0;

        /* compiled from: TimelineViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<List<? extends dh0>> {
            final /* synthetic */ TimelineViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelineViewModel timelineViewModel) {
                super(0);
                this.this$0 = timelineViewModel;
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.dh0>' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final List<? extends dh0> invoke() {
                TimelineViewModel timelineViewModel = this.this$0;
                return CollectionsKt.listOf(timelineViewModel.Y(timelineViewModel.L()));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(TimelineViewModel timelineViewModel) {
            super(0);
            this.this$0 = timelineViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final d3f invoke() {
            return new d3f(new a(this.this$0), this.this$0.P);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        public static final b0 INSTANCE = new b0();

        public b0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[PHOTO_VIEW_PRESENT_TYPE] Change to " + bq4.f("photo_view_present_type", PhotoPresentType.NIL.value());
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c0 extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(TimelineViewModel timelineViewModel) {
            super(1);
            this.this$0 = timelineViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            g F = this.this$0.F(aVar, false, "reloadAllTimeNodes");
            if (F != null) {
                F.u();
            }
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public interface d {
        void a(String str);

        void b(String str, int i, List<gam> list, mi5 mi5);

        void c(String str);
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        public static final d0 INSTANCE = new d0();

        public d0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "reloadTimeLineMapTitleMaker. immerse no need";
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public interface e {
        void a(String str);
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Handler> {
        final /* synthetic */ TimelineViewModel this$0;

        /* compiled from: TimelineViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<a, Unit> {
            final /* synthetic */ Message $message;
            final /* synthetic */ Ref.BooleanRef $refreshed;
            final /* synthetic */ TimelineViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.BooleanRef booleanRef, Message message, TimelineViewModel timelineViewModel) {
                super(1);
                this.$refreshed = booleanRef;
                this.$message = message;
                this.this$0 = timelineViewModel;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
                invoke(aVar);
                return Unit.INSTANCE;
            }

            public final void invoke(a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "it");
                if (!this.$refreshed.element && Intrinsics.areEqual(aVar.p().getModelType(), this.$message.obj)) {
                    TimelineViewModel timelineViewModel = this.this$0;
                    if (timelineViewModel.f0(TimelineViewModel.H(timelineViewModel, aVar, "onContentChanged"), true)) {
                        n9m n9m = this.this$0.A;
                        String modelType = aVar.p().getModelType();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        synchronized (n9m) {
                            Intrinsics.checkNotNullParameter(modelType, "key");
                            n9m.f7501a.put(modelType, Long.valueOf(elapsedRealtime));
                        }
                    }
                    this.$refreshed.element = true;
                }
            }
        }

        /* compiled from: TimelineViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ String $type;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(0);
                this.$type = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "mainHandler MSG_REFRESH_TITLE_DELAY before requestInvalidate type:" + this.$type;
            }
        }

        /* compiled from: TimelineViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function1<a, Unit> {
            final /* synthetic */ TimelineViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(TimelineViewModel timelineViewModel) {
                super(1);
                this.this$0 = timelineViewModel;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
                invoke(aVar);
                return Unit.INSTANCE;
            }

            public final void invoke(a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "it");
                TimelineViewModel.D(this.this$0, aVar.f13679a.f12011a);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TimelineViewModel timelineViewModel) {
            super(0);
            this.this$0 = timelineViewModel;
        }

        /* access modifiers changed from: private */
        public static final boolean invoke$lambda$1(TimelineViewModel timelineViewModel, Message message) {
            String str;
            String str2;
            a aVar;
            com.oplus.gallery.framework.abilities.data.model.a<qlc> p;
            a aVar2;
            com.oplus.gallery.framework.abilities.data.model.a<qlc> p2;
            Intrinsics.checkNotNullParameter(timelineViewModel, "this$0");
            Intrinsics.checkNotNullParameter(message, "message");
            a aVar3 = null;
            String str3 = null;
            switch (message.what) {
                case 101:
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    kg8.e(timelineViewModel.f13675a, "MSG_CONTENT_CHANGED " + message, null);
                    if (!yca.a.d(timelineViewModel)) {
                        if (!booleanRef.element) {
                            e eVar = timelineViewModel.p;
                            if (eVar == null || (aVar2 = eVar.e) == null || (p2 = aVar2.p()) == null) {
                                str = null;
                            } else {
                                str = p2.getModelType();
                            }
                            if (Intrinsics.areEqual(str, message.obj)) {
                                e eVar2 = timelineViewModel.p;
                                if (eVar2 != null) {
                                    aVar3 = eVar2.e;
                                }
                                if (timelineViewModel.f0(TimelineViewModel.H(timelineViewModel, aVar3, "onContentChanged"), true)) {
                                    e eVar3 = timelineViewModel.p;
                                    if (eVar3 == null || (aVar = eVar3.e) == null || (p = aVar.p()) == null || (str2 = p.getModelType()) == null) {
                                        str2 = "";
                                    }
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    n9m n9m = timelineViewModel.A;
                                    synchronized (n9m) {
                                        Intrinsics.checkNotNullParameter(str2, "key");
                                        n9m.f7501a.put(str2, Long.valueOf(elapsedRealtime));
                                    }
                                }
                                booleanRef.element = true;
                                break;
                            }
                        }
                    } else {
                        e eVar4 = timelineViewModel.p;
                        if (eVar4 != null) {
                            eVar4.a(new a(booleanRef, message, timelineViewModel));
                            break;
                        }
                    }
                    break;
                case 102:
                    Object obj = message.obj;
                    if (obj instanceof String) {
                        str3 = (String) obj;
                    }
                    if (str3 != null) {
                        TimelineViewModel.D(timelineViewModel, str3);
                        kg8.c(timelineViewModel.getTag(), 5, new b(str3));
                        timelineViewModel.d0(str3);
                        break;
                    }
                    break;
                case 103:
                    e eVar5 = timelineViewModel.p;
                    if (eVar5 != null) {
                        eVar5.a(new c(timelineViewModel));
                        break;
                    }
                    break;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            TimelineViewModel.U.getClass();
            return new Handler(TimelineViewModel.W.getValue().getLooper(), new jgm(this.this$0));
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel\n*L\n1#1,73:1\n222#2,2:74\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class f0 extends ObservableProperty<Pair<? extends String, ? extends mi5>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineViewModel f13677a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(Pair pair, TimelineViewModel timelineViewModel) {
            super(pair);
            this.f13677a = timelineViewModel;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.String, com.oplus.aiunit.vision.mi5>> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Pair<? extends String, ? extends mi5> pair, Pair<? extends String, ? extends mi5> pair2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            this.f13677a.q.postValue(pair2);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$contentChangedListener$1$1", f = "TimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<?> $model;
        int label;
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(TimelineViewModel timelineViewModel, com.oplus.gallery.framework.abilities.data.model.a<?> aVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = timelineViewModel;
            this.$model = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, this.$model, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j;
            long longValue;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                TimelineViewModel timelineViewModel = this.this$0;
                timelineViewModel.E.postValue(Boxing.boxBoolean(timelineViewModel.isPositiveOrderFromSetting()));
                String modelType = this.$model.getModelType();
                if (!this.this$0.getAsyncHandler().hasMessages(101, modelType)) {
                    Message obtain = Message.obtain();
                    obtain.what = 101;
                    obtain.obj = modelType;
                    n9m n9m = this.this$0.A;
                    synchronized (n9m) {
                        Intrinsics.checkNotNullParameter(modelType, "key");
                        if (!n9m.f7501a.containsKey(modelType)) {
                            n9m.f7501a.put(modelType, 0L);
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        Long l = (Long) n9m.f7501a.get(modelType);
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = 0;
                        }
                        longValue = ((Number) tgc.f(Long.valueOf(800 - (elapsedRealtime - j)), 0L, 800L)).longValue();
                    }
                    this.this$0.getAsyncHandler().sendMessageDelayed(obtain, longValue);
                    kg8.e(this.this$0.f13675a, "onContentChanged, modelType=" + modelType + ", delayTime=" + longValue, null);
                } else {
                    kg8.e(this.this$0.f13675a, "onContentChanged. modelType:" + modelType + " is pending.", null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g0 extends Lambda implements Function0<Boolean> {
        public static final g0 INSTANCE = new g0();

        public g0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_immersive_presentation_supported", false, 6));
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends c {
        public final String A;
        public final TimelineViewModel B;
        public final String C;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(TimelineViewModel timelineViewModel, a aVar, String str, String str2, ybm ybm, afi afi, com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar2, cdm cdm, boolean z) {
            super(str2, ybm, afi, (ux1) aVar2, cdm, z);
            Intrinsics.checkNotNull(aVar2, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.timeline.BaseTimelineModel");
            this.A = timelineViewModel.getTaskConfigStrategy().e(aVar);
            this.B = timelineViewModel;
            this.C = str;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.C;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.B;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.A;
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h0 extends Lambda implements Function0<String> {
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(TimelineViewModel timelineViewModel) {
            super(0);
            this.this$0 = timelineViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            a aVar;
            StringBuilder sb = new StringBuilder("updateSlidingWindows, notifyChange model=");
            e eVar = this.this$0.p;
            sb.append((eVar == null || (aVar = eVar.e) == null) ? null : aVar.p());
            return sb.toString();
        }
    }

    /* compiled from: TimelineViewModel.kt */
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
            return "getPath item is null, pos:" + this.$position;
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i0 extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(TimelineViewModel timelineViewModel) {
            super(1);
            this.this$0 = timelineViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            TimelineViewModel.E(this.this$0, aVar);
            cdm U = this.this$0.U(aVar.f13679a.f12011a);
            Intrinsics.checkNotNullParameter(U, "<set-?>");
            aVar.f = U;
        }
    }

    /* compiled from: TimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$getSelectedItemSpecifiedInfo$1", f = "TimelineViewModel.kt", i = {}, l = {1150}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Bundle, Unit> $handleFun;
        final /* synthetic */ List<String> $infoKeys;
        int label;
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.os.Bundle, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(TimelineViewModel timelineViewModel, List<String> list, Function1<? super Bundle, Unit> function1, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = timelineViewModel;
            this.$infoKeys = list;
            this.$handleFun = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, this.$infoKeys, this.$handleFun, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TimelineViewModel timelineViewModel = this.this$0;
                List<String> list = this.$infoKeys;
                this.label = 1;
                timelineViewModel.getClass();
                obj = BuildersKt.withContext(tfj.b(Dispatchers.INSTANCE), new lgm(timelineViewModel, list, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.$handleFun.invoke((Bundle) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j0 implements e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineViewModel f13678a;

        public j0(TimelineViewModel timelineViewModel) {
            this.f13678a = timelineViewModel;
        }

        @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel.e
        public final void a(String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            this.f13678a.d0(str);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    @SourceDebugExtension({"SMAP\nTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$loadLocation$loadLocationTask$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1811:1\n1855#2,2:1812\n*S KotlinDebug\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$loadLocation$loadLocationTask$1\n*L\n582#1:1812,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class k extends AbsLoadTask<Unit> {
        public final String j = "LocationLoad";
        public final TimelineViewModel k;
        public final String l;
        public final /* synthetic */ TimelineViewModel m;
        public final /* synthetic */ String n;
        public final /* synthetic */ IntRange o;

        public k(TimelineViewModel timelineViewModel, String str, String str2, IntRange intRange) {
            this.m = timelineViewModel;
            this.n = str2;
            this.o = intRange;
            this.k = timelineViewModel;
            this.l = str;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.l;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String b() {
            return "type:" + this.n + ",nodeRange:" + this.o;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.k;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final Unit h() {
            a d;
            x8j x8j;
            TimeNodeType timeNodeType;
            qlc qlc;
            a d2;
            cdm cdm;
            nbb b;
            TimelineViewModel timelineViewModel = this.m;
            String str = this.n;
            ybm m0 = timelineViewModel.m0(str);
            if (m0 != null) {
                int i = m0.n;
                IntRange intRange = this.o;
                if (i > intRange.getLast()) {
                    Iterator<Integer> it = intRange.iterator();
                    while (it.hasNext()) {
                        gam g = m0.g(((IntIterator) it).nextInt());
                        if (g != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            e eVar = timelineViewModel.p;
                            if (eVar == null || (d = eVar.d(str)) == null || (x8j = d.f13679a) == null || (timeNodeType = x8j.b) == null) {
                                break;
                            }
                            ArrayList arrayList = new ArrayList();
                            IntRange intRange2 = g.e;
                            int first = intRange2.getFirst();
                            int last = intRange2.getLast();
                            if (first <= last) {
                                while (true) {
                                    e eVar2 = timelineViewModel.p;
                                    if (eVar2 == null || (d2 = eVar2.d(str)) == null || (cdm = d2.f) == null || (b = cdm.b(first)) == null) {
                                        qlc = null;
                                    } else {
                                        qlc = b.b;
                                    }
                                    if (qlc != null) {
                                        arrayList.add(qlc);
                                    }
                                    if (first == last) {
                                        break;
                                    }
                                    first++;
                                }
                            }
                            bcm bcm = (bcm) timelineViewModel.v.get(timeNodeType);
                            if (bcm != null) {
                                bcm.b(timeNodeType, g.f4497a, arrayList, true, new ogm(timelineViewModel, str, g, currentTimeMillis));
                            }
                        }
                    }
                }
            }
            return null;
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $value;
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(TimelineViewModel timelineViewModel, boolean z) {
            super(0);
            this.this$0 = timelineViewModel;
            this.$value = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("needSkipRefreshData. type:");
            e eVar = this.this$0.p;
            sb.append(eVar != null ? eVar.e : null);
            sb.append(", new:");
            sb.append(this.$value);
            sb.append(", old:");
            sb.append(this.this$0.t);
            sb.append(", isStart:");
            sb.append(this.this$0.x);
            sb.append(", hasSkippedRefreshData:");
            sb.append(this.this$0.u);
            return sb.toString();
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(TimelineViewModel timelineViewModel) {
            super(1);
            this.this$0 = timelineViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            aVar.p().unregisterContentChangedListener(this.this$0.B);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(TimelineViewModel timelineViewModel) {
            super(1);
            this.this$0 = timelineViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            aVar.p().unregisterContentChangedListener(this.this$0.B);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$onDestroy$3", f = "TimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(TimelineViewModel timelineViewModel, Continuation<? super o> continuation) {
            super(2, continuation);
            this.this$0 = timelineViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                for (bcm bcm : this.this$0.v.values()) {
                    synchronized (bcm) {
                        for (Map.Entry<String, bcm.b> entry : bcm.b.entrySet()) {
                            bcm.b value = entry.getValue();
                            iyb.b().c(value);
                            if (value != null) {
                                value.c();
                                value.b(5);
                                iyb.b().c(value);
                            }
                        }
                        bcm.b.clear();
                        e01.f().t();
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<Unit> {
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(TimelineViewModel timelineViewModel) {
            super(0);
            this.this$0 = timelineViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            TimelineViewModel timelineViewModel = this.this$0;
            timelineViewModel.getClass();
            Intrinsics.checkNotNullParameter("onFilter", "entrance");
            e eVar = timelineViewModel.p;
            if (eVar != null) {
                eVar.a(pgm.INSTANCE);
            }
            e eVar2 = timelineViewModel.p;
            timelineViewModel.f0(TimelineViewModel.H(timelineViewModel, eVar2 != null ? eVar2.e : null, "onFilter"), false);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$onReloadFinish$1", f = "TimelineViewModel.kt", i = {}, l = {888}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class q extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ mi5 $diffResult;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(mi5 mi5, Continuation<? super q> continuation) {
            super(2, continuation);
            this.$diffResult = mi5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.$diffResult, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(150, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mi5 mi5 = this.$diffResult;
            if (mi5 != null) {
                mi5.a();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((q) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ mi5 $diffResult;
        final /* synthetic */ g $reloadTask;
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(g gVar, mi5 mi5, TimelineViewModel timelineViewModel) {
            super(0);
            this.$reloadTask = gVar;
            this.$diffResult = mi5;
            this.this$0 = timelineViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onReloadFinish, task:" + this.$reloadTask.j + ", post null. " + this.$diffResult + " hasDiffRefresh: " + this.this$0.y;
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasMoreData;
        final /* synthetic */ g $reloadTask;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(g gVar, boolean z) {
            super(0);
            this.$reloadTask = gVar;
            this.$hasMoreData = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onReloadFinish. task:" + this.$reloadTask.j + ", hasMore:" + this.$hasMoreData + ", info:" + this.$reloadTask.n;
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ g $reloadTask;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(g gVar) {
            super(0);
            this.$reloadTask = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("onReloadFinish. SlidingWindow#"), this.$reloadTask.j, " don't exist.");
        }
    }

    /* compiled from: TimelineViewModel.kt */
    @SourceDebugExtension({"SMAP\nTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$onResume$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1811:1\n1855#2,2:1812\n*S KotlinDebug\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$onResume$3\n*L\n637#1:1812,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ List<vam> $viewDataList;
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(List<vam> list, TimelineViewModel timelineViewModel) {
            super(1);
            this.$viewDataList = list;
            this.this$0 = timelineViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            String str;
            a aVar;
            for (vam vam : this.$viewDataList) {
                a.e eVar = vam.e;
                ub5 ub5 = null;
                zvk p = eVar != null ? eVar.p() : null;
                if (p instanceof ub5) {
                    ub5 = (ub5) p;
                }
                if (ub5 != null) {
                    ub5.d();
                }
            }
            TimelineViewModel timelineViewModel = this.this$0;
            e eVar2 = timelineViewModel.p;
            if (eVar2 == null || (aVar = eVar2.e) == null || (str = aVar.f13679a.f12011a) == null) {
                str = "INVALID";
            }
            timelineViewModel.d0(str);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function0<Unit> {
        final /* synthetic */ TimelineViewModel this$0;

        /* compiled from: TimelineViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$onSelectionChange$1$1", f = "TimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TimelineViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelineViewModel timelineViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = timelineViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                a aVar;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    TimelineViewModel.n0(this.this$0);
                    TimelineViewModel timelineViewModel = this.this$0;
                    e eVar = timelineViewModel.p;
                    if (eVar == null || (aVar = eVar.e) == null || (str = aVar.f13679a.f12011a) == null) {
                        str = "INVALID";
                    }
                    timelineViewModel.d0(str);
                    hbe<fue> hbe = this.this$0.k;
                    if (hbe != null) {
                        fbe.a.a(hbe, null, null, 3);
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
        public x(TimelineViewModel timelineViewModel) {
            super(0);
            this.this$0 = timelineViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new a(this.this$0, null), 2, null);
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class y extends Lambda implements Function0<String> {
        final /* synthetic */ fue $item;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(fue fue) {
            super(0);
            this.$item = fue;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSelectionChange item:" + this.$item + " position is INVALID_INDEX, can not update selected";
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class z extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ a $slidingWindow;
        final /* synthetic */ List<gam> $timeNodes;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(a aVar, int i, List<gam> list) {
            super(0);
            this.$slidingWindow = aVar;
            this.$count = i;
            this.$timeNodes = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onUpdateTimeNodes. totalCount changed. type:");
            sb.append(this.$slidingWindow.f13679a.f12011a);
            sb.append(", oldCount:");
            sb.append(this.$slidingWindow.f.e);
            sb.append(", count:");
            sb.append(this.$count);
            sb.append(", nodeSize:");
            return dic.a(this.$timeNodes, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        rkd rkd = new rkd();
        rkd.m(gtj.a(new Bundle(), "/Local/AllPicture"));
        this.c = rkd;
        MutableLiveData<SelectLimitType> mutableLiveData = new MutableLiveData<>();
        this.e = mutableLiveData;
        this.f = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.g = mutableLiveData2;
        this.i = mutableLiveData2;
        Delegates delegates = Delegates.INSTANCE;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.C = mutableLiveData3;
        this.D = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>(Boolean.valueOf(isPositiveOrderFromSetting()));
        this.E = mutableLiveData4;
        this.F = mutableLiveData4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.G = linkedHashMap;
        this.H = linkedHashMap;
        getSession().f7848a = "TimelineVM";
    }

    public static final void D(TimelineViewModel timelineViewModel, String str) {
        IntRange intRange;
        ybm m0 = timelineViewModel.m0(str);
        if (m0 != null && (intRange = (IntRange) timelineViewModel.w.get(str)) != null && m0.n > intRange.getLast()) {
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                gam g2 = m0.g(((IntIterator) it).nextInt());
                if (g2 != null && ConcurrentExtraMap.getBoolean$default(g2.n, "locationTitleDirty", false, 2, null)) {
                    g2.c(false, false);
                }
            }
        }
    }

    public static final void E(TimelineViewModel timelineViewModel, a aVar) {
        HashMap<String, o9e> hashMap = timelineViewModel.m;
        if (hashMap.get(aVar.p().getModelType()) == null) {
            com.oplus.gallery.framework.abilities.data.model.a<qlc> p2 = aVar.p();
            dgm dgm = timelineViewModel.B;
            p2.registerContentChangedListener(dgm);
            hashMap.put(aVar.p().getModelType(), dgm);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.gallery.business_lib.timeline.viewmodel.g H(com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r4, com.oplus.gallery.business_lib.timeline.viewmodel.a r5, java.lang.String r6) {
        /*
            r0 = 0
            if (r5 == 0) goto L_0x0027
            int r1 = r5.j
            r2 = -1
            if (r1 == r2) goto L_0x0027
            com.oplus.gallery.business_lib.timeline.viewmodel.e r1 = r4.p
            r2 = 1
            if (r1 == 0) goto L_0x0023
            java.lang.String r3 = "slidingWindow"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            com.oplus.gallery.business_lib.timeline.viewmodel.a r3 = r1.e
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 == 0) goto L_0x0023
            com.oplus.gallery.business_lib.timeline.viewmodel.a r1 = r1.e
            boolean r1 = r1.p
            if (r1 == 0) goto L_0x0023
            r1 = r2
            goto L_0x0024
        L_0x0023:
            r1 = r0
        L_0x0024:
            if (r1 == 0) goto L_0x0027
            r0 = r2
        L_0x0027:
            com.oplus.gallery.business_lib.timeline.viewmodel.g r4 = r4.F(r5, r0, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel.H(com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel, com.oplus.gallery.business_lib.timeline.viewmodel.a, java.lang.String):com.oplus.gallery.business_lib.timeline.viewmodel.g");
    }

    private final Bitmap J(fue fue) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        qlc qlc;
        sxi b2;
        int i2;
        a aVar;
        x8j x8j;
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(dka.class);
        } else {
            autoCloseable = null;
        }
        dka dka = (dka) autoCloseable;
        if (dka == null) {
            return null;
        }
        MediaObject g2 = j45.g(fue);
        if (g2 instanceof qlc) {
            qlc = (qlc) g2;
        } else {
            qlc = null;
        }
        if (qlc == null || (b2 = txi.b(qlc)) == null) {
            return null;
        }
        e eVar = this.p;
        if (eVar == null || (aVar = eVar.e) == null || (x8j = aVar.f13679a) == null) {
            i2 = m6m.d(0);
        } else {
            i2 = x8j.r;
        }
        pxa a2 = dka.a.a(dka, b2, new rxi(i2, 0, 0, null, null, null, 62), null, 12);
        if (a2 != null) {
            return (Bitmap) a2.f8733a;
        }
        return null;
    }

    private final boolean W() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    /* access modifiers changed from: private */
    public final boolean checkItemSelectable(fue fue) {
        boolean z2;
        SelectLimitType o2 = getSelectionModel().o(fue);
        if (o2 == SelectLimitType.NO_LIMIT) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            this.e.postValue(o2);
        }
        return z2;
    }

    public static Bitmap j0(Bitmap bitmap, qlc qlc) {
        Bitmap bitmap2;
        if (qlc == null) {
            bitmap2 = null;
        } else if (vlc.g(qlc) % 360 != 0) {
            bitmap2 = w52.C(bitmap, qlc.K(), false);
        } else {
            bitmap2 = bitmap;
        }
        if (bitmap2 == null) {
            return bitmap;
        }
        return bitmap2;
    }

    public static void n0(TimelineViewModel timelineViewModel) {
        synchronized (timelineViewModel) {
            ew4.e(timelineViewModel, tfj.b(Dispatchers.INSTANCE), new zgm(timelineViewModel, null));
        }
    }

    public g F(a aVar, boolean z2, String str) {
        boolean z3;
        if (aVar == null) {
            return null;
        }
        x8j x8j = aVar.f13679a;
        String str2 = x8j.f12011a;
        ybm t2 = aVar.t();
        afi afi = aVar.v;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> p2 = aVar.p();
        cdm cdm = aVar.f;
        if (!x8j.q || !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        h hVar = new h(this, aVar, str, str2, t2, afi, p2, cdm, z3);
        hVar.b = getTaskConfigStrategy().d(this, aVar);
        hVar.p = this;
        return hVar;
    }

    public final fue I(int i2) {
        fue S;
        if (i2 < 0 || (S = S(i2)) == null || !checkItemSelectable(S)) {
            return null;
        }
        if (!getSelectionModel().i(S)) {
            return S;
        }
        kg8.e(this.f13675a, "selectItem, item is already selected", null);
        return null;
    }

    public final fue K() {
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar;
        a aVar2;
        e eVar = this.p;
        if (eVar == null || (aVar2 = eVar.e) == null) {
            aVar = null;
        } else {
            aVar = aVar2.p();
        }
        Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.AlbumModel");
        return ((dh0) aVar).e();
    }

    public final String L() {
        a aVar;
        String str;
        e eVar = this.p;
        if (eVar == null || (aVar = eVar.e) == null || (str = aVar.f13679a.f12011a) == null) {
            return "INVALID";
        }
        return str;
    }

    public int M(String str, String str2) {
        a d2;
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "path");
        e eVar = this.p;
        if (!(eVar == null || (d2 = eVar.d(str)) == null)) {
            Intrinsics.checkNotNullParameter(str2, "path");
            cdm cdm = d2.f;
            cdm.getClass();
            Intrinsics.checkNotNullParameter(str2, "path");
            Integer num = (Integer) cdm.f.get(str2);
            if (num != null) {
                return num.intValue();
            }
        }
        return -1;
    }

    public final qlc N(int i2, String str) {
        a d2;
        Intrinsics.checkNotNullParameter(str, "type");
        e eVar = this.p;
        if (eVar == null || (d2 = eVar.d(str)) == null) {
            return null;
        }
        return d2.o(i2);
    }

    public final String O() {
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar;
        dh0 dh0;
        wmc packedMediaSet;
        fue fue;
        a aVar2;
        e eVar = this.p;
        String str = null;
        if (eVar == null || (aVar2 = eVar.e) == null) {
            aVar = null;
        } else {
            aVar = aVar2.p();
        }
        if (aVar instanceof dh0) {
            dh0 = (dh0) aVar;
        } else {
            dh0 = null;
        }
        if (!(dh0 == null || (packedMediaSet = dh0.getPackedMediaSet()) == null || (fue = packedMediaSet.b) == null)) {
            str = fue.toString();
        }
        if (str != null) {
            return str;
        }
        String fue2 = t1l.O0.toString();
        Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
        return fue2;
    }

    public final String P() {
        a aVar;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> p2;
        String modelType;
        e eVar = this.p;
        if (eVar == null || (aVar = eVar.e) == null || (p2 = aVar.p()) == null || (modelType = p2.getModelType()) == null) {
            return "";
        }
        return modelType;
    }

    public fue S(int i2) {
        a aVar;
        cdm cdm;
        nbb b2;
        qlc qlc;
        e eVar = this.p;
        if (eVar != null && (aVar = eVar.e) != null && (cdm = aVar.f) != null && (b2 = cdm.b(i2)) != null && (qlc = b2.b) != null) {
            return qlc.b;
        }
        kg8.P(this.f13675a, null, new i(i2), 2);
        return null;
    }

    public d3f T() {
        return (d3f) this.Q.getValue();
    }

    public cdm U(String str) {
        a aVar;
        Intrinsics.checkNotNullParameter(str, "type");
        HashMap<String, cdm> hashMap = this.l;
        cdm cdm = hashMap.get(str);
        if (cdm != null) {
            return cdm;
        }
        e eVar = this.p;
        if (eVar != null) {
            aVar = eVar.d(str);
        } else {
            aVar = null;
        }
        Intrinsics.checkNotNull(aVar);
        cdm cdm2 = new cdm(aVar.f13679a.l);
        hashMap.put(str, cdm2);
        return cdm2;
    }

    /* JADX DEBUG: Type inference failed for r9v1. Raw type applied. Possible types: com.oplus.aiunit.vision.pzk<java.lang.Object>, java.lang.Object, com.oplus.aiunit.vision.pzk<com.oplus.aiunit.vision.qlc> */
    /* JADX DEBUG: Type inference failed for r9v3. Raw type applied. Possible types: com.oplus.aiunit.vision.pzk<java.lang.Object>, java.lang.Object, com.oplus.aiunit.vision.pzk<com.oplus.aiunit.vision.qlc> */
    public final pzk<qlc> V(int i2, boolean z2) {
        a d2;
        cdm cdm;
        nbb b2;
        qlc qlc;
        a aVar;
        ybm t2;
        boolean z3;
        IntRange intRange;
        String L = L();
        e eVar = this.p;
        if (eVar == null || (d2 = eVar.d(L)) == null || (cdm = d2.f) == null || (b2 = cdm.b(i2)) == null || (qlc = b2.b) == null) {
            pzk pzk = pzk.e;
            Intrinsics.checkNotNull(pzk, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.Snapshot<com.oplus.gallery.business_lib.model.data.base.item.MediaItem>");
            return pzk;
        }
        List listOf = CollectionsKt.listOf(qlc);
        e eVar2 = this.p;
        if (eVar2 == null || (aVar = eVar2.e) == null || (t2 = aVar.t()) == null) {
            pzk pzk2 = pzk.e;
            Intrinsics.checkNotNull(pzk2, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.Snapshot<com.oplus.gallery.business_lib.model.data.base.item.MediaItem>");
            return pzk2;
        }
        int n2 = t2.n();
        if (!z2 || !e01.j().e()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            int i3 = (n2 - i2) - 1;
            intRange = new IntRange(i3, i3);
        } else {
            intRange = new IntRange(i2, i2);
        }
        return new pzk<>(0, n2, intRange, listOf);
    }

    public x4m X() {
        return new kt7(this);
    }

    public final dh0 Y(String str) {
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar;
        a d2;
        Intrinsics.checkNotNullParameter(str, "type");
        e eVar = this.p;
        if (eVar == null || (d2 = eVar.d(str)) == null) {
            aVar = null;
        } else {
            aVar = d2.p();
        }
        if (aVar instanceof dh0) {
            return (dh0) aVar;
        }
        return null;
    }

    @WorkerThread
    public final List<Pair<String, Bitmap>> Z(List<Pair<String, Bitmap>> list) {
        vam[] vamArr;
        Bitmap bitmap;
        a aVar;
        ybm t2;
        ArrayList a2 = k90.a(list, "selectPathAndBitmapList");
        ArrayList arrayList = new ArrayList();
        a2.addAll(list);
        List<Pair<String, Bitmap>> list2 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Pair) it.next()).getFirst());
        }
        arrayList.addAll(arrayList2);
        for (fue fue : getSelectedItems()) {
            e eVar = this.p;
            int i2 = 0;
            if (eVar == null || (aVar = eVar.e) == null || (t2 = aVar.t()) == null || (vamArr = t2.d) == null) {
                vamArr = new vam[0];
            }
            int length = vamArr.length;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                vam vam = vamArr[i2];
                if (vam != null && TextUtils.equals(vam.getId(), fue.toString()) && !arrayList.contains(vam.getId())) {
                    a.e eVar2 = vam.e;
                    if (eVar2 == null || (bitmap = eVar2.c) == null) {
                        Bitmap J = J(fue);
                        if (J != null) {
                            a2.add(new Pair(fue.toString(), J));
                            String fue2 = fue.toString();
                            Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
                            arrayList.add(fue2);
                        }
                    } else {
                        a2.add(new Pair(vam.getId(), bitmap));
                        arrayList.add(vam.getId());
                    }
                } else {
                    i2++;
                }
            }
        }
        return a2;
    }

    public final boolean a0() {
        if (W() && bq4.f("photo_view_present_type", bq4.f("photo_view_default_present_type", PhotoPresentType.DATE.value())) == PhotoPresentType.IMMERSE.value()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final void b0(String str, IntRange intRange, String str2) {
        Object obj;
        GalleryApplication galleryApplication;
        Object obj2;
        k kVar = new k(this, str2, str, intRange);
        xsl taskConfigStrategy = getTaskConfigStrategy();
        e eVar = this.p;
        Throwable th = null;
        if (eVar != null) {
            obj = eVar.e;
        } else {
            obj = th;
        }
        kVar.b = taskConfigStrategy.d(this, obj);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj2 = galleryApplication.a(eoa.class);
        } else {
            obj2 = th;
        }
        eoa eoa = (eoa) obj2;
        if (eoa != null) {
            try {
                eoa.D2(kVar);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(eoa, th2);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00bb, code lost:
        if (r3 < 2) goto L_0x00bd;
     */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList c0(int r17) {
        /*
        // Method dump skipped, instructions count: 395
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel.c0(int):java.util.ArrayList");
    }

    public final void d0(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        bd2.f(this.d, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01ae  */
    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.g.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.oplus.gallery.business_lib.timeline.viewmodel.g r20) {
        /*
        // Method dump skipped, instructions count: 456
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel.e(com.oplus.gallery.business_lib.timeline.viewmodel.g):void");
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final int enterSelectionMode() {
        bd2.f(this.C, Boolean.TRUE);
        this.b = getSelectionModel().y(-1);
        if (this.T == null) {
            this.T = new c();
            Unit unit = Unit.INSTANCE;
        }
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final void exitSelectionMode() {
        getSelectionModel().j();
        c cVar = this.T;
        if (cVar != null) {
            TimelineViewModel.this.getAsyncHandler().removeCallbacks(cVar);
            cVar.b.clear();
            synchronized (cVar.f13676a) {
                for (Map.Entry<Integer, Boolean> entry : cVar.f13676a.entrySet()) {
                    cVar.b(entry.getKey().intValue(), false);
                }
                cVar.f13676a.clear();
                Unit unit = Unit.INSTANCE;
            }
        }
        this.T = null;
        n0(this);
        this.C.postValue(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r2v2 */
    @VisibleForTesting(otherwise = 4)
    public final boolean f0(g gVar, boolean z2) {
        String str;
        GalleryApplication galleryApplication;
        Object obj;
        Object obj2;
        a aVar;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> p2;
        a d2;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> p3;
        if (gVar != null) {
            e eVar = this.p;
            Throwable th = null;
            if (eVar == null || (d2 = eVar.d(gVar.j)) == null || (p3 = d2.p()) == null) {
                str = th;
            } else {
                str = p3.getModelType();
            }
            if (str != 0) {
                kg8.c(this.f13675a, 3, new qgm(this, str, gVar));
                if (getAsyncHandler().hasMessages(101, str)) {
                    kg8.c(this.f13675a, 3, new rgm(this, str, gVar));
                    return false;
                }
                if (z2 && this.t) {
                    e eVar2 = this.p;
                    if (eVar2 == null || (aVar = eVar2.e) == null || (p2 = aVar.p()) == null) {
                        obj2 = th;
                    } else {
                        obj2 = p2.getModelType();
                    }
                    if (Intrinsics.areEqual((Object) str, obj2)) {
                        synchronized (this.s) {
                            if (this.t) {
                                kg8.c(this.f13675a, 3, new sgm(this, str, gVar));
                                this.u = true;
                                return false;
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }
                if (this.x || nt.c()) {
                    kg8.c(this.f13675a, 3, new tgm(str, gVar));
                    Context applicationContext = getContext().getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != 0) {
                        obj = galleryApplication.a(eoa.class);
                    } else {
                        obj = th;
                    }
                    eoa eoa = (eoa) obj;
                    if (eoa != null) {
                        try {
                            eoa.D2(gVar);
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    return true;
                }
                this.n.add(gVar);
                return false;
            }
        }
        kg8.G(3, getTag(), "refresh. task is null");
        return false;
    }

    public void g0() {
        kg8.e(this.f13675a, "reloadAllTimeNodes", null);
        e eVar = this.p;
        if (eVar != null) {
            eVar.a(new c0(this));
        }
    }

    @Override // com.oplus.aiunit.vision.yca
    public Set<String> getAffinities() {
        return null;
    }

    public final Handler getAsyncHandler() {
        return (Handler) this.z.getValue();
    }

    @Override // com.oplus.aiunit.vision.yca
    public String getContainer() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public Set<String> getLinkages() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final int getSelectedItemCount() {
        int i2;
        a aVar;
        cdm cdm;
        sla<fue> selectionModel = getSelectionModel();
        e eVar = this.p;
        if (eVar == null || (aVar = eVar.e) == null || (cdm = aVar.f) == null) {
            i2 = 0;
        } else {
            i2 = cdm.e;
        }
        return sla.a.b(selectionModel, i2, false, 2);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final void getSelectedItemImageAndVideoCount(Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "handleFun");
        getSelectedItemSpecifiedInfo(CollectionsKt.listOf((Object[]) new String[]{"key_image_count", "key_video_count", "key_olive_image_count"}), function1);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final void getSelectedItemSpecifiedInfo(List<String> list, Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "infoKeys");
        Intrinsics.checkNotNullParameter(function1, "handleFun");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new j(this, list, function1, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final Set<fue> getSelectedItems() {
        return getSelectionModel().p(false);
    }

    public sla<fue> getSelectionModel() {
        return this.c;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "TIMELINE.".concat(getClass().getSimpleName());
    }

    @Override // com.oplus.aiunit.vision.cia
    public final void h(LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "filterSelects");
        T().h(linkedHashMap);
    }

    public final void h0(String str) {
        a aVar;
        a d2;
        x8j x8j;
        TimeNodeType timeNodeType;
        a d3;
        x8j x8j2;
        String b2 = lda.b("reloadTimeLineMapTitleMaker. type:", str);
        String str2 = this.f13675a;
        TimeNodeType timeNodeType2 = null;
        kg8.e(str2, b2, null);
        if (Intrinsics.areEqual(this.g.getValue(), Boolean.TRUE) && str != null) {
            e eVar = this.p;
            if (eVar == null || (d3 = eVar.d(str)) == null || (x8j2 = d3.f13679a) == null) {
                timeNodeType = null;
            } else {
                timeNodeType = x8j2.b;
            }
            if (timeNodeType != TimeNodeType.PICKED_DAY) {
                kg8.c(str2, 3, d0.INSTANCE);
                return;
            }
        }
        LinkedHashMap linkedHashMap = this.v;
        if (str != null) {
            e eVar2 = this.p;
            if (!(eVar2 == null || (d2 = eVar2.d(str)) == null || (x8j = d2.f13679a) == null)) {
                timeNodeType2 = x8j.b;
            }
            bcm bcm = (bcm) linkedHashMap.get(timeNodeType2);
            if (bcm != null) {
                bcm.a();
            }
        } else {
            for (bcm bcm2 : linkedHashMap.values()) {
                bcm2.a();
            }
            e eVar3 = this.p;
            if (eVar3 == null || (aVar = eVar3.e) == null || (str = aVar.f13679a.f12011a) == null) {
                str = "";
            }
        }
        LinkedHashMap linkedHashMap2 = this.w;
        if (linkedHashMap2.keySet().contains(str)) {
            b0(str, (IntRange) MapsKt.getValue(linkedHashMap2, str), "reloadTimeLineMapTitleMaker");
        }
    }

    @Override // com.oplus.aiunit.vision.cia
    public final Map<DataFilterType$DataFilterProperty, Set<Integer>> i() {
        return T().i();
    }

    public final void i0(TimeNodeType timeNodeType, String str, a aVar) {
        kg8.e(this.f13675a, "reloadTimeNodesByNodeType, nodeType=" + timeNodeType + ", modelType=" + str, null);
        e eVar = this.p;
        if (eVar != null) {
            eVar.a(new e0(timeNodeType, str, aVar, this));
        }
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isChild() {
        if (getContainer() != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isInBackground() {
        return yca.a.c(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isInForeground() {
        return yca.a.d(this);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean isItemSelected(int i2) {
        fue S = S(i2);
        if (S == null) {
            return false;
        }
        return getSelectionModel().i(S);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnDestroy() {
        return yca.a.e(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnPause() {
        return yca.a.f(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnPreload() {
        return yca.a.g(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnStart() {
        return yca.a.h(this);
    }

    @Override // com.oplus.aiunit.vision.mtk
    public boolean j(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "sWindow");
        return false;
    }

    public void k0(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "slidingWindow");
    }

    public final void l0(String str, boolean z2) {
        a d2;
        Intrinsics.checkNotNullParameter(str, "type");
        kg8.e(this.f13675a, "switchSlidingWindow, type=" + str, null);
        e eVar = this.p;
        if (eVar != null) {
            Intrinsics.checkNotNullParameter(str, "type");
            ConcurrentHashMap<String, a> concurrentHashMap = eVar.g;
            if (!concurrentHashMap.keySet().contains(str)) {
                kg8.o("TIMELINE.SlidingWindowManager", "switchSlidingWindow. SlidingWindow#" + str + " don't exist.", null);
            } else {
                if (!Intrinsics.areEqual(eVar.e.f13679a.f12011a, str)) {
                    eVar.f = eVar.e;
                }
                eVar.e = (a) MapsKt.getValue(concurrentHashMap, str);
                for (Map.Entry<String, a> entry : concurrentHashMap.entrySet()) {
                    a value = entry.getValue();
                    if (!Intrinsics.areEqual(value, eVar.e)) {
                        boolean z3 = !eVar.f13686a.j(value);
                        if (value.q) {
                            value.q = false;
                            value.x(z3);
                        }
                    } else if (!value.q) {
                        value.q = true;
                        value.D();
                    }
                }
                oam oam = eVar.h;
                if (oam != null) {
                    oam.h();
                }
            }
        }
        e eVar2 = this.p;
        if (!(eVar2 == null || (d2 = eVar2.d(str)) == null)) {
            f0(F(d2, z2, "switchSlidingWindow"), false);
        }
        LinkedHashMap linkedHashMap = this.w;
        if (linkedHashMap.keySet().contains(str)) {
            b0(str, (IntRange) MapsKt.getValue(linkedHashMap, str), "switchSlidingWindow");
        }
    }

    public final ybm m0(String str) {
        a d2;
        Intrinsics.checkNotNullParameter(str, "type");
        e eVar = this.p;
        if (eVar == null || (d2 = eVar.d(str)) == null) {
            return null;
        }
        return d2.t();
    }

    public final void o0(List<? extends a> list) {
        String str;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar;
        e5h e5h;
        PickedDayAlbum pickedDayAlbum;
        Uri uri;
        a aVar2;
        a aVar3;
        Intrinsics.checkNotNullParameter(list, "slidingWindows");
        StringBuilder sb = new StringBuilder("updateSlidingWindows, curType=");
        e eVar = this.p;
        String str2 = null;
        if (eVar == null || (aVar3 = eVar.e) == null) {
            str = null;
        } else {
            str = aVar3.f13679a.f12011a;
        }
        sb.append(str);
        String sb2 = sb.toString();
        String str3 = this.f13675a;
        kg8.e(str3, sb2, null);
        e eVar2 = this.p;
        if (eVar2 == null || (aVar2 = eVar2.e) == null) {
            aVar = null;
        } else {
            aVar = aVar2.p();
        }
        if (aVar instanceof e5h) {
            e5h = (e5h) aVar;
        } else {
            e5h = null;
        }
        if (e5h != null) {
            wmc mediaSet = e5h.getMediaSet();
            if (mediaSet instanceof PickedDayAlbum) {
                pickedDayAlbum = (PickedDayAlbum) mediaSet;
            } else {
                pickedDayAlbum = null;
            }
            if (pickedDayAlbum != null) {
                uri = pickedDayAlbum.S0();
            } else {
                uri = null;
            }
            if (uri != null) {
                kg8.c(str3, 3, new h0(this));
                ContentResolver contentResolver = getContext().getContentResolver();
                if (contentResolver != null) {
                    contentResolver.notifyChange(uri, null);
                }
            }
        }
        this.m.clear();
        getAsyncHandler().removeMessages(101);
        e eVar3 = this.p;
        if (eVar3 != null) {
            a aVar4 = eVar3.e;
            if (aVar4 != null) {
                str2 = aVar4.f13679a.f12011a;
            }
            eVar3.b(str2, list);
            if (this.O) {
                T().a();
            }
            eVar3.a(new i0(this));
            e eVar4 = this.p;
            if (eVar4 != null) {
                eVar4.a(new m(this));
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        kg8.e(this.f13675a, "onCleared, model unregister listener", null);
        e eVar = this.p;
        if (eVar != null) {
            eVar.a(new m(this));
        }
        this.m.clear();
        e eVar2 = this.p;
        if (eVar2 != null) {
            eVar2.a(zuk.INSTANCE);
            oam oam = eVar2.h;
            if (oam != null) {
                oam.i();
            }
            eVar2.h = null;
            eVar2.i.removeCallbacksAndMessages(null);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onCreate() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        th = 0;
        kg8.e(this.f13675a, "onCreate call register taskOwner", th);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        } else {
            autoCloseable = th;
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa != null) {
            try {
                eoa.S4(this);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(eoa, th);
                }
            }
        }
        super.onCreate();
        if (W()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new ugm(this, th), 2, null);
        }
        if (this.S == null) {
            this.S = new mgm(this);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: android.os.Handler */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$d, kotlin.coroutines.Continuation, com.oplus.aiunit.vision.mgm, java.lang.Object, com.oplus.aiunit.vision.hbe<com.oplus.aiunit.vision.fue>, com.oplus.aiunit.vision.oam] */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onDestroy() {
        a aVar;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        StringBuilder sb = new StringBuilder("onDestroy, sw:");
        e eVar = this.p;
        th = 0;
        if (eVar != null) {
            aVar = eVar.e;
        } else {
            aVar = th;
        }
        sb.append(aVar);
        kg8.e(this.f13675a, sb.toString(), th);
        this.S = th;
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        } else {
            autoCloseable = th;
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa != null) {
            try {
                eoa.W3(this);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        e eVar2 = this.p;
        if (eVar2 != null) {
            eVar2.a(new n(this));
        }
        this.m.clear();
        e eVar3 = this.p;
        if (eVar3 != null) {
            eVar3.a(zuk.INSTANCE);
            oam oam = eVar3.h;
            if (oam != null) {
                oam.i();
            }
            eVar3.h = th;
            eVar3.i.removeCallbacksAndMessages(th);
        }
        y41 y41 = y41.f12395a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new o(this, th), 2, null);
        getSelectionModel().w(this);
        this.k = th;
        this.o = th;
        e eVar4 = this.p;
        if (eVar4 != null) {
            eVar4.a(new k(this));
        }
        getAsyncHandler().removeCallbacksAndMessages(th);
        if (W()) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.h(Dispatchers.INSTANCE), null, new xgm(this, th), 2, null);
        }
        ColorSpace colorSpace = cl4.f2835a;
        String valueOf = String.valueOf(hashCode());
        Intrinsics.checkNotNullParameter(valueOf, "key");
        cl4.c.remove(valueOf);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.acm$a] */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onPause() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        a aVar;
        super.onPause();
        Context applicationContext = getContext().getApplicationContext();
        th = 0;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        } else {
            autoCloseable = th;
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa != null) {
            try {
                eoa.O6(this);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        String str = this.f13675a;
        StringBuilder sb = new StringBuilder("onPause, sw:");
        e eVar = this.p;
        if (eVar != null) {
            aVar = eVar.e;
        } else {
            aVar = th;
        }
        sb.append(aVar);
        kg8.e(str, sb.toString(), th);
        e eVar2 = this.p;
        if (eVar2 != null) {
            a aVar2 = eVar2.e;
            a.C0684a aVar3 = a.z;
            if (aVar2.q) {
                aVar2.q = false;
                aVar2.x(true);
            }
        }
        for (bcm bcm : this.v.values()) {
            bcm.getClass();
            kg8.b("TimelineMapTitleMaker", 3, "pause: is called");
            synchronized (bcm) {
                try {
                    for (Map.Entry<String, bcm.b> entry : bcm.b.entrySet()) {
                        bcm.b value = entry.getValue();
                        iyb.b().c(value);
                        if (value != null && value.f2150a == 2) {
                            value.c();
                            value.b(5);
                            iyb.b().c(value);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            acm acm = bcm.f2311a;
            acm.a aVar4 = acm.f1867a;
            if (aVar4 != null) {
                aVar4.f1868a = true;
                synchronized (acm.this) {
                    acm.this.notifyAll();
                }
                acm.f1867a = th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v16 */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onResume() {
        GalleryApplication galleryApplication;
        Object obj;
        Object obj2;
        a aVar;
        afi afi;
        IntRange intRange;
        a aVar2;
        vam u2;
        super.onResume();
        Context applicationContext = getContext().getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(eoa.class);
        } else {
            obj = th;
        }
        eoa eoa = (eoa) obj;
        if (eoa != null) {
            try {
                eoa.L6(this);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        String str = this.f13675a;
        StringBuilder sb = new StringBuilder("onResume, sw:");
        e eVar = this.p;
        if (eVar != null) {
            obj2 = eVar.e;
        } else {
            obj2 = th;
        }
        sb.append(obj2);
        kg8.e(str, sb.toString(), th);
        e eVar2 = this.p;
        if (eVar2 != null) {
            a aVar3 = eVar2.e;
            if (!aVar3.q) {
                aVar3.q = true;
                aVar3.D();
            }
        }
        ArrayList arrayList = new ArrayList();
        e eVar3 = this.p;
        if (!(eVar3 == null || (aVar = eVar3.e) == null || (afi = aVar.v) == null || (intRange = afi.f1913a) == null)) {
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                e eVar4 = this.p;
                if (!(eVar4 == null || (aVar2 = eVar4.e) == null || (u2 = aVar2.u(nextInt)) == null)) {
                    arrayList.add(u2);
                }
            }
        }
        ColorSpace colorSpace = cl4.f2835a;
        cl4.a(String.valueOf(hashCode()), arrayList, this, new u(arrayList, this));
        for (bcm bcm : this.v.values()) {
            bcm.getClass();
            iyb.b().getClass();
            synchronized (bcm) {
                for (bcm.b bVar : bcm.b.values()) {
                    if (bVar != null && bVar.f2150a == 5) {
                        bVar.f();
                    }
                }
            }
            acm acm = bcm.f2311a;
            if (acm.f1867a == null) {
                acm.a aVar4 = new acm.a();
                acm.f1867a = aVar4;
                aVar4.setName("TimelineMapDecoder_" + acm.b);
                acm.f1867a.start();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i2, boolean z2) {
        c cVar = this.T;
        if (cVar != null) {
            cVar.a(i2, z2);
        }
        e eVar = this.p;
        if (eVar != null) {
            eVar.a(new v(i2, eVar, this, z2));
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemsChange(Set<Integer> set, boolean z2) {
        Intrinsics.checkNotNullParameter(set, "positions");
        for (Number number : set) {
            int intValue = number.intValue();
            c cVar = this.T;
            if (cVar != null) {
                cVar.a(intValue, z2);
            }
        }
        e eVar = this.p;
        if (eVar != null) {
            eVar.a(new w(set, eVar, this, z2));
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStart() {
        a aVar;
        a aVar2;
        String str;
        a aVar3;
        super.onStart();
        String str2 = this.f13675a;
        StringBuilder sb = new StringBuilder("onStart, sw:");
        e eVar = this.p;
        if (eVar != null) {
            aVar = eVar.e;
        } else {
            aVar = null;
        }
        sb.append(aVar);
        sb.append(", needSkipRefreshData:");
        sb.append(this.t);
        sb.append(", reloadListener:");
        sb.append(this.o);
        kg8.e(str2, sb.toString(), null);
        this.x = true;
        this.E.setValue(Boolean.valueOf(isPositiveOrderFromSetting()));
        e eVar2 = this.p;
        if (eVar2 != null) {
            eVar2.a(dvk.INSTANCE);
            oam oam = eVar2.h;
            if (oam != null) {
                oam.h();
            }
        }
        e eVar3 = this.p;
        if (eVar3 != null) {
            aVar2 = eVar3.e;
        } else {
            aVar2 = null;
        }
        f0(F(aVar2, true, "onStart"), true);
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            String str3 = gVar.j;
            e eVar4 = this.p;
            if (eVar4 == null || (aVar3 = eVar4.e) == null) {
                str = null;
            } else {
                str = aVar3.f13679a.f12011a;
            }
            if (!Intrinsics.areEqual(str3, str)) {
                f0(gVar, true);
            }
        }
        this.n.clear();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStop() {
        a aVar;
        a aVar2;
        super.onStop();
        StringBuilder sb = new StringBuilder("onStop,isStart=");
        sb.append(this.x);
        sb.append("->false sw:");
        e eVar = this.p;
        if (eVar != null) {
            aVar = eVar.f;
        } else {
            aVar = null;
        }
        sb.append(aVar);
        sb.append("->");
        e eVar2 = this.p;
        if (eVar2 != null) {
            aVar2 = eVar2.e;
        } else {
            aVar2 = null;
        }
        sb.append(aVar2);
        sb.append(' ');
        kg8.e(this.f13675a, sb.toString(), null);
        this.x = false;
        e eVar3 = this.p;
        if (eVar3 != null) {
            oam oam = eVar3.h;
            if (oam != null) {
                oam.d();
            }
            eVar3.a(evk.INSTANCE);
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.g.a
    public final void p(g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "reloadTask");
        d dVar = this.o;
        if (dVar != null) {
            dVar.a(gVar.j);
        }
    }

    public final Integer p0() {
        e eVar = this.p;
        if (eVar != null) {
            return Integer.valueOf(eVar.g.size());
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.mtk
    public final void q(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "sWindow");
        kg8.e(this.f13675a, "onCacheRangeChanged, sw:" + aVar, null);
        f0(H(this, aVar, "onCacheRangeChanged"), true);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean selectItem(int i2, boolean z2) {
        fue I = I(i2);
        if (I == null) {
            return false;
        }
        getSelectionModel().n(i2, I, z2);
        return true;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean selectItems(Set<Integer> set, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(set, "positions");
        ArrayList arrayList = new ArrayList();
        for (Number number : set) {
            fue I = I(number.intValue());
            if (I != null) {
                arrayList.add(I);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        SelectLimitType d2 = getSelectionModel().d(arrayList);
        if (d2 != SelectLimitType.NO_LIMIT) {
            this.e.postValue(d2);
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            kg8.G(3, getTag(), "[selectItems] check selectable is false");
            return false;
        }
        getSelectionModel().g(set, CollectionsKt.toSet(arrayList));
        return true;
    }

    public final void setNeedSkipRefreshData(boolean z2) {
        boolean z3;
        a aVar;
        synchronized (this.s) {
            kg8.c(this.f13675a, 3, new l(this, z2));
            boolean z4 = this.t;
            if (z2 || !z4 || !this.u) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.t = z2;
            if (z3) {
                this.u = false;
                e eVar = this.p;
                if (eVar != null) {
                    aVar = eVar.e;
                } else {
                    aVar = null;
                }
                f0(H(this, aVar, "needSkipRefreshData"), true);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final void submitSelection(Function1<? super Set<fue>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "completedHandle");
        kg8.e(this.f13675a, "submit.", null);
        getSelectionModel().b(function1);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean toggleItemSelection(int i2) {
        fue S;
        e eVar;
        a aVar;
        vam u2;
        if (i2 < 0 || (S = S(i2)) == null || (eVar = this.p) == null || (aVar = eVar.e) == null || (u2 = aVar.u(i2)) == null) {
            return false;
        }
        if (c95.h(u2) && getSelectionModel().i(S)) {
            getSelectionModel().r(i2, S, true);
            return false;
        } else if (!checkItemSelectable(S)) {
            return false;
        } else {
            getSelectionModel().n(i2, S, true);
            return true;
        }
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean unselectItem(int i2, boolean z2) {
        fue S;
        e eVar;
        a aVar;
        vam u2;
        if (!(i2 < 0 || (S = S(i2)) == null || (eVar = this.p) == null || (aVar = eVar.e) == null || (u2 = aVar.u(i2)) == null)) {
            if (!c95.h(u2) || !getSelectionModel().i(S)) {
                kg8.e(this.f13675a, "unselectItem, item can not select or item is not selected", null);
            } else {
                getSelectionModel().r(i2, S, z2);
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean unselectItems(Set<Integer> set, boolean z2) {
        vam vam;
        a aVar;
        Intrinsics.checkNotNullParameter(set, "positions");
        ArrayList arrayList = new ArrayList();
        for (Number number : set) {
            int intValue = number.intValue();
            if (intValue > 0) {
                e eVar = this.p;
                if (eVar == null || (aVar = eVar.e) == null) {
                    vam = null;
                } else {
                    vam = aVar.u(intValue);
                }
                fue S = S(intValue);
                if (c95.h(vam) && S != null && getSelectionModel().i(S)) {
                    arrayList.add(S);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        getSelectionModel().e(set, CollectionsKt.toSet(arrayList));
        return true;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.g.a
    public final void x(g gVar, List<gam> list, mi5 mi5) {
        a d2;
        int i2;
        boolean z2;
        c cVar;
        List<String> list2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(gVar, "reloadTask");
        Intrinsics.checkNotNullParameter(list, "timeNodes");
        e eVar = this.p;
        if (!(eVar == null || (d2 = eVar.d(gVar.j)) == null)) {
            boolean z5 = true;
            int i3 = 0;
            if (!list.isEmpty()) {
                i2 = ((gam) CollectionsKt.last((List<? extends Object>) list)).e.getLast() + 1;
            } else {
                i2 = 0;
            }
            cdm cdm = d2.f;
            if (!(i2 == cdm.e && i2 == d2.j)) {
                cdm.e = i2;
                e eVar2 = this.p;
                if (eVar2 != null) {
                    Intrinsics.checkNotNullParameter(cdm, "reloadInfo");
                    for (Map.Entry<String, a> entry : eVar2.g.entrySet()) {
                        a value = entry.getValue();
                        if (Intrinsics.areEqual(value.f, cdm)) {
                            int i4 = value.f13679a.e;
                            kg8.b(value.s(), 3, yge.a(be8.a("onSizeChanged. newSize:", i2, ", oldSize:"), value.j, " pageCount:", i4));
                            afi afi = value.v;
                            if (i2 == 0) {
                                IntRange.Companion companion = IntRange.Companion;
                                IntRange empty = companion.getEMPTY();
                                afi.getClass();
                                Intrinsics.checkNotNullParameter(empty, "<set-?>");
                                afi.d = empty;
                                IntRange empty2 = companion.getEMPTY();
                                Intrinsics.checkNotNullParameter(empty2, "<set-?>");
                                afi.e = empty2;
                            }
                            value.j = i2;
                            IntRange intRange = afi.f1913a;
                            int last = intRange.getLast();
                            int i5 = value.j;
                            if (last < i5) {
                                z5 = false;
                            }
                            if (!z5) {
                                intRange = null;
                            }
                            if (intRange != null) {
                                int i6 = i5 - 1;
                                IntRange intRange2 = new IntRange(RangesKt.coerceAtLeast(Math.min(intRange.getFirst(), i6 - i4), 0), i6);
                                Intrinsics.checkNotNullParameter(intRange2, "<set-?>");
                                afi.f1913a = intRange2;
                            }
                            IntRange intRange3 = afi.b;
                            int last2 = intRange3.getLast();
                            int i7 = value.j;
                            if (last2 >= i7) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                intRange3 = null;
                            }
                            if (intRange3 != null) {
                                int i8 = i7 - 1;
                                IntRange intRange4 = new IntRange(RangesKt.coerceAtLeast(Math.min(intRange3.getFirst(), i8 - i4), 0), i8);
                                Intrinsics.checkNotNullParameter(intRange4, "<set-?>");
                                afi.b = intRange4;
                            }
                            IntRange intRange5 = afi.c;
                            int last3 = intRange5.getLast();
                            int i9 = value.j;
                            if (last3 >= i9) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (!z4) {
                                intRange5 = null;
                            }
                            if (intRange5 != null) {
                                int i10 = i9 - 1;
                                value.y(new IntRange(RangesKt.coerceAtLeast(Math.min(intRange5.getFirst(), i10 - i4), 0), i10));
                            }
                            z5 = true;
                        }
                    }
                }
            }
            kg8.c(this.f13675a, 3, new z(d2, i2, list));
            if (d2.f.f2743a == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                k0(d2);
            }
            TimeNodeType timeNodeType = d2.f13679a.b;
            for (gam gam : list) {
                bcm bcm = (bcm) this.v.get(timeNodeType);
                if (bcm != null) {
                    bcm.b b2 = bcm.b(timeNodeType, gam.f4497a, null, false, null);
                    if (b2 != null) {
                        list2 = b2.l;
                    } else {
                        list2 = Collections.emptyList();
                    }
                } else {
                    list2 = null;
                }
                gam.g = list2;
            }
            if (d2.f13679a.p && (cVar = this.T) != null) {
                Intrinsics.checkNotNullParameter(list, "timeNodes");
                HashMap<Integer, Boolean> hashMap = cVar.f13676a;
                TimelineViewModel timelineViewModel = TimelineViewModel.this;
                synchronized (hashMap) {
                    timelineViewModel.getAsyncHandler().removeCallbacks(cVar);
                    cVar.b.addAll(cVar.f13676a.keySet());
                    timelineViewModel.getAsyncHandler().post(cVar);
                    for (Object obj : list) {
                        int i11 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ConcurrentExtraMap concurrentExtraMap = ((gam) obj).n;
                        Boolean orDefault = cVar.f13676a.getOrDefault(Integer.valueOf(i3), Boolean.FALSE);
                        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
                        concurrentExtraMap.putBoolean("nodeSelection", orDefault.booleanValue());
                        i3 = i11;
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            d dVar = this.o;
            if (dVar != null) {
                dVar.b(d2.f13679a.f12011a, d2.f.e, list, mi5);
            }
        }
    }

    /* compiled from: TimelineViewModel.kt */
    @SourceDebugExtension({"SMAP\nTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$NodeSelectionUpdater\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1811:1\n1864#2,3:1812\n215#3,2:1815\n*S KotlinDebug\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$NodeSelectionUpdater\n*L\n1499#1:1812,3\n1510#1:1815,2\n*E\n"})
    /* loaded from: classes8.dex */
    public final class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final HashMap<Integer, Boolean> f13676a = new HashMap<>();
        public final CopyOnWriteArraySet<Integer> b = new CopyOnWriteArraySet<>();

        /* compiled from: TimelineViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$NodeSelectionUpdater$run$1", f = "TimelineViewModel.kt", i = {0, 0}, l = {GalleryProvider.VERSION_1523}, m = "invokeSuspend", n = {"iterator", "nodeIndex"}, s = {"L$0", "L$2"})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ c this$0;
            final /* synthetic */ TimelineViewModel this$1;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar, TimelineViewModel timelineViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = cVar;
                this.this$1 = timelineViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.this$1, continuation);
            }

            /* JADX WARNING: Removed duplicated region for block: B:11:0x003a  */
            /* JADX WARNING: Removed duplicated region for block: B:27:0x0098  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r10.label
                    r2 = 1
                    if (r1 == 0) goto L_0x0023
                    if (r1 != r2) goto L_0x001b
                    java.lang.Object r1 = r10.L$2
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    java.lang.Object r3 = r10.L$1
                    com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$c r3 = (com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel.c) r3
                    java.lang.Object r4 = r10.L$0
                    java.util.Iterator r4 = (java.util.Iterator) r4
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto L_0x0081
                L_0x001b:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L_0x0023:
                    kotlin.ResultKt.throwOnFailure(r11)
                    com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$c r11 = r10.this$0
                    java.util.concurrent.CopyOnWriteArraySet<java.lang.Integer> r11 = r11.b
                    java.util.Iterator r11 = r11.iterator()
                    java.lang.String r1 = "iterator(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r1)
                    r4 = r11
                L_0x0034:
                    boolean r11 = r4.hasNext()
                    if (r11 == 0) goto L_0x0098
                    java.lang.Object r11 = r4.next()
                    com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r1 = r10.this$1
                    com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$c r3 = r10.this$0
                    java.lang.Integer r11 = (java.lang.Integer) r11
                    com.oplus.gallery.business_lib.timeline.viewmodel.e r5 = r1.p
                    if (r5 == 0) goto L_0x0092
                    com.oplus.gallery.business_lib.timeline.viewmodel.a r5 = r5.e
                    if (r5 == 0) goto L_0x0092
                    com.oplus.aiunit.vision.ybm r5 = r5.t()
                    if (r5 == 0) goto L_0x0092
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
                    int r6 = r11.intValue()
                    com.oplus.aiunit.vision.gam r5 = r5.g(r6)
                    if (r5 == 0) goto L_0x0092
                    kotlin.ranges.IntRange r5 = r5.e
                    if (r5 == 0) goto L_0x0092
                    r10.L$0 = r4
                    r10.L$1 = r3
                    r10.L$2 = r11
                    r10.label = r2
                    kotlinx.coroutines.Dispatchers r6 = kotlinx.coroutines.Dispatchers.INSTANCE
                    kotlinx.coroutines.CoroutineDispatcher r6 = com.oplus.aiunit.vision.tfj.b(r6)
                    com.oplus.aiunit.vision.ngm r7 = new com.oplus.aiunit.vision.ngm
                    r8 = 0
                    r7.<init>(r1, r5, r8)
                    java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r10)
                    if (r1 != r0) goto L_0x007e
                    return r0
                L_0x007e:
                    r9 = r1
                    r1 = r11
                    r11 = r9
                L_0x0081:
                    java.lang.Boolean r11 = (java.lang.Boolean) r11
                    boolean r11 = r11.booleanValue()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    int r5 = r1.intValue()
                    r3.b(r5, r11)
                    r11 = r1
                L_0x0092:
                    java.util.concurrent.CopyOnWriteArraySet<java.lang.Integer> r1 = r3.b
                    r1.remove(r11)
                    goto L_0x0034
                L_0x0098:
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        public final void a(int i, boolean z) {
            int i2;
            a aVar;
            ybm t;
            gam m;
            TimelineViewModel timelineViewModel = TimelineViewModel.this;
            e eVar = timelineViewModel.p;
            if (eVar == null || (aVar = eVar.e) == null || (t = aVar.t()) == null || (m = t.m(i)) == null) {
                i2 = -1;
            } else {
                i2 = m.b;
            }
            if (!z) {
                b(i2, false);
            } else if (i2 >= 0 && this.b.add(Integer.valueOf(i2))) {
                timelineViewModel.getAsyncHandler().removeCallbacks(this);
                timelineViewModel.getAsyncHandler().post(this);
            }
        }

        public final void b(int i, boolean z) {
            String str;
            a aVar;
            HashMap<Integer, Boolean> hashMap = this.f13676a;
            TimelineViewModel timelineViewModel = TimelineViewModel.this;
            synchronized (hashMap) {
                try {
                    e eVar = timelineViewModel.p;
                    if (eVar != null) {
                        eVar.a(new b(i, z));
                    }
                    this.f13676a.put(Integer.valueOf(i), Boolean.valueOf(z));
                    e eVar2 = timelineViewModel.p;
                    if (eVar2 == null || (aVar = eVar2.e) == null || (str = aVar.f13679a.f12011a) == null) {
                        str = "INVALID";
                    }
                    timelineViewModel.d0(str);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(TimelineViewModel.this, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new a(this, TimelineViewModel.this, null), 2, null);
        }

        /* compiled from: TimelineViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function1<a, Unit> {
            final /* synthetic */ boolean $isSelected;
            final /* synthetic */ int $nodeIndex;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, boolean z) {
                super(1);
                this.$nodeIndex = i;
                this.$isSelected = z;
            }

            public final void invoke(a aVar) {
                gam g;
                ConcurrentExtraMap concurrentExtraMap;
                Intrinsics.checkNotNullParameter(aVar, "it");
                if (aVar.f13679a.p && (g = aVar.t().g(this.$nodeIndex)) != null && (concurrentExtraMap = g.n) != null) {
                    concurrentExtraMap.putBoolean("nodeSelection", this.$isSelected);
                }
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
                invoke(aVar);
                return Unit.INSTANCE;
            }
        }
    }

    public void onSelectionChange(fue fue, NotifyState notifyState) {
        Intrinsics.checkNotNullParameter(notifyState, "state");
        if (fue == null) {
            x xVar = new x(this);
            synchronized (this) {
                ew4.e(this, tfj.b(Dispatchers.INSTANCE), new zgm(this, xVar));
            }
        } else if (!isResumed()) {
            String L = L();
            String fue2 = fue.toString();
            Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
            int M = M(L, fue2);
            if (M == -1) {
                kg8.i(this.f13675a, new y(fue), 2);
                return;
            }
            onSelectItemChange(M, isItemSelected(M));
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e0 extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ String $modelType;
        final /* synthetic */ TimeNodeType $nodeType;
        final /* synthetic */ a $slidingWindow;
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(TimeNodeType timeNodeType, String str, a aVar, TimelineViewModel timelineViewModel) {
            super(1);
            this.$nodeType = timeNodeType;
            this.$modelType = str;
            this.$slidingWindow = aVar;
            this.this$0 = timelineViewModel;
        }

        public final void invoke(a aVar) {
            g F;
            Intrinsics.checkNotNullParameter(aVar, "it");
            if (aVar.f13679a.b == this.$nodeType && Intrinsics.areEqual(aVar.p().getModelType(), this.$modelType) && !Intrinsics.areEqual(aVar, this.$slidingWindow) && (F = this.this$0.F(aVar, false, "reloadTimeNodesByNodeType")) != null) {
                F.u();
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ int $position;
        final /* synthetic */ boolean $selected;
        final /* synthetic */ e $this_apply;
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(int i, e eVar, TimelineViewModel timelineViewModel, boolean z) {
            super(1);
            this.$position = i;
            this.$this_apply = eVar;
            this.this$0 = timelineViewModel;
            this.$selected = z;
        }

        public final void invoke(a aVar) {
            ExtraMap extraMap;
            Intrinsics.checkNotNullParameter(aVar, "it");
            if (aVar.f13679a.p) {
                vam[] vamArr = aVar.t().d;
                vam vam = vamArr[this.$position % vamArr.length];
                if (!(vam == null || (extraMap = vam.f) == null)) {
                    extraMap.putBoolean("isSelected", this.$selected);
                }
                if (Intrinsics.areEqual(aVar, this.$this_apply.e)) {
                    this.this$0.d0(aVar.f13679a.f12011a);
                    hbe<fue> hbe = this.this$0.k;
                    if (hbe != null) {
                        hbe.onSelectItemChange(this.$position, this.$selected);
                    }
                }
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TimelineViewModel.kt */
    @SourceDebugExtension({"SMAP\nTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$onSelectItemsChange$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1811:1\n1855#2,2:1812\n*S KotlinDebug\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$onSelectItemsChange$2$1\n*L\n1339#1:1812,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ Set<Integer> $positions;
        final /* synthetic */ boolean $selected;
        final /* synthetic */ e $this_apply;
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(Set<Integer> set, e eVar, TimelineViewModel timelineViewModel, boolean z) {
            super(1);
            this.$positions = set;
            this.$this_apply = eVar;
            this.this$0 = timelineViewModel;
            this.$selected = z;
        }

        public final void invoke(a aVar) {
            ExtraMap extraMap;
            Intrinsics.checkNotNullParameter(aVar, "it");
            if (aVar.f13679a.p) {
                vam[] vamArr = aVar.t().d;
                Set<Integer> set = this.$positions;
                boolean z = this.$selected;
                for (Number number : set) {
                    vam vam = vamArr[number.intValue() % vamArr.length];
                    if (!(vam == null || (extraMap = vam.f) == null)) {
                        extraMap.putBoolean("isSelected", z);
                    }
                }
                if (Intrinsics.areEqual(aVar, this.$this_apply.e)) {
                    this.this$0.d0(aVar.f13679a.f12011a);
                    hbe<fue> hbe = this.this$0.k;
                    if (hbe != null) {
                        hbe.onSelectItemsChange(this.$positions, this.$selected);
                    }
                }
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }
    }

    public void e0() {
    }
}
