package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.ehm;
import com.oplus.gallery.cobox.components.ExportType;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.workflow.ExportPixelFormat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Exportable.kt */
/* loaded from: classes8.dex */
public final class yk7 extends nn4<yk7> {
    public static final a s = new a();
    public h3b b;
    public int c;
    public int d;
    public Uri i;
    public boolean j;
    public boolean k;
    public boolean l;
    public xi7 n;
    public ExportPixelFormat o;
    public ExportPixelFormat p;
    public h3b q;
    public Configs.AudioChannelLayout e = Configs.AudioChannelLayout.CHANNEL_LAYOUT_STEREO;
    public Configs.AudioBitDepth f = Configs.AudioBitDepth.BIT_DEPTH_16;
    public ExportType g = ExportType.IMAGE;
    public ehm h = ehm.c.f3696a;
    public float m = 0.5f;
    public final a r = s;

    /* compiled from: Exportable.kt */
    /* loaded from: classes8.dex */
    public static final class a implements co4<yk7> {
    }

    public yk7() {
        h3b h3b = h3b.c;
        this.b = h3b;
        Uri uri = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(uri, "EMPTY");
        this.i = uri;
        ExportPixelFormat exportPixelFormat = ExportPixelFormat.ARGB_8888;
        this.o = exportPixelFormat;
        this.p = exportPixelFormat;
        this.q = h3b;
    }

    @Override // com.oplus.aiunit.vision.nn4
    public final co4<yk7> a() {
        return this.r;
    }
}
