package com.oplus.aiunit.vision;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.w2d;
import com.oplus.dmp.sdk.BusinessConstants;
import java.io.InputStream;

/* compiled from: AssetUriLoader.java */
/* loaded from: classes5.dex */
public final class f81<Data> implements w2d<Uri, Data> {

    /* renamed from: a  reason: collision with root package name */
    public final AssetManager f4027a;
    public final a<Data> b;

    /* compiled from: AssetUriLoader.java */
    /* loaded from: classes5.dex */
    public interface a<Data> {
        x35<Data> a(AssetManager assetManager, String str);
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: classes5.dex */
    public static class b implements x2d<Uri, AssetFileDescriptor>, a<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        public final AssetManager f4028a;

        public b(AssetManager assetManager) {
            this.f4028a = assetManager;
        }

        @Override // com.oplus.aiunit.vision.f81.a
        public final x35<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new iu7(assetManager, str);
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Uri, AssetFileDescriptor> d(pcd pcd) {
            return new f81(this.f4028a, this);
        }
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: classes5.dex */
    public static class c implements x2d<Uri, InputStream>, a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        public final AssetManager f4029a;

        public c(AssetManager assetManager) {
            this.f4029a = assetManager;
        }

        @Override // com.oplus.aiunit.vision.f81.a
        public final x35<InputStream> a(AssetManager assetManager, String str) {
            return new fdl(assetManager, str);
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Uri, InputStream> d(pcd pcd) {
            return new f81(this.f4029a, this);
        }
    }

    public f81(AssetManager assetManager, a<Data> aVar) {
        this.f4027a = assetManager;
        this.b = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a a(@NonNull Uri uri, int i, int i2, @NonNull uie uie) {
        Uri uri2 = uri;
        return new w2d.a(new isd(uri2), this.b.a(this.f4027a, uri2.toString().substring(22)));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final boolean b(@NonNull Uri uri) {
        Uri uri2 = uri;
        if (!BusinessConstants.AI_RECALL_RESOURCE_FILE.equals(uri2.getScheme()) || uri2.getPathSegments().isEmpty() || !"android_asset".equals(uri2.getPathSegments().get(0))) {
            return false;
        }
        return true;
    }
}
