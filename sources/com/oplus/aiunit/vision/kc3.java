package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsClip;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.clip.ClipType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: Clip.kt */
/* loaded from: classes10.dex */
public abstract class kc3<NClip extends NvsClip> {

    /* renamed from: a  reason: collision with root package name */
    public final NClip f6256a;
    public final ClipType b;
    public final String c;
    public final float d;

    public kc3(NClip nclip, ClipType clipType, String str, float f) {
        Intrinsics.checkNotNullParameter(nclip, "nvsClip");
        Intrinsics.checkNotNullParameter(clipType, "type");
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f6256a = nclip;
        this.b = clipType;
        this.c = str;
        this.d = f;
    }

    public final long a() {
        return e() - c();
    }

    public final long b() {
        return MathKt.roundToLong(((float) a()) / this.d);
    }

    public final long c() {
        return this.f6256a.getTrimIn();
    }

    public final long d() {
        return MathKt.roundToLong(((float) c()) / this.d);
    }

    public final long e() {
        return this.f6256a.getTrimOut();
    }
}
