package com.oplus.aiunit.vision;

/* compiled from: EventBus.kt */
/* loaded from: classes8.dex */
public final class pa7 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8405a;

    public pa7(boolean z) {
        this.f8405a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof pa7) && this.f8405a == ((pa7) obj).f8405a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8405a);
    }

    public final String toString() {
        return lg2.c(new StringBuilder("EnterGalleryEvent(firstEnterGallery="), this.f8405a, ')');
    }
}
