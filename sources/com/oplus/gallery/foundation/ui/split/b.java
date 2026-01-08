package com.oplus.gallery.foundation.ui.split;

import android.content.Intent;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ISelfSplitter.kt */
/* loaded from: classes9.dex */
public abstract class b {

    /* compiled from: ISelfSplitter.kt */
    /* loaded from: classes9.dex */
    public static final class a extends b {
    }

    /* compiled from: ISelfSplitter.kt */
    /* renamed from: com.oplus.gallery.foundation.ui.split.b$b  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0774b extends b {

        /* renamed from: a  reason: collision with root package name */
        public final Intent f14015a;
        public final SplitPosition b;

        public C0774b(Intent intent, SplitPosition splitPosition) {
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            Intrinsics.checkNotNullParameter(splitPosition, "position");
            this.f14015a = intent;
            this.b = splitPosition;
        }
    }
}
