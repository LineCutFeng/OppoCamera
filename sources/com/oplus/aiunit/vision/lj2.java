package com.oplus.aiunit.vision;

import com.coui.appcompat.bottomfloatingtoolbar.COUIBottomFloatingToolbarAction;
import com.oplus.tbl.exoplayer2.metadata.mp4.SlowMotionData;
import java.util.Comparator;
import java.util.Map;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class lj2 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6794a;

    public /* synthetic */ lj2(int i) {
        this.f6794a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f6794a) {
            case 0:
                return COUIBottomFloatingToolbarAction.Builder.lambda$sortByValue$0((Map.Entry) obj, (Map.Entry) obj2);
            default:
                return SlowMotionData.Segment.b((SlowMotionData.Segment) obj, (SlowMotionData.Segment) obj2);
        }
    }
}
