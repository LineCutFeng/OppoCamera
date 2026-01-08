package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.supertext.a;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class khl extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<cq1> $imageList;
    final /* synthetic */ a this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.cq1> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public khl(a aVar, List<? extends cq1> list) {
        super(0);
        this.this$0 = aVar;
        this.$imageList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        if (this.this$0.d == null) {
            return null;
        }
        List<cq1> list = this.$imageList;
        Intrinsics.checkNotNullParameter(list, "imageList");
        sud sud = sud.f10084a;
        Intrinsics.checkNotNullParameter(list, "imageList");
        if (list.isEmpty()) {
            kg8.K("OcrPagesDBHelper", "updateImageListInvalid, imageList is empty!", null);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            new rud(list).a();
            wy5.a(currentTimeMillis, new StringBuilder("updateImageListInvalid, const time = "), "ms", "OcrPagesDBHelper", null);
        }
        return Unit.INSTANCE;
    }
}
