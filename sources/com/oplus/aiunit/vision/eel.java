package com.oplus.aiunit.vision;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.w2d;
import java.io.File;
import java.io.InputStream;

/* compiled from: StringLoader.java */
/* loaded from: classes5.dex */
public final class eel<Data> implements w2d<String, Data> {

    /* renamed from: a  reason: collision with root package name */
    public final w2d<Uri, Data> f3652a;

    /* compiled from: StringLoader.java */
    /* loaded from: classes5.dex */
    public static final class a implements x2d<String, AssetFileDescriptor> {
        @Override // com.oplus.aiunit.vision.x2d
        public final w2d<String, AssetFileDescriptor> d(@NonNull pcd pcd) {
            return new eel(pcd.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* loaded from: classes5.dex */
    public static class b implements x2d<String, ParcelFileDescriptor> {
        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<String, ParcelFileDescriptor> d(@NonNull pcd pcd) {
            return new eel(pcd.b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* loaded from: classes5.dex */
    public static class c implements x2d<String, InputStream> {
        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<String, InputStream> d(@NonNull pcd pcd) {
            return new eel(pcd.b(Uri.class, InputStream.class));
        }
    }

    public eel(w2d<Uri, Data> w2d) {
        this.f3652a = w2d;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a a(@NonNull String str, int i, int i2, @NonNull uie uie) {
        Uri uri;
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            uri = null;
        } else if (str2.charAt(0) == '/') {
            uri = Uri.fromFile(new File(str2));
        } else {
            Uri parse = Uri.parse(str2);
            if (parse.getScheme() == null) {
                uri = Uri.fromFile(new File(str2));
            } else {
                uri = parse;
            }
        }
        if (uri == null) {
            return null;
        }
        w2d<Uri, Data> w2d = this.f3652a;
        if (!w2d.b(uri)) {
            return null;
        }
        return w2d.a(uri, i, i2, uie);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final /* bridge */ /* synthetic */ boolean b(@NonNull String str) {
        return true;
    }
}
