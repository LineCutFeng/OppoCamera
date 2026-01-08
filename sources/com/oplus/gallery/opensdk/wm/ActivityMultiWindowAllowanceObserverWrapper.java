package com.oplus.gallery.opensdk.wm;

import androidx.annotation.Keep;
import com.itgsa.opensdk.wm.ActivityMultiWindowAllowance;
import com.itgsa.opensdk.wm.ActivityMultiWindowAllowanceObserver;
import com.oplus.aiunit.vision.vt;
import com.oplus.gallery.opensdk.wm.ActivityMultiWindowAllowanceObserverWrapper$observer$2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: ActivityMultiWindowAllowanceObserverWrapper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/opensdk/wm/ActivityMultiWindowAllowanceObserverWrapper;", "", "Lcom/oplus/aiunit/vision/vt;", "allowance", "", "onMultiWindowAllowanceChangedWrapper", "Lcom/itgsa/opensdk/wm/ActivityMultiWindowAllowanceObserver;", "observer$delegate", "Lkotlin/Lazy;", "getObserver", "()Lcom/itgsa/opensdk/wm/ActivityMultiWindowAllowanceObserver;", "observer", "<init>", "()V", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class ActivityMultiWindowAllowanceObserverWrapper {
    private final Lazy observer$delegate = LazyKt.lazy(new Function0<ActivityMultiWindowAllowanceObserverWrapper$observer$2.AnonymousClass1>(this) { // from class: com.oplus.gallery.opensdk.wm.ActivityMultiWindowAllowanceObserverWrapper$observer$2
        final /* synthetic */ ActivityMultiWindowAllowanceObserverWrapper this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final ActivityMultiWindowAllowanceObserverWrapper activityMultiWindowAllowanceObserverWrapper = this.this$0;
            return new ActivityMultiWindowAllowanceObserver() { // from class: com.oplus.gallery.opensdk.wm.ActivityMultiWindowAllowanceObserverWrapper$observer$2.1
                public void onMultiWindowAllowanceChanged(ActivityMultiWindowAllowance activityMultiWindowAllowance) {
                    Unit unit;
                    if (activityMultiWindowAllowance != null) {
                        activityMultiWindowAllowanceObserverWrapper.onMultiWindowAllowanceChangedWrapper(new vt(activityMultiWindowAllowance.allowSelfSplitToSplitScreen, activityMultiWindowAllowance.allowSwitchToFullScreen, activityMultiWindowAllowance.allowSwitchToSplitScreen));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        activityMultiWindowAllowanceObserverWrapper.onMultiWindowAllowanceChangedWrapper(new vt(0));
                    }
                }
            };
        }
    });

    public final ActivityMultiWindowAllowanceObserver getObserver() {
        return (ActivityMultiWindowAllowanceObserver) this.observer$delegate.getValue();
    }

    @Keep
    public abstract void onMultiWindowAllowanceChangedWrapper(vt vtVar);
}
