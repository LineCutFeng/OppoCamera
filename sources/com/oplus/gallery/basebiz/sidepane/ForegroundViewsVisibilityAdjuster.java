package com.oplus.gallery.basebiz.sidepane;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.jem;
import com.oplus.aiunit.vision.kem;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kma;
import com.oplus.aiunit.vision.u48;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ISidePaneWithViewStateAdjust.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/basebiz/sidepane/ForegroundViewsVisibilityAdjuster;", "Lcom/oplus/gallery/basebiz/sidepane/ISidePaneWithViewStateAdjust;", "Lcom/oplus/aiunit/vision/kma;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nISidePaneWithViewStateAdjust.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ISidePaneWithViewStateAdjust.kt\ncom/oplus/gallery/basebiz/sidepane/ForegroundViewsVisibilityAdjuster\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,359:1\n215#2,2:360\n215#2,2:362\n215#2,2:364\n*S KotlinDebug\n*F\n+ 1 ISidePaneWithViewStateAdjust.kt\ncom/oplus/gallery/basebiz/sidepane/ForegroundViewsVisibilityAdjuster\n*L\n305#1:360,2\n315#1:362,2\n338#1:364,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ForegroundViewsVisibilityAdjuster implements ISidePaneWithViewStateAdjust, kma {

    /* renamed from: a  reason: collision with root package name */
    public final LifecycleOwner f13470a;
    public final fma b;
    public final Function0<Long> c;
    public final Function1<? super View, Boolean> d;
    public boolean g;
    public View h;
    public final String e = "ForegroundViewsVisibilityAdjuster#".concat("TimelineTabFragment");
    public final LinkedHashMap f = new LinkedHashMap();
    public final Lazy i = LazyKt.lazy(new u48(this));

    public ForegroundViewsVisibilityAdjuster(TimelineTabFragment timelineTabFragment, fma fma, jem jem, kem kem) {
        Intrinsics.checkNotNullParameter(timelineTabFragment, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fma, "sidePaneAccessor");
        Intrinsics.checkNotNullParameter(jem, "onGetEnableDelayTime");
        this.f13470a = timelineTabFragment;
        this.b = fma;
        this.c = jem;
        this.d = kem;
        timelineTabFragment.getLifecycle().addObserver(this);
        fma.b(this);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        boolean z;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        View view = this.h;
        if (view != null) {
            view.removeCallbacks((Runnable) this.i.getValue());
        }
        StringBuilder sb = new StringBuilder();
        boolean z2 = this.g;
        LinkedHashMap linkedHashMap = this.f;
        if (!z2) {
            sb.append("src:[");
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                View view2 = (View) entry.getKey();
                linkedHashMap.put(view2, Integer.valueOf(view2.getVisibility()));
                sb.append(view2.getClass().getSimpleName());
                sb.append(EventType.EventAssociationExtra.JOINT);
                sb.append(view2.getVisibility());
                sb.append(Constants.DataMigration.SPLIT_TAG);
            }
            sb.append("];");
        }
        LifecycleOwner lifecycleOwner = this.f13470a;
        if (lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && !this.g) {
            sb.append("set:[");
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                View view3 = (View) entry2.getKey();
                Function1<? super View, Boolean> function1 = this.d;
                if (function1 == null || !function1.invoke(view3).booleanValue()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    view3.setVisibility(8);
                    sb.append(view3.getClass().getSimpleName());
                    sb.append(":gone;");
                }
            }
            sb.append("]");
        }
        kg8.b(this.e, 3, "onSidePaneSlideStart size=" + linkedHashMap.size() + " isResumed=" + lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) + " isSliding=" + this.g + ' ' + ((Object) sb));
        this.g = true;
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        long longValue = this.c.invoke().longValue();
        if (longValue <= 0) {
            b();
            return;
        }
        View view = this.h;
        if (view != null) {
            view.postDelayed((Runnable) this.i.getValue(), longValue);
        }
    }

    public final void b() {
        StringBuilder sb = new StringBuilder();
        LinkedHashMap linkedHashMap = this.f;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            View view = (View) entry.getKey();
            Integer num = (Integer) entry.getValue();
            if (num != null) {
                view.setVisibility(num.intValue());
                sb.append(view.getClass().getSimpleName());
                sb.append(EventType.EventAssociationExtra.JOINT);
                sb.append(num.intValue());
                sb.append(Constants.DataMigration.SPLIT_TAG);
            }
        }
        kg8.e(this.e, "restore onEnd size=" + linkedHashMap.size() + ' ' + ((Object) sb), null);
        this.g = false;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        this.f13470a.getLifecycle().removeObserver(this);
        this.b.j(this);
        this.f.clear();
        this.h = null;
    }

    @Override // com.oplus.gallery.basebiz.sidepane.ISidePaneWithViewStateAdjust
    public final void v(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f.put(view, Integer.valueOf(view.getVisibility()));
        if (this.h == null) {
            this.h = view;
        }
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }
}
