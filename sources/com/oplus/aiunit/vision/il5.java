package com.oplus.aiunit.vision;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: DiskLruCacheUri.kt */
@SourceDebugExtension({"SMAP\nDiskLruCacheUri.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCacheUri.kt\ncom/oplus/gallery/foundation/cache/diskcache/DiskLruCacheUri\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
/* loaded from: classes9.dex */
public final class il5 {

    /* renamed from: a  reason: collision with root package name */
    public final String f5540a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final long f;
    public final String g;

    /* JADX WARNING: Removed duplicated region for block: B:42:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public il5(android.net.Uri r9) {
        /*
        // Method dump skipped, instructions count: 218
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.il5.<init>(android.net.Uri):void");
    }

    public final boolean a() {
        boolean z;
        if (this.d <= 0 || this.e <= 0 || this.f <= 0) {
            return true;
        }
        if (this.g.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        boolean z;
        boolean z2;
        if (!StringsKt__StringsJVMKt.equals("disklrucache", this.f5540a, true)) {
            return true;
        }
        if (this.b.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        if (this.c.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || a()) {
            return true;
        }
        return false;
    }
}
