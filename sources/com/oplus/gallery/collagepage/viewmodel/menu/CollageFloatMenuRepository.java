package com.oplus.gallery.collagepage.viewmodel.menu;

import android.content.res.Resources;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.hih;
import com.oplus.aiunit.vision.na4;
import com.oplus.aiunit.vision.oa4;
import com.oplus.gallery.collagepage.R$drawable;
import com.oplus.gallery.collagepage.R$string;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollageFloatMenuRepository.kt */
@SourceDebugExtension({"SMAP\nCollageFloatMenuRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageFloatMenuRepository.kt\ncom/oplus/gallery/collagepage/viewmodel/menu/CollageFloatMenuRepository\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,120:1\n53#2:121\n55#2:125\n50#3:122\n55#3:124\n107#4:123\n1549#5:126\n1620#5,3:127\n*S KotlinDebug\n*F\n+ 1 CollageFloatMenuRepository.kt\ncom/oplus/gallery/collagepage/viewmodel/menu/CollageFloatMenuRepository\n*L\n47#1:121\n47#1:125\n47#1:122\n47#1:124\n47#1:123\n86#1:126\n86#1:127,3\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageFloatMenuRepository {

    /* renamed from: a  reason: collision with root package name */
    public final MutableStateFlow<na4> f13886a;
    public final StateFlow<List<oa4>> b;
    public final Map<CollageFloatMenuType, hih> c;
    public final List<oa4> d;

    public CollageFloatMenuRepository(CoroutineScope coroutineScope, Resources resources) {
        int i;
        Intrinsics.checkNotNullParameter(coroutineScope, "repositoryScope");
        Intrinsics.checkNotNullParameter(resources, "resources");
        MutableStateFlow<na4> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.f13886a = MutableStateFlow;
        this.b = FlowKt.stateIn(new Flow<List<? extends oa4>>(MutableStateFlow, this) { // from class: com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatMenuRepository$special$$inlined$map$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Flow f13887a;
            public final /* synthetic */ CollageFloatMenuRepository b;

            {
                this.f13887a = r1;
                this.b = r2;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(final FlowCollector<? super List<? extends oa4>> flowCollector, Continuation continuation) {
                final CollageFloatMenuRepository collageFloatMenuRepository = this.b;
                Object collect = this.f13887a.collect(new FlowCollector() { // from class: com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatMenuRepository$special$$inlined$map$1.2
                    /* JADX WARNING: Code restructure failed: missing block: B:140:0x03f7, code lost:
                        if (r1 == null) goto L_0x03fe;
                     */
                    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
                    /* JADX WARNING: Removed duplicated region for block: B:125:0x035c  */
                    /* JADX WARNING: Removed duplicated region for block: B:126:0x036b  */
                    /* JADX WARNING: Removed duplicated region for block: B:127:0x036d  */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036  */
                    /* JADX WARNING: Removed duplicated region for block: B:73:0x0235  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final java.lang.Object emit(java.lang.Object r33, kotlin.coroutines.Continuation r34) {
                        /*
                        // Method dump skipped, instructions count: 1047
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatMenuRepository$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }, continuation);
                if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return collect;
                }
                return Unit.INSTANCE;
            }
        }, coroutineScope, SharingStarted.Companion.getLazily(), CollectionsKt.emptyList());
        CollageFloatMenuType collageFloatMenuType = CollageFloatMenuType.POP_OUT;
        this.c = MapsKt.mapOf(TuplesKt.to(collageFloatMenuType, new hih(resources)));
        oa4[] oa4Arr = new oa4[2];
        if (bq4.e("feature_is_support_hassel_device", false, 6)) {
            i = R$drawable.collage_float_action_popout_selector_hassel;
        } else {
            i = R$drawable.collage_float_action_popout_selector;
        }
        oa4Arr[0] = new oa4(i, R$string.collage_float_action_asset_bounds_breaking_text, collageFloatMenuType);
        oa4Arr[1] = new oa4(R$drawable.collage_float_action_replace_picture_icon, R$string.collage_operating_layer_replace_photo, CollageFloatMenuType.REPLACE_PICTURE);
        this.d = CollectionsKt.listOf((Object[]) oa4Arr);
    }
}
