package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.DialogInterface;
import android.os.Bundle;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.mwe;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class jwe implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6076a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jwe(Object obj, int i) {
        this.f6076a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f6076a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                mwe.a aVar = (mwe.a) obj;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            case 1:
                ai5 ai5 = (ai5) obj;
                Intrinsics.checkNotNullParameter(ai5, "this$0");
                dialogInterface.dismiss();
                d3a<ai5> d3a = ai5.j;
                if (d3a != null) {
                    d3a.a(ai5);
                    return;
                }
                return;
            default:
                Activity activity = (Activity) obj;
                do3 do3 = do3.f3355a;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                do3.f3355a.getClass();
                Bundle bundle = new Bundle();
                bundle.putBoolean("hasAuthUseNetPermission", true);
                bundle.putString("media-from", p7b.g(activity.getIntent(), "media-from"));
                pkh pkh = new pkh("router://app/main_activity");
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean((String) v28.b.getValue(), true);
                ActivityOptions makeBasic = ActivityOptions.makeBasic();
                Intrinsics.checkNotNullExpressionValue(makeBasic, "makeBasic(...)");
                new a7l.a((Object) activity, bundle, pkh, (Integer) null, v28.c(makeBasic, bundle2), false, false, (Function1) go3.INSTANCE, 232).a();
                return;
        }
    }
}
