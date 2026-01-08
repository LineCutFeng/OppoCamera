package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.Display;
import androidx.core.hardware.display.DisplayManagerCompat;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DisplayFoldModeManagerImpl.kt */
@SourceDebugExtension({"SMAP\nDisplayFoldModeManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisplayFoldModeManagerImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/display/DisplayFoldModeManagerImpl$secondaryDisplay$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n3792#2:159\n4307#2,2:160\n288#3,2:162\n*S KotlinDebug\n*F\n+ 1 DisplayFoldModeManagerImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/display/DisplayFoldModeManagerImpl$secondaryDisplay$2\n*L\n66#1:159\n66#1:160,2\n67#1:162,2\n*E\n"})
/* loaded from: classes9.dex */
public final class am5 extends Lambda implements Function0<Display> {
    final /* synthetic */ Context $context;
    final /* synthetic */ vl5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public am5(vl5 vl5, Context context) {
        super(0);
        this.this$0 = vl5;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Display invoke() {
        Object obj = null;
        if (!((Boolean) this.this$0.f11314a.getValue()).booleanValue()) {
            return null;
        }
        Display[] displays = DisplayManagerCompat.getInstance(this.$context).getDisplays("android.hardware.display.category.ALL_INCLUDING_DISABLED");
        Intrinsics.checkNotNullExpressionValue(displays, "getDisplays(...)");
        vl5 vl5 = this.this$0;
        ArrayList arrayList = new ArrayList();
        for (Display display : displays) {
            String name = display.getName();
            Display display2 = (Display) vl5.g.getValue();
            if (Intrinsics.areEqual(name, display2 != null ? display2.getName() : null)) {
                arrayList.add(display);
            }
        }
        vl5 vl52 = this.this$0;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Display display3 = (Display) next;
            Display display4 = (Display) vl52.g.getValue();
            if (!(display4 != null && display3.getDisplayId() == display4.getDisplayId())) {
                obj = next;
                break;
            }
        }
        return (Display) obj;
    }
}
