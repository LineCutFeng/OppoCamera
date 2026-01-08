package com.oplus.aiunit.vision;

import androidx.window.embedding.ExtensionEmbeddingBackend;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.ic2;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class hm7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5137a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hm7(int i, Object obj, Serializable serializable) {
        this.f5137a = i;
        this.b = obj;
        this.c = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.f5137a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ExtensionEmbeddingBackend.SplitListenerWrapper.accept$lambda$1((ExtensionEmbeddingBackend.SplitListenerWrapper) obj2, (List) obj);
                return;
            default:
                ic2 ic2 = (ic2) obj2;
                Ref.FloatRef floatRef = (Ref.FloatRef) obj;
                Intrinsics.checkNotNullParameter(ic2, "this$0");
                Intrinsics.checkNotNullParameter(floatRef, "$mainTabInStartValue");
                ic2.a aVar = ic2.p;
                if (aVar != null) {
                    aVar.c();
                }
                Function0<Boolean> function0 = ic2.o;
                if (function0 != null) {
                    z = function0.invoke().booleanValue();
                } else {
                    z = false;
                }
                ic2.l = z;
                ic2.d(ic2.m, true);
                ic2.c(ic2.m, 1.0f);
                float f = floatRef.element;
                COUISpringAnimation cOUISpringAnimation = ic2.g;
                cOUISpringAnimation.setStartValue(f);
                cOUISpringAnimation.animateToFinalPosition(1.0f);
                return;
        }
    }
}
