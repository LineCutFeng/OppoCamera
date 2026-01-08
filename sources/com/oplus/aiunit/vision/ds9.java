package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrImageDrawableDataProcess.kt */
@SourceDebugExtension({"SMAP\nHdrImageDrawableDataProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrImageDrawableDataProcess.kt\ncom/oplus/gallery/photoeditor/dataprocess/HdrMetadataPackDataProcess\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,48:1\n45#2,4:49\n*S KotlinDebug\n*F\n+ 1 HdrImageDrawableDataProcess.kt\ncom/oplus/gallery/photoeditor/dataprocess/HdrMetadataPackDataProcess\n*L\n42#1:49,4\n*E\n"})
/* loaded from: classes10.dex */
public final class ds9 extends n8i<IAvSink.b, rba> {
    public final k8i<rba> c;

    public ds9(k8i<rba> k8i) {
        this.c = k8i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.n8i
    public final rba b(IAvSink.b bVar) {
        IAvSink.b bVar2 = bVar;
        Intrinsics.checkNotNullParameter(bVar2, TypedValues.AttributesType.S_FRAME);
        if (bi8.t()) {
            kg8.c("HdrMetadataPackDataProcess", 3, new cs9(bVar2));
        }
        rba rba = bVar2.g;
        if (rba != null) {
            return rba;
        }
        kg8.K("sink frame hdrImageDrawable", "getOrLog:  is null.", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.n8i
    public final k8i<rba> c() {
        return this.c;
    }
}
