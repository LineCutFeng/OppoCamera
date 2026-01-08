package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.na1;
import com.oplus.gallery.photoeditor.screennail.PreviewScreenNail;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* compiled from: PhotoLoadTask.java */
/* loaded from: classes10.dex */
public final class r2g implements na1.b<sua> {

    /* renamed from: a  reason: collision with root package name */
    public final String f9253a;
    public final fue b;
    public final int c;
    public final Uri d;
    public final WeakReference<Context> e;

    public r2g(Context context, Uri uri, String str, fue fue, PreviewScreenNail previewScreenNail, int i) {
        this.d = null;
        this.e = null;
        this.e = new WeakReference<>(context);
        this.d = uri;
        this.c = i;
        this.f9253a = str;
        this.b = fue;
        if (previewScreenNail != null && previewScreenNail.getBitmap() != null) {
            new WeakReference(previewScreenNail.getBitmap());
        }
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean a() {
        if (this.e.get() != null) {
            return true;
        }
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.na1.b
    public final sua b(na1.d dVar) {
        Context context;
        Uri uri;
        sua sua;
        if ((dVar != null && dVar.isCancelled()) || (context = this.e.get()) == null || (uri = this.d) == null) {
            return null;
        }
        try {
            sua = c(context, uri);
        } catch (IOException e) {
            kg8.o("PhotoLoadTask", "[onRun] e:", e);
            sua = null;
        }
        if (dVar == null || !dVar.isCancelled()) {
            return sua;
        }
        return null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x0108 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.aiunit.vision.sua] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.AutoCloseable, com.oplus.aiunit.vision.c7a] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0143  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.sua c(android.content.Context r12, android.net.Uri r13) {
        /*
        // Method dump skipped, instructions count: 354
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r2g.c(android.content.Context, android.net.Uri):com.oplus.aiunit.vision.sua");
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean onRelease() {
        return false;
    }
}
