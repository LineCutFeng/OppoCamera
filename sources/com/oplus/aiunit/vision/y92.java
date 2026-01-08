package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class y92 extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function1<Integer, Unit> $actionCallback;
    final /* synthetic */ int $actionId;
    final /* synthetic */ boolean $isRecycleAlbum;
    final /* synthetic */ BottomMenuHelper this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y92(int i, BottomMenuHelper bottomMenuHelper, boolean z, Function1<? super Integer, Unit> function1) {
        super(2);
        this.$actionId = i;
        this.this$0 = bottomMenuHelper;
        this.$isRecycleAlbum = z;
        this.$actionCallback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        BaseActivity baseActivity;
        nrj nrj;
        Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
        StringBuilder sb = new StringBuilder("Action : ");
        y8b.a(sb, this.$actionId, " on complete: resultCode:", str, "resultMap:");
        sb.append(map);
        kg8.b("BottomMenuHelper", 3, sb.toString());
        WeakReference<nrj> weakReference = this.this$0.b;
        if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
            nrj.exitSelectionMode();
        }
        if (!this.$isRecycleAlbum) {
            this.this$0.U();
        }
        switch (this.$actionId) {
            case 10:
                WeakReference<BaseActivity> weakReference2 = this.this$0.f13559a;
                if (!(weakReference2 == null || (baseActivity = weakReference2.get()) == null)) {
                    Function1<Integer, Unit> function1 = this.$actionCallback;
                    Object obj = map != null ? map.get("result") : null;
                    if (!(Intrinsics.areEqual(obj, (Object) 3) ? true : Intrinsics.areEqual(obj, (Object) 4))) {
                        if (!(Intrinsics.areEqual(obj, (Object) 5) ? true : Intrinsics.areEqual(obj, (Object) 6))) {
                            if (Intrinsics.areEqual(obj, (Object) 1) && function1 != null) {
                                function1.invoke(0);
                                break;
                            }
                        } else {
                            if (function1 != null) {
                                function1.invoke(4);
                            }
                            wcl.c(baseActivity, OplusEnvironment.StorageType.PHONE_STORAGE, StorageLimitHelper.State.BROKEN, 0);
                            break;
                        }
                    } else {
                        if (function1 != null) {
                            function1.invoke(4);
                        }
                        wcl.c(baseActivity, OplusEnvironment.StorageType.PHONE_STORAGE, StorageLimitHelper.State.NO_SPACE, R$string.base_recyle_nospace);
                        break;
                    }
                }
                break;
            case 11:
            case 12:
                WeakReference<BaseActivity> weakReference3 = this.this$0.f13559a;
                if (!(weakReference3 == null || weakReference3.get() == null)) {
                    int i = this.$actionId;
                    BottomMenuHelper bottomMenuHelper = this.this$0;
                    Function1<Integer, Unit> function12 = this.$actionCallback;
                    if (!Intrinsics.areEqual(map != null ? map.get("result") : null, (Object) 1)) {
                        if (function12 != null) {
                            function12.invoke(4);
                            break;
                        }
                    } else {
                        if (i == 12) {
                            bottomMenuHelper.getClass();
                            Context context = zt4.f13129a;
                            if (context == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                context = null;
                            }
                            VibratorUtils.b(context);
                        }
                        if (function12 != null) {
                            function12.invoke(0);
                            break;
                        }
                    }
                }
                break;
        }
        Function1<Integer, Unit> function13 = this.$actionCallback;
        if (function13 != null) {
            function13.invoke(2);
        }
        this.this$0.f = null;
    }
}
