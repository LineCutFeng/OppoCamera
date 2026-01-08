package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import com.oplus.gallery.mappage.MapViewFragment;
import com.oplus.gallery.mappage.R$id;
import com.oplus.gallery.mappage.R$string;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MapViewFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.mappage.MapViewFragment$initDataAndSetupMapView$1", f = "MapViewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMapViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapViewFragment.kt\ncom/oplus/gallery/mappage/MapViewFragment$initDataAndSetupMapView$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,727:1\n1#2:728\n*E\n"})
/* loaded from: classes9.dex */
public final class y8c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $savedInstanceState;
    int label;
    final /* synthetic */ MapViewFragment this$0;

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ MapViewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MapViewFragment mapViewFragment) {
            super(0);
            this.this$0 = mapViewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initData MediaSet is not LocationSet. Path = " + this.this$0.e0;
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $mapAgreed;
        final /* synthetic */ List<qlc> $mediaItemList;
        final /* synthetic */ Bundle $savedInstanceState;
        final /* synthetic */ MapViewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MapViewFragment mapViewFragment, Bundle bundle, List<qlc> list, boolean z) {
            super(0);
            this.this$0 = mapViewFragment;
            this.$savedInstanceState = bundle;
            this.$mediaItemList = list;
            this.$mapAgreed = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            qwb qwb;
            View inflate;
            IMapAbility.e eVar;
            String str;
            MapViewFragment mapViewFragment = this.this$0;
            Bundle bundle = this.$savedInstanceState;
            List<qlc> list = this.$mediaItemList;
            boolean z = this.$mapAgreed;
            int i = MapViewFragment.I0;
            mapViewFragment.getClass();
            List<qlc> list2 = list;
            boolean z2 = false;
            mapViewFragment.l0 = (list2 == null || list2.isEmpty()) || !z;
            StringBuilder sb = new StringBuilder("initView mediaItems ");
            COUIButton cOUIButton = null;
            sb.append(list != null ? Integer.valueOf(list.size()) : null);
            sb.append(", mapAgreed ");
            sb.append(z);
            sb.append(", isShowMapOnlyMode ");
            k3c.a(sb, mapViewFragment.l0, "MapViewFragment", null);
            FrameLayout frameLayout = mapViewFragment.F0;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            double[] dArr = new double[2];
            if (list != null && (list.isEmpty() ^ true)) {
                qlc qlc = list.get(0);
                Intrinsics.checkNotNull(qlc, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.LocalMediaItem");
                qwb = (qwb) qlc;
                qwb.B(dArr);
            } else {
                qwb = null;
            }
            String str2 = mapViewFragment.e0;
            if (str2 != null) {
                if (mapViewFragment.i0) {
                    eVar = new IMapAbility.e(IMapAbility.EntranceType.IMAGE_DETAIL_INNER, str2);
                } else if (mapViewFragment.j0) {
                    eVar = new IMapAbility.e(IMapAbility.EntranceType.MAP_PAGE_TIMELINE, str2);
                } else {
                    eVar = new IMapAbility.e(IMapAbility.EntranceType.MAP_PAGE_NORMAL, str2);
                }
                IMapAbility.f fVar = new IMapAbility.f(null, null, null, null);
                eVar.c = !mapViewFragment.l0;
                fVar.f14163a = new LatLng(dArr[0], dArr[1]);
                fVar.c = qwb;
                fVar.b = mapViewFragment.q0;
                if (mapViewFragment.i0) {
                    fVar.d = mapViewFragment.p0;
                }
                eVar.d = fVar;
                eVar.e = new c9c(mapViewFragment);
                eVar.g = mapViewFragment.v0;
                eVar.h = mapViewFragment.u0;
                eVar.j = LifecycleOwnerKt.getLifecycleScope(mapViewFragment);
                FrameLayout frameLayout2 = mapViewFragment.F0;
                if (frameLayout2 != null) {
                    IMapAbility iMapAbility = mapViewFragment.g0;
                    if (iMapAbility == null || (str = iMapAbility.S6(frameLayout2, bundle, eVar)) == null) {
                        str = "";
                    }
                    mapViewFragment.w0 = str;
                }
                StringBuilder sb2 = new StringBuilder("initView mapWrapperId ");
                sb2.append(mapViewFragment.w0);
                sb2.append(", mapConfig showMarker ");
                al2.b(sb2, eVar.c, "MapViewFragment", 3);
            }
            if (mapViewFragment.i0) {
                kg8.c("MapViewFragment", 3, d9c.INSTANCE);
                if (mapViewFragment.r0 != null && mapViewFragment.s0 == null) {
                    kg8.c("MapViewFragment", 3, e9c.INSTANCE);
                    ViewStub viewStub = mapViewFragment.r0;
                    if (!(viewStub == null || (inflate = viewStub.inflate()) == null)) {
                        cOUIButton = (COUIButton) inflate.findViewById(R$id.mode_switch);
                    }
                    mapViewFragment.s0 = cOUIButton;
                }
                COUIButton cOUIButton2 = mapViewFragment.s0;
                if (cOUIButton2 != null) {
                    cOUIButton2.setVisibility(0);
                    cOUIButton2.setOnClickListener(new fkk(mapViewFragment, 1));
                    ShadowUtils.setElevationToView(cOUIButton2, 1);
                    cOUIButton2.setRoundType(0);
                    cOUIButton2.setAnimEnable(true);
                    cOUIButton2.setAnimType(1);
                    IMapAbility iMapAbility2 = mapViewFragment.g0;
                    if (iMapAbility2 != null && iMapAbility2.J6(mapViewFragment.w0)) {
                        z2 = true;
                    }
                    cOUIButton2.setText(z2 ? R$string.show_nearby_photo : R$string.hide_nearby_photo);
                    int i2 = mapViewFragment.t0;
                    if (i2 != -1) {
                        zln.p(cOUIButton2, 0, 0, 0, i2, 7);
                        mapViewFragment.t0 = -1;
                    }
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y8c(MapViewFragment mapViewFragment, Bundle bundle, Continuation<? super y8c> continuation) {
        super(2, continuation);
        this.this$0 = mapViewFragment;
        this.$savedInstanceState = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new y8c(this.this$0, this.$savedInstanceState, continuation);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:35:0x009f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
        // Method dump skipped, instructions count: 226
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y8c.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((y8c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
