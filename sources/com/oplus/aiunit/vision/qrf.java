package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.orf;
import com.oplus.gallery.pictureeditorpage.common.EnterEditType;
import com.oplus.gallery.pictureeditorpage.scene.Scene;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoEditTransitionSelector.kt */
/* loaded from: classes10.dex */
public final class qrf {

    /* renamed from: a  reason: collision with root package name */
    public final EnterEditType f9137a;
    public final Function0<Map<Scene, gia>> b;

    /* compiled from: PhotoEditTransitionSelector.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9138a;

        static {
            int[] iArr = new int[EnterEditType.values().length];
            try {
                iArr[EnterEditType.PHOTO_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f9138a = iArr;
        }
    }

    public qrf(EnterEditType enterEditType, orf.a aVar) {
        Intrinsics.checkNotNullParameter(enterEditType, "enterEditType");
        Intrinsics.checkNotNullParameter(aVar, "transitionGetter");
        this.f9137a = enterEditType;
        this.b = aVar;
    }

    public final gia a() {
        if (a.f9138a[this.f9137a.ordinal()] == 1) {
            return this.b.invoke().get(Scene.HDR_IMAGE);
        }
        return null;
    }
}
