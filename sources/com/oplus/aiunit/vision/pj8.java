package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.ImageFileMetaData;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import com.oplus.travelengine.IFeatureCallback;
import com.oplus.travelengine.api.IOCarService;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class pj8 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8528a;

    public /* synthetic */ pj8(int i) {
        this.f8528a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8528a) {
            case 0:
                a aVar = (a) obj;
                ImageFileMetaData l = aVar.l();
                if (l != null) {
                    l.setMDateModify(1);
                    l.setMSize(1);
                    String h = ydb.h(l);
                    Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
                    aVar.C = h;
                } else {
                    l = null;
                }
                aVar.W = l;
                return;
            default:
                IFeatureCallback.Stub stub = (IFeatureCallback.Stub) obj;
                qnd qnd = qnd.j;
                Intrinsics.checkNotNullParameter(stub, "it");
                qnd.j.getClass();
                IOCarService f = qnd.f();
                if (f != null) {
                    f.travelEngineFeatureAvailable(stub);
                    return;
                }
                return;
        }
    }
}
