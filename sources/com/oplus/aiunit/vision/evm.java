package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.evm;
import com.oplus.aiunit.vision.lkd;

/* compiled from: TransitionOptions.java */
/* loaded from: classes5.dex */
public abstract class evm<CHILD extends evm<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public final lkd.a f3866a = lkd.f6814a;

    /* renamed from: a */
    public final CHILD clone() {
        try {
            return (CHILD) ((evm) super.clone());
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj instanceof evm) {
            return l9n.b(this.f3866a, ((evm) obj).f3866a);
        }
        return false;
    }

    @Override // java.lang.Object
    public int hashCode() {
        lkd.a aVar = this.f3866a;
        if (aVar != null) {
            return aVar.hashCode();
        }
        return 0;
    }
}
