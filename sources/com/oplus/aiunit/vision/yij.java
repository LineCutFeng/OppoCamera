package com.oplus.aiunit.vision;

import android.content.UriMatcher;
import kotlin.jvm.JvmField;

/* compiled from: SearchConst.kt */
/* loaded from: classes9.dex */
public final class yij {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static final int f12569a = fo7.j("debug.search.mode", 0);
    @JvmField
    public static final boolean b = fo7.h("debug.search.multimodal", true);
    @JvmField
    public static final boolean c = fo7.h("debug.search.index", true);
    @JvmField
    public static final boolean d = fo7.h("debug.search.labelgraph", true);
    @JvmField
    public static final boolean e = fo7.h("debug.search.ocrembedding", true);
    @JvmField
    public static final boolean f = fo7.h("debug.search.caption", true);
    @JvmField
    public static final UriMatcher g = new UriMatcher(-1);

    static {
        fo7.h("debug.single.keyword.multimodal", false);
    }
}
