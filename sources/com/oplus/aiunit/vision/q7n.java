package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.w2d;
import com.oplus.dmp.sdk.BusinessConstants;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: UriLoader.java */
/* loaded from: classes5.dex */
public final class q7n<Data> implements w2d<Uri, Data> {
    public static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList(BusinessConstants.AI_RECALL_RESOURCE_FILE, "content", "android.resource")));

    /* renamed from: a  reason: collision with root package name */
    public final c<Data> f8842a;

    /* compiled from: UriLoader.java */
    /* loaded from: classes5.dex */
    public static final class a implements x2d<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        public final ContentResolver f8843a;

        public a(ContentResolver contentResolver) {
            this.f8843a = contentResolver;
        }

        @Override // com.oplus.aiunit.vision.q7n.c
        public final x35<AssetFileDescriptor> a(Uri uri) {
            return new e71(this.f8843a, uri);
        }

        @Override // com.oplus.aiunit.vision.x2d
        public final w2d<Uri, AssetFileDescriptor> d(pcd pcd) {
            return new q7n(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes5.dex */
    public static class b implements x2d<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        public final ContentResolver f8844a;

        public b(ContentResolver contentResolver) {
            this.f8844a = contentResolver;
        }

        @Override // com.oplus.aiunit.vision.q7n.c
        public final x35<ParcelFileDescriptor> a(Uri uri) {
            return new ku7(this.f8844a, uri);
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Uri, ParcelFileDescriptor> d(pcd pcd) {
            return new q7n(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes5.dex */
    public interface c<Data> {
        x35<Data> a(Uri uri);
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes5.dex */
    public static class d implements x2d<Uri, InputStream>, c<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        public final ContentResolver f8845a;

        public d(ContentResolver contentResolver) {
            this.f8845a = contentResolver;
        }

        @Override // com.oplus.aiunit.vision.q7n.c
        public final x35<InputStream> a(Uri uri) {
            return new idl(this.f8845a, uri);
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Uri, InputStream> d(pcd pcd) {
            return new q7n(this);
        }
    }

    public q7n(c<Data> cVar) {
        this.f8842a = cVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a a(@NonNull Uri uri, int i, int i2, @NonNull uie uie) {
        Uri uri2 = uri;
        return new w2d.a(new isd(uri2), this.f8842a.a(uri2));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final boolean b(@NonNull Uri uri) {
        return b.contains(uri.getScheme());
    }
}
