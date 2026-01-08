package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.Projection;
import com.baidu.mapapi.map.TextureMapView;
import com.baidu.mapapi.map.UiSettings;
import com.baidu.mapapi.utils.CoordinateConverter;
import com.oplus.aiunit.vision.dda;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import com.oplus.gallery.framework.mapability.R$dimen;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: MapAdapterImpl.kt */
@SourceDebugExtension({"SMAP\nMapAdapterImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapAdapterImpl.kt\ncom/oplus/gallery/framework/mapability/mapsdk/MapAdapterImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,930:1\n215#2,2:931\n1855#3,2:933\n1855#3,2:935\n*S KotlinDebug\n*F\n+ 1 MapAdapterImpl.kt\ncom/oplus/gallery/framework/mapability/mapsdk/MapAdapterImpl\n*L\n304#1:931,2\n635#1:933,2\n903#1:935,2\n*E\n"})
/* loaded from: classes9.dex */
public final class e6c implements dda, BaiduMap.OnMapStatusChangeListener, BaiduMap.OnMarkerClickListener, BaiduMap.OnMapLoadedCallback {

    /* renamed from: a */
    public ViewGroup f3563a;
    public MapView b;
    public TextureMapView c;
    public BaiduMap d;
    public dda.f e;
    public dda.e f;
    public IMapAbility.a g;
    public LatLng h;
    public Float i;
    public Float j;
    public Float k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean r;
    public int s;
    public boolean v;
    public CoroutineScope w;
    public boolean q = true;
    public final LinkedHashMap t = new LinkedHashMap();
    public final CopyOnWriteArrayList<IMapAbility.h> u = new CopyOnWriteArrayList<>();
    public e x = new e(this, Looper.getMainLooper());
    public final Lazy y = LazyKt.lazy(b.INSTANCE);

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ MapStatus $status;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MapStatus mapStatus) {
            super(0);
            this.$status = mapStatus;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "convertConfig status: " + this.$status;
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<CoordinateConverter> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CoordinateConverter invoke() {
            CoordinateConverter coordinateConverter = new CoordinateConverter();
            coordinateConverter.from(CoordinateConverter.CoordType.GPS);
            return coordinateConverter;
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ ViewGroup $mapView;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ViewGroup viewGroup) {
            super(0);
            this.$mapView = viewGroup;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getVisibleRect mapView ");
            sb.append(this.$mapView);
            sb.append(", width ");
            ViewGroup viewGroup = this.$mapView;
            Integer num = null;
            sb.append(viewGroup != null ? Integer.valueOf(viewGroup.getWidth()) : null);
            sb.append(", height ");
            ViewGroup viewGroup2 = this.$mapView;
            if (viewGroup2 != null) {
                num = Integer.valueOf(viewGroup2.getHeight());
            }
            sb.append(num);
            return sb.toString();
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Rect $mapVisibleRect;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Rect rect) {
            super(0);
            this.$mapVisibleRect = rect;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getVisibleRect: " + this.$mapVisibleRect;
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Handler {

        /* renamed from: a */
        public final /* synthetic */ e6c f3564a;

        /* compiled from: MapAdapterImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "handleMessage, MSG_SNAPSHOT";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(e6c e6c, Looper looper) {
            super(looper);
            this.f3564a = e6c;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, "message");
            if (message.what == 1) {
                kg8.c("BaiduMapImpl", 3, a.INSTANCE);
                e6c e6c = this.f3564a;
                if (e6c.m) {
                    e6c.o();
                } else {
                    e6c.n = true;
                }
            }
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroy";
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ e6c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(e6c e6c) {
            super(0);
            this.this$0 = e6c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMapLoaded this " + this.this$0;
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMapStatusChangeFinish";
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.mapability.mapsdk.MapAdapterImpl$onMapStatusChangeFinish$3", f = "MapAdapterImpl.kt", i = {}, l = {645}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapStatus $mapStatus;
        final /* synthetic */ Rect $rect;
        int label;
        final /* synthetic */ e6c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(e6c e6c, Rect rect, MapStatus mapStatus, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = e6c;
            this.$rect = rect;
            this.$mapStatus = mapStatus;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, this.$rect, this.$mapStatus, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e6c e6c = this.this$0;
                if (e6c.q) {
                    e6c.q = false;
                    j = 75;
                } else {
                    j = 25;
                }
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dda.f fVar = this.this$0.e;
            if (fVar != null) {
                fVar.a(this.$rect);
            }
            e6c e6c2 = this.this$0;
            MapStatus mapStatus = this.$mapStatus;
            e6c2.getClass();
            if (mapStatus != null) {
                com.baidu.mapapi.model.LatLng latLng = mapStatus.target;
                e6c2.h = new LatLng(latLng.latitude, latLng.longitude);
                e6c2.i = Float.valueOf(mapStatus.zoom);
                e6c2.j = Float.valueOf(mapStatus.overlook);
                e6c2.k = Float.valueOf(mapStatus.rotate);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMapStatusChangeStart";
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ int $reason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i) {
            super(0);
            this.$reason = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMapStatusChangeStart mapStatus, reason " + this.$reason;
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ Marker $marker;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Marker marker) {
            super(0);
            this.$marker = marker;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onMarkerClick marker: ");
            sb.append(this.$marker);
            sb.append(", position ");
            Marker marker = this.$marker;
            sb.append(marker != null ? marker.getPosition() : null);
            return sb.toString();
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onResume";
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setPaddingForLogo no padding, do not set padding";
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "snapshot, onPause has been called, don't capture map";
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.mapability.mapsdk.MapAdapterImpl$snapshot$1$2", f = "MapAdapterImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class p extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.baidu.mapapi.model.LatLng $centerPoint;
        final /* synthetic */ BaiduMap $it;
        int label;
        final /* synthetic */ e6c this$0;

        /* compiled from: MapAdapterImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Bitmap $mapBitmap;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Bitmap bitmap) {
                super(0);
                this.$mapBitmap = bitmap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("captureMapRegion:width:");
                mqa.a(this.$mapBitmap, sb, " height:");
                sb.append(this.$mapBitmap.getHeight());
                return sb.toString();
            }
        }

        /* compiled from: MapAdapterImpl.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.mapability.mapsdk.MapAdapterImpl$snapshot$1$2$1$2", f = "MapAdapterImpl.kt", i = {}, l = {850}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ com.baidu.mapapi.model.LatLng $centerPoint;
            final /* synthetic */ Bitmap $mapBitmap;
            int label;
            final /* synthetic */ e6c this$0;

            /* compiled from: MapAdapterImpl.kt */
            @DebugMetadata(c = "com.oplus.gallery.framework.mapability.mapsdk.MapAdapterImpl$snapshot$1$2$1$2$1", f = "MapAdapterImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* loaded from: classes9.dex */
            public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ com.baidu.mapapi.model.LatLng $centerPoint;
                final /* synthetic */ Bitmap $cropCenterRectangle;
                final /* synthetic */ Bitmap $mapBitmap;
                int label;
                final /* synthetic */ e6c this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(e6c e6c, com.baidu.mapapi.model.LatLng latLng, Bitmap bitmap, Bitmap bitmap2, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.this$0 = e6c;
                    this.$centerPoint = latLng;
                    this.$cropCenterRectangle = bitmap;
                    this.$mapBitmap = bitmap2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.this$0, this.$centerPoint, this.$cropCenterRectangle, this.$mapBitmap, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        IMapAbility.a aVar = this.this$0.g;
                        if (aVar != null) {
                            com.baidu.mapapi.model.LatLng latLng = this.$centerPoint;
                            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
                            Bitmap bitmap = this.$cropCenterRectangle;
                            if (bitmap != null) {
                                i = 0;
                            } else {
                                i = 2;
                            }
                            aVar.a(latLng2, bitmap, i);
                        }
                        this.$mapBitmap.recycle();
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Bitmap bitmap, e6c e6c, com.baidu.mapapi.model.LatLng latLng, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$mapBitmap = bitmap;
                this.this$0 = e6c;
                this.$centerPoint = latLng;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$mapBitmap, this.this$0, this.$centerPoint, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Bitmap bitmap;
                int i;
                int i2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i3 = this.label;
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Bitmap bitmap2 = this.$mapBitmap;
                    if (bitmap2 != null) {
                        int width = bitmap2.getWidth();
                        int height = bitmap2.getHeight();
                        float f = (float) width;
                        float f2 = (float) height;
                        if (f / f2 > 1.0f) {
                            i2 = (int) (f2 * 1.0f);
                            i = height;
                        } else {
                            i = (int) (f / 1.0f);
                            i2 = width;
                        }
                        kg8.c("BitmapExt", 3, new d42(width, height, i2, i));
                        bitmap = Bitmap.createBitmap(bitmap2, (width - i2) / 2, (height - i) / 2, i2, i);
                    } else {
                        bitmap = null;
                    }
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    a aVar = new a(this.this$0, this.$centerPoint, bitmap, this.$mapBitmap, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i3 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(BaiduMap baiduMap, e6c e6c, com.baidu.mapapi.model.LatLng latLng, Continuation<? super p> continuation) {
            super(2, continuation);
            this.$it = baiduMap;
            this.this$0 = e6c;
            this.$centerPoint = latLng;
        }

        public static final void invokeSuspend$lambda$0(e6c e6c, com.baidu.mapapi.model.LatLng latLng, Bitmap bitmap) {
            kg8.c("BaiduMapImpl", 3, new a(bitmap));
            CoroutineScope coroutineScope = e6c.w;
            if (coroutineScope == null) {
                coroutineScope = y41.f12395a;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new b(bitmap, e6c, latLng, null), 2, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(this.$it, this.this$0, this.$centerPoint, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$it.snapshot(new ck8(this.this$0, this.$centerPoint));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((p) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "map not loaded yet, return invalid point";
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "toScreenLocation error: " + this.$it;
        }
    }

    @Override // com.oplus.aiunit.vision.dda
    public final boolean a() {
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.dda
    public final void b(IMapAbility.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, Constants.METHOD_CALLBACK);
        this.u.remove(hVar);
    }

    @Override // com.oplus.aiunit.vision.dda
    public final LatLng c(double[] dArr) {
        Intrinsics.checkNotNullParameter(dArr, "latLong");
        com.baidu.mapapi.model.LatLng latLng = new com.baidu.mapapi.model.LatLng(dArr[0], dArr[1]);
        Lazy lazy = this.y;
        ((CoordinateConverter) lazy.getValue()).coord(latLng);
        com.baidu.mapapi.model.LatLng convert = ((CoordinateConverter) lazy.getValue()).convert();
        return new LatLng(convert.latitude, convert.longitude);
    }

    @Override // com.oplus.aiunit.vision.dda
    public final Point d(LatLng latLng) {
        Projection projection;
        Object obj;
        Point point;
        Intrinsics.checkNotNullParameter(latLng, "latLong");
        if (!this.m) {
            kg8.H("BaiduMapImpl", 3, q.INSTANCE);
            return new Point(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
        BaiduMap baiduMap = this.d;
        if (baiduMap != null) {
            projection = baiduMap.getProjection();
        } else {
            projection = null;
        }
        com.baidu.mapapi.model.LatLng latLng2 = new com.baidu.mapapi.model.LatLng(latLng.getLatitude(), latLng.getLongitude());
        try {
            Result.Companion companion = Result.Companion;
            if (projection != null) {
                point = projection.toScreenLocation(latLng2);
            } else {
                point = null;
            }
            if (point == null) {
                point = new Point(Integer.MAX_VALUE, Integer.MAX_VALUE);
            } else {
                Intrinsics.checkNotNull(point);
            }
            obj = Result.m99constructorimpl(point);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            kg8.s("BaiduMapImpl", 3, null, new r(r10), 4);
            obj = new Point(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
        return (Point) obj;
    }

    public final void e(dda.c cVar) {
        BaiduMap baiduMap = null;
        if (this.r) {
            TextureMapView textureMapView = this.c;
            if (textureMapView != null) {
                BaiduMap map = textureMapView.getMap();
                if (map != null) {
                    Intrinsics.checkNotNull(map);
                    UiSettings uiSettings = map.getUiSettings();
                    if (uiSettings != null) {
                        Intrinsics.checkNotNull(uiSettings);
                        map.setMyLocationEnabled(false);
                        uiSettings.setCompassEnabled(false);
                        uiSettings.setZoomGesturesEnabled(cVar.e);
                        uiSettings.setRotateGesturesEnabled(true);
                        uiSettings.setOverlookingGesturesEnabled(false);
                        if (!cVar.e) {
                            uiSettings.setAllGesturesEnabled(false);
                        }
                    }
                    baiduMap = map;
                }
                this.d = baiduMap;
                textureMapView.showZoomControls(false);
                Context context = textureMapView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                n(context);
                textureMapView.showScaleControl(cVar.e);
                BaiduMap baiduMap2 = this.d;
                if (baiduMap2 != null) {
                    baiduMap2.setOnMapStatusChangeListener(this);
                    baiduMap2.setOnMarkerClickListener(this);
                    baiduMap2.setOnMapLoadedCallback(this);
                }
                kg8.c("BaiduMapImpl", 3, new d6c(this));
                return;
            }
            return;
        }
        MapView mapView = this.b;
        if (mapView != null) {
            BaiduMap map2 = mapView.getMap();
            if (map2 != null) {
                Intrinsics.checkNotNull(map2);
                UiSettings uiSettings2 = map2.getUiSettings();
                if (uiSettings2 != null) {
                    Intrinsics.checkNotNull(uiSettings2);
                    map2.setMyLocationEnabled(false);
                    uiSettings2.setCompassEnabled(false);
                    uiSettings2.setZoomGesturesEnabled(cVar.e);
                    uiSettings2.setRotateGesturesEnabled(true);
                    uiSettings2.setOverlookingGesturesEnabled(false);
                    if (!cVar.e) {
                        uiSettings2.setAllGesturesEnabled(false);
                    }
                }
                baiduMap = map2;
            }
            this.d = baiduMap;
            mapView.showZoomControls(false);
            Context context2 = mapView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            n(context2);
            mapView.showScaleControl(cVar.e);
            BaiduMap baiduMap3 = this.d;
            if (baiduMap3 != null) {
                baiduMap3.setOnMapStatusChangeListener(this);
                baiduMap3.setOnMarkerClickListener(this);
                baiduMap3.setOnMapLoadedCallback(this);
            }
            kg8.b("BaiduMapImpl", 3, "configMapView baiduMap " + this.d);
        }
    }

    public final MapStatusUpdate f(dda.c cVar) {
        float f2;
        LatLng latLng;
        MapStatus mapStatus;
        Float f3 = cVar.f3207a;
        float f4 = 0.0f;
        if (f3 != null) {
            f2 = f3.floatValue();
        } else {
            f2 = 0.0f;
        }
        Float f5 = cVar.d;
        if (f5 != null) {
            f4 = f5.floatValue();
        }
        boolean z = cVar.f;
        LatLng latLng2 = cVar.b;
        if (latLng2 == null) {
            return null;
        }
        if (Double.isNaN(latLng2.getLatitude()) && Double.isNaN(latLng2.getLongitude())) {
            return null;
        }
        if (z) {
            latLng = c(new double[]{latLng2.getLatitude(), latLng2.getLongitude()});
        } else {
            latLng = new LatLng(latLng2.getLatitude(), latLng2.getLongitude());
        }
        com.baidu.mapapi.model.LatLng latLng3 = new com.baidu.mapapi.model.LatLng(latLng.getLatitude(), latLng.getLongitude());
        Float f6 = cVar.c;
        if (f6 != null) {
            MapStatus.Builder builder = new MapStatus.Builder();
            builder.target(latLng3);
            builder.zoom(f6.floatValue() + 2.0f);
            builder.overlook(f4);
            builder.rotate(f2);
            mapStatus = builder.build();
        } else {
            mapStatus = new MapStatus.Builder().target(latLng3).overlook(f4).rotate(f2).build();
        }
        kg8.c("BaiduMapImpl", 3, new a(mapStatus));
        return MapStatusUpdateFactory.newMapStatus(mapStatus);
    }

    public final dda.c g() {
        float f2;
        Float f3 = this.k;
        LatLng latLng = this.h;
        Float f4 = this.i;
        if (f4 == null) {
            f2 = 0.0f;
        } else {
            f2 = f4.floatValue() - 2.0f;
        }
        return new dda.c(f3, latLng, Float.valueOf(f2), this.j, false, false, false, 0, 1008);
    }

    public final Rect h() {
        ViewGroup viewGroup;
        if (this.r) {
            viewGroup = this.c;
        } else {
            viewGroup = this.b;
        }
        if (viewGroup == null || viewGroup.getWidth() == 0 || viewGroup.getHeight() == 0) {
            kg8.H("BaiduMapImpl", 3, new c(viewGroup));
            return null;
        }
        Rect rect = new Rect(0, 0, viewGroup.getWidth(), viewGroup.getHeight());
        kg8.c("BaiduMapImpl", 3, new d(rect));
        return rect;
    }

    public final void i(dda.c cVar) {
        BaiduMap baiduMap;
        MapStatusUpdate f2 = f(cVar);
        if (f2 != null && (baiduMap = this.d) != null) {
            baiduMap.animateMapStatus(f2);
        }
    }

    public final void j() {
        kg8.c("BaiduMapImpl", 3, f.INSTANCE);
        BaiduMap baiduMap = this.d;
        if (baiduMap != null) {
            baiduMap.setOnMapLoadedCallback(null);
            baiduMap.setOnMapStatusChangeListener(null);
            baiduMap.setOnMarkerClickListener(null);
        }
        this.w = null;
        this.t.clear();
        if (this.r) {
            TextureMapView textureMapView = this.c;
            if (textureMapView != null) {
                textureMapView.onDestroy();
            }
            ViewGroup viewGroup = this.f3563a;
            if (viewGroup != null) {
                viewGroup.removeView(this.c);
            }
        } else {
            MapView mapView = this.b;
            if (mapView != null) {
                mapView.onDestroy();
            }
            ViewGroup viewGroup2 = this.f3563a;
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.b);
            }
        }
        this.g = null;
        this.e = null;
        this.f = null;
        this.u.clear();
        this.m = false;
        this.b = null;
        this.c = null;
        this.d = null;
        this.f3563a = null;
        this.l = false;
        e eVar = this.x;
        if (eVar != null) {
            eVar.removeCallbacksAndMessages(null);
        }
        this.x = null;
    }

    public final void k() {
        kg8.c("BaiduMapImpl", 3, m.INSTANCE);
        this.v = false;
        if (this.r) {
            TextureMapView textureMapView = this.c;
            if (textureMapView != null) {
                textureMapView.onResume();
                return;
            }
            return;
        }
        MapView mapView = this.b;
        if (mapView != null) {
            mapView.onResume();
        }
    }

    public final void l(IMapAbility.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, Constants.METHOD_CALLBACK);
        CopyOnWriteArrayList<IMapAbility.h> copyOnWriteArrayList = this.u;
        if (!copyOnWriteArrayList.contains(hVar)) {
            copyOnWriteArrayList.add(hVar);
        }
    }

    public final void m(nok nok) {
        Intrinsics.checkNotNullParameter(nok, "markerClickListener");
        this.f = nok;
    }

    public final void n(Context context) {
        View view;
        if (this.r) {
            view = this.c;
        } else {
            view = this.b;
        }
        if (view != null) {
            int i2 = this.s;
            if (i2 == 0) {
                view.setPadding(context.getResources().getDimensionPixelSize(R$dimen.map_view_padding_left), context.getResources().getDimensionPixelSize(R$dimen.map_view_padding_top), context.getResources().getDimensionPixelSize(R$dimen.map_view_padding_right), context.getResources().getDimensionPixelSize(R$dimen.map_view_padding_bottom));
            } else if (i2 == 1) {
                view.setPadding(context.getResources().getDimensionPixelSize(R$dimen.map_view_padding_left_small), context.getResources().getDimensionPixelSize(R$dimen.map_view_padding_top_small), context.getResources().getDimensionPixelSize(R$dimen.map_view_padding_right_small), context.getResources().getDimensionPixelSize(R$dimen.map_view_padding_bottom_small));
            } else if (i2 == 2) {
                kg8.c("BaiduMapImpl", 3, n.INSTANCE);
            }
        }
    }

    public final void o() {
        BaiduMap baiduMap = this.d;
        if (baiduMap != null) {
            com.baidu.mapapi.model.LatLng latLng = baiduMap.getMapStatus().target;
            if (this.v) {
                kg8.H("BaiduMapImpl", 3, o.INSTANCE);
                IMapAbility.a aVar = this.g;
                if (aVar != null) {
                    aVar.a(new LatLng(latLng.latitude, latLng.longitude), null, 1);
                    return;
                }
                return;
            }
            CoroutineScope coroutineScope = this.w;
            if (coroutineScope == null) {
                coroutineScope = y41.f12395a;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new p(baiduMap, this, latLng, null), 2, null);
        }
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapLoadedCallback
    public final void onMapLoaded() {
        kg8.c("BaiduMapImpl", 3, new g(this));
        this.m = true;
        for (IMapAbility.h hVar : this.u) {
            hVar.N();
        }
        if (this.n) {
            o();
        }
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
    public final void onMapStatusChange(MapStatus mapStatus) {
        this.o = true;
        this.p = true;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
    public final void onMapStatusChangeFinish(MapStatus mapStatus) {
        Object obj;
        e eVar;
        kg8.c("BaiduMapImpl", 3, h.INSTANCE);
        this.o = false;
        kg8.c("BaiduMapImpl", 3, new b6c(this));
        if (this.l) {
            this.l = false;
            if (this.r) {
                obj = this.c;
            } else {
                obj = this.b;
            }
            if (obj == null) {
                kg8.c("BaiduMapImpl", 3, new c6c(this));
            } else if (!(this.g == null || (eVar = this.x) == null)) {
                eVar.sendMessageDelayed(eVar.obtainMessage(1), 2000);
            }
        }
        Iterator<IMapAbility.h> it = this.u.iterator();
        while (it.hasNext()) {
            it.next().b1();
        }
        Rect h2 = h();
        if (h2 != null) {
            CoroutineScope coroutineScope = this.w;
            if (coroutineScope == null) {
                coroutineScope = y41.f12395a;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new i(this, h2, mapStatus, null), 3, null);
        }
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
    public final void onMapStatusChangeStart(MapStatus mapStatus) {
        kg8.c("BaiduMapImpl", 3, j.INSTANCE);
        this.o = true;
        this.p = true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0075, code lost:
        r9.o.a(r9.m.get(r2).e, r10);
     */
    @Override // com.baidu.mapapi.map.BaiduMap.OnMarkerClickListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onMarkerClick(com.baidu.mapapi.map.Marker r10) {
        /*
            r9 = this;
            java.lang.String r0 = "BaiduMapImpl"
            com.oplus.aiunit.vision.e6c$l r1 = new com.oplus.aiunit.vision.e6c$l
            r1.<init>(r10)
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r0, r2, r1)
            if (r10 == 0) goto L_0x0098
            com.oplus.aiunit.vision.h7c r0 = new com.oplus.aiunit.vision.h7c
            r0.<init>(r10)
            com.oplus.aiunit.vision.dda$e r9 = r9.f
            if (r9 == 0) goto L_0x0090
            com.oplus.aiunit.vision.nok r9 = (com.oplus.aiunit.vision.nok) r9
            java.lang.Object r9 = r9.f7685a
            com.oplus.aiunit.vision.tne r9 = (com.oplus.aiunit.vision.tne) r9
            r9.getClass()
            java.lang.String r10 = "OverlayAdapter"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "onMarkerClick marker: "
            r1.<init>(r3)
            com.baidu.mapapi.map.Marker r3 = r0.f4945a
            com.baidu.mapapi.model.LatLng r3 = r3.getPosition()
            com.oplus.gallery.framework.abilities.map.LatLng r4 = new com.oplus.gallery.framework.abilities.map.LatLng
            double r5 = r3.latitude
            double r7 = r3.longitude
            r4.<init>(r5, r7)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            com.oplus.aiunit.vision.kg8.b(r10, r2, r1)
            com.oplus.aiunit.vision.tne$b r10 = r9.o
            if (r10 == 0) goto L_0x008d
            com.oplus.aiunit.vision.e6c r10 = r9.c
            com.baidu.mapapi.map.Marker r1 = r0.f4945a
            com.baidu.mapapi.model.LatLng r1 = r1.getPosition()
            com.oplus.gallery.framework.abilities.map.LatLng r2 = new com.oplus.gallery.framework.abilities.map.LatLng
            double r3 = r1.latitude
            double r5 = r1.longitude
            r2.<init>(r3, r5)
            android.graphics.Point r10 = r10.d(r2)
            monitor-enter(r9)
            java.util.concurrent.CopyOnWriteArrayList<com.oplus.aiunit.vision.tne$a> r1 = r9.m     // Catch: all -> 0x008a
            int r1 = r1.size()     // Catch: all -> 0x008a
        L_0x0061:
            int r2 = r1 + -1
            if (r1 <= 0) goto L_0x0088
            java.util.concurrent.CopyOnWriteArrayList<com.oplus.aiunit.vision.tne$a> r1 = r9.m     // Catch: all -> 0x008a
            java.lang.Object r1 = r1.get(r2)     // Catch: all -> 0x008a
            com.oplus.aiunit.vision.tne$a r1 = (com.oplus.aiunit.vision.tne.a) r1     // Catch: all -> 0x008a
            com.oplus.aiunit.vision.dda$b r1 = r1.f     // Catch: all -> 0x008a
            boolean r1 = r0.equals(r1)     // Catch: all -> 0x008a
            if (r1 == 0) goto L_0x0086
            com.oplus.aiunit.vision.tne$b r0 = r9.o     // Catch: all -> 0x008a
            java.util.concurrent.CopyOnWriteArrayList<com.oplus.aiunit.vision.tne$a> r1 = r9.m     // Catch: all -> 0x008a
            java.lang.Object r1 = r1.get(r2)     // Catch: all -> 0x008a
            com.oplus.aiunit.vision.tne$a r1 = (com.oplus.aiunit.vision.tne.a) r1     // Catch: all -> 0x008a
            java.util.ArrayList<com.oplus.aiunit.vision.fue> r1 = r1.e     // Catch: all -> 0x008a
            r0.a(r1, r10)     // Catch: all -> 0x008a
            monitor-exit(r9)
            goto L_0x008d
        L_0x0086:
            r1 = r2
            goto L_0x0061
        L_0x0088:
            monitor-exit(r9)
            goto L_0x008d
        L_0x008a:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        L_0x008d:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            goto L_0x0091
        L_0x0090:
            r9 = 0
        L_0x0091:
            if (r9 == 0) goto L_0x0098
            boolean r9 = r9.booleanValue()
            goto L_0x0099
        L_0x0098:
            r9 = 0
        L_0x0099:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e6c.onMarkerClick(com.baidu.mapapi.map.Marker):boolean");
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
    public final void onMapStatusChangeStart(MapStatus mapStatus, int i2) {
        kg8.c("BaiduMapImpl", 3, new k(i2));
        this.o = true;
        this.p = true;
    }
}
