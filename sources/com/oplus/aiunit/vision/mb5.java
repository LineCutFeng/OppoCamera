package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.olivesdk.view.SurfaceOliveVideoView;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class mb5 implements k1e {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7103a;
    public final cga b;
    public final ega c;

    public mb5(BaseActivity baseActivity, OLiveImageView oLiveImageView, SurfaceOliveVideoView surfaceOliveVideoView) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(oLiveImageView, "oliveImage");
        Intrinsics.checkNotNullParameter(surfaceOliveVideoView, "oliveVideo");
        this.f7103a = baseActivity;
        this.b = oLiveImageView;
        this.c = surfaceOliveVideoView;
    }

    @Override // com.oplus.aiunit.vision.k1e
    public final ega a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.k1e
    public final cga b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mb5)) {
            return false;
        }
        mb5 mb5 = (mb5) obj;
        if (Intrinsics.areEqual(this.f7103a, mb5.f7103a) && Intrinsics.areEqual(this.b, mb5.b) && Intrinsics.areEqual(this.c, mb5.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f7103a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DefaultOliveViewProvider(context=" + this.f7103a + ", oliveImage=" + this.b + ", oliveVideo=" + this.c + ')';
    }
}
