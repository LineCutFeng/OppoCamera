package com.oplus.aiunit.vision;

/* compiled from: HDRVideoTransformHelper.java */
/* loaded from: classes8.dex */
public final class xl9 {

    /* renamed from: a  reason: collision with root package name */
    public static final Boolean f12172a = Boolean.TRUE;

    public static boolean a() {
        if (!tcd.a("pref_video_auto_convert_key", f12172a.booleanValue()) || !ps7.k()) {
            return false;
        }
        return true;
    }

    public static boolean b() {
        return tcd.a("pref_video_auto_convert_key", f12172a.booleanValue());
    }
}
