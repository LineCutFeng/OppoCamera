package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.coloros.gallery3d.app.manager.AppModule;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: AppModule.kt */
/* loaded from: classes5.dex */
public final class l41 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AppModule this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l41(AppModule appModule) {
        super(0);
        this.this$0 = appModule;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        int i = 0;
        ogj.t(this.this$0.f15340a, false);
        String f = fo7.f("ro.oplus.display.rc.size", "0");
        if (!TextUtils.isEmpty(f)) {
            Intrinsics.checkNotNull(f);
            List list = StringsKt__StringsKt.split$default(f, new String[]{","}, false, 0, 6, (Object) null);
            if (!list.isEmpty()) {
                try {
                    ogj.e = Float.parseFloat((String) list.get(0));
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        float parseFloat = Float.parseFloat((String) obj);
                        if (parseFloat < ogj.e) {
                            ogj.e = parseFloat;
                        }
                        i = i2;
                    }
                } catch (Throwable th) {
                    kg8.l("ScreenUtils", 3, "getRoundCornerRadius throwable:", th);
                }
            }
        }
    }
}
