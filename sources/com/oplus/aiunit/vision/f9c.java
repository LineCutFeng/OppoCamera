package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.gallery.mappage.MapToolbar;
import com.oplus.gallery.mappage.MapViewFragment;
import com.oplus.gallery.mappage.R$id;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MapViewFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.mappage.MapViewFragment$trigerCheckUpdateMapViewPadding$1", f = "MapViewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class f9c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ MapViewFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f9c(MapViewFragment mapViewFragment, Context context, Continuation<? super f9c> continuation) {
        super(2, continuation);
        this.this$0 = mapViewFragment;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f9c(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MapViewFragment mapViewFragment = this.this$0;
            Context context = this.$context;
            if (((Boolean) mapViewFragment.y0.getValue()).booleanValue()) {
                kg8.b("MapViewFragment", 3, "checkNeedUpdateMapViewPadding isDomestic return false");
                z = false;
            } else {
                boolean g = voe.g(context, "com.google.android.gms");
                u4c.a("checkNeedUpdateMapViewPadding isGmsEnable ", g, "MapViewFragment", 3);
                z = !g;
            }
            MapViewFragment mapViewFragment2 = this.this$0;
            MapToolbar mapToolbar = (MapToolbar) mapViewFragment2.C0.getValue();
            if (mapToolbar != null) {
                mapToolbar.post(new Runnable(z, mapViewFragment2) { // from class: com.oplus.aiunit.vision.w8c
                    public final /* synthetic */ boolean b;
                    public final /* synthetic */ MapViewFragment c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout frameLayout;
                        int i = MapViewFragment.I0;
                        MapToolbar mapToolbar2 = MapToolbar.this;
                        Intrinsics.checkNotNullParameter(mapToolbar2, "$it");
                        MapViewFragment mapViewFragment3 = this.c;
                        Intrinsics.checkNotNullParameter(mapViewFragment3, "this$0");
                        int height = mapToolbar2.getHeight();
                        StringBuilder sb = new StringBuilder("processUpdateMapViewPadding ");
                        sb.append(height);
                        sb.append(", needPadding ");
                        boolean z2 = this.b;
                        sb.append(z2);
                        kg8.b("MapViewFragment", 3, sb.toString());
                        View view = mapViewFragment3.getView();
                        if (view != null) {
                            frameLayout = (FrameLayout) view.findViewById(R$id.mapContainer);
                        } else {
                            frameLayout = null;
                        }
                        if (z2) {
                            if (frameLayout != null) {
                                frameLayout.setPadding(0, height, 0, 0);
                            }
                        } else if (frameLayout != null) {
                            frameLayout.setPadding(0, 0, 0, 0);
                        }
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((f9c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
