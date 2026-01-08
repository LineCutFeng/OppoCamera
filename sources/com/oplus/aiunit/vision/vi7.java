package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.si7;
import com.oplus.gallery.pictureeditorpage.app.blur.BlurView;
import com.oplus.vfxsdk.magicediteffect.VFXTextureView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class vi7 implements n2l.a, haa, VFXTextureView.d, BlurView.a, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11274a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vi7(Object obj, int i) {
        this.f11274a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        int i = this.f11274a;
        Object obj = this.b;
        switch (i) {
            case 0:
                si7.e.invoke$lambda$3((si7) obj);
                return;
            default:
                hu4 hu4 = (hu4) obj;
                Intrinsics.checkNotNullParameter(hu4, "this$0");
                new a7l.a((Object) hu4.e, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                return;
        }
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.p1.invoke$lambda$0((jle) this.b);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return ((Exception) this.b).toString();
    }
}
