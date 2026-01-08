package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.n24;
import com.oplus.aiunit.vision.q84;
import com.oplus.aiunit.vision.ty3;
import com.oplus.aiunit.vision.ua4;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportVideoSubErrorType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageError.kt */
/* loaded from: classes8.dex */
public final class n84 {

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7484a;

        static {
            int[] iArr = new int[ExportVideoSubErrorType.values().length];
            try {
                iArr[ExportVideoSubErrorType.EXPORT_VIDEO_ENCODER_CREATE_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f7484a = iArr;
        }
    }

    public static final m84 a(ry3 ry3) {
        m84 fVar;
        Intrinsics.checkNotNullParameter(ry3, "coboxError");
        if (ry3 instanceof n24) {
            n24 n24 = (n24) ry3;
            if (n24 instanceof n24.c) {
                return ua4.c.f10716a;
            }
            if (n24 instanceof n24.a) {
                fVar = new ua4.a(n24.b);
            } else if (n24 instanceof n24.f) {
                fVar = new ua4.e(n24.b);
            } else if (n24 instanceof n24.g) {
                fVar = new ua4.f(n24.b);
            } else if (n24 instanceof n24.e) {
                fVar = new ua4.h(n24.b);
            } else if (!(n24 instanceof n24.b)) {
                return ua4.g.f10720a;
            } else {
                fVar = new ua4.d(n24.b);
            }
        } else if (ry3 instanceof ty3) {
            ty3 ty3 = (ty3) ry3;
            if (ty3 instanceof ty3.i) {
                if (a.f7484a[((ty3.i) ty3).c.ordinal()] == 1) {
                    return q84.c.f8849a;
                }
                fVar = new q84.l(ty3.b + '_' + ((ty3.i) ty3).c);
            } else if (ty3 instanceof ty3.e) {
                fVar = new q84.g(ty3.b + '_' + ((ty3.e) ty3).c);
            } else if (ty3 instanceof ty3.f) {
                fVar = new q84.h(ty3.b + '_' + ((ty3.f) ty3).c);
            } else if (ty3 instanceof ty3.b) {
                ty3.b bVar = (ty3.b) ty3;
                fVar = new q84.d(ty3.b + IndexProtocol.DOC_NULL_POSITIONS_SUFFIX);
            } else if (ty3 instanceof ty3.h) {
                ty3.h hVar = (ty3.h) ty3;
                fVar = new q84.j(ty3.b + IndexProtocol.DOC_NULL_POSITIONS_SUFFIX);
            } else if (ty3 instanceof ty3.c) {
                fVar = new q84.e(ty3.b);
            } else if (ty3 instanceof ty3.a) {
                fVar = new q84.a(ty3.b + '_' + ((ty3.a) ty3).c);
            } else if (ty3 instanceof ty3.d) {
                fVar = new q84.f(ty3.b + '_' + ((ty3.d) ty3).c);
            } else if (ty3 instanceof ty3.g) {
                return q84.i.f8855a;
            } else {
                return q84.k.f8857a;
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return fVar;
    }
}
