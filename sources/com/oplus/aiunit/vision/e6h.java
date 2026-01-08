package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickedMonthPresentation.kt */
@SourceDebugExtension({"SMAP\nPickedMonthPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedMonthPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/PickedMonthPresentation$touchEventListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,167:1\n1#2:168\n288#3,2:169\n*S KotlinDebug\n*F\n+ 1 PickedMonthPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/PickedMonthPresentation$touchEventListener$1\n*L\n74#1:169,2\n*E\n"})
/* loaded from: classes10.dex */
public final class e6h implements TimelineView.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f6h f3566a;

    public e6h(f6h f6h) {
        this.f3566a = f6h;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.h
    public final void onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        f6h f6h = this.f3566a;
        if (f6h.h) {
            if (motionEvent.getAction() == 0 && motionEvent.getPointerCount() == 1) {
                Object obj = null;
                f6h.U = null;
                int intValue = ((Number) BaseLayouter.s(f6h.i(), (int) motionEvent.getX(), (int) motionEvent.getY(), null, false, false, 60).component2()).intValue();
                Iterator it = f6h.U().d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((mbb) next).h.f8096a == intValue) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        obj = next;
                        break;
                    }
                }
                mbb mbb = (mbb) obj;
                if (mbb != null) {
                    f6h.U = new xs7(new inn(f6h.o(), CollectionsKt.listOf(mbb)), 0);
                }
            }
            if (motionEvent.getPointerCount() != 1) {
                xs7 xs7 = f6h.U;
                if (xs7 != null) {
                    xs7.a(false);
                    return;
                }
                return;
            }
            xs7 xs72 = f6h.U;
            if (xs72 != null) {
                bt7.c(xs72, motionEvent);
            }
        }
    }
}
