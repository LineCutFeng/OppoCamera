package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.photoeditor.aifilter.segment.LocalSegmentProcessor;
import com.oplus.photoeditor.aifilter.transform.ColorTransformProcessor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterEngine.kt */
/* loaded from: classes10.dex */
public final class d10 {

    /* renamed from: a  reason: collision with root package name */
    public final LocalSegmentProcessor f3077a;
    public final boolean c = f10.c();
    public final ColorTransformProcessor b = new ColorTransformProcessor();

    public d10(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f10 f10 = f10.f3918a;
        this.f3077a = new LocalSegmentProcessor(context);
    }

    public final boolean a() {
        if (!this.f3077a.e || !this.b.d) {
            return false;
        }
        return true;
    }
}
