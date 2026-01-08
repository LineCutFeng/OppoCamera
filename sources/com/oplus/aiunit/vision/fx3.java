package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.h81;
import com.oplus.aiunit.vision.m71;
import com.oplus.aiunit.vision.sw3;
import com.oplus.aiunit.vision.zhc;
import com.oplus.gallery.cobox.assets.b;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.gallery.cobox.systemdependencies.asset.AssetsCtrl;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.BitSet;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* compiled from: CoBoxAssetManager.kt */
@SourceDebugExtension({"SMAP\nCoBoxAssetManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxAssetManager.kt\ncom/oplus/gallery/cobox/systemdependencies/asset/impl/CoBoxAssetManager\n+ 2 NeverUsed.kt\ncom/oplus/gallery/cobox/misc/NeverUsedKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,621:1\n23#2,2:622\n1#3:624\n1855#4,2:625\n1855#4,2:627\n1855#4,2:629\n1855#4,2:631\n1855#4,2:633\n*S KotlinDebug\n*F\n+ 1 CoBoxAssetManager.kt\ncom/oplus/gallery/cobox/systemdependencies/asset/impl/CoBoxAssetManager\n*L\n202#1:622,2\n215#1:625,2\n218#1:627,2\n225#1:629,2\n230#1:631,2\n233#1:633,2\n*E\n"})
/* loaded from: classes8.dex */
public final class fx3 extends b16 implements m71 {
    public sn1 B;
    public final ly3 b;
    public boolean e;
    public volatile int f;
    public final g81 h;
    public final g81 i;
    public final d71 n;
    public final w71 o;
    public final String c = "assets";
    public m71.a d = m71.a.b.f7069a;
    public final e g = new e(null);
    public final Lazy j = LazyKt.lazy(new m(this));
    public final Lazy k = LazyKt.lazy(new i(this));
    public final Lazy l = LazyKt.lazy(new k(this));
    public final Lazy m = LazyKt.lazy(new j(this));
    public final ConcurrentHashMap p = new ConcurrentHashMap();
    public final ConcurrentHashMap q = new ConcurrentHashMap();
    public final p71 r = new p71(0);
    public final oua s = new oua();
    public final ogn t = new ogn();
    public final BitSet u = new BitSet(128);
    public final BitSet v = new BitSet(128);
    public final BitSet w = new BitSet(128);
    public final BitSet x = new BitSet(128);
    public final int[] y = new int[128];
    public final Object z = new Object();
    public final Object A = new Object();

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<h81.b, Unit> {
        final /* synthetic */ fx3 this$0;

        /* compiled from: CoBoxAssetManager.kt */
        /* renamed from: com.oplus.aiunit.vision.fx3$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0192a extends Lambda implements Function0<Unit> {
            public static final C0192a INSTANCE = new C0192a();

            /* compiled from: CoBoxAssetManager.kt */
            /* renamed from: com.oplus.aiunit.vision.fx3$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0193a extends Lambda implements Function0<String> {
                public static final C0193a INSTANCE = new C0193a();

                public C0193a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onAssetEmpty] userAssets is empty";
                }
            }

            public C0192a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                cj.a("CoBoxAssetManager", C0193a.INSTANCE);
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function2<b71, Function1<? super b71, ? extends Unit>, Unit> {
            public b(Object obj) {
                super(2, obj, fx3.class, "observeAssetReady", "observeAssetReady(Lcom/oplus/gallery/cobox/assets/Asset;Lkotlin/jvm/functions/Function1;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71, Function1<? super b71, ? extends Unit> function1) {
                invoke(b71, (Function1<? super b71, Unit>) function1);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71, Function1<? super b71, Unit> function1) {
                Intrinsics.checkNotNullParameter(b71, "p0");
                Intrinsics.checkNotNullParameter(function1, "p1");
                fx3.X0((fx3) this.receiver, b71, function1);
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<Unit> {
            final /* synthetic */ fx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(fx3 fx3) {
                super(0);
                this.this$0 = fx3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Function0<Unit> function0 = this.this$0.g.b;
                if (function0 != null) {
                    function0.invoke();
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class d extends FunctionReferenceImpl implements Function4<String, c81, com.oplus.gallery.cobox.systemdependencies.asset.a, Function3<? super String, ? super b71, ? super Boolean, ? extends Unit>, Unit> {
            public d(Object obj) {
                super(4, obj, fx3.class, "scheduleBuildAsset", "scheduleBuildAsset(Ljava/lang/String;Lcom/oplus/gallery/cobox/assets/AssetSource;Lcom/oplus/gallery/cobox/systemdependencies/asset/AssetOptions;Lkotlin/jvm/functions/Function3;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, c81 c81, com.oplus.gallery.cobox.systemdependencies.asset.a aVar, Function3<? super String, ? super b71, ? super Boolean, ? extends Unit> function3) {
                invoke(str, c81, aVar, (Function3<? super String, ? super b71, ? super Boolean, Unit>) function3);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, c81 c81, com.oplus.gallery.cobox.systemdependencies.asset.a aVar, Function3<? super String, ? super b71, ? super Boolean, Unit> function3) {
                Intrinsics.checkNotNullParameter(str, "p0");
                Intrinsics.checkNotNullParameter(c81, "p1");
                Intrinsics.checkNotNullParameter(aVar, "p2");
                Intrinsics.checkNotNullParameter(function3, "p3");
                fx3 fx3 = (fx3) this.receiver;
                fx3.getClass();
                fx3.d1(new nx3(fx3, str), new ox3(fx3, str, function3), new px3(fx3, c81, aVar, str, null));
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<String, Unit> {
            public e(Object obj) {
                super(1, obj, fx3.class, "cancelBuildAsset", "cancelBuildAsset(Ljava/lang/String;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke(str);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "p0");
                Job job = (Job) ((fx3) this.receiver).p.remove(str);
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public static final class f extends Lambda implements Function1<b71, Unit> {
            final /* synthetic */ fx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(fx3 fx3) {
                super(1);
                this.this$0 = fx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71) {
                invoke(b71);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71) {
                Intrinsics.checkNotNullParameter(b71, "asset");
                fx3 fx3 = this.this$0;
                fx3.d1(ix3.INSTANCE, jx3.INSTANCE, new qx3(fx3, fx3.h, b71, null));
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public static final class g extends Lambda implements Function1<b71, Unit> {
            final /* synthetic */ fx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(fx3 fx3) {
                super(1);
                this.this$0 = fx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71) {
                invoke(b71);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71) {
                Intrinsics.checkNotNullParameter(b71, "asset");
                fx3 fx3 = this.this$0;
                fx3.f1(fx3.h, b71);
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<b71, Unit> {
            public h(Object obj) {
                super(1, obj, fx3.class, "cancelRefreshAsset", "cancelRefreshAsset(Lcom/oplus/gallery/cobox/assets/Asset;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71) {
                invoke(b71);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71) {
                ((fx3) this.receiver).Z0(b71);
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public static final class i extends Lambda implements Function2<b71, b71, Unit> {
            final /* synthetic */ fx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public i(fx3 fx3) {
                super(2);
                this.this$0 = fx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71, b71 b712) {
                invoke(b71, b712);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71, b71 b712) {
                Intrinsics.checkNotNullParameter(b712, "newAsset");
                this.this$0.Z0(b71);
                fx3 fx3 = this.this$0;
                fx3.f1(fx3.h, b712);
                e eVar = this.this$0.g;
                eVar.getClass();
                Intrinsics.checkNotNullParameter(b712, "newAsset");
                Function2<? super b71, ? super b71, Unit> function2 = eVar.c;
                if (function2 != null) {
                    function2.invoke(b71, b712);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class j extends FunctionReferenceImpl implements Function1<b71, Unit> {
            public j(Object obj) {
                super(1, obj, fx3.class, "onUserAssetReady", "onUserAssetReady(Lcom/oplus/gallery/cobox/assets/Asset;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71) {
                invoke(b71);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71) {
                Intrinsics.checkNotNullParameter(b71, "p0");
                ((fx3) this.receiver).g1(b71);
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<b71, Boolean> {
            public k(Object obj) {
                super(1, obj, fx3.class, "isAssetReady", "isAssetReady(Lcom/oplus/gallery/cobox/assets/Asset;)Z", 0);
            }

            public final Boolean invoke(b71 b71) {
                Intrinsics.checkNotNullParameter(b71, "p0");
                ((fx3) this.receiver).getClass();
                return Boolean.valueOf(fx3.b1(b71));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fx3 fx3) {
            super(1);
            this.this$0 = fx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h81.b bVar) {
            invoke(bVar);
            return Unit.INSTANCE;
        }

        public final void invoke(h81.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "$this$invoke");
            bVar.b(C0192a.INSTANCE);
            bVar.c(new d(this.this$0));
            bVar.g(new e(this.this$0));
            bVar.i(new f(this.this$0));
            bVar.f(new g(this.this$0));
            bVar.k(new h(this.this$0));
            bVar.h(new i(this.this$0));
            bVar.a(new j(this.this$0));
            bVar.e(new k(this.this$0));
            bVar.d(new b(this.this$0));
            bVar.j(new c(this.this$0));
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<h81.b, Unit> {
        final /* synthetic */ fx3 this$0;

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            public static final a INSTANCE = new a();

            /* compiled from: CoBoxAssetManager.kt */
            /* renamed from: com.oplus.aiunit.vision.fx3$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0194a extends Lambda implements Function0<String> {
                public static final C0194a INSTANCE = new C0194a();

                public C0194a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onAssetEmpty] decorationAssets is empty";
                }
            }

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                cj.a("CoBoxAssetManager", C0194a.INSTANCE);
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* renamed from: com.oplus.aiunit.vision.fx3$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0195b extends FunctionReferenceImpl implements Function2<b71, Function1<? super b71, ? extends Unit>, Unit> {
            public C0195b(Object obj) {
                super(2, obj, fx3.class, "observeAssetReady", "observeAssetReady(Lcom/oplus/gallery/cobox/assets/Asset;Lkotlin/jvm/functions/Function1;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71, Function1<? super b71, ? extends Unit> function1) {
                invoke(b71, (Function1<? super b71, Unit>) function1);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71, Function1<? super b71, Unit> function1) {
                Intrinsics.checkNotNullParameter(b71, "p0");
                Intrinsics.checkNotNullParameter(function1, "p1");
                fx3.X0((fx3) this.receiver, b71, function1);
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
            public c(Object obj) {
                super(0, obj, e.class, "notifyDecorationAssetAllReady", "notifyDecorationAssetAllReady()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Function0<Unit> function0 = ((e) this.receiver).d;
                if (function0 != null) {
                    function0.invoke();
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class d extends FunctionReferenceImpl implements Function4<String, c81, com.oplus.gallery.cobox.systemdependencies.asset.a, Function3<? super String, ? super b71, ? super Boolean, ? extends Unit>, Unit> {
            public d(Object obj) {
                super(4, obj, fx3.class, "scheduleBuildAsset", "scheduleBuildAsset(Ljava/lang/String;Lcom/oplus/gallery/cobox/assets/AssetSource;Lcom/oplus/gallery/cobox/systemdependencies/asset/AssetOptions;Lkotlin/jvm/functions/Function3;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, c81 c81, com.oplus.gallery.cobox.systemdependencies.asset.a aVar, Function3<? super String, ? super b71, ? super Boolean, ? extends Unit> function3) {
                invoke(str, c81, aVar, (Function3<? super String, ? super b71, ? super Boolean, Unit>) function3);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, c81 c81, com.oplus.gallery.cobox.systemdependencies.asset.a aVar, Function3<? super String, ? super b71, ? super Boolean, Unit> function3) {
                Intrinsics.checkNotNullParameter(str, "p0");
                Intrinsics.checkNotNullParameter(c81, "p1");
                Intrinsics.checkNotNullParameter(aVar, "p2");
                Intrinsics.checkNotNullParameter(function3, "p3");
                fx3 fx3 = (fx3) this.receiver;
                fx3.getClass();
                fx3.d1(new nx3(fx3, str), new ox3(fx3, str, function3), new px3(fx3, c81, aVar, str, null));
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<String, Unit> {
            public e(Object obj) {
                super(1, obj, fx3.class, "cancelBuildAsset", "cancelBuildAsset(Ljava/lang/String;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke(str);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "p0");
                Job job = (Job) ((fx3) this.receiver).p.remove(str);
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public static final class f extends Lambda implements Function1<b71, Unit> {
            final /* synthetic */ fx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(fx3 fx3) {
                super(1);
                this.this$0 = fx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71) {
                invoke(b71);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71) {
                Intrinsics.checkNotNullParameter(b71, "asset");
                fx3 fx3 = this.this$0;
                fx3.d1(ix3.INSTANCE, jx3.INSTANCE, new qx3(fx3, fx3.i, b71, null));
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public static final class g extends Lambda implements Function1<b71, Unit> {
            final /* synthetic */ fx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(fx3 fx3) {
                super(1);
                this.this$0 = fx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71) {
                invoke(b71);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71) {
                Intrinsics.checkNotNullParameter(b71, "asset");
                fx3 fx3 = this.this$0;
                fx3.f1(fx3.i, b71);
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<b71, Unit> {
            public h(Object obj) {
                super(1, obj, fx3.class, "cancelRefreshAsset", "cancelRefreshAsset(Lcom/oplus/gallery/cobox/assets/Asset;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71) {
                invoke(b71);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71) {
                ((fx3) this.receiver).Z0(b71);
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public static final class i extends Lambda implements Function2<b71, b71, Unit> {
            final /* synthetic */ fx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public i(fx3 fx3) {
                super(2);
                this.this$0 = fx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71, b71 b712) {
                invoke(b71, b712);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71, b71 b712) {
                Intrinsics.checkNotNullParameter(b712, "newAsset");
                this.this$0.Z0(b71);
                fx3 fx3 = this.this$0;
                fx3.f1(fx3.i, b712);
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class j extends FunctionReferenceImpl implements Function1<b71, Unit> {
            public j(Object obj) {
                super(1, obj, fx3.class, "onDecorationAssetReady", "onDecorationAssetReady(Lcom/oplus/gallery/cobox/assets/Asset;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(b71 b71) {
                invoke(b71);
                return Unit.INSTANCE;
            }

            public final void invoke(b71 b71) {
                Intrinsics.checkNotNullParameter(b71, "p0");
                ((fx3) this.receiver).getClass();
            }
        }

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<b71, Boolean> {
            public k(Object obj) {
                super(1, obj, fx3.class, "isAssetReady", "isAssetReady(Lcom/oplus/gallery/cobox/assets/Asset;)Z", 0);
            }

            public final Boolean invoke(b71 b71) {
                Intrinsics.checkNotNullParameter(b71, "p0");
                ((fx3) this.receiver).getClass();
                return Boolean.valueOf(fx3.b1(b71));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(fx3 fx3) {
            super(1);
            this.this$0 = fx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h81.b bVar) {
            invoke(bVar);
            return Unit.INSTANCE;
        }

        public final void invoke(h81.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "$this$invoke");
            bVar.b(a.INSTANCE);
            bVar.c(new d(this.this$0));
            bVar.g(new e(this.this$0));
            bVar.i(new f(this.this$0));
            bVar.f(new g(this.this$0));
            bVar.k(new h(this.this$0));
            bVar.h(new i(this.this$0));
            bVar.a(new j(this.this$0));
            bVar.e(new k(this.this$0));
            bVar.d(new C0195b(this.this$0));
            bVar.j(new c(this.this$0.g));
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public final class c implements i06 {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        @Override // com.oplus.aiunit.vision.i06
        public final Gainmap a(Bitmap bitmap, Bitmap bitmap2, byte[] bArr) {
            c.g h;
            i06 i06;
            Intrinsics.checkNotNullParameter(bitmap, "sourceBitmap");
            Intrinsics.checkNotNullParameter(bitmap2, "grayImage");
            Intrinsics.checkNotNullParameter(bArr, TtmlNode.TAG_METADATA);
            t1 t1Var = (t1) fx3.this.k.getValue();
            if (t1Var == null || (h = t1Var.h()) == null || (i06 = h.f13794a) == null) {
                return null;
            }
            return i06.a(bitmap, bitmap2, bArr);
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public interface d {
        void a(sw3.d dVar);

        void b(sw3.b bVar);

        void c(sw3.c cVar);

        void d(sw3.e eVar);

        void e(sw3.a aVar);
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class e implements d {

        /* renamed from: a  reason: collision with root package name */
        public Function1<? super b71, Unit> f4321a;
        public Function0<Unit> b;
        public Function2<? super b71, ? super b71, Unit> c;
        public Function0<Unit> d;
        public Function2<? super b71, ? super com.oplus.gallery.cobox.assets.b, Unit> e;

        public e() {
            this(null);
        }

        @Override // com.oplus.aiunit.vision.fx3.d
        public final void a(sw3.d dVar) {
            this.c = dVar;
        }

        @Override // com.oplus.aiunit.vision.fx3.d
        public final void b(sw3.b bVar) {
            this.b = bVar;
        }

        @Override // com.oplus.aiunit.vision.fx3.d
        public final void c(sw3.c cVar) {
            this.d = cVar;
        }

        @Override // com.oplus.aiunit.vision.fx3.d
        public final void d(sw3.e eVar) {
            this.e = eVar;
        }

        @Override // com.oplus.aiunit.vision.fx3.d
        public final void e(sw3.a aVar) {
            this.f4321a = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.areEqual(this.f4321a, eVar.f4321a) && Intrinsics.areEqual(this.b, eVar.b) && Intrinsics.areEqual(this.c, eVar.c) && Intrinsics.areEqual(this.d, eVar.d) && Intrinsics.areEqual(this.e, eVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            Function1<? super b71, Unit> function1 = this.f4321a;
            int i5 = 0;
            if (function1 == null) {
                i = 0;
            } else {
                i = function1.hashCode();
            }
            int i6 = i * 31;
            Function0<Unit> function0 = this.b;
            if (function0 == null) {
                i2 = 0;
            } else {
                i2 = function0.hashCode();
            }
            int i7 = (i6 + i2) * 31;
            Function2<? super b71, ? super b71, Unit> function2 = this.c;
            if (function2 == null) {
                i3 = 0;
            } else {
                i3 = function2.hashCode();
            }
            int i8 = (i7 + i3) * 31;
            Function0<Unit> function02 = this.d;
            if (function02 == null) {
                i4 = 0;
            } else {
                i4 = function02.hashCode();
            }
            int i9 = (i8 + i4) * 31;
            Function2<? super b71, ? super com.oplus.gallery.cobox.assets.b, Unit> function22 = this.e;
            if (function22 != null) {
                i5 = function22.hashCode();
            }
            return i9 + i5;
        }

        public final String toString() {
            Function1<? super b71, Unit> function1 = this.f4321a;
            Function0<Unit> function0 = this.b;
            Function2<? super b71, ? super b71, Unit> function2 = this.c;
            Function0<Unit> function02 = this.d;
            Function2<? super b71, ? super com.oplus.gallery.cobox.assets.b, Unit> function22 = this.e;
            return "EventPortImpl(onAssetRefreshed=" + function1 + ", onUserAssetAllReady=" + function0 + ", onUserAssetReplaced=" + function2 + ", onDecorationAssetAllReady=" + function02 + ", onAssetRefreshedError=" + function22 + ")";
        }

        public e(Object obj) {
            this.f4321a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4322a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[ContentType.values().length];
            try {
                iArr[ContentType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f4322a = iArr;
            int[] iArr2 = new int[MediaType.values().length];
            try {
                iArr2[MediaType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[MediaType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[MediaType.LIVE_PHOTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<t1> {
        final /* synthetic */ fx3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(fx3 fx3) {
            super(0);
            this.this$0 = fx3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final t1 invoke() {
            wol wol = this.this$0.b.b().c.get("configs");
            if (wol instanceof t1) {
                return (t1) wol;
            }
            return null;
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Executor> {
        final /* synthetic */ fx3 this$0;

        /* compiled from: CoBoxAssetManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, Runnable.class, "run", "run()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                ((Runnable) this.receiver).run();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(fx3 fx3) {
            super(0);
            this.this$0 = fx3;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(fx3 fx3, Runnable runnable) {
            Intrinsics.checkNotNullParameter(fx3, "this$0");
            TaskManager.Pipe pipe = TaskManager.Pipe.Rendering;
            Intrinsics.checkNotNull(runnable);
            ((TaskManager) fx3.j.getValue()).G0(pipe, true, new a(runnable));
        }

        @Override // kotlin.jvm.functions.Function0
        public final Executor invoke() {
            return new hx3(this.this$0);
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<xj9> {
        final /* synthetic */ fx3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(fx3 fx3) {
            super(0);
            this.this$0 = fx3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xj9 invoke() {
            return ((TaskManager) this.this$0.j.getValue()).r();
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function2<String, ra7, Unit> {
        final /* synthetic */ Ref.ObjectRef<b71> $asset;
        final /* synthetic */ int $layoutSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i, Ref.ObjectRef<b71> objectRef) {
            super(2);
            this.$layoutSlot = i;
            this.$asset = objectRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, ra7 ra7) {
            invoke(str, ra7);
            return Unit.INSTANCE;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r3v12, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(String str, ra7 ra7) {
            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            t71 t71 = (t71) pz9.c(ra7, t71.d);
            boolean z = false;
            if (t71 != null && t71.b == this.$layoutSlot) {
                z = true;
            }
            if (z) {
                Ref.ObjectRef<b71> objectRef = this.$asset;
                jcc jcc = (jcc) pz9.c(ra7, jcc.l);
                objectRef.element = jcc != null ? jcc.b : 0;
            }
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<TaskManager> {
        final /* synthetic */ fx3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(fx3 fx3) {
            super(0);
            this.this$0 = fx3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TaskManager invoke() {
            wol wol = this.this$0.b.b().c.get("tasks");
            TaskManager taskManager = wol instanceof TaskManager ? (TaskManager) wol : null;
            if (taskManager != null) {
                return taskManager;
            }
            throw new IllegalStateException("TaskManager is not plug in");
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ b71 $asset;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(b71 b71) {
            super(0);
            this.$asset = b71;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            b71 b71 = this.$asset;
            return "[updateUserAssetHdrStatus] Unknown asset: " + b71 + ", not found in userAssets, is it Released?";
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ b71 $asset;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(b71 b71) {
            super(0);
            this.$asset = b71;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            b71 b71 = this.$asset;
            return "[updateUserAssetOverlayStatus] Unknown asset: " + b71 + ", not found in userAssets, is it Released?";
        }
    }

    /* compiled from: CoBoxAssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasOverlay;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(boolean z) {
            super(0);
            this.$hasOverlay = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vm2.b("[updateUserAssetOverlayStatus] hasOverlay = ", this.$hasOverlay);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fx3(ly3 ly3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "coboxContext");
        this.b = ly3;
        g81 g81 = new g81();
        this.h = g81;
        g81 g812 = new g81();
        this.i = g812;
        c cVar = new c();
        this.n = new d71(ly3.getContext());
        this.o = new w71(ly3, LazyKt.lazy(new PropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.fx3.g
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return (xj9) ((fx3) this.receiver).l.getValue();
            }
        }), LazyKt.lazy(new PropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.fx3.h
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return (Executor) ((fx3) this.receiver).m.getValue();
            }
        }), cVar);
        a aVar = new a(this);
        h81.c cVar2 = g81.f4950a;
        cVar2.getClass();
        Intrinsics.checkNotNullParameter(aVar, TrackHelper.KEY_ACTION_NAME);
        aVar.invoke((a) cVar2);
        b bVar = new b(this);
        h81.c cVar3 = g812.f4950a;
        cVar3.getClass();
        Intrinsics.checkNotNullParameter(bVar, TrackHelper.KEY_ACTION_NAME);
        bVar.invoke((b) cVar3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.oplus.aiunit.vision.alb] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.b71 V0(com.oplus.aiunit.vision.fx3 r5, com.oplus.aiunit.vision.c81 r6, com.oplus.gallery.cobox.systemdependencies.asset.a r7) {
        /*
            com.oplus.aiunit.vision.d71 r0 = r5.n
            r0.getClass()
            java.lang.String r1 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.String r1 = "options"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            android.net.Uri r1 = r6.b()
            r2 = 0
            if (r1 != 0) goto L_0x0025
            android.net.Uri r1 = r6.a()
            android.net.Uri r6 = r6.getContent()
            com.oplus.aiunit.vision.zhc r6 = r0.a(r1, r6, r7)
            goto L_0x0046
        L_0x0025:
            android.net.Uri r3 = r6.a()
            android.net.Uri r4 = r6.getContent()
            com.oplus.aiunit.vision.zhc r3 = r0.a(r3, r4, r7)
            if (r3 != 0) goto L_0x0035
            r3 = r2
            goto L_0x0047
        L_0x0035:
            android.net.Uri r6 = r6.c()
            com.oplus.aiunit.vision.zhc r6 = r0.a(r1, r6, r7)
            if (r6 != 0) goto L_0x0040
            goto L_0x0047
        L_0x0040:
            com.oplus.aiunit.vision.alb r7 = new com.oplus.aiunit.vision.alb
            r7.<init>(r3, r6)
            r6 = r7
        L_0x0046:
            r3 = r6
        L_0x0047:
            if (r3 == 0) goto L_0x0066
            com.oplus.aiunit.vision.b71 r6 = com.oplus.aiunit.vision.c71.c(r3)
            boolean r7 = r6 instanceof com.oplus.aiunit.vision.yhc
            if (r7 == 0) goto L_0x0054
            com.oplus.aiunit.vision.yhc r6 = (com.oplus.aiunit.vision.yhc) r6
            goto L_0x0055
        L_0x0054:
            r6 = r2
        L_0x0055:
            if (r6 == 0) goto L_0x005b
            com.oplus.aiunit.vision.zhc$a r2 = r6.b()
        L_0x005b:
            if (r2 != 0) goto L_0x005e
            goto L_0x0065
        L_0x005e:
            com.oplus.aiunit.vision.gx3 r6 = new com.oplus.aiunit.vision.gx3
            r6.<init>(r5)
            r2.c = r6
        L_0x0065:
            r2 = r3
        L_0x0066:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fx3.V0(com.oplus.aiunit.vision.fx3, com.oplus.aiunit.vision.c81, com.oplus.gallery.cobox.systemdependencies.asset.a):com.oplus.aiunit.vision.b71");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0062, code lost:
        if (r7 == null) goto L_0x0064;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.gallery.cobox.assets.b W0(com.oplus.aiunit.vision.fx3 r4, com.oplus.gallery.cobox.systemdependencies.asset.AssetsCtrl r5, com.oplus.aiunit.vision.b71 r6, com.oplus.aiunit.vision.m71.a r7) {
        /*
            com.oplus.aiunit.vision.w71 r0 = r4.o
            r0.getClass()
            java.lang.String r1 = "asset"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.String r1 = "outputMode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            java.util.concurrent.atomic.AtomicBoolean r7 = r0.f
            boolean r7 = r7.get()
            java.lang.String r1 = "AssetRefresher"
            r2 = 0
            if (r7 == 0) goto L_0x0026
            com.oplus.aiunit.vision.a81 r7 = new com.oplus.aiunit.vision.a81
            r7.<init>(r6)
            com.oplus.aiunit.vision.cj.g(r1, r2, r7)
            com.oplus.gallery.cobox.assets.b$g r7 = com.oplus.gallery.cobox.assets.b.g.f13761a
            goto L_0x008b
        L_0x0026:
            com.oplus.aiunit.vision.alb r7 = com.oplus.aiunit.vision.c71.a(r6)
            if (r7 == 0) goto L_0x0067
            com.oplus.aiunit.vision.b71 r1 = r7.b
            com.oplus.aiunit.vision.b71 r1 = com.oplus.aiunit.vision.c71.c(r1)
            boolean r3 = r1 instanceof com.oplus.aiunit.vision.yhc
            if (r3 == 0) goto L_0x0039
            com.oplus.aiunit.vision.yhc r1 = (com.oplus.aiunit.vision.yhc) r1
            goto L_0x003a
        L_0x0039:
            r1 = r2
        L_0x003a:
            if (r1 == 0) goto L_0x0047
            r0.c(r1)
            com.oplus.aiunit.vision.z71 r3 = new com.oplus.aiunit.vision.z71
            r3.<init>(r0, r1)
            r1.i(r3)
        L_0x0047:
            com.oplus.aiunit.vision.b71 r7 = r7.f1976a
            com.oplus.aiunit.vision.b71 r7 = com.oplus.aiunit.vision.c71.c(r7)
            boolean r1 = r7 instanceof com.oplus.aiunit.vision.yhc
            if (r1 == 0) goto L_0x0054
            r2 = r7
            com.oplus.aiunit.vision.yhc r2 = (com.oplus.aiunit.vision.yhc) r2
        L_0x0054:
            if (r2 == 0) goto L_0x0064
            r0.c(r2)
            com.oplus.aiunit.vision.z71 r7 = new com.oplus.aiunit.vision.z71
            r7.<init>(r0, r2)
            com.oplus.gallery.cobox.assets.b r7 = r2.i(r7)
            if (r7 != 0) goto L_0x008b
        L_0x0064:
            com.oplus.gallery.cobox.assets.b$g r7 = com.oplus.gallery.cobox.assets.b.g.f13761a
            goto L_0x008b
        L_0x0067:
            com.oplus.aiunit.vision.b71 r7 = com.oplus.aiunit.vision.c71.c(r6)
            boolean r3 = r7 instanceof com.oplus.aiunit.vision.yhc
            if (r3 == 0) goto L_0x0072
            r2 = r7
            com.oplus.aiunit.vision.yhc r2 = (com.oplus.aiunit.vision.yhc) r2
        L_0x0072:
            if (r2 != 0) goto L_0x007f
            com.oplus.aiunit.vision.b81 r7 = new com.oplus.aiunit.vision.b81
            r7.<init>(r6)
            com.oplus.aiunit.vision.cj.a(r1, r7)
            com.oplus.gallery.cobox.assets.b$g r7 = com.oplus.gallery.cobox.assets.b.g.f13761a
            goto L_0x008b
        L_0x007f:
            r0.c(r2)
            com.oplus.aiunit.vision.z71 r7 = new com.oplus.aiunit.vision.z71
            r7.<init>(r0, r2)
            com.oplus.gallery.cobox.assets.b r7 = r2.i(r7)
        L_0x008b:
            com.oplus.aiunit.vision.g81 r0 = r4.h
            if (r5 != r0) goto L_0x0095
            r4.g1(r6)
            r4.h1(r6)
        L_0x0095:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fx3.W0(com.oplus.aiunit.vision.fx3, com.oplus.gallery.cobox.systemdependencies.asset.AssetsCtrl, com.oplus.aiunit.vision.b71, com.oplus.aiunit.vision.m71$a):com.oplus.gallery.cobox.assets.b");
    }

    public static final void X0(fx3 fx3, b71 b71, Function1 function1) {
        boolean z;
        fx3.getClass();
        alb a2 = c71.a(b71);
        if (a2 != null) {
            b71 b712 = a2.f1976a;
            e1(b712, function1);
            if (c1(b712)) {
                b71 b713 = a2.b;
                e1(b713, function1);
                if (c1(b713)) {
                    z = true;
                }
            }
            z = false;
        } else {
            e1(b71, function1);
            z = c1(b71);
        }
        if (z) {
            function1.invoke(b71);
        }
    }

    public static final void Y0(fx3 fx3, b71 b71, com.oplus.gallery.cobox.assets.b bVar) {
        boolean z;
        boolean z2;
        fx3.getClass();
        cj.d("CoBoxAssetManager", null, new lx3(b71, bVar), 2);
        if (Intrinsics.areEqual(bVar, b.g.f13761a)) {
            z = true;
        } else {
            z = Intrinsics.areEqual(bVar, b.C0707b.f13758a);
        }
        if (!z) {
            if (bVar instanceof b.c) {
                z2 = true;
            } else {
                z2 = bVar instanceof b.d;
            }
            if (z2 && Intrinsics.areEqual(fx3.d, m71.a.C0324a.f7068a)) {
                fx3.e = true;
            }
            e eVar = fx3.g;
            eVar.getClass();
            Intrinsics.checkNotNullParameter(b71, "asset");
            Intrinsics.checkNotNullParameter(bVar, "errorCode");
            Function2<? super b71, ? super com.oplus.gallery.cobox.assets.b, Unit> function2 = eVar.e;
            if (function2 != null) {
                function2.invoke(b71, bVar);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static boolean b1(b71 b71) {
        Intrinsics.checkNotNullParameter(b71, "asset");
        alb a2 = c71.a(b71);
        if (a2 == null) {
            b71 c2 = c71.c(b71);
            if (c2 != null) {
                return c1(c2);
            }
        } else if (c1(a2.f1976a) && c1(a2.b)) {
            return true;
        }
        return false;
    }

    public static boolean c1(b71 b71) {
        b71 c2 = c71.c(b71);
        if (!(c2 instanceof yj4)) {
            if (c2 instanceof q5n) {
                return false;
            }
            if (c2 instanceof yhc) {
                return ((yhc) c2).isReady();
            }
        }
        return true;
    }

    public static void e1(b71 b71, Function1 function1) {
        yhc yhc;
        b71 c2 = c71.c(b71);
        zhc.a aVar = null;
        if (c2 instanceof yhc) {
            yhc = (yhc) c2;
        } else {
            yhc = null;
        }
        if (yhc != null) {
            aVar = yhc.b();
        }
        if (aVar != null) {
            aVar.b = function1;
        }
    }

    @Override // com.oplus.aiunit.vision.m71
    public final void C0() {
        for (b71 b71 : CollectionsKt.toList(this.q.keySet())) {
            Z0(b71);
        }
        this.e = false;
        g81 g81 = this.h;
        Iterator it = g81.i().iterator();
        while (it.hasNext()) {
            a1(g81, (b71) it.next());
        }
        g81 g812 = this.i;
        Iterator it2 = g812.i().iterator();
        while (it2.hasNext()) {
            a1(g812, (b71) it2.next());
        }
    }

    @Override // com.oplus.aiunit.vision.m71
    public final boolean D() {
        return !this.x.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.m71
    public final g81 J0() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.m71
    public final int L() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.m71
    public final int L0(int i2, int i3, float f2, int i4, boolean z) {
        sn1 sn1 = this.B;
        if (sn1 != null) {
            return sn1.e(i2, i3, f2);
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.m71
    public final void Q(m71.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.d = aVar;
    }

    @Override // com.oplus.aiunit.vision.l71
    public final b71 S0(int i2) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this.b.b().f11097a.f11474a.a(new l(i2, objectRef));
        return (b71) objectRef.element;
    }

    @Override // com.oplus.aiunit.vision.m71
    public final boolean T() {
        return !this.w.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.m71
    public final g81 W() {
        return this.i;
    }

    public final void Z0(b71 b71) {
        Job job;
        if (b71 != null && (job = (Job) this.q.remove(b71)) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void a1(AssetsCtrl assetsCtrl, b71 b71) {
        yhc yhc;
        yhc yhc2;
        w71 w71 = this.o;
        w71.getClass();
        Intrinsics.checkNotNullParameter(b71, "asset");
        b71 c2 = c71.c(b71);
        yhc yhc3 = null;
        if (c2 instanceof yhc) {
            yhc = (yhc) c2;
        } else {
            yhc = null;
        }
        if (yhc == null) {
            cj.a("AssetRefresher", new x71(b71));
        } else {
            w71.c(yhc);
            alb a2 = c71.a(b71);
            if (a2 != null) {
                b71 c3 = c71.c(a2.f1976a);
                if (c3 instanceof yhc) {
                    yhc2 = (yhc) c3;
                } else {
                    yhc2 = null;
                }
                if (yhc2 != null) {
                    w71.c(yhc2);
                }
                b71 c4 = c71.c(a2.b);
                if (c4 instanceof yhc) {
                    yhc3 = (yhc) c4;
                }
                if (yhc3 != null) {
                    w71.c(yhc3);
                }
            }
        }
        if (assetsCtrl == this.h) {
            g1(b71);
            h1(b71);
        }
    }

    public final <T> void d1(Function1<? super Deferred<? extends T>, Unit> function1, Function3<? super Deferred<? extends T>, ? super T, ? super Boolean, Unit> function3, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2) {
        Lazy lazy = this.j;
        Deferred<T> s0 = ((TaskManager) lazy.getValue()).s0(((TaskManager) lazy.getValue()).R0(), function2);
        function1.invoke(s0);
        s0.invokeOnCompletion(new kx3(s0, function3));
    }

    @Override // com.oplus.aiunit.vision.m71
    public final void f0() {
        this.e = false;
        g81 g81 = this.h;
        Iterator it = g81.i().iterator();
        while (it.hasNext()) {
            f1(g81, (b71) it.next());
        }
        g81 g812 = this.i;
        Iterator it2 = g812.i().iterator();
        while (it2.hasNext()) {
            f1(g812, (b71) it2.next());
        }
    }

    public final void f1(g81 g81, b71 b71) {
        d1(new rx3(this, b71), new sx3(this, b71), new tx3(this, g81, b71, null));
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x01e0 A[Catch: all -> 0x0239, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000c, B:11:0x0014, B:13:0x001e, B:16:0x002a, B:18:0x0048, B:21:0x004e, B:22:0x0050, B:27:0x0061, B:28:0x0076, B:30:0x007c, B:33:0x0083, B:35:0x0089, B:37:0x008f, B:38:0x0093, B:40:0x00a3, B:43:0x00aa, B:45:0x00b0, B:47:0x00b6, B:49:0x00c4, B:52:0x00ca, B:53:0x00cc, B:55:0x00dc, B:62:0x00f8, B:64:0x00fe, B:68:0x010e, B:70:0x012d, B:73:0x0133, B:75:0x0139, B:76:0x013d, B:78:0x0145, B:80:0x014b, B:81:0x014f, B:83:0x015f, B:87:0x016f, B:88:0x0184, B:90:0x018c, B:92:0x0192, B:93:0x0196, B:95:0x01a6, B:102:0x01c1, B:104:0x01e0, B:107:0x01e6, B:109:0x01ec, B:110:0x01ee, B:113:0x0205, B:115:0x0213, B:117:0x0219, B:121:0x022f, B:122:0x0233), top: B:127:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x01e6 A[Catch: all -> 0x0239, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000c, B:11:0x0014, B:13:0x001e, B:16:0x002a, B:18:0x0048, B:21:0x004e, B:22:0x0050, B:27:0x0061, B:28:0x0076, B:30:0x007c, B:33:0x0083, B:35:0x0089, B:37:0x008f, B:38:0x0093, B:40:0x00a3, B:43:0x00aa, B:45:0x00b0, B:47:0x00b6, B:49:0x00c4, B:52:0x00ca, B:53:0x00cc, B:55:0x00dc, B:62:0x00f8, B:64:0x00fe, B:68:0x010e, B:70:0x012d, B:73:0x0133, B:75:0x0139, B:76:0x013d, B:78:0x0145, B:80:0x014b, B:81:0x014f, B:83:0x015f, B:87:0x016f, B:88:0x0184, B:90:0x018c, B:92:0x0192, B:93:0x0196, B:95:0x01a6, B:102:0x01c1, B:104:0x01e0, B:107:0x01e6, B:109:0x01ec, B:110:0x01ee, B:113:0x0205, B:115:0x0213, B:117:0x0219, B:121:0x022f, B:122:0x0233), top: B:127:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x01eb  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00fe A[Catch: all -> 0x0239, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000c, B:11:0x0014, B:13:0x001e, B:16:0x002a, B:18:0x0048, B:21:0x004e, B:22:0x0050, B:27:0x0061, B:28:0x0076, B:30:0x007c, B:33:0x0083, B:35:0x0089, B:37:0x008f, B:38:0x0093, B:40:0x00a3, B:43:0x00aa, B:45:0x00b0, B:47:0x00b6, B:49:0x00c4, B:52:0x00ca, B:53:0x00cc, B:55:0x00dc, B:62:0x00f8, B:64:0x00fe, B:68:0x010e, B:70:0x012d, B:73:0x0133, B:75:0x0139, B:76:0x013d, B:78:0x0145, B:80:0x014b, B:81:0x014f, B:83:0x015f, B:87:0x016f, B:88:0x0184, B:90:0x018c, B:92:0x0192, B:93:0x0196, B:95:0x01a6, B:102:0x01c1, B:104:0x01e0, B:107:0x01e6, B:109:0x01ec, B:110:0x01ee, B:113:0x0205, B:115:0x0213, B:117:0x0219, B:121:0x022f, B:122:0x0233), top: B:127:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x012d A[Catch: all -> 0x0239, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000c, B:11:0x0014, B:13:0x001e, B:16:0x002a, B:18:0x0048, B:21:0x004e, B:22:0x0050, B:27:0x0061, B:28:0x0076, B:30:0x007c, B:33:0x0083, B:35:0x0089, B:37:0x008f, B:38:0x0093, B:40:0x00a3, B:43:0x00aa, B:45:0x00b0, B:47:0x00b6, B:49:0x00c4, B:52:0x00ca, B:53:0x00cc, B:55:0x00dc, B:62:0x00f8, B:64:0x00fe, B:68:0x010e, B:70:0x012d, B:73:0x0133, B:75:0x0139, B:76:0x013d, B:78:0x0145, B:80:0x014b, B:81:0x014f, B:83:0x015f, B:87:0x016f, B:88:0x0184, B:90:0x018c, B:92:0x0192, B:93:0x0196, B:95:0x01a6, B:102:0x01c1, B:104:0x01e0, B:107:0x01e6, B:109:0x01ec, B:110:0x01ee, B:113:0x0205, B:115:0x0213, B:117:0x0219, B:121:0x022f, B:122:0x0233), top: B:127:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0133 A[Catch: all -> 0x0239, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000c, B:11:0x0014, B:13:0x001e, B:16:0x002a, B:18:0x0048, B:21:0x004e, B:22:0x0050, B:27:0x0061, B:28:0x0076, B:30:0x007c, B:33:0x0083, B:35:0x0089, B:37:0x008f, B:38:0x0093, B:40:0x00a3, B:43:0x00aa, B:45:0x00b0, B:47:0x00b6, B:49:0x00c4, B:52:0x00ca, B:53:0x00cc, B:55:0x00dc, B:62:0x00f8, B:64:0x00fe, B:68:0x010e, B:70:0x012d, B:73:0x0133, B:75:0x0139, B:76:0x013d, B:78:0x0145, B:80:0x014b, B:81:0x014f, B:83:0x015f, B:87:0x016f, B:88:0x0184, B:90:0x018c, B:92:0x0192, B:93:0x0196, B:95:0x01a6, B:102:0x01c1, B:104:0x01e0, B:107:0x01e6, B:109:0x01ec, B:110:0x01ee, B:113:0x0205, B:115:0x0213, B:117:0x0219, B:121:0x022f, B:122:0x0233), top: B:127:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0138  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g1(com.oplus.aiunit.vision.b71 r9) {
        /*
        // Method dump skipped, instructions count: 572
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fx3.g1(com.oplus.aiunit.vision.b71):void");
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.l71
    public final int h0(int i2) {
        b71 c2;
        b71 S0 = S0(i2);
        if (S0 == null || (c2 = c71.c(S0)) == null) {
            return -1;
        }
        return this.h.h(c2);
    }

    public final void h1(b71 b71) {
        yhc yhc;
        boolean z;
        synchronized (this.A) {
            b71 c2 = c71.c(b71);
            b71 b712 = null;
            if (c2 instanceof yhc) {
                yhc = (yhc) c2;
            } else {
                yhc = null;
            }
            if (yhc != null) {
                int h2 = this.h.h(yhc);
                if (h2 == -1) {
                    cj.d("CoBoxAssetManager", null, new o(b71), 2);
                    return;
                }
                alb a2 = c71.a(b71);
                if (a2 != null) {
                    b712 = a2.b;
                }
                if (b712 != null) {
                    z = true;
                } else {
                    z = false;
                }
                cj.a("CoBoxAssetManager", new p(z));
                this.x.set(h2, z);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.m71
    public final boolean q0() {
        return !this.v.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.b16, com.oplus.aiunit.vision.wol
    public final void release() {
        this.h.f();
        this.i.f();
        this.n.close();
        this.o.close();
    }

    @Override // com.oplus.aiunit.vision.m71
    public final boolean s() {
        return !this.u.isEmpty();
    }
}
