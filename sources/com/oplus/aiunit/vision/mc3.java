package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ClipBoundViewPosture.kt */
@SourceDebugExtension({"SMAP\nClipBoundViewPosture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipBoundViewPosture.kt\ncom/oplus/gallery/foundation/ui/wrapper/ClipBoundViewPosture\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 ClipBoundViewPosture.kt\ncom/oplus/gallery/foundation/ui/wrapper/ClipBoundViewPosture\n*L\n182#1:191,2\n*E\n"})
/* loaded from: classes9.dex */
public final class mc3 implements yia {

    /* renamed from: a  reason: collision with root package name */
    public final View f7114a;
    public long e;
    public final CopyOnWriteArrayList<ypa> b = new CopyOnWriteArrayList<>();
    public final Rect c = new Rect();
    public final Rect d = new Rect();
    public Size f = new Size(0, 0);

    public mc3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f7114a = view;
    }

    @Override // com.oplus.aiunit.vision.yia
    public final void a(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.f7114a.getLocalVisibleRect(rect);
        Rect rect2 = this.c;
        int i = rect2.left;
        int i2 = rect.left;
        int i3 = rect2.top;
        int i4 = rect.top;
        rect.set(i + i2, i3 + i4, rect2.right + i2, rect2.bottom + i4);
    }

    @Override // com.oplus.aiunit.vision.yia
    public final void b(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "location");
        this.f7114a.getLocationInWindow(iArr);
    }

    public final void c(ypa ypa) {
        Intrinsics.checkNotNullParameter(ypa, "listener");
        if (!this.b.addIfAbsent(ypa)) {
            kg8.o("ClipBoundViewPosture", "Failed when add listener.", null);
        }
    }

    public final void d(xgc xgc) {
        if (xgc == null) {
            xgc = xgc.c();
        }
        xgc.n0();
        Rect rect = this.d;
        int width = rect.width();
        int height = rect.height();
        Rect rect2 = this.c;
        float width2 = ((float) rect2.width()) / ((float) width);
        float height2 = ((float) rect2.height()) / ((float) height);
        xgc.X(((float) rect2.left) - (((float) rect.left) * width2), ((float) rect2.top) - (((float) rect.top) * height2));
        xgc.s(width2, height2);
        Intrinsics.checkNotNull(xgc);
    }
}
