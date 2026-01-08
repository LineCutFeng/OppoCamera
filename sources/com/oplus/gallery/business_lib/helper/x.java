package com.oplus.gallery.business_lib.helper;

import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.nrj;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class x extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
    final /* synthetic */ List<fue> $list;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $resultCode;
        final /* synthetic */ Map<String, Object> $resultMap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Map<String, ? extends Object> map) {
            super(0);
            this.$resultCode = str;
            this.$resultMap = map;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "movePersonAlbum complete: resultCode: " + this.$resultCode + ", resultMap: " + this.$resultMap;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x(BottomMenuHelper bottomMenuHelper, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper, List<fue> list) {
        super(2);
        this.this$0 = bottomMenuHelper;
        this.$callbackWrapper = lifecycleCallbackWrapper;
        this.$list = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        nrj nrj;
        Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
        kg8.c("BottomMenuHelper", 3, new a(str, map));
        this.this$0.U();
        WeakReference<nrj> weakReference = this.this$0.b;
        if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
            nrj.exitSelectionMode();
        }
        BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
        if (lifecycleCallbackWrapper != null) {
            lifecycleCallbackWrapper.b(this.$list, 2);
        }
        if (Intrinsics.areEqual(str, "result_failed")) {
            kim.g(R$string.base_free_failed_desp);
        }
    }
}
