package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdVmAction;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AihdBean.kt */
/* loaded from: classes10.dex */
public final class ub0 {

    /* renamed from: a  reason: collision with root package name */
    public final AihdVmAction f10730a;

    public ub0(AihdVmAction aihdVmAction) {
        Intrinsics.checkNotNullParameter(aihdVmAction, TrackHelper.KEY_ACTION_NAME);
        this.f10730a = aihdVmAction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ub0) && this.f10730a == ((ub0) obj).f10730a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f10730a.hashCode();
    }

    public final String toString() {
        return "AihdVmBean(action=" + this.f10730a + ')';
    }
}
