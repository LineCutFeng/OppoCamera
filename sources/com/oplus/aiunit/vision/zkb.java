package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.framework.editingability.track.AvLayerType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LayerRenderingRequest.kt */
/* loaded from: classes9.dex */
public final class zkb {

    /* renamed from: a  reason: collision with root package name */
    public final b f13034a;
    public final List<fh1> b;

    /* compiled from: LayerRenderingRequest.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public AvLayerType f13035a;
        public sg1 b;
        public fhm c = new fhm(0);
        public final ArrayList d = new ArrayList();
    }

    /* compiled from: LayerRenderingRequest.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final sg1 f13036a;
        public final fhm b;

        public b(sg1 sg1, fhm fhm) {
            Intrinsics.checkNotNullParameter(sg1, "assetReference");
            Intrinsics.checkNotNullParameter(fhm, "position");
            this.f13036a = sg1;
            this.b = fhm;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f13036a, bVar.f13036a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f13036a.hashCode() * 31);
        }

        public final String toString() {
            return "LayerSource(assetReference=" + this.f13036a + ", position=" + this.b + ')';
        }
    }

    public zkb(AvLayerType avLayerType, b bVar, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(avLayerType, "layerType");
        Intrinsics.checkNotNullParameter(bVar, TypedValues.AttributesType.S_FRAME);
        Intrinsics.checkNotNullParameter(arrayList, "effects");
        this.f13034a = bVar;
        this.b = arrayList;
    }
}
