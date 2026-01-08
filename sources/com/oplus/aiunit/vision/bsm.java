package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.solutions.LayoutOrientation;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class bsm extends Lambda implements Function0<LayoutOrientation> {
    final /* synthetic */ orm this$0;

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2505a;

        static {
            int[] iArr = new int[LayoutManager.LayoutClassification.values().length];
            try {
                iArr[LayoutManager.LayoutClassification.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutManager.LayoutClassification.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2505a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bsm(orm orm) {
        super(0);
        this.this$0 = orm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final LayoutOrientation invoke() {
        int i;
        hlb hlb = this.this$0.l;
        LayoutManager.LayoutClassification layoutClassification = hlb != null ? hlb.b : null;
        if (layoutClassification == null) {
            i = -1;
        } else {
            i = a.f2505a[layoutClassification.ordinal()];
        }
        if (i == 1) {
            return LayoutOrientation.Horizontal;
        }
        if (i != 2) {
            return LayoutOrientation.Unspecified;
        }
        return LayoutOrientation.Vertical;
    }
}
