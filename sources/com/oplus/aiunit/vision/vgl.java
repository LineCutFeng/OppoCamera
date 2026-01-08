package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.supertext.core.data.LinkType;

/* compiled from: SuperLinkBean.java */
/* loaded from: classes5.dex */
public final class vgl {

    /* renamed from: a  reason: collision with root package name */
    public LinkType f11256a = LinkType.None;
    public int b = -1;
    public int c = -1;
    public String d = "";

    @NonNull
    public final String toString() {
        return "linkType = " + this.f11256a + ", text = " + this.d + ", start = " + this.b + ", end = " + this.c;
    }
}
