package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.data.model.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumSetModel.kt */
/* loaded from: classes9.dex */
public class vi0 extends c<wmc> {
    public /* synthetic */ vi0(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? true : z);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vi0(String str, boolean z) {
        super(str, z);
        Intrinsics.checkNotNullParameter(str, "modelType");
    }

    public /* synthetic */ vi0(fue fue, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fue, str, (i & 4) != 0 ? true : z);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vi0(fue fue, String str, boolean z) {
        super(fue, str, z);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(str, "modelType");
    }
}
