package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.clip.ClipType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveEditorImpl.kt */
/* loaded from: classes10.dex */
public final class qzd extends Lambda implements Function1<kc3<?>, Boolean> {
    public static final qzd INSTANCE = new qzd();

    public qzd() {
        super(1);
    }

    public final Boolean invoke(kc3<?> kc3) {
        Intrinsics.checkNotNullParameter(kc3, "it");
        return Boolean.valueOf(kc3.b != ClipType.SOURCE);
    }
}
