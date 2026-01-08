package com.oplus.aiunit.vision;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.w2d;
import java.io.InputStream;
import org.apache.commons.io.IOUtils;

/* compiled from: ResourceLoader.java */
/* loaded from: classes5.dex */
public final class uxi<Data> implements w2d<Integer, Data> {

    /* renamed from: a  reason: collision with root package name */
    public final w2d<Uri, Data> f11017a;
    public final Resources b;

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes5.dex */
    public static final class a implements x2d<Integer, AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        public final Resources f11018a;

        public a(Resources resources) {
            this.f11018a = resources;
        }

        @Override // com.oplus.aiunit.vision.x2d
        public final w2d<Integer, AssetFileDescriptor> d(pcd pcd) {
            return new uxi(this.f11018a, pcd.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes5.dex */
    public static class b implements x2d<Integer, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        public final Resources f11019a;

        public b(Resources resources) {
            this.f11019a = resources;
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Integer, InputStream> d(pcd pcd) {
            return new uxi(this.f11019a, pcd.b(Uri.class, InputStream.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes5.dex */
    public static class c implements x2d<Integer, Uri> {

        /* renamed from: a  reason: collision with root package name */
        public final Resources f11020a;

        public c(Resources resources) {
            this.f11020a = resources;
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Integer, Uri> d(pcd pcd) {
            return new uxi(this.f11020a, l5n.f6634a);
        }
    }

    public uxi(Resources resources, w2d<Uri, Data> w2d) {
        this.b = resources;
        this.f11017a = w2d;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a a(@NonNull Integer num, int i, int i2, @NonNull uie uie) {
        Uri uri;
        Integer num2 = num;
        Resources resources = this.b;
        try {
            uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + IOUtils.DIR_SEPARATOR_UNIX + resources.getResourceTypeName(num2.intValue()) + IOUtils.DIR_SEPARATOR_UNIX + resources.getResourceEntryName(num2.intValue()));
        } catch (Resources.NotFoundException e) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num2, e);
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f11017a.a(uri, i, i2, uie);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final /* bridge */ /* synthetic */ boolean b(@NonNull Integer num) {
        return true;
    }
}
