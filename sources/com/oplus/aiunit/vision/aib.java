package com.oplus.aiunit.vision;

import kotlin.jvm.JvmField;

/* compiled from: LabelEntry.kt */
/* loaded from: classes8.dex */
public final class aib {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public int f1944a;
    @JvmField
    public String b;
    @JvmField
    public String c;
    @JvmField
    public tw4 d;
    @JvmField
    public int e;

    public final String toString() {
        StringBuilder sb = new StringBuilder("LabelEntry{mSceneId=");
        sb.append(this.f1944a);
        sb.append(", mLabelKey='");
        sb.append(this.b);
        sb.append("', mLabelName='");
        sb.append(this.c);
        sb.append("', mCoverMediaEntry=");
        sb.append(this.d);
        sb.append(", mCount=");
        return kj1.a(sb, this.e, '}');
    }
}
