package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.x35;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ThumbFetcher.java */
/* loaded from: classes5.dex */
public final class b1m implements x35<InputStream> {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f2187a;
    public final n6m b;
    public InputStream c;

    /* compiled from: ThumbFetcher.java */
    /* loaded from: classes5.dex */
    public static class a implements w5m {
        public static final String[] b = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        public final ContentResolver f2188a;

        public a(ContentResolver contentResolver) {
            this.f2188a = contentResolver;
        }

        @Override // com.oplus.aiunit.vision.w5m
        public final Cursor a(Uri uri) {
            return this.f2188a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* compiled from: ThumbFetcher.java */
    /* loaded from: classes5.dex */
    public static class b implements w5m {
        public static final String[] b = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        public final ContentResolver f2189a;

        public b(ContentResolver contentResolver) {
            this.f2189a = contentResolver;
        }

        @Override // com.oplus.aiunit.vision.w5m
        public final Cursor a(Uri uri) {
            return this.f2189a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    @VisibleForTesting
    public b1m(Uri uri, n6m n6m) {
        this.f2187a = uri;
        this.b = n6m;
    }

    public static b1m c(Context context, Uri uri, w5m w5m) {
        return new b1m(uri, new n6m(com.bumptech.glide.a.a(context).c.a().d(), w5m, com.bumptech.glide.a.a(context).d, context.getContentResolver()));
    }

    @Override // com.oplus.aiunit.vision.x35
    @NonNull
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.oplus.aiunit.vision.x35
    public final void b() {
        InputStream inputStream = this.c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 6, insn: 0x0025: MOVE  (r4 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:10:0x0025
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public final java.io.InputStream d() {
        /*
        // Method dump skipped, instructions count: 236
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b1m.d():java.io.InputStream");
    }

    @Override // com.oplus.aiunit.vision.x35
    public final void e(@NonNull Priority priority, @NonNull x35.a<? super InputStream> aVar) {
        try {
            InputStream d = d();
            this.c = d;
            aVar.c(d);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            aVar.d(e);
        }
    }

    @Override // com.oplus.aiunit.vision.x35
    @NonNull
    public final DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override // com.oplus.aiunit.vision.x35
    public final void cancel() {
    }
}
