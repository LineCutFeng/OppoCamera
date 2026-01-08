package com.oplus.aiunit.vision;

import android.net.Uri;
import android.view.View;
import com.oplus.gallery.timelinepage.childview.TimelineEmptyView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class hbm implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimelineEmptyView f5009a;

    public /* synthetic */ hbm(TimelineEmptyView timelineEmptyView) {
        this.f5009a = timelineEmptyView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        TimelineEmptyView timelineEmptyView = this.f5009a;
        Uri uri = TimelineEmptyView.t;
        Intrinsics.checkNotNullParameter(timelineEmptyView, "this$0");
        kg8.c("TimelineEmptyView", 5, new TimelineEmptyView.a(i5, i6, i7, i8, i, i2, i3, i4, timelineEmptyView));
        int i9 = i3 - i;
        if (i7 - i5 != i9 || timelineEmptyView.o != i9) {
            timelineEmptyView.o = i9;
            timelineEmptyView.d(i9);
        }
    }
}
