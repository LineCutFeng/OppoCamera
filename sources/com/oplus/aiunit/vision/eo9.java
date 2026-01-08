package com.oplus.aiunit.vision;

import android.view.Display;
import androidx.core.hardware.display.DisplayManagerCompat;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HardwareDisplayImpl.kt */
@SourceDebugExtension({"SMAP\nHardwareDisplayImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HardwareDisplayImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/display/HardwareDisplayImpl$secondaryDisplay$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n3792#2:120\n4307#2,2:121\n288#3,2:123\n*S KotlinDebug\n*F\n+ 1 HardwareDisplayImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/display/HardwareDisplayImpl$secondaryDisplay$2\n*L\n81#1:120\n81#1:121,2\n82#1:123,2\n*E\n"})
/* loaded from: classes9.dex */
public final class eo9 extends Lambda implements Function0<Display> {
    final /* synthetic */ xn9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eo9(xn9 xn9) {
        super(0);
        this.this$0 = xn9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Display invoke() {
        boolean z;
        Object obj = null;
        if (!((Boolean) this.this$0.d.getValue()).booleanValue()) {
            return null;
        }
        Display g = this.this$0.g();
        String name = g != null ? g.getName() : null;
        Display g2 = this.this$0.g();
        Integer valueOf = g2 != null ? Integer.valueOf(g2.getDisplayId()) : null;
        Display[] displays = DisplayManagerCompat.getInstance(this.this$0.f12198a).getDisplays("android.hardware.display.category.ALL_INCLUDING_DISABLED");
        Intrinsics.checkNotNullExpressionValue(displays, "getDisplays(...)");
        ArrayList arrayList = new ArrayList();
        for (Display display : displays) {
            if (Intrinsics.areEqual(display.getName(), name)) {
                arrayList.add(display);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int displayId = ((Display) next).getDisplayId();
            if (valueOf != null && displayId == valueOf.intValue()) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                obj = next;
                break;
            }
        }
        return (Display) obj;
    }
}
