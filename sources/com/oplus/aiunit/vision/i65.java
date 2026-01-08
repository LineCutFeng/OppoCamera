package com.oplus.aiunit.vision;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x35;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: DataUrlLoader.java */
/* loaded from: classes5.dex */
public final class i65<Model, Data> implements w2d<Model, Data> {

    /* renamed from: a  reason: collision with root package name */
    public final a<Data> f5365a;

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes5.dex */
    public interface a<Data> {
    }

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes5.dex */
    public static final class c<Model> implements x2d<Model, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        public final a f5367a = new a();

        /* compiled from: DataUrlLoader.java */
        /* loaded from: classes5.dex */
        public class a implements a<InputStream> {
            public final ByteArrayInputStream a(String str) {
                if (str.startsWith("data:image")) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    } else if (str.substring(0, indexOf).endsWith(";base64")) {
                        return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                    } else {
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                } else {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
            }
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Model, InputStream> d(@NonNull pcd pcd) {
            return new i65(this.f5367a);
        }
    }

    public i65(c.a aVar) {
        this.f5365a = aVar;
    }

    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a<Data> a(@NonNull Model model, int i, int i2, @NonNull uie uie) {
        return new w2d.a<>(new isd(model), new b(model.toString(), this.f5365a));
    }

    @Override // com.oplus.aiunit.vision.w2d
    public final boolean b(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes5.dex */
    public static final class b<Data> implements x35<Data> {

        /* renamed from: a  reason: collision with root package name */
        public final String f5366a;
        public final a<Data> b;
        public ByteArrayInputStream c;

        public b(String str, a<Data> aVar) {
            this.f5366a = str;
            this.b = aVar;
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final Class<Data> a() {
            this.b.getClass();
            return InputStream.class;
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void b() {
            try {
                a<Data> aVar = this.b;
                ByteArrayInputStream byteArrayInputStream = this.c;
                ((c.a) aVar).getClass();
                byteArrayInputStream.close();
            } catch (IOException unused) {
            }
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void e(@NonNull Priority priority, @NonNull x35.a<? super Data> aVar) {
            try {
                ByteArrayInputStream a2 = ((c.a) this.b).a(this.f5366a);
                this.c = a2;
                aVar.c(a2);
            } catch (IllegalArgumentException e) {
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
}
