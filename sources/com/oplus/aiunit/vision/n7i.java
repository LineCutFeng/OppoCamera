package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;
import com.google.android.material.internal.ViewUtils;

/* compiled from: PropertyOptions.java */
/* loaded from: classes.dex */
public final class n7i extends vie {
    public int b = -1;

    public n7i() {
    }

    @Override // com.oplus.aiunit.vision.vie
    public final void a(int i) {
        if ((i & 256) > 0 && (i & 512) > 0) {
            throw new XMPException("IsStruct and IsArray options are mutually exclusive", 103);
        } else if ((i & 2) > 0 && (i & ViewUtils.EDGE_TO_EDGE_FLAGS) > 0) {
            throw new XMPException("Structs and arrays can't have \"value\" options", 103);
        }
    }

    @Override // com.oplus.aiunit.vision.vie
    public final int d() {
        return -1610604558;
    }

    public final boolean f() {
        return c(64);
    }

    public final boolean g() {
        return c(512);
    }

    public final boolean h() {
        return c(4096);
    }

    public final boolean i() {
        if ((this.f11278a & ViewUtils.EDGE_TO_EDGE_FLAGS) > 0) {
            return true;
        }
        return false;
    }

    public final void j(boolean z) {
        e(256, z);
    }

    public n7i(int i) {
        super(i);
    }
}
