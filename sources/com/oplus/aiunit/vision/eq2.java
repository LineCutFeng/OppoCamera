package com.oplus.aiunit.vision;

import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: CShotPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class eq2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ wp2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eq2(wp2 wp2) {
        super(1);
        this.this$0 = wp2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        uvd uvd = this.this$0.c.A;
        Intrinsics.checkNotNull(num);
        if (((vbb) uvd.b(num.intValue())) != null) {
            wp2 wp2 = this.this$0;
            if (!((Boolean) wp2.h.getValue()).booleanValue()) {
                kg8.c("CShotPageManagementViewModel", 5, aq2.INSTANCE);
            } else {
                CShotViewModel cShotViewModel = wp2.c;
                Integer value = cShotViewModel.x.getValue();
                PhotoItemViewData.ContentQuality contentQuality = null;
                if (value == null) {
                    kg8.s("CShotPageManagementViewModel", 3, null, cq2.INSTANCE, 4);
                } else {
                    int intValue = value.intValue();
                    Integer value2 = cShotViewModel.x.getValue();
                    if (value2 == null) {
                        value2 = -1;
                    }
                    vbb vbb = (vbb) cShotViewModel.A.b(value2.intValue());
                    PhotoItemViewData e = vbb != null ? wp2.e(vbb) : null;
                    ArrayList<Integer> arrayList = new ArrayList<>();
                    Integer valueOf = e != null ? Integer.valueOf(e.d) : null;
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    booleanRef.element = true;
                    if (e != null) {
                        contentQuality = e.a();
                    }
                    if (contentQuality != PhotoItemViewData.ContentQuality.HIGH) {
                        booleanRef.element = false;
                    }
                    wp2.a(intValue - 1, arrayList);
                    wp2.a(intValue + 1, arrayList);
                    Job unused = BuildersKt__Builders_commonKt.launch$default(wp2.d, null, null, new bq2(wp2, arrayList, valueOf, booleanRef, System.currentTimeMillis(), null), 3, null);
                }
            }
        }
        qlc invoke = this.this$0.e.invoke(num);
        if (invoke != null) {
            wp2 wp22 = this.this$0;
            if (invoke.y() != 0 && invoke.R() != 0) {
                float b = vlc.b(invoke);
                if (!Intrinsics.areEqual(wp22.j.getValue(), b)) {
                    wp22.j.postValue(Float.valueOf(b));
                }
            }
        }
    }
}
