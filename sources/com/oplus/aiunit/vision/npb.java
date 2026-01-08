package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.foundation.liftandshift.common.ThumbImageType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnSDetectContext.kt */
/* loaded from: classes9.dex */
public final class npb {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f7696a;
    public final ThumbImageType b;
    public final List<prb> c;

    /* compiled from: LnSDetectContext.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f7697a;
        public ThumbImageType b;
        public List<prb> c;
    }

    public npb() {
        throw null;
    }

    public npb(a aVar) {
        Bitmap bitmap = aVar.f7697a;
        ThumbImageType thumbImageType = aVar.b;
        if (thumbImageType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbImageType");
            thumbImageType = null;
        }
        List<prb> list = aVar.c;
        this.f7696a = bitmap;
        this.b = thumbImageType;
        this.c = list;
    }
}
