package com.oplus.gallery.business_lib.helper;

import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class a0 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
    final /* synthetic */ List<fue> $pathList;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a0(BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper, List<fue> list, long j) {
        super(1);
        this.$callbackWrapper = lifecycleCallbackWrapper;
        this.$pathList = list;
        this.$time = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
        if (lifecycleCallbackWrapper != null) {
            lifecycleCallbackWrapper.b(this.$pathList, i);
        }
        StringBuilder sb = new StringBuilder("recycle action complete, time: ");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - j);
        sb.append(", state: ");
        sb.append(i);
        sb.append(", deleteSize: ");
        sb.append(this.$pathList.size());
        kg8.b("BottomMenuHelper", 3, sb.toString());
    }
}
