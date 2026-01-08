package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportSystem.kt */
/* loaded from: classes8.dex */
public final class jj7 extends Lambda implements Function3<zri, yc1, yk7, Unit> {
    final /* synthetic */ ji7 $localExportManager;

    /* compiled from: ExportSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ yk7 $options;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yk7 yk7) {
            super(0);
            this.$options = yk7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            yk7 yk7 = this.$options;
            Uri uri = yk7.i;
            h3b h3b = yk7.b;
            int i = yk7.c;
            return "[9][Export][onUpdateEntities] findRequirements wrong, exportDestination=" + uri + " exportUsingResolution=" + h3b + " exportVideoFrameRate=" + i;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jj7(ji7 ji7) {
        super(3);
        this.$localExportManager = ji7;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(zri zri, yc1 yc1, yk7 yk7) {
        invoke(zri, yc1, yk7);
        return Unit.INSTANCE;
    }

    public final void invoke(zri zri, yc1 yc1, yk7 yk7) {
        if (yk7 != null) {
            ji7 ji7 = this.$localExportManager;
            if (Intrinsics.areEqual(yk7.i, Uri.EMPTY) || Intrinsics.areEqual(yk7.b, k38.c) || yk7.c == 0) {
                cj.g("ExportSystem", null, new a(yk7));
            } else {
                ji7.M(zri, yk7);
            }
        }
    }
}
