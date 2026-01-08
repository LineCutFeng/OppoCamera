package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: PickedYearPresentation.kt */
@SourceDebugExtension({"SMAP\nPickedYearPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedYearPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/PickedYearPresentation$touchEventListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,372:1\n1#2:373\n766#3:374\n857#3,2:375\n*S KotlinDebug\n*F\n+ 1 PickedYearPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/PickedYearPresentation$touchEventListener$1\n*L\n119#1:374\n119#1:375,2\n*E\n"})
/* loaded from: classes10.dex */
public final class d7h implements TimelineView.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z6h f3145a;

    public d7h(z6h z6h) {
        this.f3145a = z6h;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.h
    public final void onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        z6h z6h = this.f3145a;
        if (z6h.h) {
            if (motionEvent.getAction() == 0 && motionEvent.getPointerCount() == 1) {
                z6h.a0 = null;
                IntRange C = ((q6h) z6h.i()).C(((Number) BaseLayouter.s(z6h.i(), (int) motionEvent.getX(), (int) motionEvent.getY(), null, false, false, 60).component1()).intValue());
                ArrayList arrayList = z6h.U().d;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int first = C.getFirst();
                    int last = C.getLast();
                    int i = ((mbb) next).h.f8096a;
                    if (first > i || i > last) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        arrayList2.add(next);
                    }
                }
                z6h.a0 = new xs7(new inn(z6h.o(), arrayList2), 0);
            }
            if (motionEvent.getPointerCount() != 1) {
                xs7 xs7 = z6h.a0;
                if (xs7 != null) {
                    xs7.a(false);
                    return;
                }
                return;
            }
            xs7 xs72 = z6h.a0;
            if (xs72 != null) {
                bt7.c(xs72, motionEvent);
            }
        }
    }
}
