package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.widget.layout.TransformCapsuleStateView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingSectionViewBinding.kt */
/* loaded from: classes10.dex */
public final class t70 extends Lambda implements Function1<TransformCapsuleStateView.CapsuleTransformState, Boolean> {
    final /* synthetic */ Function0<Unit> $capsuleHideCallback;

    /* compiled from: AiLightingSectionViewBinding.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10234a;

        static {
            int[] iArr = new int[TransformCapsuleStateView.CapsuleTransformState.values().length];
            try {
                iArr[TransformCapsuleStateView.CapsuleTransformState.INVISIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransformCapsuleStateView.CapsuleTransformState.DETECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10234a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t70(Function0<Unit> function0) {
        super(1);
        this.$capsuleHideCallback = function0;
    }

    public final Boolean invoke(TransformCapsuleStateView.CapsuleTransformState capsuleTransformState) {
        Intrinsics.checkNotNullParameter(capsuleTransformState, "state");
        int i = a.f10234a[capsuleTransformState.ordinal()];
        boolean z = true;
        if (i == 1) {
            this.$capsuleHideCallback.invoke();
        } else if (i != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
