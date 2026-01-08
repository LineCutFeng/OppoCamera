package com.oplus.aiunit.vision;

import java.io.File;

/* compiled from: FileResource.java */
/* loaded from: classes5.dex */
public final class aw7 implements zwi<File> {

    /* renamed from: a  reason: collision with root package name */
    public final File f2119a;

    public aw7(File file) {
        im5.b(file);
        this.f2119a = file;
    }

    /* JADX DEBUG: Type inference failed for r0v2. Raw type applied. Possible types: java.lang.Class<?>, java.lang.Class<java.io.File> */
    @Override // com.oplus.aiunit.vision.zwi
    public final Class<File> a() {
        return this.f2119a.getClass();
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final File get() {
        return this.f2119a;
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final /* bridge */ /* synthetic */ int getSize() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final /* bridge */ /* synthetic */ void recycle() {
    }
}
