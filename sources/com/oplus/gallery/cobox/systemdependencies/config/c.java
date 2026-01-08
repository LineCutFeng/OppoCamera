package com.oplus.gallery.cobox.systemdependencies.config;

import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.b16;
import com.oplus.aiunit.vision.cj;
import com.oplus.aiunit.vision.d0l;
import com.oplus.aiunit.vision.d77;
import com.oplus.aiunit.vision.ei4;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.h06;
import com.oplus.aiunit.vision.h3b;
import com.oplus.aiunit.vision.hq4;
import com.oplus.aiunit.vision.i06;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.j73;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.ly3;
import com.oplus.aiunit.vision.m54;
import com.oplus.aiunit.vision.mh4;
import com.oplus.aiunit.vision.nh4;
import com.oplus.aiunit.vision.om7;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.qed;
import com.oplus.aiunit.vision.qg2;
import com.oplus.aiunit.vision.qi7;
import com.oplus.aiunit.vision.ry3;
import com.oplus.aiunit.vision.sg2;
import com.oplus.aiunit.vision.szk;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.uq4;
import com.oplus.aiunit.vision.wj4;
import com.oplus.aiunit.vision.xi7;
import com.oplus.aiunit.vision.y61;
import com.oplus.aiunit.vision.yfb;
import com.oplus.aiunit.vision.yx3;
import com.oplus.aiunit.vision.zfb;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.cobox.R$fraction;
import com.oplus.gallery.cobox.components.ExportType;
import com.oplus.gallery.cobox.components.PlaybackOrder;
import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.cobox.preview.CoBoxView;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systemdependencies.config.u1;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.workflow.ExportPixelFormat;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* compiled from: CoBoxConfigManager.kt */
@SourceDebugExtension({"SMAP\nCoBoxConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxConfigManager.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoBoxConfigManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1192:1\n1#2:1193\n*E\n"})
/* loaded from: classes8.dex */
public final class c extends b16 implements t1 {
    public static final h3b r = qi7.l;
    public static final int s = 30;
    public static final h3b t = qi7.m;
    public final d c;
    public final yx3 d;
    public final C0722c e;
    public final r g;
    public final o h;
    public final j i;
    public final m j;
    public final b k;
    public final h l;
    public final u n;
    public final t o;
    public final k p;
    public final String b = "configs";
    public final p f = new p();
    public final g m = new g();
    public final ReentrantLock q = new ReentrantLock();

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class a implements u1.a {

        /* renamed from: a  reason: collision with root package name */
        public final b f13787a;
        public final C0719a<Configs.SelectedState> b;

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0719a<T> implements qed<T> {

            /* renamed from: a  reason: collision with root package name */
            public final qed<T> f13788a;

            public C0719a(e eVar) {
                Intrinsics.checkNotNullParameter(eVar, "source");
                this.f13788a = eVar;
            }

            @Override // com.oplus.aiunit.vision.uq4
            public final T get(int i) {
                return this.f13788a.get(i);
            }

            @Override // com.oplus.aiunit.vision.uq4
            public final int getCount() {
                return this.f13788a.getCount();
            }

            @Override // com.oplus.aiunit.vision.qed
            public final void set(int i, T t) {
                this.f13788a.set(i, t);
            }
        }

        public a(b bVar) {
            C0719a aVar = new C0719a(bVar.d);
            C0719a aVar2 = new C0719a(bVar.e);
            C0719a aVar3 = new C0719a(bVar.f);
            C0719a aVar4 = new C0719a(bVar.g);
            C0719a<Configs.SelectedState> aVar5 = new C0719a<>(bVar.h);
            Intrinsics.checkNotNullParameter(bVar, "dataset");
            Intrinsics.checkNotNullParameter(aVar, "assetAngleStatesDelegate");
            Intrinsics.checkNotNullParameter(aVar2, "assetMirrorStatesDelegate");
            Intrinsics.checkNotNullParameter(aVar3, "assetWatermarkStatesDelegate");
            Intrinsics.checkNotNullParameter(aVar4, "assetMuteStatesDelegate");
            Intrinsics.checkNotNullParameter(aVar5, "assetSelectedStatesDelegate");
            this.f13787a = bVar;
            this.b = aVar5;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.a
        public final qed<Configs.SelectedState> a() {
            return this.b;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.a
        public final e b() {
            return this.f13787a.j;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs.a
        public final void c(int i) {
            this.f13787a.c(i);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.a
        public final qed<g38> d() {
            return this.f13787a.l;
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class b implements Configs.a {
        public static final /* synthetic */ KProperty<Object>[] m = {it1.a(b.class, "capacity", "getCapacity()I", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final hq4 f13789a;
        public final s1 b;
        public final yfb c = zfb.b(0, new m(this));
        public final e<Float> d = new e<>(new e(this));
        public final e<Configs.MirrorState> e = new e<>(new g(this));
        public final e<Configs.WatermarkState> f = new e<>(new l(this));
        public final e<Configs.MuteState> g = new e<>(new h(this));
        public final e<Configs.SelectedState> h = new e<>(new k(this));
        public final e<tii> i = new e<>(new f(this));
        public final e<Configs.b> j = new e<>(new j(this));
        public final e<Integer> k = new e<>(new i(this));
        public final e<g38> l = new e<>(new d(this));

        /* compiled from: CoBoxConfigManager.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<Integer, Integer> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            public final Integer invoke(int i) {
                return Integer.valueOf(i);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0720b extends Lambda implements Function0<String> {
            final /* synthetic */ int $index;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0720b(int i) {
                super(0);
                this.$index = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return onb.a("[bringAssetOverlayToFront] cannot find layer, index=", this.$index, ", rebuild");
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$b$c  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0721c extends Lambda implements Function0<String> {
            final /* synthetic */ int $layoutSlot;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0721c(int i) {
                super(0);
                this.$layoutSlot = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return onb.a("[bringAssetOverlayToFront] cannot find layer for ", this.$layoutSlot, ", ignore function");
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function1<Integer, Float> {
            public static final d INSTANCE = new d();

            public d() {
                super(1);
            }

            public final Float invoke(int i) {
                return Float.valueOf(0.0f);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* loaded from: classes8.dex */
        public static final class e extends Lambda implements Function1<Integer, Configs.MirrorState> {
            public static final e INSTANCE = new e();

            public e() {
                super(1);
            }

            public final Configs.MirrorState invoke(int i) {
                return Configs.MirrorState.NO_OP;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Configs.MirrorState invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* loaded from: classes8.dex */
        public static final class f extends Lambda implements Function1<Integer, Configs.WatermarkState> {
            public static final f INSTANCE = new f();

            public f() {
                super(1);
            }

            public final Configs.WatermarkState invoke(int i) {
                return Configs.WatermarkState.SHOWN;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Configs.WatermarkState invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* loaded from: classes8.dex */
        public static final class g extends Lambda implements Function1<Integer, Configs.MuteState> {
            public static final g INSTANCE = new g();

            public g() {
                super(1);
            }

            public final Configs.MuteState invoke(int i) {
                return Configs.MuteState.UNMUTED;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Configs.MuteState invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* loaded from: classes8.dex */
        public static final class h extends Lambda implements Function1<Integer, Configs.SelectedState> {
            public static final h INSTANCE = new h();

            public h() {
                super(1);
            }

            public final Configs.SelectedState invoke(int i) {
                return Configs.SelectedState.UNSELECTED;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Configs.SelectedState invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* loaded from: classes8.dex */
        public static final class i extends Lambda implements Function1<Integer, tii> {
            public static final i INSTANCE = new i();

            public i() {
                super(1);
            }

            public final tii invoke(int i) {
                LinkedList linkedList = tii.d;
                return tii.b.a();
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ tii invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* loaded from: classes8.dex */
        public static final class j extends Lambda implements Function1<Integer, Configs.b> {
            public static final j INSTANCE = new j();

            public j() {
                super(1);
            }

            public final Configs.b invoke(int i) {
                Configs.b.f13784a.getClass();
                return Configs.b.a.b;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Configs.b invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* loaded from: classes8.dex */
        public static final class k extends Lambda implements Function1<Integer, Integer> {
            public static final k INSTANCE = new k();

            public k() {
                super(1);
            }

            public final Integer invoke(int i) {
                return Integer.valueOf(i);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* loaded from: classes8.dex */
        public static final class l extends Lambda implements Function1<Integer, g38> {
            public static final l INSTANCE = new l();

            public l() {
                super(1);
            }

            public final g38 invoke(int i) {
                return new g38();
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ g38 invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        public b(ly3 ly3, yx3 yx3, C0722c cVar) {
            Intrinsics.checkNotNullParameter(ly3, "coboxContext");
            Intrinsics.checkNotNullParameter(yx3, "eventPort");
            Intrinsics.checkNotNullParameter(cVar, "eventEmitter");
            this.f13789a = yx3;
            this.b = cVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs.a
        public final void c(int i2) {
            e<Integer> eVar = this.k;
            Integer num = eVar.get(i2);
            if (num != null) {
                int intValue = num.intValue();
                int count = eVar.getCount();
                for (int i3 = 0; i3 < count; i3++) {
                    Integer num2 = eVar.get(i3);
                    if (num2 != null) {
                        int intValue2 = num2.intValue();
                        if (i2 == i3) {
                            eVar.set(i3, Integer.valueOf(eVar.getCount() - 1));
                        } else if (intValue2 >= intValue && intValue2 >= intValue) {
                            eVar.set(i3, Integer.valueOf(intValue2 - 1));
                        }
                    } else {
                        eVar.a(((Number) this.c.getValue(this, m[0])).intValue(), a.INSTANCE);
                        cj.d("CoBoxConfigManager", null, new C0720b(i3), 2);
                        return;
                    }
                }
                return;
            }
            cj.d("CoBoxConfigManager", null, new C0721c(i2), 2);
        }

        public final void e(int i2) {
            this.d.a(i2, d.INSTANCE);
            this.e.a(i2, e.INSTANCE);
            this.f.a(i2, f.INSTANCE);
            this.g.a(i2, g.INSTANCE);
            this.h.a(i2, h.INSTANCE);
            this.i.a(i2, i.INSTANCE);
            this.j.a(i2, j.INSTANCE);
            this.k.a(i2, k.INSTANCE);
            this.l.a(i2, l.INSTANCE);
        }

        public final void f() {
            e(((Number) this.c.getValue(this, m[0])).intValue());
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0722c implements u1.b, s1 {

        /* renamed from: a  reason: collision with root package name */
        public Function1<? super d0l, Unit> f13790a = r.INSTANCE;
        public final q b = q.INSTANCE;
        public Function1<? super szk, Unit> c = p.INSTANCE;
        public Function1<? super szk, Unit> d = o.INSTANCE;
        public final s e = s.INSTANCE;
        public final t f = t.INSTANCE;
        public final f g = f.INSTANCE;
        public final n h = n.INSTANCE;
        public final i i = i.INSTANCE;
        public Function1<? super Integer, Unit> j = C0723c.INSTANCE;
        public Function1<? super Integer, Unit> k = d.INSTANCE;
        public Function2<? super String, ? super tii, Unit> l = a.INSTANCE;
        public Function2<? super String, ? super tii, Unit> m = b.INSTANCE;
        public final l n = l.INSTANCE;
        public final k o = k.INSTANCE;
        public Function1<? super Float, Unit> p = h.INSTANCE;
        public Function1<? super ry3, Unit> q = g.INSTANCE;
        public Function1<? super m54, Unit> r = e.INSTANCE;
        public Function2<? super Integer, ? super Configs.b, Unit> s = m.INSTANCE;
        public Function2<? super Integer, ? super tii, Unit> t = j.INSTANCE;

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$a */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function2<String, tii, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(2);
            }

            public final void invoke(String str, tii tii) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(tii, "<anonymous parameter 1>");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, tii tii) {
                invoke(str, tii);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$b */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function2<String, tii, Unit> {
            public static final b INSTANCE = new b();

            public b() {
                super(2);
            }

            public final void invoke(String str, tii tii) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(tii, "<anonymous parameter 1>");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, tii tii) {
                invoke(str, tii);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$c  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0723c extends Lambda implements Function1<Integer, Unit> {
            public static final C0723c INSTANCE = new C0723c();

            public C0723c() {
                super(1);
            }

            public final void invoke(int i) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$d */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function1<Integer, Unit> {
            public static final d INSTANCE = new d();

            public d() {
                super(1);
            }

            public final void invoke(int i) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$e */
        /* loaded from: classes8.dex */
        public static final class e extends Lambda implements Function1<m54, Unit> {
            public static final e INSTANCE = new e();

            public e() {
                super(1);
            }

            public final void invoke(m54 m54) {
                Intrinsics.checkNotNullParameter(m54, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(m54 m54) {
                invoke(m54);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$f */
        /* loaded from: classes8.dex */
        public static final class f extends Lambda implements Function1<Boolean, Unit> {
            public static final f INSTANCE = new f();

            public f() {
                super(1);
            }

            public final void invoke(boolean z) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$g */
        /* loaded from: classes8.dex */
        public static final class g extends Lambda implements Function1<ry3, Unit> {
            public static final g INSTANCE = new g();

            public g() {
                super(1);
            }

            public final void invoke(ry3 ry3) {
                Intrinsics.checkNotNullParameter(ry3, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ry3 ry3) {
                invoke(ry3);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$h */
        /* loaded from: classes8.dex */
        public static final class h extends Lambda implements Function1<Float, Unit> {
            public static final h INSTANCE = new h();

            public h() {
                super(1);
            }

            public final void invoke(float f) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$i */
        /* loaded from: classes8.dex */
        public static final class i extends Lambda implements Function1<LayoutManager.LayoutClassification, Unit> {
            public static final i INSTANCE = new i();

            public i() {
                super(1);
            }

            public final void invoke(LayoutManager.LayoutClassification layoutClassification) {
                Intrinsics.checkNotNullParameter(layoutClassification, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LayoutManager.LayoutClassification layoutClassification) {
                invoke(layoutClassification);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$j */
        /* loaded from: classes8.dex */
        public static final class j extends Lambda implements Function2<Integer, tii, Unit> {
            public static final j INSTANCE = new j();

            public j() {
                super(2);
            }

            public final void invoke(int i, tii tii) {
                Intrinsics.checkNotNullParameter(tii, "<anonymous parameter 1>");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, tii tii) {
                invoke(num.intValue(), tii);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$k */
        /* loaded from: classes8.dex */
        public static final class k extends Lambda implements Function1<Long, Unit> {
            public static final k INSTANCE = new k();

            public k() {
                super(1);
            }

            public final void invoke(long j) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                invoke(l.longValue());
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$l */
        /* loaded from: classes8.dex */
        public static final class l extends Lambda implements Function1<Long, Unit> {
            public static final l INSTANCE = new l();

            public l() {
                super(1);
            }

            public final void invoke(long j) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                invoke(l.longValue());
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$m */
        /* loaded from: classes8.dex */
        public static final class m extends Lambda implements Function2<Integer, Configs.b, Unit> {
            public static final m INSTANCE = new m();

            public m() {
                super(2);
            }

            public final void invoke(int i, Configs.b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "<anonymous parameter 1>");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.b bVar) {
                invoke(num.intValue(), bVar);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$n */
        /* loaded from: classes8.dex */
        public static final class n extends Lambda implements Function1<Configs.PresentationView, Unit> {
            public static final n INSTANCE = new n();

            public n() {
                super(1);
            }

            public final void invoke(Configs.PresentationView presentationView) {
                Intrinsics.checkNotNullParameter(presentationView, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Configs.PresentationView presentationView) {
                invoke(presentationView);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$o */
        /* loaded from: classes8.dex */
        public static final class o extends Lambda implements Function1<szk, Unit> {
            public static final o INSTANCE = new o();

            public o() {
                super(1);
            }

            public final void invoke(szk szk) {
                Intrinsics.checkNotNullParameter(szk, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(szk szk) {
                invoke(szk);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$p */
        /* loaded from: classes8.dex */
        public static final class p extends Lambda implements Function1<szk, Unit> {
            public static final p INSTANCE = new p();

            public p() {
                super(1);
            }

            public final void invoke(szk szk) {
                Intrinsics.checkNotNullParameter(szk, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(szk szk) {
                invoke(szk);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$q */
        /* loaded from: classes8.dex */
        public static final class q extends Lambda implements Function1<szk, Unit> {
            public static final q INSTANCE = new q();

            public q() {
                super(1);
            }

            public final void invoke(szk szk) {
                Intrinsics.checkNotNullParameter(szk, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(szk szk) {
                invoke(szk);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$r */
        /* loaded from: classes8.dex */
        public static final class r extends Lambda implements Function1<d0l, Unit> {
            public static final r INSTANCE = new r();

            public r() {
                super(1);
            }

            public final void invoke(d0l d0l) {
                Intrinsics.checkNotNullParameter(d0l, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(d0l d0l) {
                invoke(d0l);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$s */
        /* loaded from: classes8.dex */
        public static final class s extends Lambda implements Function1<y61, Unit> {
            public static final s INSTANCE = new s();

            public s() {
                super(1);
            }

            public final void invoke(y61 y61) {
                Intrinsics.checkNotNullParameter(y61, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y61 y61) {
                invoke(y61);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBoxConfigManager.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.c$c$t */
        /* loaded from: classes8.dex */
        public static final class t extends Lambda implements Function1<szk, Unit> {
            public static final t INSTANCE = new t();

            public t() {
                super(1);
            }

            public final void invoke(szk szk) {
                Intrinsics.checkNotNullParameter(szk, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(szk szk) {
                invoke(szk);
                return Unit.INSTANCE;
            }
        }

        public C0722c(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "configs");
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void A(LayoutManager.LayoutClassification layoutClassification, LayoutManager.LayoutClassification layoutClassification2) {
            Intrinsics.checkNotNullParameter(layoutClassification, "oldClassification");
            Intrinsics.checkNotNullParameter(layoutClassification2, "newClassification");
            this.i.invoke((i) layoutClassification2);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void B(int i2, tii tii) {
            Intrinsics.checkNotNullParameter(tii, "displayState");
            this.t.invoke(Integer.valueOf(i2), tii);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void C(long j2) {
            this.n.invoke((l) Long.valueOf(j2));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void a(long j2) {
            this.o.invoke((k) Long.valueOf(j2));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void b(boolean z) {
            this.g.invoke((f) Boolean.valueOf(z));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void c(CollageViewModel.a.b.C0741a aVar) {
            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
            this.f13790a = aVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void d(m54 m54) {
            Intrinsics.checkNotNullParameter(m54, NotificationCompat.CATEGORY_EVENT);
            this.r.invoke(m54);
            m54.close();
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void e(CollageViewModel.a.b.j jVar) {
            Intrinsics.checkNotNullParameter(jVar, Constants.METHOD_CALLBACK);
            this.l = jVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void f(String str, tii tii) {
            Intrinsics.checkNotNullParameter(str, Downloads.Impl.COLUMN_APP_DATA);
            Intrinsics.checkNotNullParameter(tii, "draggingArea");
            this.l.invoke(str, tii);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void g(int i2) {
            this.k.invoke(Integer.valueOf(i2));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void h(CollageViewModel.a.b.C0743b bVar) {
            Intrinsics.checkNotNullParameter(bVar, Constants.METHOD_CALLBACK);
            this.s = bVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void i(szk szk, szk szk2) {
            Intrinsics.checkNotNullParameter(szk, "oldSolution");
            Intrinsics.checkNotNullParameter(szk2, "newSolution");
            this.f.invoke((t) szk2);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void j(ry3 ry3) {
            Intrinsics.checkNotNullParameter(ry3, "error");
            this.q.invoke(ry3);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void k(CollageViewModel.a.b.i iVar) {
            Intrinsics.checkNotNullParameter(iVar, Constants.METHOD_CALLBACK);
            this.k = iVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void l(int i2, Configs.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "popoutState");
            this.s.invoke(Integer.valueOf(i2), bVar);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void m(CollageViewModel.a.b.l lVar) {
            Intrinsics.checkNotNullParameter(lVar, Constants.METHOD_CALLBACK);
            this.r = lVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void n(CollageViewModel.a.b.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, Constants.METHOD_CALLBACK);
            this.q = dVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void o(Configs.PresentationView presentationView, Configs.PresentationView presentationView2) {
            Intrinsics.checkNotNullParameter(presentationView, "oldView");
            Intrinsics.checkNotNullParameter(presentationView2, "newView");
            this.h.invoke((n) presentationView2);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void p(int i2) {
            this.j.invoke(Integer.valueOf(i2));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void q(CollageViewModel.a.b.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, Constants.METHOD_CALLBACK);
            this.d = fVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void r(String str, tii tii) {
            Intrinsics.checkNotNullParameter(str, Downloads.Impl.COLUMN_APP_DATA);
            Intrinsics.checkNotNullParameter(tii, "droppedArea");
            this.m.invoke(str, tii);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void s(y61 y61, y61 y612) {
            Intrinsics.checkNotNullParameter(y61, "oldAspect");
            Intrinsics.checkNotNullParameter(y612, "newAspect");
            this.e.invoke((s) y612);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void t(CollageViewModel.a.b.e eVar) {
            Intrinsics.checkNotNullParameter(eVar, Constants.METHOD_CALLBACK);
            this.c = eVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void u(float f2) {
            this.p.invoke(Float.valueOf(f2));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.s1
        public final void v(szk szk) {
            Intrinsics.checkNotNullParameter(szk, "solution");
            this.d.invoke(szk);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void w(CollageViewModel.a.b.h hVar) {
            Intrinsics.checkNotNullParameter(hVar, Constants.METHOD_CALLBACK);
            this.j = hVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void x(CollageViewModel.a.b.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, Constants.METHOD_CALLBACK);
            this.t = cVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void y(CollageViewModel.a.b.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, Constants.METHOD_CALLBACK);
            this.p = gVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.b
        public final void z(CollageViewModel.a.b.k kVar) {
            Intrinsics.checkNotNullParameter(kVar, Constants.METHOD_CALLBACK);
            this.m = kVar;
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class d implements u1 {

        /* renamed from: a  reason: collision with root package name */
        public final c f13791a;
        public final C0722c b;

        public d(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "configs");
            this.f13791a = cVar;
            this.b = new C0722c(cVar);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1
        public final void a(CollageViewModel.a.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "scope");
            bVar.invoke((CollageViewModel.a.b) this.b);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1
        public final void b(Function1<? super u1.e, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "scope");
            function1.invoke(new l(this.f13791a.j));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1
        public final void c(Function1<? super u1.g, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "scope");
            c cVar = this.f13791a;
            int hashCode = cVar.g.b().hashCode();
            r rVar = cVar.g;
            function1.invoke(new q(rVar));
            if (hashCode != rVar.b().hashCode()) {
                cVar.d.f12755a.f13809a.invoke(rVar.b());
            }
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1
        public final void d(Function1<? super u1.a, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "scope");
            function1.invoke(new a(this.f13791a.k));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1
        public final void e(Function1<? super u1.d, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "scope");
            function1.invoke(new i(this.f13791a.i));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1
        public final void f(CollageViewModel.a.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "scope");
            dVar.invoke((CollageViewModel.a.d) new f(this.f13791a.m));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1
        public final void g(ei4.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "scope");
            bVar.invoke((ei4.b) new s(this.f13791a.o));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1
        public final void h(Function1<? super u1.f, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "scope");
            function1.invoke(new n(this.f13791a.h));
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class e<T> implements uq4<T>, qed<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Function3<Integer, T, T, Unit> f13792a;
        public final Function3<Integer, T, T, Unit> b;
        public final ArrayList c = new ArrayList();

        public e(Function3 function3) {
            n nVar = n.INSTANCE;
            Intrinsics.checkNotNullParameter(nVar, "onEmit");
            Intrinsics.checkNotNullParameter(function3, IndexProtocol.METHOD_ON_CHANGED);
            this.f13792a = nVar;
            this.b = function3;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.gallery.cobox.systemdependencies.config.c$e<T> */
        /* JADX WARN: Multi-variable type inference failed */
        public final void a(int i, Function1<? super Integer, ? extends T> function1) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(function1, "initScope");
            int i2 = 0;
            while (true) {
                arrayList = this.c;
                if (i2 >= i) {
                    break;
                }
                if (i2 < arrayList.size()) {
                    set(i2, function1.invoke(Integer.valueOf(i2)));
                } else {
                    arrayList.add(function1.invoke(Integer.valueOf(i2)));
                }
                i2++;
            }
            if (arrayList.size() > i) {
                arrayList.subList(i, arrayList.size()).clear();
            }
        }

        @Override // com.oplus.aiunit.vision.uq4
        public final T get(int i) {
            return (T) CollectionsKt.getOrNull(this.c, i);
        }

        @Override // com.oplus.aiunit.vision.uq4
        public final int getCount() {
            return this.c.size();
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: kotlin.jvm.functions.Function3<java.lang.Integer, T, T, kotlin.Unit> */
        /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: kotlin.jvm.functions.Function3<java.lang.Integer, T, T, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.qed
        public final void set(int i, T t) {
            ArrayList arrayList = this.c;
            Object obj = arrayList.get(i);
            if (!Intrinsics.areEqual(obj, t)) {
                arrayList.set(i, t);
                this.f13792a.invoke(Integer.valueOf(i), obj, t);
                this.b.invoke(Integer.valueOf(i), obj, t);
            }
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class f implements u1.c {

        /* renamed from: a  reason: collision with root package name */
        public final t1.a f13793a;
        public final t1.a b;
        public final t1.a c;
        public final t1.a d;

        public f(g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "effectConfigsCtrl");
            this.f13793a = gVar;
            this.b = gVar;
            this.c = gVar;
            this.d = gVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.c
        public final void a(boolean z) {
            this.c.a(z);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.c
        public final void b(nh4 nh4) {
            this.b.b(nh4);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.c
        public final void c(boolean z) {
            this.d.c(z);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.c
        public final void d(mh4 mh4) {
            this.f13793a.d(mh4);
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class g implements t1.a {

        /* renamed from: a  reason: collision with root package name */
        public i06 f13794a;
        public h06 b;
        public boolean c = true;
        public boolean d = true;

        @Override // com.oplus.gallery.cobox.systemdependencies.config.t1.a
        public final void a(boolean z) {
            this.c = z;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.t1.a
        public final void b(nh4 nh4) {
            this.b = nh4;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.t1.a
        public final void c(boolean z) {
            this.d = z;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.t1.a
        public final void d(mh4 mh4) {
            this.f13794a = mh4;
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class h {
        public static final /* synthetic */ KProperty<Object>[] q = {it1.a(h.class, "exportType", "getExportType()Lcom/oplus/gallery/cobox/components/ExportType;", 0), it1.a(h.class, "exportVideoResolution", "getExportVideoResolution()Lcom/oplus/gallery/cobox/math3d/geometry/IntSize;", 0), it1.a(h.class, "exportVideoFrameRate", "getExportVideoFrameRate()I", 0), it1.a(h.class, "exportVideoBitrate", "getExportVideoBitrate()I", 0), it1.a(h.class, "exportImageResolution", "getExportImageResolution()Lcom/oplus/gallery/cobox/math3d/geometry/IntSize;", 0), it1.a(h.class, "exportProgress", "getExportProgress()F", 0), it1.a(h.class, "exportAudioSampleRate", "getExportAudioSampleRate()I", 0), it1.a(h.class, "exportAudioChannelLayout", "getExportAudioChannelLayout()Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$AudioChannelLayout;", 0), it1.a(h.class, "exportAudioBitDepth", "getExportAudioBitDepth()Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$AudioBitDepth;", 0), it1.a(h.class, "exportUsingResolution", "getExportUsingResolution()Lcom/oplus/gallery/cobox/math3d/geometry/IntSize;", 0), it1.a(h.class, "exportGainmapScale", "getExportGainmapScale()F", 0), it1.a(h.class, "exportReply", "getExportReply()Lcom/oplus/gallery/cobox/workflow/ExportReply;", 0), it1.a(h.class, "exportImageSdrPixelFormat", "getExportImageSdrPixelFormat()Lcom/oplus/gallery/cobox/workflow/ExportPixelFormat;", 0), it1.a(h.class, "exportImageGainmapPixelFormat", "getExportImageGainmapPixelFormat()Lcom/oplus/gallery/cobox/workflow/ExportPixelFormat;", 0), it1.a(h.class, "exportCascadeSpecificationStrategy", "getExportCascadeSpecificationStrategy()Lcom/oplus/gallery/cobox/workflow/CascadeSpecificationStrategy;", 0), it1.a(h.class, "exportExtremeRatioStrategy", "getExportExtremeRatioStrategy()Lcom/oplus/gallery/cobox/workflow/ExtremeRatioResolutionStrategy;", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final hq4 f13795a;
        public final s1 b;
        public final yfb m;
        public final yfb n;
        public final yfb c = zfb.b(new h3b(0, 0), new d0(this));
        public final yfb d = zfb.b(0, new c0(this));
        public final yfb e = zfb.b(h3b.c, new v(this));
        public final yfb f = zfb.b(Float.valueOf(0.0f), new x(this));
        public final yfb g = zfb.b(0, new q(this));
        public final yfb h = zfb.b(Configs.AudioChannelLayout.CHANNEL_LAYOUT_STEREO, new p(this));
        public final yfb i = zfb.b(Configs.AudioBitDepth.BIT_DEPTH_16, new o(this));
        public final yfb j = zfb.b(new h3b(0, 0), new a0(this));
        public final yfb k = zfb.b(Float.valueOf(0.5f), new t(this));
        public final yfb l = zfb.b(null, new y(this));
        public final yfb o = zfb.b(qg2.f8978a, new r(this));
        public final yfb p = zfb.b(sg2.a.f9916a, new s(this));

        public h(yx3 yx3, C0722c cVar) {
            Intrinsics.checkNotNullParameter(yx3, "eventPort");
            Intrinsics.checkNotNullParameter(cVar, "eventEmitter");
            this.f13795a = yx3;
            this.b = cVar;
            zfb.b(ExportType.IMAGE, new z(this));
            zfb.b(0, new b0(this));
            ExportPixelFormat exportPixelFormat = ExportPixelFormat.ARGB_8888;
            this.m = zfb.b(exportPixelFormat, new w(this));
            this.n = zfb.b(exportPixelFormat, new u(this));
        }

        public final Configs.AudioBitDepth a() {
            return (Configs.AudioBitDepth) this.i.getValue(this, q[8]);
        }

        public final Configs.AudioChannelLayout b() {
            return (Configs.AudioChannelLayout) this.h.getValue(this, q[7]);
        }

        public final int c() {
            return ((Number) this.g.getValue(this, q[6])).intValue();
        }

        public final j73 d() {
            return (j73) this.o.getValue(this, q[14]);
        }

        public final om7 e() {
            return (om7) this.p.getValue(this, q[15]);
        }

        public final float f() {
            return ((Number) this.k.getValue(this, q[10])).floatValue();
        }

        public final ExportPixelFormat g() {
            return (ExportPixelFormat) this.n.getValue(this, q[13]);
        }

        public final h3b h() {
            return (h3b) this.e.getValue(this, q[4]);
        }

        public final ExportPixelFormat i() {
            return (ExportPixelFormat) this.m.getValue(this, q[12]);
        }

        public final xi7 j() {
            return (xi7) this.l.getValue(this, q[11]);
        }

        public final h3b k() {
            return (h3b) this.j.getValue(this, q[9]);
        }

        public final int l() {
            return ((Number) this.d.getValue(this, q[2])).intValue();
        }

        public final h3b m() {
            return (h3b) this.c.getValue(this, q[1]);
        }

        public final void n(float f) {
            this.f.setValue(this, q[5], Float.valueOf(f));
        }

        public final void o(h3b h3b) {
            Intrinsics.checkNotNullParameter(h3b, "<set-?>");
            this.j.setValue(this, q[9], h3b);
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class i implements u1.d {

        /* renamed from: a  reason: collision with root package name */
        public final j f13796a;

        public i(j jVar) {
            Intrinsics.checkNotNullParameter(jVar, "dataset");
            this.f13796a = jVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.d
        public final void a(float f) {
            j jVar = this.f13796a;
            jVar.c.setValue(jVar, j.f[1], Float.valueOf(f));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.d
        public final void b(float f) {
            j jVar = this.f13796a;
            jVar.b.setValue(jVar, j.f[0], Float.valueOf(f));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.d
        public final void c(wj4 wj4) {
            Intrinsics.checkNotNullParameter(wj4, "<set-?>");
            j jVar = this.f13796a;
            jVar.getClass();
            Intrinsics.checkNotNullParameter(wj4, "<set-?>");
            jVar.e.setValue(jVar, j.f[3], wj4);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.d
        public final void d(float f) {
            j jVar = this.f13796a;
            jVar.d.setValue(jVar, j.f[2], Float.valueOf(f));
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class j {
        public static final /* synthetic */ KProperty<Object>[] f = {it1.a(j.class, "inset", "getInset()F", 0), it1.a(j.class, "spacing", "getSpacing()F", 0), it1.a(j.class, "cornerRadius", "getCornerRadius()F", 0), it1.a(j.class, MeicamBackgroundStoryboard.JSON_TYPE_NAME, "getBackground()Lcom/oplus/gallery/cobox/math3d/color/Color;", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final hq4 f13797a;
        public final yfb b;
        public final yfb c;
        public final yfb d;
        public final yfb e = zfb.b(wj4.g.a(), new e0(this));

        public j(yx3 yx3, C0722c cVar) {
            Intrinsics.checkNotNullParameter(yx3, "eventPort");
            Intrinsics.checkNotNullParameter(cVar, "eventEmitter");
            this.f13797a = yx3;
            Float valueOf = Float.valueOf(0.0f);
            this.b = zfb.b(valueOf, new g0(this));
            this.c = zfb.b(valueOf, new h0(this));
            this.d = zfb.b(valueOf, new f0(this));
            Lazy<wj4> lazy = wj4.d;
        }

        public final wj4 a() {
            return (wj4) this.e.getValue(this, f[3]);
        }

        public final float b() {
            return ((Number) this.d.getValue(this, f[2])).floatValue();
        }

        public final float c() {
            return ((Number) this.b.getValue(this, f[0])).floatValue();
        }

        public final float d() {
            return ((Number) this.c.getValue(this, f[1])).floatValue();
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class k {
        public static final /* synthetic */ KProperty<Object>[] f = {it1.a(k.class, "isContentTransformModified", "isContentTransformModified()Z", 0), it1.a(k.class, "isContentPositionModified", "isContentPositionModified()Z", 0), it1.a(k.class, "isAssetReplaced", "isAssetReplaced()Z", 0), it1.a(k.class, "isPlaybackOrderModified", "isPlaybackOrderModified()Z", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final hq4 f13798a;
        public final yfb b;
        public final yfb c;
        public final yfb d;
        public final yfb e;

        public k(yx3 yx3, C0722c cVar) {
            Intrinsics.checkNotNullParameter(yx3, "eventPort");
            Intrinsics.checkNotNullParameter(cVar, "eventEmitter");
            this.f13798a = yx3;
            Boolean bool = Boolean.FALSE;
            this.b = zfb.b(bool, k0.INSTANCE);
            this.c = zfb.b(bool, j0.INSTANCE);
            this.d = zfb.b(bool, i0.INSTANCE);
            this.e = zfb.b(bool, l0.INSTANCE);
        }

        public final void a() {
            this.c.setValue(this, f[1], Boolean.TRUE);
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class l implements u1.e {

        /* renamed from: a  reason: collision with root package name */
        public final m f13799a;

        public l(m mVar) {
            Intrinsics.checkNotNullParameter(mVar, "dataset");
            this.f13799a = mVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.e
        public final AtomicLong a() {
            return this.f13799a.a();
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.e
        public final void b(PlaybackOrder playbackOrder) {
            Intrinsics.checkNotNullParameter(playbackOrder, "<set-?>");
            m mVar = this.f13799a;
            mVar.getClass();
            Intrinsics.checkNotNullParameter(playbackOrder, "<set-?>");
            mVar.d.setValue(mVar, m.g[2], playbackOrder);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.e
        public final void c(PlaybackState playbackState) {
            Intrinsics.checkNotNullParameter(playbackState, "<set-?>");
            this.f13799a.d(playbackState);
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class m {
        public static final /* synthetic */ KProperty<Object>[] g = {it1.a(m.class, "playbackProgress", "getPlaybackProgress()J", 0), it1.a(m.class, "playbackDuration", "getPlaybackDuration()J", 0), it1.a(m.class, "playbackOrder", "getPlaybackOrder()Lcom/oplus/gallery/cobox/components/PlaybackOrder;", 0), it1.a(m.class, "playbackState", "getPlaybackState()Lcom/oplus/gallery/cobox/components/PlaybackState;", 0), Reflection.property1(new PropertyReference1Impl(m.class, "expectPlaybackProgress", "getExpectPlaybackProgress()Ljava/util/concurrent/atomic/AtomicLong;", 0))};

        /* renamed from: a  reason: collision with root package name */
        public final hq4 f13800a;
        public final s1 b;
        public final PlaybackOrder c;
        public final yfb d;
        public final yfb e = zfb.b(PlaybackState.Pause, new q0(this));
        public final yfb f = zfb.b(new AtomicLong(0), m0.INSTANCE);

        public m(yx3 yx3, C0722c cVar) {
            Intrinsics.checkNotNullParameter(yx3, "eventPort");
            Intrinsics.checkNotNullParameter(cVar, "eventEmitter");
            this.f13800a = yx3;
            this.b = cVar;
            PlaybackOrder playbackOrder = PlaybackOrder.Once;
            this.c = playbackOrder;
            zfb.b(0L, new p0(this));
            zfb.b(0L, new n0(this));
            this.d = zfb.b(playbackOrder, new o0(this));
        }

        public final AtomicLong a() {
            return (AtomicLong) this.f.getValue(this, g[4]);
        }

        public final PlaybackOrder b() {
            return (PlaybackOrder) this.d.getValue(this, g[2]);
        }

        public final PlaybackState c() {
            return (PlaybackState) this.e.getValue(this, g[3]);
        }

        public final void d(PlaybackState playbackState) {
            Intrinsics.checkNotNullParameter(playbackState, "<set-?>");
            this.e.setValue(this, g[3], playbackState);
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class n implements u1.f {

        /* renamed from: a  reason: collision with root package name */
        public final o f13801a;

        public n(o oVar) {
            Intrinsics.checkNotNullParameter(oVar, "dataset");
            this.f13801a = oVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.f
        public final void a(boolean z) {
            o oVar = this.f13801a;
            oVar.f.setValue(oVar, o.h[4], Boolean.valueOf(z));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.f
        public final void b(CoBoxView coBoxView) {
            o oVar = this.f13801a;
            oVar.b.setValue(oVar, o.h[0], coBoxView);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.f
        public final void c() {
            o oVar = this.f13801a;
            oVar.g.setValue(oVar, o.h[5], Boolean.TRUE);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.f
        public final void d(wj4 wj4) {
            Intrinsics.checkNotNullParameter(wj4, "<set-?>");
            o oVar = this.f13801a;
            oVar.getClass();
            Intrinsics.checkNotNullParameter(wj4, "<set-?>");
            oVar.e.setValue(oVar, o.h[3], wj4);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.f
        public final void e(tii tii) {
            Intrinsics.checkNotNullParameter(tii, "<set-?>");
            o oVar = this.f13801a;
            oVar.getClass();
            Intrinsics.checkNotNullParameter(tii, "<set-?>");
            oVar.c.setValue(oVar, o.h[1], tii);
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    @SourceDebugExtension({"SMAP\nCoBoxConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxConfigManager.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoBoxConfigManager$CoBoxPreviewConfigsCtrl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1192:1\n1#2:1193\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class o {
        public static final /* synthetic */ KProperty<Object>[] h = {it1.a(o.class, "sink", "getSink()Lcom/oplus/gallery/cobox/preview/CoBoxView;", 0), it1.a(o.class, "previewArea", "getPreviewArea()Lcom/oplus/gallery/cobox/math3d/geometry/Rect;", 0), it1.a(o.class, "contentArea", "getContentArea()Lcom/oplus/gallery/cobox/math3d/geometry/Rect;", 0), it1.a(o.class, "previewBackground", "getPreviewBackground()Lcom/oplus/gallery/cobox/math3d/color/Color;", 0), it1.a(o.class, "enableImageHdr", "getEnableImageHdr()Z", 0), it1.a(o.class, "enableVideoHdr", "getEnableVideoHdr()Z", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final hq4 f13802a;
        public final yfb c;
        public final yfb d;
        public final yfb f;
        public final yfb g;
        public final yfb b = zfb.b(null, new w0(this));
        public final yfb e = zfb.b(wj4.g.a(), new v0(this));

        public o(yx3 yx3, C0722c cVar) {
            Intrinsics.checkNotNullParameter(yx3, "eventPort");
            Intrinsics.checkNotNullParameter(cVar, "eventEmitter");
            this.f13802a = yx3;
            tii tii = new tii();
            tii.F2();
            this.c = zfb.b(tii, new u0(this));
            tii tii2 = new tii();
            tii2.F2();
            this.d = zfb.b(tii2, new r0(this));
            Lazy<wj4> lazy = wj4.d;
            Boolean bool = Boolean.TRUE;
            this.f = zfb.b(bool, new s0(this));
            this.g = zfb.b(bool, new t0(this));
        }

        public final boolean a() {
            return ((Boolean) this.f.getValue(this, h[4])).booleanValue();
        }

        public final boolean b() {
            return ((Boolean) this.g.getValue(this, h[5])).booleanValue();
        }

        public final tii c() {
            return (tii) this.c.getValue(this, h[1]);
        }

        public final wj4 d() {
            return (wj4) this.e.getValue(this, h[3]);
        }

        public final CoBoxView e() {
            return (CoBoxView) this.b.getValue(this, h[0]);
        }

        public final void f(tii tii) {
            Intrinsics.checkNotNullParameter(tii, "<set-?>");
            this.d.setValue(this, h[2], tii);
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class p {

        /* renamed from: a  reason: collision with root package name */
        public int f13803a;
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class q implements u1.g {

        /* renamed from: a  reason: collision with root package name */
        public final r f13804a;

        public q(r rVar) {
            Intrinsics.checkNotNullParameter(rVar, "dataset");
            this.f13804a = rVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.g
        public final void a(y61.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            r rVar = this.f13804a;
            rVar.getClass();
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            rVar.j.setValue(rVar, r.k[7], aVar);
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs.c
        public final List<Uri> b() {
            return this.f13804a.b();
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.g
        public final void c(Configs.PresentationView presentationView) {
            Intrinsics.checkNotNullParameter(presentationView, "<set-?>");
            r rVar = this.f13804a;
            rVar.getClass();
            Intrinsics.checkNotNullParameter(presentationView, "<set-?>");
            rVar.f.setValue(rVar, r.k[3], presentationView);
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class r implements Configs.c {
        public static final /* synthetic */ KProperty<Object>[] k = {it1.a(r.class, "usingSolution", "getUsingSolution()Lcom/oplus/gallery/cobox/solutions/Solution;", 0), it1.a(r.class, "usingAspectRatio", "getUsingAspectRatio()Lcom/oplus/gallery/cobox/solutions/AspectRatio;", 0), it1.a(r.class, "isDetailViewValid", "isDetailViewValid()Z", 0), it1.a(r.class, "exceptedPresentationView", "getExceptedPresentationView()Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$PresentationView;", 0), it1.a(r.class, "currentPresentationView", "getCurrentPresentationView()Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$PresentationView;", 0), it1.a(r.class, "currentLayoutClassification", "getCurrentLayoutClassification()Lcom/oplus/gallery/cobox/systemdependencies/layout/LayoutManager$LayoutClassification;", 0), Reflection.property1(new PropertyReference1Impl(r.class, "solutionDirectories", "getSolutionDirectories()Ljava/util/List;", 0)), it1.a(r.class, "exceptedAspectRatio", "getExceptedAspectRatio()Lcom/oplus/gallery/cobox/solutions/AspectRatio;", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final hq4 f13805a;
        public final s1 b;
        public final yfb d;
        public final yfb f;
        public final yfb g;
        public final yfb j;
        public final yfb c = zfb.b(d77.f3141a, new e1(this));
        public final yfb e = zfb.b(Boolean.FALSE, new b1(this));
        public final yfb h = zfb.b(LayoutManager.LayoutClassification.FIXED, new x0(this));
        public final yfb i = zfb.b(new ArrayList(), new c1(this));

        public r(yx3 yx3, C0722c cVar) {
            Intrinsics.checkNotNullParameter(yx3, "eventPort");
            Intrinsics.checkNotNullParameter(cVar, "eventEmitter");
            this.f13805a = yx3;
            this.b = cVar;
            y61.b bVar = y61.b.b;
            this.d = zfb.b(bVar, new d1(this));
            Configs.PresentationView presentationView = Configs.PresentationView.OverallView;
            this.f = zfb.b(presentationView, new a1(this));
            this.g = zfb.b(presentationView, new y0(this));
            this.j = zfb.b(bVar, new z0(this));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs.c
        public final List<Uri> b() {
            return (List) this.i.getValue(this, k[6]);
        }

        public final LayoutManager.LayoutClassification d() {
            return (LayoutManager.LayoutClassification) this.h.getValue(this, k[5]);
        }

        public final Configs.PresentationView e() {
            return (Configs.PresentationView) this.g.getValue(this, k[4]);
        }

        public final y61 f() {
            return (y61) this.j.getValue(this, k[7]);
        }

        public final Configs.PresentationView g() {
            return (Configs.PresentationView) this.f.getValue(this, k[3]);
        }

        public final y61 h() {
            return (y61) this.d.getValue(this, k[1]);
        }

        public final szk i() {
            return (szk) this.c.getValue(this, k[0]);
        }

        public final void j(LayoutManager.LayoutClassification layoutClassification) {
            Intrinsics.checkNotNullParameter(layoutClassification, "<set-?>");
            this.h.setValue(this, k[5], layoutClassification);
        }

        public final void k(Configs.PresentationView presentationView) {
            Intrinsics.checkNotNullParameter(presentationView, "<set-?>");
            this.g.setValue(this, k[4], presentationView);
        }

        public final void l(boolean z) {
            this.e.setValue(this, k[2], Boolean.valueOf(z));
        }

        public final void m(y61 y61) {
            Intrinsics.checkNotNullParameter(y61, "<set-?>");
            this.d.setValue(this, k[1], y61);
        }

        public final void n(szk szk) {
            Intrinsics.checkNotNullParameter(szk, "<set-?>");
            this.c.setValue(this, k[0], szk);
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class s implements u1.h {

        /* renamed from: a  reason: collision with root package name */
        public final t f13806a;

        public s(t tVar) {
            Intrinsics.checkNotNullParameter(tVar, "dataset");
            this.f13806a = tVar;
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.h
        public final void a(int i) {
            t tVar = this.f13806a;
            tVar.e.setValue(tVar, t.k[3], Integer.valueOf(i));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.h
        public final void b(int i) {
            t tVar = this.f13806a;
            tVar.h.setValue(tVar, t.k[6], Integer.valueOf(i));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.h
        public final void c(int i) {
            t tVar = this.f13806a;
            tVar.i.setValue(tVar, t.k[7], Integer.valueOf(i));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.h
        public final void d(int i) {
            t tVar = this.f13806a;
            tVar.g.setValue(tVar, t.k[5], Integer.valueOf(i));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.h
        public final void e(int i) {
            t tVar = this.f13806a;
            tVar.j.setValue(tVar, t.k[8], Integer.valueOf(i));
        }

        @Override // com.oplus.gallery.cobox.systemdependencies.config.u1.h
        public final void f(int i) {
            t tVar = this.f13806a;
            tVar.f.setValue(tVar, t.k[4], Integer.valueOf(i));
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class t {
        public static final /* synthetic */ KProperty<Object>[] k = {it1.a(t.class, "assetDraggingAlpha", "getAssetDraggingAlpha()F", 0), it1.a(t.class, "assetShownAlpha", "getAssetShownAlpha()F", 0), it1.a(t.class, "assetHiddenAlpha", "getAssetHiddenAlpha()F", 0), it1.a(t.class, "selectedAssetAreaOutlineColor", "getSelectedAssetAreaOutlineColor()I", 0), it1.a(t.class, "selectedAssetAreaOutlineWidth", "getSelectedAssetAreaOutlineWidth()I", 0), it1.a(t.class, "hoveredAssetAreaOutlineColor", "getHoveredAssetAreaOutlineColor()I", 0), it1.a(t.class, "hoveredAssetAreaOutlineWidth", "getHoveredAssetAreaOutlineWidth()I", 0), it1.a(t.class, "focusedAssetAreaOutlineColor", "getFocusedAssetAreaOutlineColor()I", 0), it1.a(t.class, "focusedAssetAreaOutlineWidth", "getFocusedAssetAreaOutlineWidth()I", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final hq4 f13807a;
        public final yfb b;
        public final yfb c;
        public final yfb d = zfb.b(Float.valueOf(0.0f), g1.INSTANCE);
        public final yfb e = zfb.b(-19968, new m1(this));
        public final yfb f = zfb.b(6, new n1(this));
        public final yfb g = zfb.b(-19968, new k1(this));
        public final yfb h = zfb.b(6, new l1(this));
        public final yfb i = zfb.b(-19968, new i1(this));
        public final yfb j = zfb.b(6, new j1(this));

        public t(yx3 yx3, C0722c cVar) {
            Intrinsics.checkNotNullParameter(yx3, "eventPort");
            Intrinsics.checkNotNullParameter(cVar, "eventEmitter");
            this.f13807a = yx3;
            Float valueOf = Float.valueOf(1.0f);
            this.b = zfb.b(valueOf, f1.INSTANCE);
            this.c = zfb.b(valueOf, h1.INSTANCE);
        }

        public final float a() {
            return ((Number) this.b.getValue(this, k[0])).floatValue();
        }

        public final float b() {
            return ((Number) this.d.getValue(this, k[2])).floatValue();
        }

        public final float c() {
            return ((Number) this.c.getValue(this, k[1])).floatValue();
        }

        public final int d() {
            return ((Number) this.i.getValue(this, k[7])).intValue();
        }

        public final int e() {
            return ((Number) this.j.getValue(this, k[8])).intValue();
        }

        public final int f() {
            return ((Number) this.g.getValue(this, k[5])).intValue();
        }

        public final int g() {
            return ((Number) this.h.getValue(this, k[6])).intValue();
        }

        public final int h() {
            return ((Number) this.e.getValue(this, k[3])).intValue();
        }

        public final int i() {
            return ((Number) this.f.getValue(this, k[4])).intValue();
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class u {
        public static final /* synthetic */ KProperty<Object>[] c = {it1.a(u.class, "workflowMode", "getWorkflowMode()Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$WorkflowMode;", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final hq4 f13808a;
        public final yfb b = zfb.b(Configs.WorkflowMode.PREVIEW, new o1(this));

        public u(yx3 yx3, C0722c cVar) {
            Intrinsics.checkNotNullParameter(yx3, "eventPort");
            Intrinsics.checkNotNullParameter(cVar, "eventEmitter");
            this.f13808a = yx3;
        }

        public final Configs.WorkflowMode a() {
            return (Configs.WorkflowMode) this.b.getValue(this, c[0]);
        }
    }

    /* compiled from: CoBoxConfigManager.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lda.b("[lock] config error: ", this.$it.getMessage());
        }
    }

    static {
        h3b h3b = qi7.l;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(ly3 ly3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "coboxContext");
        d dVar = new d(this);
        this.c = dVar;
        yx3 yx3 = new yx3();
        this.d = yx3;
        C0722c cVar = dVar.b;
        this.e = cVar;
        r rVar = new r(yx3, cVar);
        this.g = rVar;
        this.h = new o(yx3, cVar);
        this.i = new j(yx3, cVar);
        m mVar = new m(yx3, cVar);
        this.j = mVar;
        this.k = new b(ly3, yx3, cVar);
        h hVar = new h(yx3, cVar);
        this.l = hVar;
        this.n = new u(yx3, cVar);
        t tVar = new t(yx3, cVar);
        this.o = tVar;
        this.p = new k(yx3, cVar);
        y61.a aVar = new y61.a(VideoUtils.STRING_VIDEO_ASPECT_RATIO_3_4, 3, 4);
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        rVar.j.setValue(rVar, r.k[7], aVar);
        PlaybackOrder playbackOrder = PlaybackOrder.Once;
        Intrinsics.checkNotNullParameter(playbackOrder, "<set-?>");
        mVar.d.setValue(mVar, m.g[2], playbackOrder);
        mVar.d(PlaybackState.Pause);
        h3b h3b = r;
        Intrinsics.checkNotNullParameter(h3b, "<set-?>");
        KProperty<?>[] kPropertyArr = h.q;
        hVar.c.setValue(hVar, kPropertyArr[1], h3b);
        hVar.d.setValue(hVar, kPropertyArr[2], Integer.valueOf(s));
        int sampleRage = Configs.AudioSampleRate.SAMPLE_RATE_44100.getSampleRage();
        hVar.g.setValue(hVar, kPropertyArr[6], Integer.valueOf(sampleRage));
        Configs.AudioBitDepth audioBitDepth = Configs.AudioBitDepth.BIT_DEPTH_16;
        Intrinsics.checkNotNullParameter(audioBitDepth, "<set-?>");
        hVar.i.setValue(hVar, kPropertyArr[8], audioBitDepth);
        Configs.AudioChannelLayout audioChannelLayout = Configs.AudioChannelLayout.CHANNEL_LAYOUT_STEREO;
        Intrinsics.checkNotNullParameter(audioChannelLayout, "<set-?>");
        hVar.h.setValue(hVar, kPropertyArr[7], audioChannelLayout);
        h3b h3b2 = t;
        Intrinsics.checkNotNullParameter(h3b2, "<set-?>");
        hVar.e.setValue(hVar, kPropertyArr[4], h3b2);
        float fraction = ly3.getContext().getResources().getFraction(R$fraction.cobox_asset_shown_alpha, 1, 1);
        KProperty<?>[] kPropertyArr2 = t.k;
        tVar.c.setValue(tVar, kPropertyArr2[1], Float.valueOf(fraction));
        float fraction2 = ly3.getContext().getResources().getFraction(R$fraction.cobox_asset_hidden_alpha, 1, 1);
        tVar.d.setValue(tVar, kPropertyArr2[2], Float.valueOf(fraction2));
        float fraction3 = ly3.getContext().getResources().getFraction(R$fraction.cobox_dragging_asset_alpha, 1, 1);
        tVar.b.setValue(tVar, kPropertyArr2[0], Float.valueOf(fraction3));
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.t1
    public final s1 E0() {
        return this.e;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.t1
    public final <T> T M0(Function1<? super t1, ? extends T> function1) {
        Intrinsics.checkNotNullParameter(function1, "usingScope");
        ReentrantLock reentrantLock = this.q;
        reentrantLock.lock();
        try {
            Result.Companion companion = Result.Companion;
            T t2 = (T) Result.m99constructorimpl(function1.invoke(this));
            Throwable r4 = Result.m102exceptionOrNullimpl(t2);
            if (r4 != null) {
                cj.c("CoBoxConfigManager", r4, new v(r4));
            }
            if (Result.m105isFailureimpl(t2)) {
                t2 = null;
            }
            reentrantLock.unlock();
            return t2;
        }
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs
    public final o N0() {
        return this.h;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.t1
    public final r Q0() {
        return this.g;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.t1
    public final k T0() {
        return this.p;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.t1
    public final p X() {
        return this.f;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.t1
    public final h c() {
        return this.l;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.t1
    public final m d() {
        return this.j;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs
    public final t e() {
        return this.o;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.t1
    public final o f() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs
    public final g h() {
        return this.m;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.t1
    public final u i() {
        return this.n;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.t1
    public final j j() {
        return this.i;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.t1
    public final b k() {
        return this.k;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs
    public final r o0() {
        return this.g;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs
    public final h x0() {
        return this.l;
    }
}
