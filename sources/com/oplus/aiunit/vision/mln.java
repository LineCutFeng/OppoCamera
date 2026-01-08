package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ViewAnimationExt.kt */
@SourceDebugExtension({"SMAP\nViewAnimationExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExt.kt\ncom/oplus/gallery/foundation/util/ext/ViewAnimationExtKt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,296:1\n260#2:297\n315#2:298\n329#2,4:299\n316#2:303\n*S KotlinDebug\n*F\n+ 1 ViewAnimationExt.kt\ncom/oplus/gallery/foundation/util/ext/ViewAnimationExtKt\n*L\n242#1:297\n253#1:298\n253#1:299,4\n253#1:303\n*E\n"})
/* loaded from: classes9.dex */
public final class mln {
    public static void a(TextView textView, COUIEaseInterpolator cOUIEaseInterpolator) {
        gln gln = gln.INSTANCE;
        hln hln = hln.INSTANCE;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(cOUIEaseInterpolator, "interpolator");
        Intrinsics.checkNotNullParameter(gln, "onStart");
        Intrinsics.checkNotNullParameter(hln, "onEnd");
        textView.animate().alpha(1.0f).setDuration(300).setInterpolator(cOUIEaseInterpolator).setListener(new iln(textView, gln, hln)).start();
    }

    public static void b(TextView textView, COUIEaseInterpolator cOUIEaseInterpolator) {
        jln jln = jln.INSTANCE;
        kln kln = kln.INSTANCE;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(cOUIEaseInterpolator, "interpolator");
        Intrinsics.checkNotNullParameter(jln, "onStart");
        Intrinsics.checkNotNullParameter(kln, "onEnd");
        textView.animate().alpha(0.0f).setDuration(300).setInterpolator(cOUIEaseInterpolator).setListener(new lln(jln, kln)).start();
    }
}
