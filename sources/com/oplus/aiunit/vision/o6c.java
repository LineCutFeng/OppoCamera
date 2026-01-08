package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.UiSettings;
import com.baidu.mapapi.model.LatLng;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MapAdapterImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.mapability.mapsdk.MapAdapterImpl$trigCapture$2$1", f = "MapAdapterImpl.kt", i = {0}, l = {745}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class o6c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IMapAbility.a $listener;
    final /* synthetic */ boolean $needDelay;
    final /* synthetic */ boolean $shouldDisableGesturesDuringCapture;
    private /* synthetic */ Object L$0;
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
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ IMapAbility.a $listener;
        final /* synthetic */ BaiduMap $map;
        final /* synthetic */ Bitmap $mapBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaiduMap baiduMap, IMapAbility.a aVar, Bitmap bitmap) {
            super(0);
            this.$map = baiduMap;
            this.$listener = aVar;
            this.$mapBitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            LatLng latLng = this.$map.getMapStatus().target;
            this.$listener.a(new com.oplus.gallery.framework.abilities.map.LatLng(latLng.latitude, latLng.longitude), this.$mapBitmap, 0);
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ e6c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(e6c e6c) {
            super(0);
            this.this$0 = e6c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cannot capture, MapLoaded:" + this.this$0.m + ", MapStateChanged:" + this.this$0.p;
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ IMapAbility.a $listener;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(IMapAbility.a aVar) {
            super(0);
            this.$listener = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            com.oplus.gallery.framework.abilities.map.LatLng latLng = new com.oplus.gallery.framework.abilities.map.LatLng(Double.NaN, Double.NaN);
            this.$listener.a(new com.oplus.gallery.framework.abilities.map.LatLng(latLng.getLatitude(), latLng.getLongitude()), null, 2);
        }
    }

    /* compiled from: MapAdapterImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ e6c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(e6c e6c) {
            super(0);
            this.this$0 = e6c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            UiSettings uiSettings;
            e6c e6c = this.this$0;
            e6c.getClass();
            kg8.c("BaiduMapImpl", 3, l6c.INSTANCE);
            BaiduMap baiduMap = e6c.d;
            if (baiduMap != null && (uiSettings = baiduMap.getUiSettings()) != null) {
                Intrinsics.checkNotNull(uiSettings);
                uiSettings.setScrollGesturesEnabled(true);
                uiSettings.setZoomGesturesEnabled(true);
                uiSettings.setRotateGesturesEnabled(true);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o6c(boolean z, e6c e6c, boolean z2, IMapAbility.a aVar, Continuation<? super o6c> continuation) {
        super(2, continuation);
        this.$needDelay = z;
        this.this$0 = e6c;
        this.$shouldDisableGesturesDuringCapture = z2;
        this.$listener = aVar;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1$lambda$0(CoroutineScope coroutineScope, BaiduMap baiduMap, IMapAbility.a aVar, Bitmap bitmap) {
        kg8.c("BaiduMapImpl", 3, new a(bitmap));
        fw4.b(coroutineScope, new b(baiduMap, aVar, bitmap));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        o6c o6c = new o6c(this.$needDelay, this.this$0, this.$shouldDisableGesturesDuringCapture, this.$listener, continuation);
        o6c.L$0 = obj;
        return o6c;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0067  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x0034
        L_0x0013:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x001b:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.L$0
            kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            boolean r1 = r6.$needDelay
            if (r1 == 0) goto L_0x0035
            r6.L$0 = r7
            r6.label = r2
            r1 = 1500(0x5dc, double:7.41E-321)
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r1, r6)
            if (r1 != r0) goto L_0x0033
            return r0
        L_0x0033:
            r0 = r7
        L_0x0034:
            r7 = r0
        L_0x0035:
            com.oplus.aiunit.vision.e6c r0 = r6.this$0
            com.baidu.mapapi.map.BaiduMap r1 = r0.d
            if (r1 == 0) goto L_0x0063
            com.oplus.gallery.framework.abilities.map.IMapAbility$a r2 = r6.$listener
            boolean r3 = r0.m
            if (r3 == 0) goto L_0x004e
            boolean r3 = r0.p
            if (r3 != 0) goto L_0x004e
            com.oplus.aiunit.vision.n6c r0 = new com.oplus.aiunit.vision.n6c
            r0.<init>(r1, r2)
            r1.snapshot(r0)
            goto L_0x0063
        L_0x004e:
            com.oplus.aiunit.vision.o6c$c r1 = new com.oplus.aiunit.vision.o6c$c
            r1.<init>(r0)
            r0 = 4
            java.lang.String r3 = "BaiduMapImpl"
            r4 = 3
            r5 = 0
            com.oplus.aiunit.vision.kg8.s(r3, r4, r5, r1, r0)
            com.oplus.aiunit.vision.o6c$d r0 = new com.oplus.aiunit.vision.o6c$d
            r0.<init>(r2)
            com.oplus.aiunit.vision.fw4.b(r7, r0)
        L_0x0063:
            boolean r0 = r6.$shouldDisableGesturesDuringCapture
            if (r0 == 0) goto L_0x0071
            com.oplus.aiunit.vision.o6c$e r0 = new com.oplus.aiunit.vision.o6c$e
            com.oplus.aiunit.vision.e6c r6 = r6.this$0
            r0.<init>(r6)
            com.oplus.aiunit.vision.fw4.b(r7, r0)
        L_0x0071:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o6c.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((o6c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
