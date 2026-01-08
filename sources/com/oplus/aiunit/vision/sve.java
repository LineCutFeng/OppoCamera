package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.a3a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PermissionCheckBase.kt */
/* loaded from: classes8.dex */
public class sve {

    /* renamed from: a  reason: collision with root package name */
    public final vn0<Bundle> f10100a = new vn0<>(new Bundle());
    public boolean b;
    public wn0<Bundle> c;

    /* compiled from: PermissionCheckBase.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ sve this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(sve sve) {
            super(0);
            this.this$0 = sve;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "finishChain, isChainFinished:" + this.this$0.b;
        }
    }

    public sve(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        kg8.i("PermissionCheckBase", new a(this), 2);
        if (!this.b) {
            wn0<Bundle> wn0 = this.c;
            if (wn0 != null) {
                a3a.a<Bundle> aVar = wn0.b;
                if (aVar != null) {
                    aVar.destroy();
                }
                wn0.b = null;
            }
            vn0<Bundle> vn0 = this.f10100a;
            y2a y2a = vn0.c;
            if (y2a != null) {
                y2a.dismiss();
            }
            vn0.c = null;
            this.b = true;
        }
    }
}
