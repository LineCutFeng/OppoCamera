package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import java.io.File;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class sj3 implements CloudDataType.CloudDataTypeAction, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f9950a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sj3(Object obj, Object obj2) {
        this.f9950a = obj;
        this.b = obj2;
    }

    @Override // com.heytap.cloudkit.libsync.service.CloudDataType.CloudDataTypeAction
    public final void forEach(CloudDataType cloudDataType) {
        ((CloudIOScheduler) this.f9950a).lambda$deleteModuleImpl$11((String) this.b, cloudDataType);
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return FileUtils.lambda$isFileNewer$1((File) this.f9950a, (File) this.b);
    }
}
