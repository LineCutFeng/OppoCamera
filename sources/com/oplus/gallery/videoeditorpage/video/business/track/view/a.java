package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.graphics.Paint;
import com.oplus.aiunit.vision.g6a;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClipViewDrawImpl.kt */
/* loaded from: classes11.dex */
public class a implements g6a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f15828a;
    public Paint b;
    public AbstractC1045a c;

    /* compiled from: ClipViewDrawImpl.kt */
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.track.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public interface AbstractC1045a {
    }

    public a() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.f15828a = ResourceUtils.e(context);
    }
}
