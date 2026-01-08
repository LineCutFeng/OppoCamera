package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.R$dimen;

/* compiled from: ClipViewFactory.java */
/* loaded from: classes11.dex */
public final class wc3 {

    /* renamed from: a  reason: collision with root package name */
    public static final int f11638a = R$dimen.videoeditor_track_video_clip_height;
    public static final int b = R$dimen.videoeditor_track_effect_clip_height;
    public static final int c = R$dimen.videoeditor_track_space;

    public static int a(boolean z) {
        int i;
        if (z) {
            i = f11638a;
        } else {
            i = b;
        }
        return zt4.f13129a.getResources().getDimensionPixelSize(i);
    }

    public static int b() {
        return zt4.f13129a.getResources().getDimensionPixelSize(c);
    }
}
