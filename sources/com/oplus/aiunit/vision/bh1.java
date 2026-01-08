package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.io.Closeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvEditor.kt */
/* loaded from: classes9.dex */
public final class bh1 implements b4a, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final oi1 f2365a;

    public bh1(ah1 ah1, c3b c3b, tg1 tg1, uh1 uh1, ozj ozj, ai1 ai1) {
        oi1 oi1 = new oi1(ah1, tg1, ai1, uh1, ozj, c3b);
        Intrinsics.checkNotNullParameter(ah1, "context");
        Intrinsics.checkNotNullParameter(c3b, "requestCodeIdGenerator");
        Intrinsics.checkNotNullParameter(tg1, "assetManager");
        Intrinsics.checkNotNullParameter(uh1, "pipelineScheduler");
        Intrinsics.checkNotNullParameter(ozj, "sessionConfig");
        Intrinsics.checkNotNullParameter(ai1, "sinkManager");
        Intrinsics.checkNotNullParameter(oi1, "trackCompositor");
        this.f2365a = oi1;
    }

    public final int G0(String str) {
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        return this.f2365a.F2(str);
    }

    @Override // com.oplus.aiunit.vision.b4a
    public final fh1 Q(a4a a4a, int i, AvEffect avEffect, String str, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(a4a, "clip");
        Intrinsics.checkNotNullParameter(avEffect, "effect");
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        Intrinsics.checkNotNullParameter(function1, "effectUsageScope");
        return this.f2365a.Q(a4a, i, avEffect, str, z, function1);
    }

    public final void U0(IAvAsset iAvAsset) {
        Intrinsics.checkNotNullParameter(iAvAsset, "asset");
        this.f2365a.e3(iAvAsset);
    }

    public final void X(a4a a4a, d4a d4a) {
        Intrinsics.checkNotNullParameter(a4a, "clip");
        Intrinsics.checkNotNullParameter(d4a, "effectUsage");
        this.f2365a.L1(a4a, d4a);
    }

    public final void Y0() {
        this.f2365a.r3();
    }

    public final sg1 a(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.f2365a.Y0(bitmap);
    }

    public final int a1(String str, Function1<? super b4a, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        Intrinsics.checkNotNullParameter(function1, "withRenderingOnce");
        return this.f2365a.M3(str, function1);
    }

    @Override // com.oplus.aiunit.vision.b4a
    public final wg1 c(IAvTrack iAvTrack, IAvAsset iAvAsset, fhm fhm, String str) {
        Intrinsics.checkNotNullParameter(iAvTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        Intrinsics.checkNotNullParameter(iAvAsset, "fromAsset");
        Intrinsics.checkNotNullParameter(fhm, "position");
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        return this.f2365a.c(iAvTrack, iAvAsset, fhm, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f2365a.close();
    }

    public final sg1 k(Uri uri, String str, IAvAsset.AvAssetType avAssetType) {
        Intrinsics.checkNotNullParameter(uri, "path");
        Intrinsics.checkNotNullParameter(avAssetType, "type");
        return this.f2365a.a1(uri, str, avAssetType);
    }

    @Override // com.oplus.aiunit.vision.b4a
    public final int m(a4a a4a, d4a d4a) {
        Intrinsics.checkNotNullParameter(a4a, "clip");
        Intrinsics.checkNotNullParameter(d4a, "effectUsage");
        return this.f2365a.m(a4a, d4a);
    }

    public final di1 n(String str, IAvTrack.AvTrackType avTrackType) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(avTrackType, "type");
        return this.f2365a.q1(str, avTrackType);
    }

    @Override // com.oplus.aiunit.vision.b4a
    public final int n0(a4a a4a, d4a d4a, boolean z, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(a4a, "clip");
        Intrinsics.checkNotNullParameter(d4a, "effectUsage");
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        return this.f2365a.n0(a4a, d4a, z, str, z2);
    }

    @Override // com.oplus.aiunit.vision.b4a
    public final void s(d4a d4a, String str, boolean z, Function1<? super e4a, Unit> function1) {
        Intrinsics.checkNotNullParameter(d4a, "effectUsage");
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        Intrinsics.checkNotNullParameter(function1, "effectUsageScope");
        this.f2365a.s(d4a, str, z, function1);
    }

    @Override // com.oplus.aiunit.vision.b4a
    public final fh1 t0(a4a a4a, AvEffect avEffect, String str, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(a4a, "clip");
        Intrinsics.checkNotNullParameter(avEffect, "effect");
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        Intrinsics.checkNotNullParameter(function1, "effectUsageScope");
        return this.f2365a.t0(a4a, avEffect, str, z, function1);
    }
}
